package com.translator.TalknLearn.screens.settings

import com.translator.TalknLearn.core.MAX_SCALE
import com.translator.TalknLearn.core.MIN_SCALE
import org.junit.Assert.assertEquals
import org.junit.Test

/** The text-size slider: one stop per 10 %, and percents that do not round down. */
class FontScaleSliderTest {

    @Test
    fun `slider has one stop per 10 percent between the limits`() {
        // 80 % to 150 % is 8 stops: the 2 ends plus 6 in between.
        assertEquals(0.8f, MIN_SCALE, 0.0001f)
        assertEquals(1.5f, MAX_SCALE, 0.0001f)
        assertEquals(6, fontScaleSteps())
    }

    @Test
    fun `scalePercent rounds instead of cutting off`() {
        // 0.9f * 100 is 89.99998f; cutting it off would show 89 %.
        assertEquals(90, scalePercent(0.9f))
        assertEquals(110, scalePercent(1.1f))
        assertEquals(80, scalePercent(MIN_SCALE))
        assertEquals(150, scalePercent(MAX_SCALE))
    }
}
