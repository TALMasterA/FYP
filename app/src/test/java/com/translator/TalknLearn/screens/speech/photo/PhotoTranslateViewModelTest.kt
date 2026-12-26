package com.translator.TalknLearn.screens.speech.photo

import android.graphics.Bitmap
import android.net.Uri
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.history.FirestoreHistoryRepository
import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.model.OcrResult
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.TextBlock
import com.translator.TalknLearn.model.TextBox
import com.translator.TalknLearn.model.TextLine
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify

@OptIn(ExperimentalCoroutinesApi::class)
class PhotoTranslateViewModelTest {

    private val dispatcher = UnconfinedTestDispatcher()
    private val uri: Uri = mock()
    private val photo: Bitmap = mock()
    private val drawn: Bitmap = mock()
    private val online = MutableStateFlow(true)
    private var detected: String? = "en"

    private val network = object : NetworkStatus {
        override val isOnline: StateFlow<Boolean> = online
        override val isOnWifi: StateFlow<Boolean> = MutableStateFlow(true)
    }

    private val translation = object : TranslationRepository {
        override suspend fun translate(text: String, fromLanguage: String, toLanguage: String): SpeechResult =
            error("not used")

        override suspend fun translateBatch(
            texts: List<String>,
            fromLanguage: String,
            toLanguage: String,
        ): Result<Map<String, String>> = Result.success(texts.associateWith { "出口" })

        override suspend fun detectLanguage(text: String): DetectedLanguage? =
            detected?.let { DetectedLanguage(it, 0.9, true) }
    }

    private val exitSign = OcrResult.Success(
        text = "EXIT",
        blocks = listOf(TextBlock("EXIT", lines = listOf(TextLine("EXIT", TextBox(10, 10, 110, 40))))),
    )

    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var historyRepo: FirestoreHistoryRepository

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        authRepo = mock { on { currentUser } doReturn User(uid = "u1") }
        historyRepo = mock()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModel(ocr: OcrResult = exitSign, whileReading: suspend () -> Unit = {}): PhotoTranslateViewModel {
        val pipeline = PhotoTranslationPipeline(
            loader = { photo },
            reader = { _, _ ->
                whileReading()
                ocr
            },
            translation = translation,
            network = network,
            renderer = { _, _ -> drawn },
        ).also { it.drawDispatcher = dispatcher }
        return PhotoTranslateViewModel(pipeline, translation, authRepo, historyRepo)
    }

    private fun PhotoTranslateViewModel.ready() = (state.value.phase as PhotoPhase.Ready).result

    @Test
    fun `starting opens the screen with the translated photo, and closing clears it`() = runTest(dispatcher) {
        val vm = viewModel()
        assertFalse(vm.state.value.isOpen)

        vm.start(uri, "en-US", "zh-HK")

        assertEquals(listOf("出口"), vm.ready().blocks.map { it.translated })
        vm.close()
        assertEquals(PhotoTranslateUiState(), vm.state.value)
    }

    @Test
    fun `closing while the pipeline finishes keeps the screen closed (issue 181)`() = runTest(dispatcher) {
        lateinit var vm: PhotoTranslateViewModel
        // The reader waits once (like real OCR), the user closes the screen, then the
        // pipeline returns a failure without suspending again, so the cancelled run
        // reaches its final state write.
        vm = viewModel(ocr = OcrResult.Error(UiTextKey.ErrOcrFailed)) {
            delay(1)
            vm.close()
        }

        vm.start(uri, "en-US", "zh-HK")
        advanceUntilIdle()

        assertEquals(PhotoTranslateUiState(), vm.state.value)
        assertFalse(vm.state.value.isOpen)
    }

    @Test
    fun `a failure keeps the text that was read, and retry runs again`() = runTest(dispatcher) {
        val vm = viewModel(ocr = OcrResult.Error(UiTextKey.ErrOcrFailed))

        vm.start(uri, "en-US", "zh-HK")
        assertEquals(PhotoPhase.Failed(UiTextKey.ErrOcrFailed, null), vm.state.value.phase)

        vm.retry()
        assertEquals(PhotoPhase.Failed(UiTextKey.ErrOcrFailed, null), vm.state.value.phase)
    }

    @Test
    fun `toggles and the selected block`() = runTest(dispatcher) {
        val vm = viewModel()
        vm.start(uri, "en-US", "zh-HK")

        vm.toggleOriginal()
        vm.setShowTextList(true)
        vm.selectBlock(0)

        val state = vm.state.value
        assertTrue(state.showOriginal)
        assertTrue(state.showTextList)
        assertEquals("EXIT", state.selectedBlock?.original)
    }

    @Test
    fun `saving a block writes one history record`() = runTest(dispatcher) {
        val vm = viewModel()
        vm.start(uri, "en-US", "zh-HK")

        vm.saveBlock(0)

        val record = argumentCaptor<TranslationRecord>().apply { verify(historyRepo).save(capture()) }.firstValue
        assertEquals("EXIT", record.sourceText)
        assertEquals("出口", record.targetText)
        assertEquals("en-US", record.sourceLang)
        assertEquals("zh-HK", record.targetLang)
        assertEquals("discrete", record.mode)
        assertNull(record.engine)
        assertEquals(setOf(0), vm.state.value.savedBlockIds)
        assertEquals(UiTextKey.PhotoSavedToHistory, vm.state.value.messageKey)
    }

    @Test
    fun `offline results are saved with the on-device engine`() = runTest(dispatcher) {
        online.value = false
        val vm = viewModel()
        vm.start(uri, "en-US", "zh-HK")

        vm.saveBlock(0)

        val record = argumentCaptor<TranslationRecord>().apply { verify(historyRepo).save(capture()) }.firstValue
        assertEquals(TranslationRecord.ENGINE_ON_DEVICE, record.engine)
    }

    @Test
    fun `with Detect language the block's language is detected before saving`() = runTest(dispatcher) {
        val vm = viewModel()
        vm.start(uri, "auto", "zh-HK")

        vm.saveBlock(0)

        val record = argumentCaptor<TranslationRecord>().apply { verify(historyRepo).save(capture()) }.firstValue
        assertEquals("en-US", record.sourceLang)
    }

    @Test
    fun `when the language cannot be found, nothing is saved and the user is asked to choose`() = runTest(dispatcher) {
        detected = null
        val vm = viewModel()
        vm.start(uri, "auto", "zh-HK")

        vm.saveBlock(0)

        verify(historyRepo, never()).save(any())
        assertEquals(UiTextKey.PhotoSaveNeedsLanguage, vm.state.value.messageKey)
    }

    @Test
    fun `signed out cannot save`() = runTest(dispatcher) {
        authRepo = mock { on { currentUser } doReturn null }
        val vm = viewModel()
        vm.start(uri, "en-US", "zh-HK")

        vm.saveBlock(0)

        verify(historyRepo, never()).save(any())
        assertEquals(UiTextKey.SpeechStatusLoginRequired, vm.state.value.messageKey)
    }
}
