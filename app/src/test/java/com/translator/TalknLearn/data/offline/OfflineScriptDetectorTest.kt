package com.translator.TalknLearn.data.offline

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class OfflineScriptDetectorTest {

    @Test
    fun `kana means Japanese, even with kanji`() {
        assertEquals(OfflineLanguage.JAPANESE, OfflineScriptDetector.detect("駅はどこですか"))
        assertEquals(OfflineLanguage.JAPANESE, OfflineScriptDetector.detect("コーヒー"))
    }

    @Test
    fun `Han characters without kana mean Chinese`() {
        assertEquals(OfflineLanguage.CHINESE, OfflineScriptDetector.detect("車站在哪裡？"))
        assertEquals(OfflineLanguage.CHINESE, OfflineScriptDetector.detect("我想去 MTR 站"))
    }

    @Test
    fun `Latin letters mean English`() {
        assertEquals(OfflineLanguage.ENGLISH, OfflineScriptDetector.detect("Where is the station?"))
    }

    @Test
    fun `other scripts and no letters give null`() {
        assertNull(OfflineScriptDetector.detect("안녕하세요"))
        assertNull(OfflineScriptDetector.detect("123 !?"))
        assertNull(OfflineScriptDetector.detect(""))
    }
}
