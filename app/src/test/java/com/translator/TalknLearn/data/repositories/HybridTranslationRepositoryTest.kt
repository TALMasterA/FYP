package com.translator.TalknLearn.data.repositories

import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.offline.ChineseScriptConverter
import com.translator.TalknLearn.data.offline.FakeOnDeviceTranslator
import com.translator.TalknLearn.data.offline.FakeTranslateModelManager
import com.translator.TalknLearn.data.offline.LanguagePackRepository
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.model.LocalizedException
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HybridTranslationRepositoryTest {

    private val dispatcher = UnconfinedTestDispatcher()

    private class FakeNetwork(online: Boolean) : NetworkStatus {
        override val isOnline: MutableStateFlow<Boolean> = MutableStateFlow(online)
        override val isOnWifi: StateFlow<Boolean> = MutableStateFlow(true)
    }

    /** Azure: answers [result] and counts calls. */
    private class FakeCloud(var result: SpeechResult = SpeechResult.Success("azure")) : TranslationRepository {
        var calls = 0
        var detectCalls = 0
        var batchCalls = 0

        override suspend fun translate(text: String, fromLanguage: String, toLanguage: String): SpeechResult {
            calls++
            return result
        }

        override suspend fun translateBatch(
            texts: List<String>,
            fromLanguage: String,
            toLanguage: String,
        ): Result<Map<String, String>> {
            batchCalls++
            return Result.success(texts.associateWith { "azure $it" })
        }

        override suspend fun detectLanguage(text: String): DetectedLanguage? {
            detectCalls++
            return DetectedLanguage("fr", 0.9, true)
        }
    }

    private val cloud = FakeCloud()
    private val translator = FakeOnDeviceTranslator()
    private val saved = mutableMapOf<Triple<String, String, String>, String>()
    private val allPacks = setOf(OfflineLanguage.ENGLISH, OfflineLanguage.JAPANESE, OfflineLanguage.CHINESE)

    private fun repository(
        online: Boolean,
        packs: Set<OfflineLanguage> = allPacks,
    ): HybridTranslationRepository {
        val languagePacks = LanguagePackRepository(FakeTranslateModelManager(packs), translator, TestScope(dispatcher))
        return HybridTranslationRepository(
            cloud = cloud,
            savedTranslations = { text, from, to -> saved[Triple(text, from, to)] },
            network = FakeNetwork(online),
            languagePacks = languagePacks,
            onDeviceTranslator = translator,
            chineseConverter = ChineseScriptConverter(),
            workDispatcher = dispatcher,
        )
    }

    private val networkError = SpeechResult.Error(UiTextKey.ErrNetworkFailed).copy(networkFailure = true)

    // --- Online ---

    @Test
    fun `online uses Azure and not the phone`() = runTest(dispatcher) {
        val result = repository(online = true).translate("Hello", "en-US", "ja-JP")

        assertEquals(SpeechResult.Success("azure"), result)
        assertTrue(translator.calls.isEmpty())
    }

    @Test
    fun `online network error falls back to the phone`() = runTest(dispatcher) {
        cloud.result = networkError
        val result = repository(online = true).translate("Hello", "en-US", "ja-JP")

        assertTrue(result is SpeechResult.Success)
        result as SpeechResult.Success
        assertTrue(result.onDevice)
        assertEquals("[en>ja] Hello", result.text)
    }

    @Test
    fun `online invalid input is shown and the phone is not used`() = runTest(dispatcher) {
        cloud.result = SpeechResult.Error(UiTextKey.ErrTranslationInvalidInput)
        val result = repository(online = true).translate("Hello", "en-US", "ja-JP")

        assertEquals(SpeechResult.Error(UiTextKey.ErrTranslationInvalidInput), result)
        assertTrue(translator.calls.isEmpty())
    }

    @Test
    fun `online network error without packs keeps Azure's error`() = runTest(dispatcher) {
        cloud.result = networkError
        val result = repository(online = true, packs = emptySet()).translate("Hello", "en-US", "ja-JP")

        assertEquals(networkError, result)
    }

    // --- Offline ---

    @Test
    fun `offline never calls Azure`() = runTest(dispatcher) {
        val result = repository(online = false).translate("Hello", "en-US", "ja-JP")

        assertEquals(0, cloud.calls)
        assertEquals("[en>ja] Hello", (result as SpeechResult.Success).text)
        assertTrue(result.onDevice)
    }

    @Test
    fun `offline uses a saved Azure result first`() = runTest(dispatcher) {
        saved[Triple("Hello", "en-US", "ja-JP")] = "こんにちは"
        val result = repository(online = false).translate("Hello", "en-US", "ja-JP")

        assertEquals(SpeechResult.Success("こんにちは"), result)
        assertTrue(translator.calls.isEmpty())
    }

    @Test
    fun `offline auto-detect looks up the saved result with an empty source`() = runTest(dispatcher) {
        saved[Triple("Hello", "", "ja-JP")] = "こんにちは"
        val result = repository(online = false).translate("Hello", "", "ja-JP")

        assertEquals(SpeechResult.Success("こんにちは"), result)
    }

    @Test
    fun `offline missing pack gives the keyed pack error`() = runTest(dispatcher) {
        val result = repository(online = false, packs = setOf(OfflineLanguage.ENGLISH))
            .translate("Hello", "en-US", "ja-JP")

        assertEquals(SpeechResult.Error(UiTextKey.OfflinePackMissing), result)
    }

    @Test
    fun `offline language without a pack gives the not-available error`() = runTest(dispatcher) {
        val result = repository(online = false).translate("Bonjour", "fr-FR", "ja-JP")

        assertEquals(SpeechResult.Error(UiTextKey.OfflineLanguageNotAvailable), result)
    }

    @Test
    fun `offline auto-detect finds Japanese from kana and reports it`() = runTest(dispatcher) {
        val result = repository(online = false).translate("駅はどこですか", "auto", "en-US")

        result as SpeechResult.Success
        assertEquals("ja-JP", result.detectedLanguage)
        assertEquals(Triple("駅はどこですか", OfflineLanguage.JAPANESE, OfflineLanguage.ENGLISH), translator.calls.single())
    }

    @Test
    fun `offline auto-detect with an unknown script asks for the From language`() = runTest(dispatcher) {
        val result = repository(online = false).translate("안녕하세요", "", "en-US")

        assertEquals(SpeechResult.Error(UiTextKey.OfflineNeedSourceLanguage), result)
    }

    @Test
    fun `Chinese output is turned into Hong Kong characters`() = runTest(dispatcher) {
        translator.output = { "头发发展" }
        val result = repository(online = false).translate("Hair growth", "en-US", "zh-HK")

        assertEquals("頭髮發展", (result as SpeechResult.Success).text)
    }

    @Test
    fun `Traditional Chinese input is given to the model in Simplified`() = runTest(dispatcher) {
        repository(online = false).translate("頭髮發展", "zh-HK", "en-US")

        assertEquals("头发发展", translator.calls.single().first)
    }

    @Test
    fun `between Chinese variants only the script changes, without a pack`() = runTest(dispatcher) {
        val result = repository(online = false, packs = emptySet()).translate("头发发展软件", "zh-CN", "zh-TW")

        assertEquals("頭髮發展軟體", (result as SpeechResult.Success).text)
        assertTrue(translator.calls.isEmpty())
    }

    @Test
    fun `an ML Kit failure gives the keyed offline error`() = runTest(dispatcher) {
        translator.fail = true
        val result = repository(online = false).translate("Hello", "en-US", "ja-JP")

        assertEquals(SpeechResult.Error(UiTextKey.OfflineTranslationFailed), result)
    }

    @Test
    fun `blank text needs no engine`() = runTest(dispatcher) {
        val result = repository(online = false).translate("   ", "en-US", "ja-JP")

        assertEquals(SpeechResult.Success(""), result)
        assertTrue(translator.calls.isEmpty())
    }

    // --- Detection and batch ---

    @Test
    fun `offline detection uses the script and does not call Azure`() = runTest(dispatcher) {
        val repo = repository(online = false)

        assertEquals("zh-HK", repo.detectLanguage("車站在哪裡")?.language)
        assertEquals("zh-CN", repo.detectLanguage("车站在哪里")?.language)
        assertNull(repo.detectLanguage("안녕하세요"))
        assertEquals(0, cloud.detectCalls)
    }

    @Test
    fun `online detection is Azure's`() = runTest(dispatcher) {
        assertEquals("fr", repository(online = true).detectLanguage("Bonjour")?.language)
    }

    // --- Batch (photo blocks, Round 2) ---

    @Test
    fun `online batch is one Azure call`() = runTest(dispatcher) {
        val result = repository(online = true).translateBatch(listOf("Hello", "Exit"), "en-US", "ja-JP")

        assertEquals(mapOf("Hello" to "azure Hello", "Exit" to "azure Exit"), result.getOrThrow())
        assertEquals(1, cloud.batchCalls)
        assertTrue(translator.calls.isEmpty())
    }

    @Test
    fun `offline batch uses the phone and never Azure`() = runTest(dispatcher) {
        val texts = listOf("Hello", " Exit ", "Hello", "")
        val result = repository(online = false).translateBatch(texts, "en-US", "ja-JP")

        assertEquals(mapOf("Hello" to "[en>ja] Hello", "Exit" to "[en>ja] Exit"), result.getOrThrow())
        assertEquals(0, cloud.batchCalls)
    }

    @Test
    fun `offline batch uses a saved Azure result first`() = runTest(dispatcher) {
        saved[Triple("Hello", "en-US", "ja-JP")] = "こんにちは"
        val result = repository(online = false).translateBatch(listOf("Hello", "Exit"), "en-US", "ja-JP")

        assertEquals(mapOf("Hello" to "こんにちは", "Exit" to "[en>ja] Exit"), result.getOrThrow())
    }

    @Test
    fun `offline batch with a missing pack fails with the pack message`() = runTest(dispatcher) {
        val result = repository(online = false, packs = setOf(OfflineLanguage.ENGLISH))
            .translateBatch(listOf("Hello"), "en-US", "ja-JP")

        assertEquals(UiTextKey.OfflinePackMissing, (result.exceptionOrNull() as LocalizedException).key)
    }
}
