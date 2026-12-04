package com.translator.TalknLearn.model

import android.graphics.Rect
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey

/**
 * Result from OCR processing
 */
sealed class OcrResult {
    data class Success(
        val text: String,
        val blocks: List<TextBlock> = emptyList()
    ) : OcrResult()

    /** [message] is English, for logs; [key] is the same message in the UI text tables. */
    data class Error(val message: String, val key: UiTextKey? = null) : OcrResult() {
        constructor(key: UiTextKey) : this(BaseUiTexts[key.ordinal], key)
    }
}

/**
 * A block of recognized text with bounding box
 */
data class TextBlock(
    val text: String,
    val boundingBox: Rect? = null,
    val language: String? = null
)
