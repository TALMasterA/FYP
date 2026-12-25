package com.translator.TalknLearn.screens.speech.photo

import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/** A box in image pixels, as floats for layout. */
data class OverlayBox(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
) {
    val width: Float get() = right - left
    val height: Float get() = bottom - top
    val centerX: Float get() = (left + right) / 2f
    val centerY: Float get() = (top + bottom) / 2f

    fun union(other: OverlayBox): OverlayBox =
        OverlayBox(min(left, other.left), min(top, other.top), max(right, other.right), max(bottom, other.bottom))

    /** Grown by [amount] on every side, but kept inside a [maxWidth] x [maxHeight] image. */
    fun padded(amount: Float, maxWidth: Float, maxHeight: Float): OverlayBox = OverlayBox(
        left = (left - amount).coerceAtLeast(0f),
        top = (top - amount).coerceAtLeast(0f),
        right = (right + amount).coerceAtMost(maxWidth),
        bottom = (bottom + amount).coerceAtMost(maxHeight),
    )

    fun contains(x: Float, y: Float): Boolean = x in left..right && y in top..bottom

    /** True when the two boxes share some horizontal span. */
    fun overlapsHorizontally(other: OverlayBox): Boolean = left < other.right && other.left < right
}

/**
 * How one block's translation is drawn: the text size, the box to fill (it can
 * grow downward when the text does not fit), and whether the text is cut with "…".
 */
data class BlockPlan(
    val textSize: Float,
    val box: OverlayBox,
    val ellipsize: Boolean,
)

/**
 * The pure maths behind photo translation (plan §3.2 and §3.3): joining
 * lines, picking a readable text colour, fitting the text into a box, and
 * sizing the photo. No Android types, so it is unit-tested on the JVM.
 */
object OverlayLayout {

    /** Text size is about the line height divided by this (font ascent plus descent). */
    private const val LINE_HEIGHT_PER_TEXT_SIZE = 1.2f

    /** The smallest text, as a part of the photo's long edge, and never below [MIN_TEXT_PX]. */
    private const val MIN_TEXT_FRACTION = 1f / 160f
    private const val MIN_TEXT_PX = 10f

    /** Binary search stops when the size range is this small (in pixels). */
    private const val FIT_PRECISION_PX = 0.5f

    const val OPAQUE_BLACK: Int = 0xFF000000.toInt()
    const val OPAQUE_WHITE: Int = 0xFFFFFFFF.toInt()

    /**
     * Joins a block's lines into one sentence. Chinese and Japanese lines join
     * with nothing, other lines with a space. A Latin word cut with "-" at
     * the end of a line is joined back ("trans-" + "lation").
     */
    fun joinLines(lines: List<String>): String {
        val parts = lines.map { it.trim() }.filter { it.isNotEmpty() }
        if (parts.isEmpty()) return ""
        val out = StringBuilder(parts.first())
        for (next in parts.drop(1)) {
            val last = out.last()
            val first = next.first()
            when {
                isCjk(last) || isCjk(first) -> out.append(next)
                last == '-' && first.isLowerCase() -> {
                    out.setLength(out.length - 1)
                    out.append(next)
                }
                else -> out.append(' ').append(next)
            }
        }
        return out.toString()
    }

    /** Han, kana, Hangul and CJK punctuation or full-width forms. */
    fun isCjk(c: Char): Boolean {
        val block = Character.UnicodeBlock.of(c) ?: return false
        return block in CJK_BLOCKS
    }

    private val CJK_BLOCKS = setOf(
        Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS,
        Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A,
        Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS,
        Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION,
        Character.UnicodeBlock.HIRAGANA,
        Character.UnicodeBlock.KATAKANA,
        Character.UnicodeBlock.HANGUL_SYLLABLES,
        Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS,
    )

    /** WCAG relative luminance of an ARGB colour (alpha is ignored). */
    fun relativeLuminance(argb: Int): Double {
        fun channel(shift: Int): Double {
            val c = ((argb shr shift) and 0xFF) / 255.0
            return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(16) + 0.7152 * channel(8) + 0.0722 * channel(0)
    }

    /** WCAG contrast ratio between two colours, from 1 to 21. */
    fun contrastRatio(a: Int, b: Int): Double {
        val la = relativeLuminance(a)
        val lb = relativeLuminance(b)
        return (max(la, lb) + 0.05) / (min(la, lb) + 0.05)
    }

    /** Black or white, whichever is easier to read on [background]. */
    fun textColorFor(background: Int): Int {
        val blackWins = contrastRatio(OPAQUE_BLACK, background) >= contrastRatio(OPAQUE_WHITE, background)
        return if (blackWins) OPAQUE_BLACK else OPAQUE_WHITE
    }

    /**
     * The median of each colour channel. Sampled just outside the text, the
     * median ignores the few pixels that belong to letters. White when empty.
     */
    fun medianColor(pixels: IntArray): Int {
        if (pixels.isEmpty()) return OPAQUE_WHITE
        fun median(shift: Int): Int {
            val values = pixels.map { (it shr shift) and 0xFF }.sorted()
            return values[values.size / 2]
        }
        return OPAQUE_BLACK or (median(16) shl 16) or (median(8) shl 8) or median(0)
    }

    /** The box around all [lines], or null when there are none. */
    fun unionOf(lines: List<OverlayBox>): OverlayBox? = lines.reduceOrNull { a, b -> a.union(b) }

    /** The middle value, so one odd line does not tilt the whole block. 0 when empty. */
    fun medianAngle(angles: List<Float>): Float = angles.sorted().let { if (it.isEmpty()) 0f else it[it.size / 2] }

    /** A first text size that matches the original lines' height. */
    fun startTextSize(lineHeight: Float): Float = lineHeight / LINE_HEIGHT_PER_TEXT_SIZE

    /** The smallest text size for a photo of this size. */
    fun minTextSize(imageWidth: Int, imageHeight: Int): Float =
        max(MIN_TEXT_PX, max(imageWidth, imageHeight) * MIN_TEXT_FRACTION)

    /**
     * The largest size from [minSize] to [startSize] whose text height
     * ([measureHeight], at the box width) fits in [maxHeight]. Returns
     * [minSize] when even that does not fit, so the caller can grow the box.
     */
    fun fitTextSize(startSize: Float, minSize: Float, maxHeight: Float, measureHeight: (Float) -> Float): Float {
        val top = max(startSize, minSize)
        if (measureHeight(top) <= maxHeight) return top
        var low = minSize
        var high = top
        while (high - low > FIT_PRECISION_PX) {
            val mid = (low + high) / 2f
            if (measureHeight(mid) <= maxHeight) low = mid else high = mid
        }
        return low
    }

    /**
     * Fits a translation in [box]. If it does not fit at [minSize], the box
     * grows down to what the text needs, but not past [limitBottom] (the next
     * block or the photo's edge); then the text is cut with "…".
     */
    fun planBlock(
        box: OverlayBox,
        startSize: Float,
        minSize: Float,
        limitBottom: Float,
        measureHeight: (Float) -> Float,
    ): BlockPlan {
        val size = fitTextSize(startSize, minSize, box.height, measureHeight)
        val needed = measureHeight(size)
        if (needed <= box.height) return BlockPlan(size, box, ellipsize = false)
        val wantedBottom = box.top + needed
        val bottom = min(wantedBottom, max(limitBottom, box.bottom))
        return BlockPlan(size, box.copy(bottom = bottom), ellipsize = wantedBottom > bottom)
    }

    /**
     * How far block [index] may grow down: the top of the nearest block
     * below it that shares some horizontal span, or the photo's bottom.
     */
    fun limitBottomFor(index: Int, boxes: List<OverlayBox>, imageHeight: Float): Float {
        val box = boxes[index]
        return boxes.filterIndexed { i, other ->
            i != index && other.top >= box.bottom && other.overlapsHorizontally(box)
        }.minOfOrNull { it.top } ?: imageHeight
    }

    /**
     * The power-of-two step to decode a large photo with, so its long edge
     * is still at least [maxEdge] and memory stays small (plan §3.2 step 1).
     */
    fun sampleSizeFor(width: Int, height: Int, maxEdge: Int): Int {
        var sample = 1
        val longEdge = max(width, height)
        while (longEdge / (sample * 2) >= maxEdge) sample *= 2
        return sample
    }

    /** The scale that brings the long edge down to [maxEdge]; 1 when it is already small enough. */
    fun scaleFor(width: Int, height: Int, maxEdge: Int): Float {
        val longEdge = max(width, height)
        return if (longEdge <= maxEdge || longEdge == 0) 1f else maxEdge.toFloat() / longEdge
    }

    /** Clockwise degrees to turn a photo upright, from its EXIF orientation value. */
    fun rotationForExif(orientation: Int): Int = when (orientation) {
        EXIF_ROTATE_90 -> 90
        EXIF_ROTATE_180 -> 180
        EXIF_ROTATE_270 -> 270
        else -> 0
    }

    private const val EXIF_ROTATE_180 = 3
    private const val EXIF_ROTATE_90 = 6
    private const val EXIF_ROTATE_270 = 8
}
