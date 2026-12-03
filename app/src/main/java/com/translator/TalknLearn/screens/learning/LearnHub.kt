package com.translator.TalknLearn.screens.learning

import com.translator.TalknLearn.domain.learning.GenerationEligibility

/** Why a language card on the Learn hub looks the way it does. */
enum class LearnCardStatus {
    /** The saved-sheet data for this language is still loading. */
    Loading,

    /** A sheet for this language is being generated now. */
    Generating,

    /** A sheet for another language is being generated, so this one must wait. */
    WaitingForOther,

    /** More translations are needed before a (new) sheet can be generated. */
    NeedMoreRecords,

    /** Generate (or Regenerate) can be tapped. */
    Ready,
}

/** Everything one Learn hub card shows, worked out from [LearningUiState]. */
data class LearnCardState(
    val languageCode: String,
    val count: Int,
    val hasSheet: Boolean,
    val status: LearnCardStatus,
    /** Translations still needed; only meaningful for [LearnCardStatus.NeedMoreRecords]. */
    val recordsNeeded: Int,
    /** Progress toward the next sheet, from 0 to 1. */
    val progress: Float,
) {
    val canGenerate: Boolean get() = status == LearnCardStatus.Ready
    val canOpenSheet: Boolean get() = hasSheet && status != LearnCardStatus.Loading
}

/**
 * True when there are enough new translations since the last sheet: always
 * for the first sheet, otherwise the count must be higher and pass the
 * minimum-new-records rule (which also blocks a count that went down).
 */
internal fun hasEnoughNewRecords(countNow: Int, savedCount: Int?): Boolean {
    if (savedCount == null) return true
    return countNow > savedCount && GenerationEligibility.canRegenerateLearningSheet(countNow, savedCount)
}

/** Translations still needed before the next sheet; 0 for the first sheet. */
internal fun recordsNeededFor(countNow: Int, savedCount: Int?): Int = savedCount?.let {
    (it + GenerationEligibility.MIN_RECORDS_FOR_LEARNING_SHEET - countNow).coerceAtLeast(0)
} ?: 0

/** The card for [cluster]. Uses the same rules as the sheet screen's Regenerate button. */
fun learnCardState(cluster: LanguageClusterUi, uiState: LearningUiState): LearnCardState {
    val code = cluster.languageCode
    val savedCount = uiState.sheetCountByLanguage[code]
    val metaReady = !uiState.isSheetMetaLoading && uiState.sheetExistsByLanguage.containsKey(code)
    val threshold = GenerationEligibility.MIN_RECORDS_FOR_LEARNING_SHEET
    val needed = if (cluster.count <= 0) threshold else recordsNeededFor(cluster.count, savedCount)
    val status = when {
        !metaReady -> LearnCardStatus.Loading
        uiState.generatingLanguageCode == code -> LearnCardStatus.Generating
        uiState.generatingLanguageCode != null -> LearnCardStatus.WaitingForOther
        cluster.count > 0 && hasEnoughNewRecords(cluster.count, savedCount) -> LearnCardStatus.Ready
        else -> LearnCardStatus.NeedMoreRecords
    }
    return LearnCardState(
        languageCode = code,
        count = cluster.count,
        hasSheet = uiState.sheetExistsByLanguage[code] == true,
        status = status,
        recordsNeeded = needed,
        progress = ((threshold - needed).toFloat() / threshold).coerceIn(0f, 1f),
    )
}
