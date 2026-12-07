package com.translator.TalknLearn.data.cloud

import android.content.Context
import androidx.annotation.VisibleForTesting
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.translator.TalknLearn.data.clients.DetectedLanguage
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

private val Context.languageDetectionCacheDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "language_detection_cache"
)

@Serializable
data class CachedDetection(
    val text: String,
    val language: String,
    val score: Double,
    val isTranslationSupported: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class LanguageDetectionCacheData(
    val entries: Map<String, CachedDetection> = emptyMap()
)

/**
 * Local cache for language detection results.
 * Reduces API calls by caching detected languages for text that has been analyzed before.
 * Uses normalized text (trimmed, lowercase) as cache key.
 *
 * Cache characteristics:
 * - Maximum 200 entries (LRU eviction)
 * - 24-hour TTL for cached results
 * - Persisted using DataStore for offline availability
 * - Writes return after the in-memory update; the disk write runs later on
 *   [Dispatchers.IO] (same design as [TranslationCache])
 */
@Singleton
class LanguageDetectionCache @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val CACHE_KEY = stringPreferencesKey("detection_cache")

        /** Maximum number of cached detection results */
        private const val MAX_CACHE_SIZE = 200

        /** Cache time-to-live in milliseconds (24 hours) */
        private const val CACHE_TTL_MS = 24 * 60 * 60 * 1000L

        /** Maximum text length for cache key to prevent excessive memory usage */
        private const val MAX_KEY_TEXT_LENGTH = 500
    }

    private val json = Json { ignoreUnknownKeys = true }

    // Full in-memory mirror of the DataStore blob — avoids re-reading/deserialising on every lookup.
    // Null means "not yet loaded". clearAll() sets it to an empty blob, so a write that follows
    // a clear never reloads the old entries from disk.
    @Volatile private var memCache: LanguageDetectionCacheData? = null

    // Guards the read-modify-write of memCache, so two writes at once do not lose an entry.
    private val stateLock = Mutex()

    // Serialises disk writes with clearAll(), so an old snapshot is never written after a clear.
    private val diskLock = Mutex()

    // Bumped by clearAll(). A write that started before a clear must not publish
    // its result after it (logout privacy, ARCHITECTURE_NOTES §45 item 2).
    @Volatile private var generation = 0L

    /** Test seam: runs between the first disk read and its publish, to recreate the logout race. */
    @VisibleForTesting
    internal var afterDiskReadForTest: (suspend () -> Unit)? = null

    // Disk writes run here, off the caller's thread. CONFLATED: many requests, one write.
    private val ioScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val persistRequests = Channel<Unit>(Channel.CONFLATED)

    init {
        ioScope.launch { persistRequests.consumeEach { persistLatest() } }
    }

    /**
     * Generate normalized cache key from text.
     * Limits key size to prevent memory issues.
     *
     * @param text The text to create a cache key for
     * @return Normalized cache key (lowercase, trimmed, max 500 chars)
     */
    private fun cacheKey(text: String): String {
        return text.trim().lowercase().take(MAX_KEY_TEXT_LENGTH)
    }

    /**
     * Get cached detection result if available and not expired
     */
    suspend fun getCached(text: String): DetectedLanguage? {
        val key = cacheKey(text)
        val cacheData = loadCache()
        val entry = cacheData.entries[key] ?: return null

        // Check if expired
        if (System.currentTimeMillis() - entry.timestamp > CACHE_TTL_MS) {
            removeEntry(key)
            return null
        }

        return DetectedLanguage(
            language = entry.language,
            score = entry.score,
            isTranslationSupported = entry.isTranslationSupported,
            alternatives = emptyList()
        )
    }

    /**
     * Cache a detection result for future lookups.
     *
     * @param text The text that was analyzed
     * @param result The detected language information
     */
    suspend fun cache(text: String, result: DetectedLanguage) {
        val startGeneration = generation
        val key = cacheKey(text)
        val entry = CachedDetection(
            text = text.trim().take(MAX_KEY_TEXT_LENGTH),
            language = result.language,
            score = result.score,
            isTranslationSupported = result.isTranslationSupported
        )

        updateEntries(startGeneration) { entries -> entries[key] = entry }
    }

    /**
     * Applies [change] to the in-memory mirror, evicts the oldest entries past
     * [MAX_CACHE_SIZE], and asks for a disk write. Returns without waiting for the disk.
     * Does nothing if [clearAll] ran after [startGeneration].
     */
    private suspend fun updateEntries(
        startGeneration: Long,
        change: (MutableMap<String, CachedDetection>) -> Unit,
    ) {
        val changed = stateLock.withLock {
            if (generation != startGeneration) return@withLock false
            val entries = loadCacheLocked().entries.toMutableMap()
            change(entries)
            if (entries.size > MAX_CACHE_SIZE) {
                entries.entries
                    .sortedBy { it.value.timestamp }
                    .take(entries.size - MAX_CACHE_SIZE)
                    .forEach { entries.remove(it.key) }
            }
            memCache = LanguageDetectionCacheData(entries)
            true
        }
        if (changed) persistRequests.trySend(Unit)
    }

    /**
     * Returns the in-memory mirror, loading it from disk the first time. The disk
     * read runs without the lock; the result is published under [stateLock] only if
     * the mirror is still empty, so a [clearAll] during the read is never undone.
     */
    private suspend fun loadCache(): LanguageDetectionCacheData {
        memCache?.let { return it }
        val loaded = readFromDisk()
        afterDiskReadForTest?.invoke()
        return stateLock.withLock {
            memCache ?: loaded?.also { memCache = it } ?: LanguageDetectionCacheData()
        }
    }

    /** Same as [loadCache] for a caller that already holds [stateLock] (Mutex is not reentrant). */
    private suspend fun loadCacheLocked(): LanguageDetectionCacheData =
        memCache ?: (readFromDisk() ?: LanguageDetectionCacheData()).also { memCache = it }

    /** Reads and decodes the blob on [Dispatchers.IO]. Null on error. */
    private suspend fun readFromDisk(): LanguageDetectionCacheData? = withContext(Dispatchers.IO) {
        try {
            context.languageDetectionCacheDataStore.data
                .map { prefs ->
                    prefs[CACHE_KEY]?.let { json.decodeFromString<LanguageDetectionCacheData>(it) }
                        ?: LanguageDetectionCacheData()
                }
                .first()
        } catch (e: Exception) {
            null
        }
    }

    /** Writes the newest in-memory snapshot to disk. Runs on [ioScope] only. */
    private suspend fun persistLatest() {
        diskLock.withLock {
            val snapshot = memCache ?: return
            try {
                context.languageDetectionCacheDataStore.edit { prefs ->
                    prefs[CACHE_KEY] = json.encodeToString(snapshot)
                }
            } catch (e: Exception) {
                // Ignore cache save errors: the in-memory copy still serves this session.
            }
        }
    }

    private suspend fun removeEntry(key: String) {
        updateEntries(generation) { entries -> entries.remove(key) }
    }

    /**
     * Wipe every entry from both the in-memory mirror and the on-disk DataStore.
     * Invoked by [com.translator.TalknLearn.core.SessionDataCleaner] on logout and account
     * deletion so a subsequent user on a shared device cannot read prior detection
     * results.
     */
    suspend fun clearAll() {
        diskLock.withLock {
            stateLock.withLock {
                memCache = LanguageDetectionCacheData()
                generation += 1
            }
            try {
                context.languageDetectionCacheDataStore.edit { prefs ->
                    prefs.remove(CACHE_KEY)
                }
            } catch (e: Exception) {
                android.util.Log.w("LanguageDetectionCache", "Failed to clear language detection cache", e)
            }
        }
    }
}
