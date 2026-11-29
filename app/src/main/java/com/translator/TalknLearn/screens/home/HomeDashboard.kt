package com.translator.TalknLearn.screens.home

import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.user.AuthState

/** How many recent translations the Home dashboard shows. */
internal const val HOME_RECENT_LIMIT = 3

/** Longest preview of a translation on Home, so one long record cannot fill the screen. */
internal const val HOME_PREVIEW_MAX_CHARS = 80

/**
 * What the Home dashboard shows. Built only from data the app already
 * listens to (auth state and the shared history listener), so Home adds no
 * Firestore reads.
 */
data class HomeUiState(
    val authState: AuthState = AuthState.Loading,
    val recentTranslations: List<TranslationRecord> = emptyList(),
) {
    val isLoggedIn: Boolean get() = authState is AuthState.LoggedIn
}

/** Builds the Home state. Guests never see history, even if old records are cached. */
internal fun buildHomeUiState(authState: AuthState, records: List<TranslationRecord>): HomeUiState =
    HomeUiState(
        authState = authState,
        recentTranslations = if (authState is AuthState.LoggedIn) recentTranslations(records) else emptyList(),
    )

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
