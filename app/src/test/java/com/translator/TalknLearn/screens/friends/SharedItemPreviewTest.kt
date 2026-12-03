package com.translator.TalknLearn.screens.friends

import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import org.junit.Assert.assertEquals
import org.junit.Test

class SharedItemPreviewTest {

    private val names = mapOf("en-US" to "English", "ja-JP" to "Japanese")
    private val languageName: (String) -> String = { names[it] ?: it }

    private fun item(type: SharedItemType, content: Map<String, Any>) =
        SharedItem(itemId = "i", type = type, content = content, createdAt = Timestamp(0, 0))

    @Test
    fun `a word preview has its texts and language pair, trimmed`() {
        val preview = sharedItemPreview(
            item(
                SharedItemType.WORD,
                mapOf(
                    "sourceText" to " hello ",
                    "targetText" to "こんにちは",
                    "notes" to "greeting",
                    "sourceLang" to "en-US",
                    "targetLang" to "ja-JP",
                ),
            ),
            languageName,
        )
        assertEquals(SharedItemPreview.Word("hello", "こんにちは", "greeting", "English → Japanese"), preview)
    }

    @Test
    fun `a word with missing or non-text fields gives empty strings`() {
        val preview = sharedItemPreview(item(SharedItemType.WORD, mapOf("sourceText" to 42)), languageName)
        assertEquals(SharedItemPreview.Word("", "", "", ""), preview)
    }

    @Test
    fun `a sheet preview reads the codes from the title and strips Markdown from the text`() {
        val preview = sharedItemPreview(
            item(
                SharedItemType.LEARNING_SHEET,
                mapOf(
                    "title" to "Learning Sheet: en-US → ja-JP",
                    "description" to "# Greetings\n\n- **こんにちは** — hello\n- [link](https://x.y) text\n\n---\n",
                ),
            ),
            languageName,
        )
        assertEquals(SharedItemPreview.Sheet("English → Japanese", "Greetings こんにちは — hello link text"), preview)
    }

    @Test
    fun `a sheet title in another form is shown as it is`() {
        assertEquals("My notes", sheetLanguages("My notes", languageName))
        assertEquals("Sheet: en-US", sheetLanguages("Sheet: en-US", languageName))
        assertEquals("Sheet: → ja-JP", sheetLanguages("Sheet: → ja-JP", languageName))
    }

    @Test
    fun `a language pair needs both codes`() {
        assertEquals("", languagePair("en-US", " ", languageName))
        assertEquals("English → ko-KR", languagePair("en-US", "ko-KR", languageName))
    }

    @Test
    fun `an empty sheet text gives an empty excerpt`() {
        assertEquals("", markdownExcerpt(""))
        assertEquals("", markdownExcerpt("---\n\n"))
    }
}
