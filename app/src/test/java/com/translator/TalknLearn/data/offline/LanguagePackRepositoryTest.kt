package com.translator.TalknLearn.data.offline

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LanguagePackRepositoryTest {

    private val dispatcher = UnconfinedTestDispatcher()
    private val translator = FakeOnDeviceTranslator()

    private fun repository(manager: FakeTranslateModelManager) =
        LanguagePackRepository(manager, translator, TestScope(dispatcher))

    @Test
    fun `refresh reads the packs from ML Kit`() = runTest(dispatcher) {
        val repo = repository(FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH)))
        repo.refresh()

        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.ENGLISH])
        assertEquals(PackStatus.NotDownloaded, repo.packs.value[OfflineLanguage.JAPANESE])
    }

    @Test
    fun `a failed list keeps the old state`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH))
        val repo = repository(manager)
        repo.refresh()
        manager.failList = true
        repo.refresh()

        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.ENGLISH])
    }

    @Test
    fun `downloading Japanese downloads English first, with the Wi-Fi choice`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager()
        val repo = repository(manager)
        repo.download(OfflineLanguage.JAPANESE, wifiOnly = true)

        assertEquals(
            listOf(OfflineLanguage.ENGLISH to true, OfflineLanguage.JAPANESE to true),
            manager.downloadCalls,
        )
        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.JAPANESE])
        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.ENGLISH])
    }

    @Test
    fun `English already there is not downloaded again`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH))
        val repo = repository(manager)
        repo.refresh()
        repo.download(OfflineLanguage.CHINESE, wifiOnly = false)

        assertEquals(listOf(OfflineLanguage.CHINESE to false), manager.downloadCalls)
    }

    @Test
    fun `a download in progress shows Downloading and is not started twice`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH))
        manager.holdDownloads = CompletableDeferred()
        val repo = repository(manager)
        repo.refresh()
        repo.download(OfflineLanguage.JAPANESE, wifiOnly = true)
        repo.download(OfflineLanguage.JAPANESE, wifiOnly = true)
        repo.refresh()

        assertEquals(PackStatus.Downloading, repo.packs.value[OfflineLanguage.JAPANESE])
        assertEquals(1, manager.downloadCalls.size)

        manager.holdDownloads?.complete(Unit)
        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.JAPANESE])
    }

    @Test
    fun `a failed English download fails the language that needs it`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager()
        manager.failDownloadOf = OfflineLanguage.ENGLISH
        val repo = repository(manager)
        repo.download(OfflineLanguage.JAPANESE, wifiOnly = true)

        assertEquals(PackStatus.Failed, repo.packs.value[OfflineLanguage.ENGLISH])
        assertEquals(PackStatus.Failed, repo.packs.value[OfflineLanguage.JAPANESE])
        assertEquals(listOf(OfflineLanguage.ENGLISH to true), manager.downloadCalls)
    }

    @Test
    fun `hasPacksFor needs both languages and English`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.JAPANESE))
        val repo = repository(manager)

        assertFalse(repo.hasPacksFor(OfflineLanguage.JAPANESE, OfflineLanguage.ENGLISH))
        manager.downloaded += OfflineLanguage.ENGLISH
        assertTrue(repo.hasPacksFor(OfflineLanguage.JAPANESE, OfflineLanguage.ENGLISH))
        assertFalse(repo.hasPacksFor(OfflineLanguage.JAPANESE, OfflineLanguage.CHINESE))
    }

    @Test
    fun `delete removes the pack and frees the translators`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH, OfflineLanguage.JAPANESE))
        val repo = repository(manager)
        repo.refresh()

        assertTrue(repo.delete(OfflineLanguage.JAPANESE))
        assertEquals(PackStatus.NotDownloaded, repo.packs.value[OfflineLanguage.JAPANESE])
        assertEquals(1, translator.closed)
    }

    @Test
    fun `English is never deleted`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH))
        val repo = repository(manager)

        assertFalse(repo.delete(OfflineLanguage.ENGLISH))
        assertTrue(OfflineLanguage.ENGLISH in manager.downloaded)
    }

    @Test
    fun `a failed delete reports false and keeps the pack`() = runTest(dispatcher) {
        val manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH, OfflineLanguage.JAPANESE))
        manager.failDelete = true
        val repo = repository(manager)
        repo.refresh()

        assertFalse(repo.delete(OfflineLanguage.JAPANESE))
        assertEquals(PackStatus.Downloaded, repo.packs.value[OfflineLanguage.JAPANESE])
    }
}
