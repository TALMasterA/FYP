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
 * A block of recognized text with bounding box. [lines] keeps each line's
 * position, so photo translation can draw over the text (Round 2).
 */
data class TextBlock(
    val text: String,
    val boundingBox: Rect? = null,
    val language: String? = null,
    val lines: List<TextLine> = emptyList(),
)

/**
 * One recognized line: its text, its box in image pixels and its tilt in
 * degrees (clockwise, as ML Kit reports it). Plain numbers, not [Rect], so
 * the photo layout maths can be unit-tested on the JVM.
 */
data class TextLine(
    val text: String,
    val box: TextBox,
    val angle: Float = 0f,
)

/** A box in image pixels. */
data class TextBox(
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
)
