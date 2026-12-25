package com.translator.TalknLearn.screens.speech.photo

import android.graphics.Bitmap
import android.net.Uri
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.model.LocalizedException
import com.translator.TalknLearn.model.OcrResult
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.TextBlock
import com.translator.TalknLearn.model.TextBox
import com.translator.TalknLearn.model.TextLine
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.kotlin.mock

@OptIn(ExperimentalCoroutinesApi::class)
class PhotoTranslationPipelineTest {

    private val dispatcher = UnconfinedTestDispatcher()
    private val uri: Uri = mock()
    private val photo: Bitmap = mock()
    private val drawn: Bitmap = mock()

    private class FakeNetwork(online: Boolean) : NetworkStatus {
        override val isOnline: StateFlow<Boolean> = MutableStateFlow(online)
        override val isOnWifi: StateFlow<Boolean> = MutableStateFlow(true)
    }

    private class FakeTranslation(var result: Result<Map<String, String>>? = null) : TranslationRepository {
        override suspend fun translate(text: String, fromLanguage: String, toLanguage: String): SpeechResult =
            error("not used")

        override suspend fun translateBatch(
            texts: List<String>,
            fromLanguage: String,
            toLanguage: String,
        ): Result<Map<String, String>> = result ?: Result.success(texts.associateWith { "jp:$it" })

        override suspend fun detectLanguage(text: String): DetectedLanguage? = null
    }

    private val exitSign = OcrResult.Success(
        text = "EXIT",
        blocks = listOf(TextBlock("EXIT", lines = listOf(TextLine("EXIT", TextBox(10, 10, 110, 40))))),
    )

    private var ocrLanguage: String? = "unset"
    private val rendered = mutableListOf<List<PhotoBlock>>()

    private fun pipeline(
        loaded: Bitmap? = photo,
        ocr: OcrResult = exitSign,
        translation: FakeTranslation = FakeTranslation(),
        online: Boolean = true,
        renderer: OverlayRenderer = OverlayRenderer { _, blocks ->
            rendered.add(blocks)
            drawn
        },
    ) = PhotoTranslationPipeline(
        loader = { loaded },
        reader = { _, language ->
            ocrLanguage = language
            ocr
        },
        translation = translation,
        network = FakeNetwork(online),
        renderer = renderer,
    ).also { it.drawDispatcher = dispatcher }

    @Test
    fun `a photo is read, translated and drawn, and the steps are reported`() = runTest(dispatcher) {
        val steps = mutableListOf<PhotoStep>()

        val outcome = pipeline().run(uri, "en-US", "ja-JP") { steps += it }

        val result = (outcome as PhotoOutcome.Done).result
        assertEquals(listOf(PhotoStep.Reading, PhotoStep.Translating), steps)
        assertSame(photo, result.original)
        assertSame(drawn, result.translated)
        assertEquals(listOf("jp:EXIT"), result.blocks.map { it.translated })
        assertEquals(listOf("jp:EXIT"), rendered.single().map { it.translated })
        assertEquals("EXIT", result.allText)
        assertFalse(result.onDevice)
        assertEquals("en-US", ocrLanguage)
    }

    @Test
    fun `offline the result carries the on-device label`() = runTest(dispatcher) {
        val outcome = pipeline(online = false).run(uri, "en-US", "ja-JP") {}

        assertTrue((outcome as PhotoOutcome.Done).result.onDevice)
    }

    @Test
    fun `detect language reads with the default recognizer`() = runTest(dispatcher) {
        pipeline().run(uri, "auto", "ja-JP") {}

        assertEquals(null, ocrLanguage)
    }

    @Test
    fun `a photo that cannot be opened says so`() = runTest(dispatcher) {
        val outcome = pipeline(loaded = null).run(uri, "en-US", "ja-JP") {}

        assertEquals(PhotoOutcome.Failed(UiTextKey.ErrOcrLoadFailed), outcome)
    }

    @Test
    fun `an OCR error keeps its message`() = runTest(dispatcher) {
        val outcome = pipeline(ocr = OcrResult.Error(UiTextKey.ErrOcrNoText)).run(uri, "en-US", "ja-JP") {}

        assertEquals(PhotoOutcome.Failed(UiTextKey.ErrOcrNoText), outcome)
    }

    @Test
    fun `text with no usable blocks says no text, but keeps the text for Translate`() = runTest(dispatcher) {
        val dots = TextLine("...", TextBox(0, 0, 50, 20))
        val noise = OcrResult.Success("...", listOf(TextBlock("...", lines = listOf(dots))))

        val outcome = pipeline(ocr = noise).run(uri, "en-US", "ja-JP") {}

        assertEquals(PhotoOutcome.Failed(UiTextKey.ErrOcrNoText, "..."), outcome)
    }

    @Test
    fun `a missing offline pack is shown with its own message`() = runTest(dispatcher) {
        val translation = FakeTranslation(Result.failure(LocalizedException(UiTextKey.OfflinePackMissing)))

        val outcome = pipeline(translation = translation, online = false).run(uri, "en-US", "ja-JP") {}

        assertEquals(PhotoOutcome.Failed(UiTextKey.OfflinePackMissing, "EXIT"), outcome)
        assertTrue(rendered.isEmpty())
    }

    @Test
    fun `other translation and drawing failures give the photo message`() = runTest(dispatcher) {
        val down = FakeTranslation(Result.failure(IllegalStateException("down")))
        assertEquals(
            PhotoOutcome.Failed(UiTextKey.PhotoTranslateFailed, "EXIT"),
            pipeline(translation = down).run(uri, "en-US", "ja-JP") {},
        )

        val broken = OverlayRenderer { _, _ -> throw IllegalArgumentException("bad bitmap") }
        assertEquals(
            PhotoOutcome.Failed(UiTextKey.PhotoTranslateFailed, "EXIT"),
            pipeline(renderer = broken).run(uri, "en-US", "ja-JP") {},
        )
    }
}
