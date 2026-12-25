package com.translator.TalknLearn.domain.ocr

import android.graphics.Bitmap
import android.net.Uri
import com.translator.TalknLearn.data.ocr.MLKitOcrRepository
import com.translator.TalknLearn.model.OcrResult
import javax.inject.Inject

/**
 * Use case for recognizing text from images using ML Kit
 */
class RecognizeTextFromImageUseCase @Inject constructor(
    private val ocrRepository: MLKitOcrRepository
) {
    /**
     * Process an image and extract text
     * @param imageUri URI of the image to process
     * @param languageCode Optional language code to select script (e.g. "zh-CN", "ja-JP")
     * @return OcrResult containing extracted text or error
     */
    suspend operator fun invoke(imageUri: Uri, languageCode: String? = null): OcrResult {
        return ocrRepository.recognizeText(imageUri, languageCode)
    }

    /** Text in an upright [bitmap], with each line's position (photo translation). */
    suspend operator fun invoke(bitmap: Bitmap, languageCode: String? = null): OcrResult {
        return ocrRepository.recognizeText(bitmap, languageCode)
    }
}
