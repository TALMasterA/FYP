package com.translator.TalknLearn.core

import org.junit.Assert.assertEquals
import org.junit.Test

/** The onboarding language list shows each language in its own words. */
class NativeLanguageNameTest {

    @Test
    fun `each language is named in itself`() {
        assertEquals("日本語", nativeLanguageName("ja-JP"))
        assertEquals("廣東話", nativeLanguageName("zh-HK"))
        assertEquals("简体中文", nativeLanguageName("zh-CN"))
        assertEquals("Русский", nativeLanguageName("ru-RU"))
    }

    @Test
    fun `English uses the base text`() {
        assertEquals("English", nativeLanguageName("en-US"))
    }

    @Test
    fun `unknown code falls back to the code`() {
        assertEquals("xx-XX", nativeLanguageName("xx-XX"))
    }
}
