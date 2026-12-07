package com.translator.TalknLearn.data.cloud

import com.translator.TalknLearn.data.clients.DetectedLanguage
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

/**
 * [LanguageDetectionCache] has the same write contract as [TranslationCache]:
 * memory at once, disk in the background, and nothing survives [LanguageDetectionCache.clearAll],
 * even a clear during the first disk load (issues #122, #123).
 */
@RunWith(RobolectricTestRunner::class)
class LanguageDetectionCacheTest {

    private val context get() = RuntimeEnvironment.getApplication()

    private fun detected(language: String) =
        DetectedLanguage(language = language, score = 0.98, isTranslationSupported = true, alternatives = emptyList())

    @Test
    fun cachedDetection_isReadableAtOnce() = runBlocking {
        val cache = LanguageDetectionCache(context)
        cache.clearAll()

        cache.cache("Bonjour", detected("fr"))

        // Same key rules as before: trimmed and case-insensitive.
        assertEquals("fr", cache.getCached(" bonjour ")?.language)
    }

    @Test
    fun cachedDetection_reachesDiskInTheBackground() = runBlocking {
        LanguageDetectionCache(context).apply {
            clearAll()
            cache("Guten Morgen", detected("de"))
        }

        // A new instance has no memory copy, so a hit can only come from disk.
        awaitOnDisk("Guten Morgen")
    }

    @Test
    fun clearAll_winsOverAPendingDiskWrite() = runBlocking {
        val cache = LanguageDetectionCache(context)
        cache.clearAll()
        cache.cache("Grazie", detected("it"))

        cache.clearAll()
        delay(SETTLE_MS) // let any queued disk write run

        assertNull(cache.getCached("Grazie"))
        assertNull(LanguageDetectionCache(context).getCached("Grazie"))
    }

    @Test
    fun clearAll_duringTheFirstDiskLoad_neverBringsOldEntriesBack() = runBlocking {
        LanguageDetectionCache(context).apply {
            clearAll()
            cache("Obrigado", detected("pt"))
        }
        awaitOnDisk("Obrigado")

        // Pause the first load after it has read the old entries, log out, then let it finish.
        val fresh = LanguageDetectionCache(context)
        val readDone = CompletableDeferred<Unit>()
        val release = CompletableDeferred<Unit>()
        fresh.afterDiskReadForTest = {
            readDone.complete(Unit)
            release.await()
        }
        val read = async(Dispatchers.Default) { fresh.getCached("Obrigado") }
        readDone.await()
        fresh.clearAll()
        release.complete(Unit)
        read.await()
        delay(SETTLE_MS)

        assertNull(fresh.getCached("Obrigado"))
        assertNull(LanguageDetectionCache(context).getCached("Obrigado"))
    }

    private suspend fun awaitOnDisk(text: String) {
        withTimeout(DISK_WAIT_MS) {
            while (LanguageDetectionCache(context).getCached(text) == null) {
                delay(POLL_MS)
            }
        }
    }

    private companion object {
        const val DISK_WAIT_MS = 5_000L
        const val POLL_MS = 20L
        const val SETTLE_MS = 300L
    }
}
