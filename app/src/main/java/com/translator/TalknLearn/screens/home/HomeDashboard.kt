package com.translator.TalknLearn.screens.home

import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.user.AuthState
import java.time.LocalDate

/** How many recent translations the Home dashboard shows. */
internal const val HOME_RECENT_LIMIT = 3

/** Longest preview of a translation on Home, so one long record cannot fill the screen. */
internal const val HOME_PREVIEW_MAX_CHARS = 80

/**
 * What the Home dashboard shows: the auth state, the latest translations
 * and, once the progress document has loaded, the streak and daily goal.
 */
data class HomeUiState(
    val authState: AuthState = AuthState.Loading,
    val recentTranslations: List<TranslationRecord> = emptyList(),
    /** Null for guests and while the progress loads, so Home never shows a wrong streak. */
    val summary: LearningSummary? = null,
) {
    val isLoggedIn: Boolean get() = authState is AuthState.LoggedIn
}

/** Builds the Home state. Guests never see history or progress, even if old records are cached. */
internal fun buildHomeUiState(
    authState: AuthState,
    records: List<TranslationRecord>,
    progress: LearningProgress? = null,
    today: Long = LocalDate.now().toEpochDay(),
): HomeUiState {
    val loggedIn = authState is AuthState.LoggedIn
    return HomeUiState(
        authState = authState,
        recentTranslations = if (loggedIn) recentTranslations(records) else emptyList(),
        summary = if (loggedIn && progress != null) {
            LearningStreak.summarize(progress, translationDays(records), today)
        } else {
            null
        },
    )
}

/** The local day of each loaded translation, for the streak and the daily goal. */
internal fun translationDays(records: List<TranslationRecord>): List<Long> =
    records.map { LearningStreak.epochDayOf(it.timestamp.toDate().time) }

/** The newest [limit] records that have both a source and a translation. */
internal fun recentTranslations(
    records: List<TranslationRecord>,
    limit: Int = HOME_RECENT_LIMIT,
): List<TranslationRecord> =
    records
        .filter { it.sourceText.isNotBlank() && it.targetText.isNotBlank() }
        .sortedByDescending { it.timestamp }
        .take(limit)

/** The name in the greeting: the username, else the part of the email before '@'. */
internal fun homeDisplayName(username: String?, email: String?): String? = when {
    !username.isNullOrBlank() -> username
    else -> email?.substringBefore('@')?.takeIf { it.isNotBlank() }
}

/** One line of a translation for Home, cut at [maxChars] with an ellipsis. */
internal fun homePreview(text: String, maxChars: Int = HOME_PREVIEW_MAX_CHARS): String {
    val oneLine = text.trim().replace(Regex("\\s+"), " ")
    return if (oneLine.length <= maxChars) oneLine else oneLine.take(maxChars).trimEnd() + "…"
}
