package com.translator.TalknLearn.screens.speech.photo

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.roundToInt

/** Draws translations over the text of a photo. */
fun interface OverlayRenderer {
    /** A new bitmap: [source] with each block of [blocks] covered by its translation. [source] is not changed. */
    fun render(source: Bitmap, blocks: List<PhotoBlock>): Bitmap
}

/**
 * Draws on a copy of the photo with [Canvas] (plan §3.2 step 5): each block
 * is filled with the colour just around it, then its translation is written
 * in black or white at a size that fits. Drawing into the bitmap keeps photo
 * and text together when zooming. The layout maths is in [OverlayLayout].
 */
class TranslationOverlayRenderer @Inject constructor() : OverlayRenderer {

    override fun render(source: Bitmap, blocks: List<PhotoBlock>): Bitmap {
        val out = source.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(out)
        val width = out.width.toFloat()
        val height = out.height.toFloat()
        val padded = blocks.map { it.box.padded(padFor(it), width, height) }
        val fill = Paint().apply { style = Paint.Style.FILL }
        blocks.forEachIndexed { index, block ->
            if (block.translated.isBlank()) return@forEachIndexed
            val box = padded[index]
            val background = sampleBackground(source, box)
            val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { color = OverlayLayout.textColorFor(background) }
            val layoutWidth = max(1, box.width.roundToInt())
            val plan = OverlayLayout.planBlock(
                box = box,
                startSize = OverlayLayout.startTextSize(block.lineHeight),
                minSize = OverlayLayout.minTextSize(out.width, out.height),
                limitBottom = OverlayLayout.limitBottomFor(index, padded, height),
            ) { size ->
                paint.textSize = size
                layout(block.translated, paint, layoutWidth, Int.MAX_VALUE).height.toFloat()
            }
            fill.color = background
            canvas.drawRect(plan.box.left, plan.box.top, plan.box.right, plan.box.bottom, fill)
            paint.textSize = plan.textSize
            val maxLines = maxLinesFor(block.translated, paint, layoutWidth, plan)
            val text = layout(block.translated, paint, layoutWidth, maxLines)
            canvas.save()
            // A small tilt follows the photo; a large one would push the text out of its box.
            if (abs(block.angle) <= MAX_ROTATION_DEGREES) canvas.rotate(block.angle, box.centerX, box.centerY)
            canvas.translate(plan.box.left, plan.box.top)
            text.draw(canvas)
            canvas.restore()
        }
        return out
    }

    /** How many lines fit in the plan's box; every line when the text is not cut. */
    private fun maxLinesFor(text: String, paint: TextPaint, width: Int, plan: BlockPlan): Int {
        if (!plan.ellipsize) return Int.MAX_VALUE
        val full = layout(text, paint, width, Int.MAX_VALUE)
        var lines = full.lineCount
        while (lines > 1 && full.getLineBottom(lines - 1) > plan.box.height) lines--
        return lines
    }

    private fun layout(text: String, paint: TextPaint, width: Int, maxLines: Int): StaticLayout =
        StaticLayout.Builder.obtain(text, 0, text.length, paint, width)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setIncludePad(false)
            .setMaxLines(maxLines)
            .setEllipsize(if (maxLines == Int.MAX_VALUE) null else TextUtils.TruncateAt.END)
            .build()

    /** A little room around the text, so letter edges are covered too. */
    private fun padFor(block: PhotoBlock): Float = max(MIN_PAD_PX, block.lineHeight * PAD_PER_LINE_HEIGHT)

    /**
     * The median colour of a thin ring just outside [box]. The median skips
     * the few letter pixels, so the fill matches the paper or sign behind the text.
     */
    private fun sampleBackground(source: Bitmap, box: OverlayBox): Int {
        val maxX = source.width - 1
        val maxY = source.height - 1
        val ring = RING_OFFSET_PX
        val samples = ArrayList<Int>(SAMPLES_PER_EDGE * 4)
        for (i in 0 until SAMPLES_PER_EDGE) {
            val fraction = (i + 0.5f) / SAMPLES_PER_EDGE
            val x = (box.left + box.width * fraction).roundToInt().coerceIn(0, maxX)
            val y = (box.top + box.height * fraction).roundToInt().coerceIn(0, maxY)
            val left = (box.left - ring).roundToInt().coerceIn(0, maxX)
            val right = (box.right + ring).roundToInt().coerceIn(0, maxX)
            val top = (box.top - ring).roundToInt().coerceIn(0, maxY)
            val bottom = (box.bottom + ring).roundToInt().coerceIn(0, maxY)
            samples += source.getPixel(x, top)
            samples += source.getPixel(x, bottom)
            samples += source.getPixel(left, y)
            samples += source.getPixel(right, y)
        }
        return OverlayLayout.medianColor(samples.toIntArray())
    }

    private companion object {
        const val MAX_ROTATION_DEGREES = 30f
        const val MIN_PAD_PX = 2f
        const val PAD_PER_LINE_HEIGHT = 0.12f
        const val RING_OFFSET_PX = 3f
        const val SAMPLES_PER_EDGE = 24
    }
}
