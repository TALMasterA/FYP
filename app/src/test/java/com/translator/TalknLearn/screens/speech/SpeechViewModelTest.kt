package com.translator.TalknLearn.screens.speech

import android.net.Uri
import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.history.FirestoreHistoryRepository
import com.translator.TalknLearn.data.repositories.AutoDetectRecognitionResult
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.ocr.RecognizeTextFromImageUseCase
import com.translator.TalknLearn.domain.speech.*
import com.translator.TalknLearn.model.OcrResult
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.model.user.UserSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

/**
 * Unit tests for SpeechViewModel.
 *
 * SpeechViewModel uses Compose mutableStateOf (not StateFlow) for UI state,
 * so we read values through public property getters.
 *
 * Tests:
 * 1. recognize success sets recognizedText and returns to Idle
 * 2. recognize error sets statusMessage
 * 3. translate requires text
 * 4. translate requires login
 * 5. translate success sets translatedText and saves history
 * 6. translate error sets statusMessage
 * 7. translate with auto-detect detects language then translates
 * 8. OCR success sets recognizedText
 * 9. OCR error sets statusMessage
 * 10. updateSourceText updates recognized text
 * 11. swapTexts swaps recognized and translated
 * 12. speakOriginal delegates to ttsController with voice settings
 */
@OptIn(ExperimentalCoroutinesApi::class)
class SpeechViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val authStateFlow = MutableStateFlow<AuthState>(AuthState.LoggedOut)
    private val settingsFlow = MutableStateFlow(UserSettings())

    private lateinit var recognizeFromMic: RecognizeFromMicUseCase
    private lateinit var autoDetectRecognizeUseCase: RecognizeWithAutoDetectUseCase
    private lateinit var translateTextUseCase: TranslateTextUseCase
    private lateinit var speakTextUseCase: SpeakTextUseCase
    private lateinit var detectLanguageUseCase: DetectLanguageUseCase
    private lateinit var recognizeTextFromImageUseCase: RecognizeTextFromImageUseCase
    private lateinit var continuousUseCase: StartContinuousConversationUseCase
    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var historyRepo: FirestoreHistoryRepository
    private lateinit var sharedSettings: SharedSettingsDataSource

    private val testUser = User(uid = "u1", email = "test@test.com")

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        recognizeFromMic = mock()
        autoDetectRecognizeUseCase = mock()
        translateTextUseCase = mock()
        speakTextUseCase = mock()
        detectLanguageUseCase = mock()
        recognizeTextFromImageUseCase = mock()
        continuousUseCase = mock()
        authRepo = mock { on { currentUserState } doReturn authStateFlow }
        historyRepo = mock()
        sharedSettings = mock { on { settings } doReturn settingsFlow }
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun buildViewModel(): SpeechViewModel {
        return SpeechViewModel(
            recognizeFromMic = recognizeFromMic,
            autoDetectRecognizeUseCase = autoDetectRecognizeUseCase,
            translateTextUseCase = translateTextUseCase,
            speakTextUseCase = speakTextUseCase,
            detectLanguageUseCase = detectLanguageUseCase,
            recognizeTextFromImageUseCase = recognizeTextFromImageUseCase,
            continuousUseCase = continuousUseCase,
            authRepo = authRepo,
            historyRepo = historyRepo,
            sharedSettings = sharedSettings,
            performanceTracer = com.translator.TalknLearn.observability.PerformanceTracer(),
            funnelTracker = mock(),
        )
    }

    // ── recognize success ───────────────────────────────────────────

    @Test
    fun `recognize success sets recognizedText and returns to Idle`() = runTest {
        whenever(recognizeFromMic.invoke(any()))
            .thenReturn(SpeechResult.Success("Hello world"))

        val vm = buildViewModel()
        vm.recognize("en-US")
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Hello world", vm.recognizedText)
        assertEquals(RecognizePhase.Idle, vm.recognizePhase)
        assertNull(vm.statusMessage)
    }

    // ── recognize error ─────────────────────────────────────────────

    @Test
    fun `recognize error sets statusMessage`() = runTest {
        whenever(recognizeFromMic.invoke(any()))
            .thenReturn(SpeechResult.Error("Mic not available"))

        val vm = buildViewModel()
        vm.recognize("en-US")
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(RecognizePhase.Idle, vm.recognizePhase)
        assertEquals(UiTextKey.SpeechStatusRecognitionError, vm.statusMessage?.key)
        assertEquals("Mic not available", vm.statusMessage?.args?.get("detail"))
    }

    // ── translate after speaking ────────────────────────────────────

    @Test
    fun `recognize runs onRecognized after a result`() = runTest {
        whenever(recognizeFromMic.invoke(any())).thenReturn(SpeechResult.Success("Hello"))
        var calls = 0

        buildViewModel().recognize("en-US") { calls++ }
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(1, calls)
    }

    @Test
    fun `recognize skips onRecognized for blank text or an error`() = runTest {
        var calls = 0
        val vm = buildViewModel()

        whenever(recognizeFromMic.invoke(any())).thenReturn(SpeechResult.Success("  "))
        vm.recognize("en-US") { calls++ }
        testDispatcher.scheduler.advanceUntilIdle()
        whenever(recognizeFromMic.invoke(any())).thenReturn(SpeechResult.Error("No mic"))
        vm.recognize("en-US") { calls++ }
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(0, calls)
    }

    @Test
    fun `auto-detect runs onRecognized after the language is reported`() = runTest {
        whenever(autoDetectRecognizeUseCase.invoke(any()))
            .thenReturn(Result.success(AutoDetectRecognitionResult("Bonjour", "fr-FR")))
        val events = mutableListOf<String>()

        buildViewModel().recognizeWithAutoDetect(
            candidateLanguages = listOf("en-US", "fr-FR"),
            onDetectedLanguage = { events += "detected $it" },
            onRecognized = { events += "recognized $it" },
        )
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(listOf("detected fr-FR", "recognized fr-FR"), events)
    }

    // ── translate requires text ─────────────────────────────────────

    @Test
    fun `translate with empty text shows prompt message`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.translate("en", "ja")

        assertEquals(UiTextKey.SpeechStatusEnterText, vm.statusMessage?.key)
    }

    // ── translate requires login ────────────────────────────────────

    @Test
    fun `translate without login shows login required`() = runTest {
        val vm = buildViewModel()
        // Default is LoggedOut
        vm.updateSourceText("Hello")
        vm.translate("en", "ja")

        assertEquals(UiTextKey.SpeechStatusLoginRequired, vm.statusMessage?.key)
    }

    // ── translate success ───────────────────────────────────────────

    @Test
    fun `translate success sets translatedText and saves history`() = runTest {
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success("こんにちは"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello")
        vm.translate("en", "ja")

        assertEquals("こんにちは", vm.translatedText)
        assertNull(vm.statusMessage)
        verify(historyRepo).save(any())
    }

    // ── translate error ─────────────────────────────────────────────

    @Test
    fun `translate error sets statusMessage`() = runTest {
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Error("Service unavailable"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello")
        vm.translate("en", "ja")

        assertEquals(UiTextKey.SpeechStatusTranslationError, vm.statusMessage?.key)
        assertEquals("Service unavailable", vm.statusMessage?.args?.get("detail"))
    }

    // ── translate with auto-detect ──────────────────────────────────

    @Test
    fun `translate with auto-detect uses detected language from translation result`() = runTest {
        // The translation API now returns detected language inline (single call)
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success(
                text = "Translated",
                detectedLanguage = "en",
                detectedScore = 0.95
            ))

        var detectedLang: String? = null
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello world")
        vm.translate("auto", "ja") { detectedLang = it }

        assertNotNull(detectedLang)
        assertEquals("Translated", vm.translatedText)
        // Should pass empty string for auto-detect (not "auto")
        verify(translateTextUseCase).invoke("Hello world", "", "ja")
        // detectLanguageUseCase should NOT be called (single-call auto-detect)
        verifyNoInteractions(detectLanguageUseCase)
    }

    @Test
    fun `translate with auto-detect falls back to detectLanguage when translation response omits detected language`() = runTest {
        // Translation succeeds but without detected language info
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success(text = "Translated"))
        whenever(detectLanguageUseCase.invoke(any())).thenReturn(
            DetectedLanguage(language = "en", score = 0.91, isTranslationSupported = true)
        )

        var detectedLang: String? = null
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello world")
        vm.translate("auto", "ja") { detectedLang = it }

        assertEquals("Translated", vm.translatedText)
        assertEquals("en-US", detectedLang)
        verify(detectLanguageUseCase).invoke("Hello world")
        verify(historyRepo).save(any())
    }

    @Test
    fun `auto-detect keeps an offline translation when the language cannot be guessed (issue 180)`() = runTest {
        // Offline, a saved Azure result has no detected language, and the script
        // guess does not know Korean, so detection returns null.
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success(text = "Hello", onDevice = true))
        whenever(detectLanguageUseCase.invoke(any())).thenReturn(null)

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("안녕하세요")
        vm.translate("auto", "en")

        assertEquals("Hello", vm.translatedText)
        assertTrue(vm.isOnDeviceResult)
        assertEquals(UiTextKey.SpeechStatusDetectFailed, vm.statusMessage?.key)
        // No source language, so nothing goes to history.
        verify(historyRepo, never()).save(any())
    }

    @Test
    fun `showTranslation keeps the on-device label for a phone translation (issue 182)`() = runTest {
        val vm = buildViewModel()

        vm.showTranslation("EXIT", "出口", onDevice = true)
        assertEquals("出口", vm.translatedText)
        assertTrue(vm.isOnDeviceResult)

        vm.showTranslation("EXIT", "出口")
        assertFalse(vm.isOnDeviceResult)
    }

    @Test
    fun `speakOriginal in auto mode detects language and speaks using mapped code`() = runTest {
        whenever(detectLanguageUseCase.invoke(any())).thenReturn(
            DetectedLanguage(language = "es", score = 0.87, isTranslationSupported = true)
        )
        whenever(speakTextUseCase.invoke(any(), any(), anyOrNull()))
            .thenReturn(SpeechResult.Success("ok"))

        var callbackLang: String? = null
        val vm = buildViewModel()
        vm.updateSourceText("Hola")
        vm.speakOriginal("auto") { callbackLang = it }
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("es-ES", callbackLang)
        verify(detectLanguageUseCase).invoke("Hola")
        verify(speakTextUseCase).invoke(eq("Hola"), eq("es-ES"), isNull())
    }

    // ── OCR success ─────────────────────────────────────────────────

    @Test
    fun `recognizeTextFromImage success sets recognizedText`() = runTest {
        val uri = mock<Uri>()
        whenever(recognizeTextFromImageUseCase.invoke(any<Uri>(), anyOrNull()))
            .thenReturn(OcrResult.Success("OCR text"))

        val vm = buildViewModel()
        vm.recognizeTextFromImage(uri)

        assertEquals("OCR text", vm.recognizedText)
        assertEquals(RecognizePhase.Idle, vm.recognizePhase)
    }

    // ── OCR error ───────────────────────────────────────────────────

    @Test
    fun `recognizeTextFromImage error sets statusMessage`() = runTest {
        val uri = mock<Uri>()
        whenever(recognizeTextFromImageUseCase.invoke(any<Uri>(), anyOrNull()))
            .thenReturn(OcrResult.Error("Image too blurry"))

        val vm = buildViewModel()
        vm.recognizeTextFromImage(uri)

        assertEquals(UiTextKey.SpeechStatusOcrError, vm.statusMessage?.key)
        assertEquals("Image too blurry", vm.statusMessage?.args?.get("detail"))
    }

    // ── updateSourceText ────────────────────────────────────────────

    @Test
    fun `updateSourceText updates recognized text`() = runTest {
        val vm = buildViewModel()
        vm.updateSourceText("New input text")

        assertEquals("New input text", vm.recognizedText)
    }

    // ── swapTexts ───────────────────────────────────────────────────

    @Test
    fun `swapTexts swaps recognized and translated text`() = runTest {
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success("Translated"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Original")
        vm.translate("en", "ja")

        assertEquals("Original", vm.recognizedText)
        assertEquals("Translated", vm.translatedText)

        vm.swapTexts()
        assertEquals("Translated", vm.recognizedText)
        assertEquals("Original", vm.translatedText)
    }

    // ── recognizeWithAutoDetect success ─────────────────────────────

    @Test
    fun `recognizeWithAutoDetect success sets text and calls callback`() = runTest {
        val result = AutoDetectRecognitionResult(
            text = "Detected speech",
            detectedLanguage = "en-US"
        )
        whenever(autoDetectRecognizeUseCase.invoke(any())).thenReturn(Result.success(result))

        var callbackLang: String? = null
        val vm = buildViewModel()
        vm.recognizeWithAutoDetect(listOf("en-US", "ja-JP"), onDetectedLanguage = { callbackLang = it })
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Detected speech", vm.recognizedText)
        assertEquals(RecognizePhase.Idle, vm.recognizePhase)
        assertEquals("en-US", callbackLang)
        assertNull("Detected status should auto-clear", vm.statusMessage)
    }

    @Test
    fun `refreshQuickTranslateState clears translated text for retry`() = runTest {
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success("Translated"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello")
        vm.translate("en", "ja")
        assertEquals("Translated", vm.translatedText)

        vm.refreshQuickTranslateState()

        assertTrue(vm.translatedText.isEmpty())
        assertEquals(UiTextKey.SpeechStatusRefreshed, vm.statusMessage?.key)
    }

    // ── recognizeWithAutoDetect error ───────────────────────────────

    @Test
    fun `recognizeWithAutoDetect error sets statusMessage`() = runTest {
        whenever(autoDetectRecognizeUseCase.invoke(any()))
            .thenReturn(Result.failure(RuntimeException("Recognition failed")))

        val vm = buildViewModel()
        vm.recognizeWithAutoDetect(listOf("en-US"), onDetectedLanguage = {})
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(UiTextKey.SpeechStatusRecognitionError, vm.statusMessage?.key)
        assertEquals(RecognizePhase.Idle, vm.recognizePhase)
    }

    // ── translate skips history when sourceLang == targetLang ────────

    @Test
    fun `translate with same from and to language does not save history`() = runTest {
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success("Hello"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello")
        vm.translate("en-US", "en-US")

        assertEquals("Hello", vm.translatedText)
        verify(historyRepo, never()).save(any())
    }

    @Test
    fun `translate auto-detect resolving to target language does not save history`() = runTest {
        // Auto-detect detects "en" which maps to "en-US" — same as target
        whenever(translateTextUseCase.invoke(any(), any(), any()))
            .thenReturn(SpeechResult.Success(
                text = "Hello",
                detectedLanguage = "en",
                detectedScore = 0.99
            ))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.updateSourceText("Hello")
        vm.translate("auto", "en-US")

        assertEquals("Hello", vm.translatedText)
        verify(historyRepo, never()).save(any())
    }
}
