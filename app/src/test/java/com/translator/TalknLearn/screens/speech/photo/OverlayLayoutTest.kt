package com.translator.TalknLearn.screens.speech.photo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OverlayLayoutTest {

    private val black = OverlayLayout.OPAQUE_BLACK
    private val white = OverlayLayout.OPAQUE_WHITE

    @Test
    fun `Latin lines join with a space, Chinese and Japanese with nothing`() {
        assertEquals("Please wait here", OverlayLayout.joinLines(listOf("Please wait ", " here")))
        assertEquals("請喺度等候", OverlayLayout.joinLines(listOf("請喺度", "等候")))
        assertEquals("出口はこちら", OverlayLayout.joinLines(listOf("出口は", "こちら")))
    }

    @Test
    fun `a word cut with a hyphen is joined back, and blank lines are skipped`() {
        assertEquals("translation service", OverlayLayout.joinLines(listOf("trans-", "", "lation service")))
        assertEquals("Hong Kong- Macau", OverlayLayout.joinLines(listOf("Hong Kong-", "Macau")))
        assertEquals("", OverlayLayout.joinLines(listOf(" ", "")))
    }

    @Test
    fun `contrast between black and white is 21`() {
        assertEquals(21.0, OverlayLayout.contrastRatio(black, white), 0.01)
        assertEquals(1.0, OverlayLayout.contrastRatio(white, white), 0.01)
    }

    @Test
    fun `text is black on light backgrounds and white on dark ones`() {
        assertEquals(black, OverlayLayout.textColorFor(white))
        assertEquals(black, OverlayLayout.textColorFor(0xFFFFD700.toInt())) // yellow sign
        assertEquals(white, OverlayLayout.textColorFor(black))
        assertEquals(white, OverlayLayout.textColorFor(0xFF1B5E20.toInt())) // dark green sign
    }

    @Test
    fun `median colour ignores the few letter pixels`() {
        val ring = IntArray(20) { 0xFFF0F0F0.toInt() } + intArrayOf(black, black, black)
        assertEquals(0xFFF0F0F0.toInt(), OverlayLayout.medianColor(ring))
        assertEquals(white, OverlayLayout.medianColor(IntArray(0)))
    }

    @Test
    fun `text keeps the original size when it fits`() {
        val size = OverlayLayout.fitTextSize(startSize = 30f, minSize = 10f, maxHeight = 100f) { it * 2f }
        assertEquals(30f, size, 0f)
    }

    @Test
    fun `text shrinks to the largest size that fits`() {
        // Height is 4x the size, so 100 px fits size 25.
        val size = OverlayLayout.fitTextSize(startSize = 40f, minSize = 10f, maxHeight = 100f) { it * 4f }
        assertTrue(size in 24.5f..25f)
    }

    @Test
    fun `a block that fits keeps its box`() {
        val box = OverlayBox(10f, 10f, 110f, 60f)
        val plan = OverlayLayout.planBlock(box, 20f, 10f, limitBottom = 500f) { it * 2f }
        assertEquals(box, plan.box)
        assertFalse(plan.ellipsize)
    }

    @Test
    fun `a block that does not fit grows down, then is cut at the next block`() {
        val box = OverlayBox(0f, 0f, 100f, 20f)
        val grown = OverlayLayout.planBlock(box, 20f, 10f, limitBottom = 500f) { 60f }
        assertEquals(60f, grown.box.bottom, 0f)
        assertFalse(grown.ellipsize)
        assertEquals(10f, grown.textSize, 0f)

        val cut = OverlayLayout.planBlock(box, 20f, 10f, limitBottom = 40f) { 60f }
        assertEquals(40f, cut.box.bottom, 0f)
        assertTrue(cut.ellipsize)
    }

    @Test
    fun `a block can grow only to the nearest block below it in the same column`() {
        val boxes = listOf(
            OverlayBox(0f, 0f, 100f, 20f),
            OverlayBox(200f, 30f, 300f, 50f), // beside, not below
            OverlayBox(50f, 80f, 150f, 100f), // below and overlapping
            OverlayBox(0f, 150f, 100f, 170f),
        )
        assertEquals(80f, OverlayLayout.limitBottomFor(0, boxes, 400f), 0f)
        assertEquals(400f, OverlayLayout.limitBottomFor(3, boxes, 400f), 0f)
    }

    @Test
    fun `large photos are decoded smaller and scaled to the long edge`() {
        assertEquals(1, OverlayLayout.sampleSizeFor(4000, 3000, 2560))
        assertEquals(2, OverlayLayout.sampleSizeFor(8000, 6000, 2560))
        assertEquals(0.64f, OverlayLayout.scaleFor(4000, 3000, 2560), 0.001f)
        assertEquals(1f, OverlayLayout.scaleFor(1200, 1600, 2560), 0f)
    }

    @Test
    fun `EXIF orientation turns into clockwise degrees`() {
        assertEquals(90, OverlayLayout.rotationForExif(6))
        assertEquals(180, OverlayLayout.rotationForExif(3))
        assertEquals(270, OverlayLayout.rotationForExif(8))
        assertEquals(0, OverlayLayout.rotationForExif(1))
    }

    @Test
    fun `the smallest text grows with the photo`() {
        assertEquals(10f, OverlayLayout.minTextSize(800, 600), 0f)
        assertEquals(16f, OverlayLayout.minTextSize(2560, 1920), 0.01f)
    }
}
