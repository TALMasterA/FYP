package com.translator.TalknLearn.data.cloud

import android.content.Context
import androidx.annotation.VisibleForTesting
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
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

private val Context.translationCacheDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "translation_cache"
)

@Serializable
data class CachedTranslation(
    val sourceText: String,
    val translatedText: String,
    val sourceLang: String,
    val targetLang: String,
    val timestamp: Long = System.currentTimeMillis(),
    val lastAccessedAt: Long = System.currentTimeMillis()
)

@Serializable
data class TranslationCacheData(
    val entries: Map<String, CachedTranslation> = emptyMap()
)

/**
 * Local translation cache using DataStore.
 * Caches translations to reduce API calls and improve responsiveness.
 * Uses a two-tier cache: in-memory for fast access, DataStore for persistence.
 *
 * Writes return as soon as the in-memory copy is updated. The disk write
 * (JSON of up to [MAX_CACHE_SIZE] entries) runs later on [Dispatchers.IO], so a
 * new translation is shown without waiting for it. Bursts of writes are merged
 * into one disk write.
 */
@Singleton
class TranslationCache @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val CACHE_KEY = stringPreferencesKey("translation_cache")
        private const val MAX_CACHE_SIZE = 1000 // Increased from 500 for better cache coverage
        private const val CACHE_TTL_MS = 30 * 24 * 60 * 60 * 1000L // 30 days (increased from 7)
        private const val IN_MEMORY_CACHE_SIZE = 800
    }

    private val json = Json { ignoreUnknownKeys = true }

    // Full in-memory mirror of the DataStore blob — avoids re-reading/deserialising on every write.
    // Null means "not yet loaded". clearAll() sets it to an empty blob, so a write that follows
    // a clear never reloads the old entries from disk.
    @Volatile private var memCache: TranslationCacheData? = null

    // Guards the read-modify-write of memCache, so two writes at once do not lose an entry.
    private val stateLock = Mutex()

    // Serialises disk writes with clearAll(), so an old snapshot is never written after a clear.
    private val diskLock = Mutex()

    // Bumped by clearAll(). A read or write that started before a clear must not
    // publish its result after it (logout privacy, ARCHITECTURE_NOTES §45 item 2).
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

    // In-memory cache for frequently accessed translations (LRU-style)
    private val inMemoryCache = object : LinkedHashMap<String, CachedTranslation>(
        IN_MEMORY_CACHE_SIZE, 0.75f, true
    ) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, CachedTranslation>?): Boolean {
            return size > IN_MEMORY_CACHE_SIZE
        }
    }

    /**
     * Generate cache key from source text and language pair
     */
    private fun cacheKey(sourceText: String, sourceLang: String, targetLang: String): String {
        return "${sourceLang}|${targetLang}|${sourceText.trim().lowercase()}"
    }

    /**
     * Get cached translation if available and not expired.
     * Checks in-memory cache first, then DataStore.
     */
    suspend fun getCached(
        sourceText: String,
        sourceLang: String,
        targetLang: String
    ): String? {
        val key = cacheKey(sourceText, sourceLang, targetLang)
        val now = System.currentTimeMillis()
        val startGeneration = generation

        // Check in-memory cache first (fast path)
        synchronized(inMemoryCache) {
            val memEntry = inMemoryCache[key]
            if (memEntry != null && (now - memEntry.timestamp <= CACHE_TTL_MS)) {
                return memEntry.translatedText
            }
        }

        // Fall back to DataStore
        val cacheData = loadCache()
        val entry = cacheData.entries[key] ?: return null

        // Check if expired
        if (now - entry.timestamp > CACHE_TTL_MS) {
            // Remove expired entry
            removeEntry(key)
            return null
        }

        // Update lastAccessedAt in memory only (disk write deferred to next cache() call)
        val updatedEntry = entry.copy(lastAccessedAt = now)

        // Add to in-memory cache for future fast access, unless a clear ran meanwhile.
        synchronized(inMemoryCache) {
            if (generation == startGeneration) inMemoryCache[key] = updatedEntry
        }

        return entry.translatedText
    }

    /**
     * Cache a translation result
     */
    suspend fun cache(
        sourceText: String,
        translatedText: String,
        sourceLang: String,
        targetLang: String
    ) {
        val key = cacheKey(sourceText, sourceLang, targetLang)
        val entry = CachedTranslation(
            sourceText = sourceText.trim(),
            translatedText = translatedText,
            sourceLang = sourceLang,
            targetLang = targetLang
        )

        val startGeneration = generation

        // Update in-memory cache immediately
        synchronized(inMemoryCache) {
            if (generation == startGeneration) inMemoryCache[key] = entry
        }

        updateEntries(startGeneration) { entries -> entries[key] = entry }
    }

    /**
     * Batch get cached translations.
     * Returns a map of text -> translation for found entries, and list of texts not in cache.
     */
    suspend fun getBatchCached(
        texts: List<String>,
        sourceLang: String,
        targetLang: String
    ): BatchCacheResult {
        val now = System.currentTimeMillis()
        val found = mutableMapOf<String, String>()
        val notFound = mutableListOf<String>()
        val pendingDiskLookup = mutableListOf<String>()
        val startGeneration = generation

        // Fast path: in-memory LRU first.
        synchronized(inMemoryCache) {
            for (text in texts) {
                val key = cacheKey(text, sourceLang, targetLang)
                val memEntry = inMemoryCache[key]
                if (memEntry != null && (now - memEntry.timestamp <= CACHE_TTL_MS)) {
                    found[text] = memEntry.translatedText
                } else {
                    pendingDiskLookup.add(text)
                }
            }
        }

        if (pendingDiskLookup.isEmpty()) {
            return BatchCacheResult(found, notFound)
        }

        val cacheData = loadCache()

        for (text in pendingDiskLookup) {
            val key = cacheKey(text, sourceLang, targetLang)
            val entry = cacheData.entries[key]

            if (entry != null && (now - entry.timestamp <= CACHE_TTL_MS)) {
                found[text] = entry.translatedText
                synchronized(inMemoryCache) {
                    if (generation == startGeneration) inMemoryCache[key] = entry.copy(lastAccessedAt = now)
                }
            } else {
                notFound.add(text)
            }
        }

        return BatchCacheResult(found, notFound)
    }

    /**
     * Batch cache multiple translations at once.
     * More efficient than caching one at a time.
     */
    suspend fun cacheBatch(
        translations: Map<String, String>, // sourceText -> translatedText
        sourceLang: String,
        targetLang: String
    ) {
        if (translations.isEmpty()) return

        val now = System.currentTimeMillis()
        val startGeneration = generation
        val newEntries = translations.map { (sourceText, translatedText) ->
            cacheKey(sourceText, sourceLang, targetLang) to CachedTranslation(
                sourceText = sourceText.trim(),
                translatedText = translatedText,
                sourceLang = sourceLang,
                targetLang = targetLang,
                timestamp = now
            )
        }
        synchronized(inMemoryCache) {
            if (generation == startGeneration) newEntries.forEach { (key, entry) -> inMemoryCache[key] = entry }
        }

        updateEntries(startGeneration) { entries -> entries.putAll(newEntries) }
    }

    /**
     * Applies [change] to the in-memory mirror, evicts the least-recently-used
     * entries past [MAX_CACHE_SIZE], and asks for a disk write. Returns without
     * waiting for the disk. Does nothing if [clearAll] ran after [startGeneration].
     */
    private suspend fun updateEntries(
        startGeneration: Long,
        change: (MutableMap<String, CachedTranslation>) -> Unit,
    ) {
        val changed = withContext(Dispatchers.Default) {
            stateLock.withLock {
                if (generation != startGeneration) return@withLock false
                val entries = loadCacheLocked().entries.toMutableMap()
                change(entries)
                if (entries.size > MAX_CACHE_SIZE) {
                    entries.entries
                        .sortedBy { it.value.lastAccessedAt }
                        .take(entries.size - MAX_CACHE_SIZE)
                        .forEach { entries.remove(it.key) }
                }
                memCache = TranslationCacheData(entries)
                true
            }
        }
        if (changed) persistRequests.trySend(Unit)
    }

    /**
     * Returns the in-memory mirror, loading it from disk the first time.
     * The disk read runs without the lock; the result is published under
     * [stateLock] only if the mirror is still empty. A [clearAll] during the read
     * has already set the mirror, so the old entries are never put back.
     */
    private suspend fun loadCache(): TranslationCacheData {
        memCache?.let { return it }
        val loaded = readFromDisk()
        afterDiskReadForTest?.invoke()
        return stateLock.withLock {
            memCache ?: loaded?.also { memCache = it } ?: TranslationCacheData()
        }
    }

    /** Same as [loadCache] for a caller that already holds [stateLock] (Mutex is not reentrant). */
    private suspend fun loadCacheLocked(): TranslationCacheData =
        memCache ?: (readFromDisk() ?: TranslationCacheData()).also { memCache = it }

    /** Reads and decodes the blob on [Dispatchers.IO] (it can hold 1,000 entries). Null on error. */
    private suspend fun readFromDisk(): TranslationCacheData? = withContext(Dispatchers.IO) {
        try {
            context.translationCacheDataStore.data
                .map { prefs ->
                    prefs[CACHE_KEY]?.let { json.decodeFromString<TranslationCacheData>(it) }
                        ?: TranslationCacheData()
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
                context.translationCacheDataStore.edit { prefs ->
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
     * deletion so a subsequent user on a shared device cannot read prior cached
     * translations.
     */
    suspend fun clearAll() {
        diskLock.withLock {
            stateLock.withLock {
                // Empty the mirror before bumping the generation: a reader that sees the
                // new generation then also sees the empty mirror.
                memCache = TranslationCacheData()
                synchronized(inMemoryCache) {
                    inMemoryCache.clear()
                    generation += 1
                }
            }
            try {
                context.translationCacheDataStore.edit { prefs ->
                    prefs.remove(CACHE_KEY)
                }
            } catch (e: Exception) {
                android.util.Log.w("TranslationCache", "Failed to clear translation cache", e)
            }
        }
    }
}

data class CacheStats(
    val totalEntries: Int,
    val validEntries: Int,
    val expiredEntries: Int
)

/**
 * Result of batch cache lookup.
 * @param found Map of sourceText -> translatedText for cached entries
 * @param notFound List of texts not found in cache (need API call)
 */
data class BatchCacheResult(
    val found: Map<String, String>,
    val notFound: List<String>
)

