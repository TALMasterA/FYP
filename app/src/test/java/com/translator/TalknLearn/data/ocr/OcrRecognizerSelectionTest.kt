package com.translator.TalknLearn.data.ocr

import com.translator.TalknLearn.model.OcrScript
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Tests the language-to-script choice that `MLKitOcrRepository` uses to pick
 * its ML Kit recognizer ([OcrScript.forLanguage]).
 */
class OcrRecognizerSelectionTest {

    // --- Chinese script ---

    @Test
    fun `zh-HK selects Chinese recognizer`() {
        assertEquals(OcrScript.CHINESE, OcrScript.forLanguage("zh-HK"))
    }

    @Test
    fun `zh-TW selects Chinese recognizer`() {
        assertEquals(OcrScript.CHINESE, OcrScript.forLanguage("zh-TW"))
    }

    @Test
    fun `zh-CN selects Chinese recognizer`() {
        assertEquals(OcrScript.CHINESE, OcrScript.forLanguage("zh-CN"))
    }

    @Test
    fun `zh lowercase selects Chinese recognizer`() {
        assertEquals(OcrScript.CHINESE, OcrScript.forLanguage("zh"))
    }

    // --- Japanese script ---

    @Test
    fun `ja-JP selects Japanese recognizer`() {
        assertEquals(OcrScript.JAPANESE, OcrScript.forLanguage("ja-JP"))
    }

    @Test
    fun `ja lowercase selects Japanese recognizer`() {
        assertEquals(OcrScript.JAPANESE, OcrScript.forLanguage("ja"))
    }

    // --- Korean script ---

    @Test
    fun `ko-KR selects Korean recognizer`() {
        assertEquals(OcrScript.KOREAN, OcrScript.forLanguage("ko-KR"))
    }

    @Test
    fun `ko lowercase selects Korean recognizer`() {
        assertEquals(OcrScript.KOREAN, OcrScript.forLanguage("ko"))
    }

    // --- Latin script (default) ---

    @Test
    fun `en-US selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("en-US"))
    }

    @Test
    fun `fr-FR selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("fr-FR"))
    }

    @Test
    fun `de-DE selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("de-DE"))
    }

    @Test
    fun `es-ES selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("es-ES"))
    }

    @Test
    fun `id-ID selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("id-ID"))
    }

    @Test
    fun `vi-VN selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("vi-VN"))
    }

    @Test
    fun `th-TH selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("th-TH"))
    }

    @Test
    fun `pt-BR selects Latin recognizer`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("pt-BR"))
    }

    // --- Edge cases ---

    @Test
    fun `null language code defaults to Latin`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage(null))
    }

    @Test
    fun `empty language code defaults to Latin`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage(""))
    }

    @Test
    fun `case insensitive - uppercase ZH selects Chinese`() {
        assertEquals(OcrScript.CHINESE, OcrScript.forLanguage("ZH-HK"))
    }

    @Test
    fun `case insensitive - uppercase JA selects Japanese`() {
        assertEquals(OcrScript.JAPANESE, OcrScript.forLanguage("JA-JP"))
    }

    @Test
    fun `case insensitive - uppercase KO selects Korean`() {
        assertEquals(OcrScript.KOREAN, OcrScript.forLanguage("KO-KR"))
    }

    @Test
    fun `unknown language code defaults to Latin`() {
        assertEquals(OcrScript.LATIN, OcrScript.forLanguage("xx-YY"))
    }


    @Test
    fun `all 17 supported languages map to correct recognizer`() {
        val expectedMappings = mapOf(
            "en-US" to OcrScript.LATIN,
            "zh-TW" to OcrScript.CHINESE, "zh-HK" to OcrScript.CHINESE, "zh-CN" to OcrScript.CHINESE,
            "ja-JP" to OcrScript.JAPANESE,
            "ko-KR" to OcrScript.KOREAN,
            "fr-FR" to OcrScript.LATIN, "de-DE" to OcrScript.LATIN, "es-ES" to OcrScript.LATIN,
            "id-ID" to OcrScript.LATIN, "vi-VN" to OcrScript.LATIN, "th-TH" to OcrScript.LATIN,
            "fil-PH" to OcrScript.LATIN, "ms-MY" to OcrScript.LATIN,
            "pt-BR" to OcrScript.LATIN, "it-IT" to OcrScript.LATIN, "ru-RU" to OcrScript.LATIN
        )
        expectedMappings.forEach { (code, expected) ->
            assertEquals("$code should use $expected", expected, OcrScript.forLanguage(code))
        }
    }
}
