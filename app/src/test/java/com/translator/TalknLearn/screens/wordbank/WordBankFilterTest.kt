package com.translator.TalknLearn.screens.wordbank

import com.translator.TalknLearn.model.ui.UiTextKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WordBankFilterTest {

    private val words = listOf(
        word("1", "hello", "hola", "phrase", "beginner", example = "Hola, amigo"),
        word("2", "train", "tren", "Noun", "Beginner"),
        word("3", "to book", "reservar", "verb", "intermediate"),
        word("4", "however", "sin embargo", "noun ", "advanced"),
        word("5", "slang", "jerga", "", "expert"),
    )

    private fun word(
        id: String,
        original: String,
        translated: String,
        category: String,
        difficulty: String,
        example: String = "",
    ) = WordBankItem(
        id = id,
        originalWord = original,
        translatedWord = translated,
        example = example,
        category = category,
        difficulty = difficulty,
    )

    /** A generate state with the usual counts; each test changes only what it checks. */
    private fun generateState(
        hasWordBank: Boolean = true,
        isGenerating: Boolean = false,
        canRegenerate: Boolean = false,
        newRecordCount: Int = 0,
        error: String? = null,
    ) = wordBankGenerateState(
        hasWordBank = hasWordBank,
        isGenerating = isGenerating,
        canRegenerate = canRegenerate,
        newRecordCount = newRecordCount,
        currentHistoryCount = 60,
        minRecords = 20,
        error = error,
    )

    @Test
    fun `an empty filter is not active and keeps every word in order`() {
        val filter = WordBankFilter()
        assertFalse(filter.isActive)
        assertEquals(words, filterWords(words, filter))
    }

    @Test
    fun `keyword matches the word, the translation or the example, ignoring case and spaces`() {
        assertEquals(listOf("1"), filterWords(words, WordBankFilter(keyword = "  AMIGO ")).map { it.id })
        assertEquals(listOf("3"), filterWords(words, WordBankFilter(keyword = "reserv")).map { it.id })
        assertEquals(listOf("2"), filterWords(words, WordBankFilter(keyword = "TRAIN")).map { it.id })
    }

    @Test
    fun `a blank keyword hides nothing`() {
        assertEquals(words.size, filterWords(words, WordBankFilter(keyword = "   ")).size)
    }

    @Test
    fun `difficulty and category ignore case and surrounding spaces`() {
        assertEquals(listOf("1", "2"), filterWords(words, WordBankFilter(difficulty = "beginner")).map { it.id })
        assertEquals(listOf("2", "4"), filterWords(words, WordBankFilter(category = "noun")).map { it.id })
    }

    @Test
    fun `all parts of the filter must match together`() {
        val filter = WordBankFilter(keyword = "tr", category = "noun", difficulty = "beginner")
        assertTrue(filter.isActive)
        assertEquals(listOf("2"), filterWords(words, filter).map { it.id })
        assertTrue(filterWords(words, filter.copy(difficulty = "advanced")).isEmpty())
    }

    @Test
    fun `categories are trimmed, without blanks or case duplicates, sorted A to Z`() {
        assertEquals(listOf("Noun", "phrase", "verb"), wordCategories(words))
    }

    @Test
    fun `difficulties list known levels from easy to hard, then others`() {
        assertEquals(listOf("beginner", "intermediate", "advanced", "expert"), wordDifficulties(words))
        val custom = listOf("z-custom", "advanced", "a-custom").map { WordBankItem(difficulty = it) }
        assertEquals(listOf("advanced", "a-custom", "z-custom"), wordDifficulties(custom))
    }

    @Test
    fun `known levels have translated labels and others keep their text`() {
        assertEquals(UiTextKey.WordBankLevelBeginner, difficultyLabelKey(" Beginner "))
        assertEquals(UiTextKey.WordBankLevelIntermediate, difficultyLabelKey("intermediate"))
        assertEquals(UiTextKey.WordBankLevelAdvanced, difficultyLabelKey("ADVANCED"))
        assertNull(difficultyLabelKey("expert"))
        val t: (UiTextKey) -> String = { "[${it.name}]" }
        assertEquals("[WordBankLevelBeginner]", difficultyLabel("beginner", t))
        assertEquals("Expert", difficultyLabel("expert", t))
    }

    @Test
    fun `the first word bank can always be generated, with no needed count`() {
        val state = generateState(hasWordBank = false)
        assertTrue(state.isFirstGeneration)
        assertTrue(state.enabled)
        assertEquals(0, state.recordsNeeded)
    }

    @Test
    fun `refresh is off with the number still needed and the progress`() {
        val state = generateState(newRecordCount = 5)
        assertFalse(state.isFirstGeneration)
        assertFalse(state.enabled)
        assertEquals(15, state.recordsNeeded)
        assertEquals(0.25f, state.progress, 0.0001f)
    }

    @Test
    fun `refresh is on when enough new records, and off while generating`() {
        val ready = generateState(canRegenerate = true, newRecordCount = 25, error = "x")
        assertTrue(ready.enabled)
        assertEquals(0, ready.recordsNeeded)
        assertEquals(1f, ready.progress, 0.0001f)
        assertEquals("x", ready.error)
        assertFalse(generateState(isGenerating = true, canRegenerate = true, newRecordCount = 25).enabled)
    }
}
