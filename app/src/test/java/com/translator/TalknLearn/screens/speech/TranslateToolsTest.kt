package com.translator.TalknLearn.screens.speech

import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.model.TranslationRecord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Pure helpers behind the Translate screen tools. */
class TranslateToolsTest {

    private val supported = listOf("en-US", "ja-JP", "zh-HK")
    private val defaults = TranslateLanguages(source = "auto", target = "en-US")

    @Test
    fun `no saved pair uses the defaults`() {
        assertEquals(defaults, resolveTranslateLanguages(null, supported, defaults))
    }

    @Test
    fun `a supported saved pair is kept`() {
        val saved = TranslateLanguages("ja-JP", "zh-HK")
        assertEquals(saved, resolveTranslateLanguages(saved, supported, defaults))
    }

    @Test
    fun `auto is a valid saved source`() {
        val saved = TranslateLanguages("auto", "ja-JP")
        assertEquals(saved, resolveTranslateLanguages(saved, supported, defaults))
    }

    @Test
    fun `an unsupported side falls back to its default`() {
        val saved = TranslateLanguages("xx-XX", "yy-YY")
        assertEquals(defaults, resolveTranslateLanguages(saved, supported, defaults))
    }

    @Test
    fun `a target equal to the source falls back to the default target`() {
        val saved = TranslateLanguages("ja-JP", "ja-JP")
        assertEquals(TranslateLanguages("ja-JP", "en-US"), resolveTranslateLanguages(saved, supported, defaults))
    }

    @Test
    fun `known source prefers the detected language`() {
        assertEquals("ja-JP", knownSourceLanguage(selected = "auto", detected = "ja-JP"))
        assertEquals("en-US", knownSourceLanguage(selected = "en-US", detected = null))
    }

    @Test
    fun `known source is null while still auto or blank`() {
        assertNull(knownSourceLanguage(selected = "auto", detected = null))
        assertNull(knownSourceLanguage(selected = "auto", detected = ""))
    }

    @Test
    fun `share text joins the trimmed parts on two lines`() {
        assertEquals("Hello\nこんにちは", translationShareText(" Hello ", "こんにちは\n"))
    }

    @Test
    fun `share text skips an empty part`() {
        assertEquals("こんにちは", translationShareText("  ", "こんにちは"))
    }

    @Test
    fun `a history record becomes the item to save or send`() {
        val record = TranslationRecord(
            sourceText = "Hello",
            targetText = "Hola",
            sourceLang = "en-US",
            targetLang = "es-ES",
        )

        assertEquals(TranslationToSave("Hello", "Hola", "en-US", "es-ES"), record.toTranslationToSave())
    }
}
