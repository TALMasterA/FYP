package com.translator.TalknLearn.screens.review

import com.translator.TalknLearn.model.CustomWord
import com.translator.TalknLearn.screens.wordbank.WordBank
import com.translator.TalknLearn.screens.wordbank.WordBankItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tests for [buildReviewDeck]. */
class ReviewDeckTest {

    private fun bankWord(id: String, original: String, translated: String) = WordBankItem(
        id = id,
        originalWord = original,
        translatedWord = translated,
        pronunciation = "",
        example = "",
        category = "",
        difficulty = "",
    )

    private fun bank(vararg words: WordBankItem) =
        WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja-JP", words = words.toList())

    private fun custom(id: String, original: String, translated: String, source: String, target: String) =
        CustomWord(
            id = id,
            originalWord = original,
            translatedWord = translated,
            sourceLang = source,
            targetLang = target,
        )

    @Test
    fun `word bank words put the target word on the front`() {
        val deck = buildReviewDeck(bank(bankWord("1", "猫", "cat")), emptyList(), "en-US", "ja-JP")
        assertEquals(listOf(ReviewItem(key = "w_1", front = "猫", back = "cat")), deck)
    }

    @Test
    fun `custom words from primary to target are turned around`() {
        val deck = buildReviewDeck(null, listOf(custom("a", "dog", "犬", "en-US", "ja-JP")), "en-US", "ja-JP")
        assertEquals("c_a", deck.single().key)
        assertEquals("犬", deck.single().front)
        assertEquals("dog", deck.single().back)
    }

    @Test
    fun `custom words from target to primary keep their order`() {
        val deck = buildReviewDeck(null, listOf(custom("b", "鳥", "bird", "ja-JP", "en-US")), "en-US", "ja-JP")
        assertEquals("鳥", deck.single().front)
        assertEquals("bird", deck.single().back)
    }

    @Test
    fun `custom words for other pairs are left out`() {
        val words = listOf(custom("c", "chat", "cat", "fr-FR", "en-US"), custom("d", "cat", "고양이", "en-US", "ko-KR"))
        assertTrue(buildReviewDeck(null, words, "en-US", "ja-JP").isEmpty())
    }

    @Test
    fun `blank ids and blank sides are skipped`() {
        val deck = buildReviewDeck(
            bank(bankWord("", "猫", "cat"), bankWord("2", " ", "empty"), bankWord("3", "水", "water")),
            listOf(custom("", "dog", "犬", "en-US", "ja-JP")),
            "en-US",
            "ja-JP",
        )
        assertEquals(listOf("w_3"), deck.map { it.key })
    }

    @Test
    fun `a custom word that repeats a word bank word is kept once`() {
        val deck = buildReviewDeck(
            bank(bankWord("1", "猫", "cat")),
            listOf(custom("x", "cat", "猫", "en-US", "ja-JP")),
            "en-US",
            "ja-JP",
        )
        assertEquals(listOf("w_1"), deck.map { it.key })
    }

    @Test
    fun `no word bank and no custom words gives an empty deck`() {
        assertTrue(buildReviewDeck(null, emptyList(), "en-US", "ja-JP").isEmpty())
    }
}
