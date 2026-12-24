package com.translator.TalknLearn.data.offline

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Runs the real OpenccJava dictionaries (pure Java, so it works on the JVM). */
class ChineseScriptConverterTest {

    private val converter = ChineseScriptConverter()

    @Test
    fun `Hong Kong target gets Hong Kong Traditional, phrase by phrase`() {
        assertEquals("頭髮發展軟件", converter.toTargetScript("头发发展软件", "zh-HK"))
    }

    @Test
    fun `Taiwan target gets Taiwan characters and phrases`() {
        assertEquals("頭髮發展軟體", converter.toTargetScript("头发发展软件", "zh-TW"))
        assertEquals("計程車", converter.toTargetScript("出租车", "zh-TW"))
    }

    @Test
    fun `Simplified target stays Simplified, and Traditional output is made Simplified`() {
        assertEquals("头发发展软件", converter.toTargetScript("头发发展软件", "zh-CN"))
        assertEquals("头发发展软件", converter.toTargetScript("頭髮發展軟件", "zh-CN"))
    }

    @Test
    fun `text already in the target script is left as it is`() {
        assertEquals("頭髮發展軟件", converter.toTargetScript("頭髮發展軟件", "zh-HK"))
    }

    @Test
    fun `Traditional input becomes Simplified for the model`() {
        assertEquals("头发发展软件", converter.toSimplifiedInput("頭髮發展軟件", "zh-HK"))
        assertEquals("软件出租车", converter.toSimplifiedInput("軟體計程車", "zh-TW"))
    }

    @Test
    fun `Traditional text is recognised`() {
        assertTrue(converter.looksTraditional("車站在哪裡"))
        assertFalse(converter.looksTraditional("车站在哪里"))
        assertFalse(converter.looksTraditional("hello"))
    }
}
