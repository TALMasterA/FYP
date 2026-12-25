package com.translator.TalknLearn.data.ocr

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import com.google.mlkit.vision.text.japanese.JapaneseTextRecognizerOptions
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.translator.TalknLearn.model.OcrResult
import com.translator.TalknLearn.model.OcrScript
import com.translator.TalknLearn.model.TextBlock
import com.translator.TalknLearn.model.TextBox
import com.translator.TalknLearn.model.TextLine
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.utils.ErrorMessageMapper
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

/**
 * Repository for ML Kit text recognition (OCR).
 * Uses on-device bundled models for privacy and speed.
 *
 * Supports multiple scripts:
 * - Latin (English, European languages)
 * - Chinese (Simplified and Traditional)
 * - Japanese (Kanji, Hiragana, Katakana)
 * - Korean (Hangul)
 *
 * The recognizer is chosen from the language code with [OcrScript.forLanguage].
 * All models are bundled with the app for reliable offline operation.
 */
@Singleton
class MLKitOcrRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val latinRecognizer by lazy {
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    }

    private val chineseRecognizer by lazy {
        TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())
    }

    private val japaneseRecognizer by lazy {
        TextRecognition.getClient(JapaneseTextRecognizerOptions.Builder().build())
    }

    private val koreanRecognizer by lazy {
        TextRecognition.getClient(KoreanTextRecognizerOptions.Builder().build())
    }

    /**
     * Recognize text from an image URI.
     * Automatically selects the appropriate text recognizer based on language code.
     *
     * @param uri The image URI (from camera or gallery)
     * @param languageCode The ISO language code (e.g. "zh-HK", "ja-JP") to select script
     * @return OcrResult with recognized text blocks or error message
     */
    suspend fun recognizeText(uri: Uri, languageCode: String? = null): OcrResult = withContext(Dispatchers.Default) {
        try {
            process(InputImage.fromFilePath(context, uri), languageCode)
        } catch (e: Exception) {
            OcrResult.Error(ErrorMessageMapper.ocrErrorKey(e.message ?: "Failed to load image"))
        }
    }

    /**
     * Recognize text in a [bitmap] that is already upright. Photo translation
     * uses this, so the boxes match the same bitmap it draws on.
     */
    suspend fun recognizeText(bitmap: Bitmap, languageCode: String? = null): OcrResult =
        withContext(Dispatchers.Default) {
            try {
                process(InputImage.fromBitmap(bitmap, 0), languageCode)
            } catch (e: Exception) {
                OcrResult.Error(ErrorMessageMapper.ocrErrorKey(e.message ?: "Failed to load image"))
            }
        }

    private fun recognizerFor(languageCode: String?): TextRecognizer = when (OcrScript.forLanguage(languageCode)) {
        OcrScript.CHINESE -> chineseRecognizer
        OcrScript.JAPANESE -> japaneseRecognizer
        OcrScript.KOREAN -> koreanRecognizer
        OcrScript.LATIN -> latinRecognizer
    }

    private suspend fun process(image: InputImage, languageCode: String?): OcrResult =
        suspendCancellableCoroutine { continuation ->
            recognizerFor(languageCode).process(image)
                .addOnSuccessListener { visionText ->
                    val result = if (visionText.text.isNotBlank()) {
                        OcrResult.Success(text = visionText.text.trim(), blocks = visionText.textBlocks.map(::toBlock))
                    } else {
                        OcrResult.Error(UiTextKey.ErrOcrNoText)
                    }
                    continuation.resume(result)
                }
                .addOnFailureListener { exception ->
                    val key = ErrorMessageMapper.ocrErrorKey(exception.message.orEmpty())
                    continuation.resume(OcrResult.Error(key))
                }
        }

    private fun toBlock(block: Text.TextBlock): TextBlock = TextBlock(
        text = block.text,
        boundingBox = block.boundingBox,
        language = block.recognizedLanguage,
        lines = block.lines.mapNotNull { line ->
            line.boundingBox?.let { box ->
                TextLine(line.text, TextBox(box.left, box.top, box.right, box.bottom), line.angle)
            }
        },
    )
}
