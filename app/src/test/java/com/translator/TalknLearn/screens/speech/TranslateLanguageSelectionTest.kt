package com.translator.TalknLearn.screens.speech

import androidx.compose.runtime.mutableStateOf
import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.model.TranslationRecord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The Translate screen's language rules, without Compose UI. */
class TranslateLanguageSelectionTest {

    private fun selection(source: String, target: String, detected: String? = null) =
        TranslateLanguageSelection(mutableStateOf(source), mutableStateOf(target), mutableStateOf(detected))

    @Test
    fun `swap exchanges the pair and clears the detected language`() {
        val languages = selection("en-US", "ja-JP", detected = "en-US")

        assertTrue(languages.swap())

        assertEquals("ja-JP", languages.source)
        assertEquals("en-US", languages.target)
        assertNull(languages.detected)
    }

    @Test
    fun `swap does nothing while the source is auto`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "ja-JP", detected = "en-US")

        assertFalse(languages.swap())

        assertEquals(AUTO_DETECT_LANGUAGE, languages.source)
        assertEquals("ja-JP", languages.target)
        assertEquals("en-US", languages.detected)
    }

    @Test
    fun `choosing a fixed source clears the detected language`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "ja-JP", detected = "en-US")

        languages.selectSource("ko-KR")

        assertEquals("ko-KR", languages.source)
        assertNull(languages.detected)
        assertEquals("ko-KR", languages.knownSource)
    }

    @Test
    fun `editing the text clears a detected language only in auto mode`() {
        val auto = selection(AUTO_DETECT_LANGUAGE, "ja-JP", detected = "en-US")
        auto.onSourceTextEdited()
        assertNull(auto.detected)
        assertNull(auto.knownSource)

        val fixed = selection("en-US", "ja-JP", detected = "en-US")
        fixed.onSourceTextEdited()
        assertEquals("en-US", fixed.detected)
    }

    @Test
    fun `auto-detect candidates leave out the target`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "ja-JP")

        assertEquals(listOf("en-US", "zh-CN", "ko-KR"), languages.autoDetectCandidates)
    }

    @Test
    fun `opening a recent item uses its supported languages`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "zh-HK")
        val record = TranslationRecord(sourceLang = "en-US", targetLang = "xx-XX")

        languages.openRecent(record, supported = listOf("en-US", "zh-HK"))

        assertEquals("en-US", languages.source)
        assertEquals("zh-HK", languages.target)
        assertEquals("en-US", languages.detected)
    }

    @Test
    fun `restore sets both sides`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "zh-HK")

        languages.restore(TranslateLanguages("ja-JP", "en-US"))

        assertEquals("ja-JP", languages.source)
        assertEquals("en-US", languages.target)
    }

    @Test
    fun `a target chosen before DataStore loads survives restore`() {
        val languages = selection(AUTO_DETECT_LANGUAGE, "zh-HK")
        languages.selectTarget("ko-KR")

        languages.restore(TranslateLanguages("ja-JP", "en-US"))

        assertEquals(AUTO_DETECT_LANGUAGE, languages.source)
        assertEquals("ko-KR", languages.target)
    }
}
