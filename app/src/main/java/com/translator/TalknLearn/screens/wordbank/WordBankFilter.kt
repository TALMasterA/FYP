package com.translator.TalknLearn.screens.wordbank

import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import com.translator.TalknLearn.model.ui.UiTextKey

/**
 * The word bank filter: a search keyword plus one category and one
 * difficulty. A blank value means "any". Pure, so the rules are unit-tested.
 */
internal data class WordBankFilter(
    val keyword: String = "",
    val category: String = "",
    val difficulty: String = "",
) {
    /** True when any part of the filter hides words. */
    val isActive: Boolean
        get() = keyword.isNotBlank() || category.isNotBlank() || difficulty.isNotBlank()

    /** The keyword matches the word, its translation or the example; category and difficulty ignore case. */
    fun matches(word: WordBankItem): Boolean {
        val query = keyword.trim()
        val keywordMatch = query.isEmpty() ||
            word.originalWord.contains(query, ignoreCase = true) ||
            word.translatedWord.contains(query, ignoreCase = true) ||
            word.example.contains(query, ignoreCase = true)
        val categoryMatch = category.isBlank() || word.category.trim().equals(category, ignoreCase = true)
        val difficultyMatch = difficulty.isBlank() || word.difficulty.trim().equals(difficulty, ignoreCase = true)
        return keywordMatch && categoryMatch && difficultyMatch
    }

    companion object {
        /** Keeps the filter across rotation and process death. */
        val Saver: Saver<WordBankFilter, Any> = listSaver(
            save = { listOf(it.keyword, it.category, it.difficulty) },
            restore = { WordBankFilter(keyword = it[0], category = it[1], difficulty = it[2]) },
        )
    }
}

/** The words that pass [filter], in their original order. */
internal fun filterWords(words: List<WordBankItem>, filter: WordBankFilter): List<WordBankItem> =
    if (filter.isActive) words.filter(filter::matches) else words

/** The categories used in [words]: trimmed, without blanks or case duplicates, sorted A to Z. */
internal fun wordCategories(words: List<WordBankItem>): List<String> =
    words.map { it.category.trim() }
        .filter { it.isNotEmpty() }
        .distinctBy { it.lowercase() }
        .sortedBy { it.lowercase() }

/** The difficulties used in [words]: the known levels from easy to hard first, then any others A to Z. */
internal fun wordDifficulties(words: List<WordBankItem>): List<String> =
    words.map { it.difficulty.trim() }
        .filter { it.isNotEmpty() }
        .distinctBy { it.lowercase() }
        .sortedWith(
            compareBy<String> { level ->
                KNOWN_LEVELS.indexOf(level.lowercase()).takeIf { it >= 0 } ?: KNOWN_LEVELS.size
            }.thenBy { it.lowercase() },
        )

/** The translated label key for a known level, or null for any other value. */
internal fun difficultyLabelKey(difficulty: String): UiTextKey? = when (difficulty.trim().lowercase()) {
    "beginner" -> UiTextKey.WordBankLevelBeginner
    "intermediate" -> UiTextKey.WordBankLevelIntermediate
    "advanced" -> UiTextKey.WordBankLevelAdvanced
    else -> null
}

/** The label to show for a level: translated when known, otherwise the stored text with a capital first letter. */
internal fun difficultyLabel(difficulty: String, t: (UiTextKey) -> String): String =
    difficultyLabelKey(difficulty)?.let(t) ?: difficulty.trim().replaceFirstChar { it.uppercase() }

/** The levels the generation prompt asks for, from easy to hard. */
private val KNOWN_LEVELS = listOf("beginner", "intermediate", "advanced")

/**
 * What the word bank header shows for Generate.
 * [recordsNeeded] is above 0 only when Generate is off for lack of new translations.
 */
internal data class WordBankGenerateState(
    val isGenerating: Boolean = false,
    val isFirstGeneration: Boolean = true,
    val enabled: Boolean = true,
    val recordsNeeded: Int = 0,
    val progress: Float = 0f,
    val error: String? = null,
)

/**
 * The single Generate rule for the header. The first word bank can always be
 * made; after that, [canRegenerate] decides, and the progress counts the
 * translations added since the last generation.
 */
internal fun wordBankGenerateState(
    hasWordBank: Boolean,
    isGenerating: Boolean,
    canRegenerate: Boolean,
    newRecordCount: Int,
    currentHistoryCount: Int,
    minRecords: Int,
    error: String? = null,
): WordBankGenerateState {
    val isFirst = !hasWordBank
    val enabled = !isGenerating && (isFirst || canRegenerate)
    val toward = if (isFirst) currentHistoryCount else newRecordCount
    val needed = if (isFirst || canRegenerate) 0 else (minRecords - toward).coerceAtLeast(0)
    val progress = if (minRecords > 0) (toward.toFloat() / minRecords).coerceIn(0f, 1f) else 1f
    return WordBankGenerateState(
        isGenerating = isGenerating,
        isFirstGeneration = isFirst,
        enabled = enabled,
        recordsNeeded = needed,
        progress = progress,
        error = error,
    )
}
