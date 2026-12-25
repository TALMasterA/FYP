package com.translator.TalknLearn.screens.speech.photo

import android.graphics.Bitmap
import android.net.Uri
import com.translator.TalknLearn.core.AppLogger
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.model.LocalizedException
import com.translator.TalknLearn.model.OcrResult
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/** Reads the text in an upright photo (ML Kit OCR, on the phone). */
fun interface PhotoTextReader {
    suspend fun read(bitmap: Bitmap, languageCode: String?): OcrResult
}

/** Where a photo translation is up to, for the screen's progress text. */
enum class PhotoStep { Reading, Translating }

/** A translated photo: the original, the one with translations drawn on it, and its blocks. */
data class PhotoResult(
    val original: Bitmap,
    val translated: Bitmap,
    val blocks: List<PhotoBlock>,
    val allText: String,
    val sourceLanguage: String,
    val targetLanguage: String,
    /** True when the phone translated without internet, so the Google label shows. */
    val onDevice: Boolean,
)

/** How a photo translation ended. */
sealed interface PhotoOutcome {
    data class Done(val result: PhotoResult) : PhotoOutcome

    /**
     * [key] says what went wrong. [allText] is the text that was read, when
     * reading worked, so "Use all text in Translate" still helps.
     */
    data class Failed(val key: UiTextKey, val allText: String? = null) : PhotoOutcome
}

/**
 * Photo translation from start to end (plan §3.2): open the photo, read its
 * text, translate every block in one request, and draw the translations.
 * Works online (Azure) and offline (phone), because the text is read on the phone.
 */
class PhotoTranslationPipeline @Inject constructor(
    private val loader: PhotoLoader,
    private val reader: PhotoTextReader,
    private val translation: TranslationRepository,
    private val network: NetworkStatus,
    private val renderer: OverlayRenderer,
) {
    /** Where the drawing runs; tests replace it. */
    internal var drawDispatcher: CoroutineDispatcher = Dispatchers.Default

    @Suppress("TooGenericExceptionCaught") // a failed drawing must end as a message, not a crash
    suspend fun run(uri: Uri, from: String, to: String, onStep: (PhotoStep) -> Unit): PhotoOutcome {
        onStep(PhotoStep.Reading)
        val bitmap = loader.load(uri) ?: return PhotoOutcome.Failed(UiTextKey.ErrOcrLoadFailed)
        val ocrLanguage = from.takeUnless { it.isBlank() || it.equals(AUTO, ignoreCase = true) }
        val ocr = when (val read = reader.read(bitmap, ocrLanguage)) {
            is OcrResult.Error -> return PhotoOutcome.Failed(read.key ?: UiTextKey.ErrOcrFailed)
            is OcrResult.Success -> read
        }
        val blocks = PhotoBlocks.from(ocr.blocks)
        if (blocks.isEmpty()) return PhotoOutcome.Failed(UiTextKey.ErrOcrNoText, ocr.text)

        onStep(PhotoStep.Translating)
        val onDevice = !network.isOnline.value
        val translated = PhotoBlocks.translate(blocks, from, to, translation).getOrElse { error ->
            val key = (error as? LocalizedException)?.key ?: UiTextKey.PhotoTranslateFailed
            return PhotoOutcome.Failed(key, ocr.text)
        }
        val drawn = try {
            withContext(drawDispatcher) { renderer.render(bitmap, translated) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return drawingFailed(e, ocr.text)
        } catch (e: OutOfMemoryError) {
            return drawingFailed(e, ocr.text)
        }
        return PhotoOutcome.Done(
            PhotoResult(
                original = bitmap,
                translated = drawn,
                blocks = translated,
                allText = ocr.text,
                sourceLanguage = from,
                targetLanguage = to,
                onDevice = onDevice,
            ),
        )
    }

    private fun drawingFailed(error: Throwable, allText: String): PhotoOutcome {
        AppLogger.w(TAG, "Drawing the translations failed", error)
        return PhotoOutcome.Failed(UiTextKey.PhotoTranslateFailed, allText)
    }

    private companion object {
        const val AUTO = "auto"
        const val TAG = "PhotoTranslation"
    }
}
