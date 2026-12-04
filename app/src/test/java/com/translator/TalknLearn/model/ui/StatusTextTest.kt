package com.translator.TalknLearn.model.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class StatusTextTest {

    private val templates = mapOf(
        UiTextKey.SpeechStatusDetectedConfidence to "Detected: {language} ({confidence}% confidence)",
        UiTextKey.TtsSpoken to "✓ Spoken",
        UiTextKey.TtsError to "✗ {detail}",
        UiTextKey.ErrTtsNoText to "No text to speak.",
    )
    private val t: (UiTextKey) -> String = { templates.getValue(it) }

    @Test
    fun `resolve without args returns the plain template`() {
        assertEquals("✓ Spoken", StatusText(UiTextKey.TtsSpoken).resolve(t))
    }

    @Test
    fun `resolve replaces every named placeholder`() {
        val status = StatusText(
            UiTextKey.SpeechStatusDetectedConfidence,
            mapOf("language" to "Japanese", "confidence" to "92"),
        )
        assertEquals("Detected: Japanese (92% confidence)", status.resolve(t))
    }

    @Test
    fun `resolve leaves unknown placeholders and ignores unused args`() {
        val status = StatusText(UiTextKey.SpeechStatusDetectedConfidence, mapOf("language" to "French", "extra" to "x"))
        assertEquals("Detected: French ({confidence}% confidence)", status.resolve(t))
    }

    @Test
    fun `resolve uses the translator for the current language`() {
        val zh: (UiTextKey) -> String = { "已說出" }
        assertEquals("已說出", StatusText(UiTextKey.TtsSpoken).resolve(zh))
    }

    @Test
    fun `keyArgs fill a placeholder with another translated text`() {
        val status = StatusText(UiTextKey.TtsError, keyArgs = mapOf("detail" to UiTextKey.ErrTtsNoText))
        assertEquals("✗ No text to speak.", status.resolve(t))
        val zh: (UiTextKey) -> String = { if (it == UiTextKey.TtsError) "✗ {detail}" else "沒有可朗讀的文字。" }
        assertEquals("✗ 沒有可朗讀的文字。", status.resolve(zh))
    }

    @Test
    fun `withDetail uses the key when there is one, else the raw detail`() {
        assertEquals(
            StatusText(UiTextKey.TtsError, keyArgs = mapOf("detail" to UiTextKey.ErrTtsNoText)),
            StatusText.withDetail(UiTextKey.TtsError, "No text to speak.", UiTextKey.ErrTtsNoText),
        )
        assertEquals(
            StatusText(UiTextKey.TtsError, mapOf("detail" to "server said no")),
            StatusText.withDetail(UiTextKey.TtsError, "server said no", null),
        )
    }
}
