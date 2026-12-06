package com.translator.TalknLearn.data.cloud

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
 * [TranslationCache] writes to memory at once and to disk in the background.
 * These tests check that a cached entry is readable straight away, reaches disk
 * later, and never comes back from disk after [TranslationCache.clearAll].
 */
@RunWith(RobolectricTestRunner::class)
class TranslationCacheTest {

    private val context get() = RuntimeEnvironment.getApplication()

    @Test
    fun cachedTranslation_isReadableAtOnce() = runBlocking {
        val cache = TranslationCache(context)
        cache.clearAll()

        cache.cache("Hello", "Hola", "en-US", "es-ES")

        // Same key rules as before: trimmed and case-insensitive.
        assertEquals("Hola", cache.getCached(" hello ", "en-US", "es-ES"))
    }

    @Test
    fun cachedTranslation_reachesDiskInTheBackground() = runBlocking {
        TranslationCache(context).apply {
            clearAll()
            cache("Good morning", "Buenos días", "en-US", "es-ES")
        }

        // A new instance has no memory copy, so a hit can only come from disk.
        withTimeout(DISK_WAIT_MS) {
            while (TranslationCache(context).getCached("Good morning", "en-US", "es-ES") == null) {
                delay(POLL_MS)
            }
        }
    }

    @Test
    fun clearAll_winsOverAPendingDiskWrite() = runBlocking {
        val cache = TranslationCache(context)
        cache.clearAll()
        cache.cache("Thank you", "Gracias", "en-US", "es-ES")
        cache.cacheBatch(mapOf("Yes" to "Sí"), "en-US", "es-ES")

        cache.clearAll()
        delay(SETTLE_MS) // let any queued disk write run

        assertNull(cache.getCached("Thank you", "en-US", "es-ES"))
        assertNull(TranslationCache(context).getCached("Thank you", "en-US", "es-ES"))
        assertNull(TranslationCache(context).getCached("Yes", "en-US", "es-ES"))
    }

    private companion object {
        const val DISK_WAIT_MS = 5_000L
        const val POLL_MS = 20L
        const val SETTLE_MS = 300L
    }
}
