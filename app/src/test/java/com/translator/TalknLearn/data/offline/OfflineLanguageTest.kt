package com.translator.TalknLearn.data.offline

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineLanguageTest {

    @Test
    fun `app codes map to their offline language`() {
        assertEquals(OfflineLanguage.ENGLISH, OfflineLanguage.forAppCode("en-US"))
        assertEquals(OfflineLanguage.JAPANESE, OfflineLanguage.forAppCode("ja-JP"))
        assertEquals(OfflineLanguage.CHINESE, OfflineLanguage.forAppCode("zh-HK"))
        assertEquals(OfflineLanguage.CHINESE, OfflineLanguage.forAppCode("zh-TW"))
        assertEquals(OfflineLanguage.CHINESE, OfflineLanguage.forAppCode("zh-CN"))
    }

    @Test
    fun `languages without an offline pack map to null`() {
        assertNull(OfflineLanguage.forAppCode("fr-FR"))
        assertNull(OfflineLanguage.forAppCode("ko-KR"))
        assertNull(OfflineLanguage.forAppCode(""))
    }

    @Test
    fun `ML Kit codes map back`() {
        assertEquals(OfflineLanguage.CHINESE, OfflineLanguage.forMlKitCode("zh"))
        assertNull(OfflineLanguage.forMlKitCode("de"))
    }

    @Test
    fun `every pair needs English because ML Kit translates through it`() {
        assertEquals(
            setOf(OfflineLanguage.JAPANESE, OfflineLanguage.CHINESE, OfflineLanguage.ENGLISH),
            OfflineLanguage.packsFor(OfflineLanguage.JAPANESE, OfflineLanguage.CHINESE),
        )
        assertTrue(OfflineLanguage.ENGLISH.isPivot)
        assertFalse(OfflineLanguage.JAPANESE.isPivot)
    }
}
