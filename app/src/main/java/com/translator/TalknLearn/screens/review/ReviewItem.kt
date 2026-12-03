package com.translator.TalknLearn.screens.review

import com.translator.TalknLearn.model.CustomWord
import com.translator.TalknLearn.screens.wordbank.WordBank

/**
 * One flashcard. [front] is in the language being learned (the target
 * language); [back] is its meaning in the primary language.
 *
 * [key] is stable across sessions: `w_{id}` for a word bank word and
 * `c_{id}` for a custom word, so the saved review state stays attached
 * to the same word.
 */
data class ReviewItem(
    val key: String,
    val front: String,
    val back: String,
    val pronunciation: String = "",
    val example: String = "",
)

internal const val WORD_BANK_KEY_PREFIX = "w_"
internal const val CUSTOM_WORD_KEY_PREFIX = "c_"

/**
 * Builds the deck for [primary] → [target] from the word bank and the
 * user's custom words. Custom words are kept in either direction and turned
 * so the target-language side is on the front. Words with a blank id or
 * a blank side are skipped, and repeated fronts are kept only once.
 */
fun buildReviewDeck(
    wordBank: WordBank?,
    customWords: List<CustomWord>,
    primary: String,
    target: String,
): List<ReviewItem> {
    val fromBank = wordBank?.words.orEmpty().mapNotNull { word ->
        if (word.id.isBlank()) return@mapNotNull null
        ReviewItem(
            key = WORD_BANK_KEY_PREFIX + word.id,
            front = word.originalWord.trim(),
            back = word.translatedWord.trim(),
            pronunciation = word.pronunciation.trim(),
            example = word.example.trim(),
        )
    }
    val fromCustom = customWords.mapNotNull { word ->
        val (front, back) = when {
            word.sourceLang == primary && word.targetLang == target -> word.translatedWord to word.originalWord
            word.sourceLang == target && word.targetLang == primary -> word.originalWord to word.translatedWord
            else -> return@mapNotNull null
        }
        if (word.id.isBlank()) return@mapNotNull null
        ReviewItem(
            key = CUSTOM_WORD_KEY_PREFIX + word.id,
            front = front.trim(),
            back = back.trim(),
            pronunciation = word.pronunciation.trim(),
            example = word.example.trim(),
        )
    }
    return (fromBank + fromCustom)
        .filter { it.front.isNotEmpty() && it.back.isNotEmpty() }
        .distinctBy { it.front.lowercase() }
}
