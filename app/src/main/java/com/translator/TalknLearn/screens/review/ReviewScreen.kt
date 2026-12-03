package com.translator.TalknLearn.screens.review

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.domain.learning.ReviewGrade
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.EmptyStateView
import com.translator.TalknLearn.ui.components.ErrorStateView
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Flashcard review for one language pair (see [ReviewViewModel]). */
@Composable
fun ReviewScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    onOpenWordBank: () -> Unit,
    viewModel: ReviewViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    StandardScreenScaffold(
        title = "${t(UiTextKey.ReviewTitle)} · ${uiLanguageNameFor(viewModel.targetCode)}",
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
    ) { padding ->
        ReviewContent(
            state = uiState,
            t = t,
            actions = ReviewActions(
                onFlip = viewModel::flip,
                onGrade = viewModel::grade,
                onSpeak = viewModel::speakFront,
                onRetry = viewModel::load,
                onOpenWordBank = onOpenWordBank,
                onDone = onBack,
            ),
            modifier = Modifier.padding(padding),
        )
    }
}

/** The view for the current [ReviewPhase]. */
@Composable
internal fun ReviewContent(
    state: ReviewUiState,
    t: (UiTextKey) -> String,
    actions: ReviewActions,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (state.phase) {
            ReviewPhase.Loading -> CircularProgressIndicator()
            ReviewPhase.Error -> ErrorStateView(
                message = t(UiTextKey.ReviewLoadError),
                retryLabel = t(UiTextKey.ErrorRetryButton),
                onRetry = actions.onRetry,
            )
            ReviewPhase.NoWords -> EmptyStateView(
                icon = Icons.AutoMirrored.Filled.MenuBook,
                title = t(UiTextKey.ReviewEmptyTitle),
                message = t(UiTextKey.ReviewEmptyMessage),
                actionLabel = t(UiTextKey.ReviewOpenWordBank),
                onActionClick = actions.onOpenWordBank,
            )
            ReviewPhase.CaughtUp -> EmptyStateView(
                icon = Icons.Default.CheckCircle,
                title = t(UiTextKey.ReviewCaughtUpTitle),
                message = caughtUpMessage(state.daysUntilNextDue, t),
                actionLabel = t(UiTextKey.ReviewDoneButton),
                onActionClick = actions.onDone,
            )
            ReviewPhase.Finished -> ReviewSummary(state = state, t = t, onDone = actions.onDone)
            ReviewPhase.Reviewing -> ReviewSession(state = state, t = t, actions = actions)
        }
    }
}

private fun caughtUpMessage(days: Long?, t: (UiTextKey) -> String): String =
    if (days == null || days <= 1) {
        t(UiTextKey.ReviewCaughtUpTomorrow)
    } else {
        t(UiTextKey.ReviewCaughtUpTemplate).replace("{days}", days.toString())
    }

@Composable
private fun ReviewSession(state: ReviewUiState, t: (UiTextKey) -> String, actions: ReviewActions) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall)) {
            Text(
                t(UiTextKey.ReviewProgressTemplate)
                    .replace("{current}", (state.done + 1).coerceAtMost(state.total).toString())
                    .replace("{total}", state.total.toString()),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            LinearProgressIndicator(
                progress = { if (state.total == 0) 0f else state.done.toFloat() / state.total },
                modifier = Modifier.fillMaxWidth(),
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
        }
        ReviewFlashcard(
            state = state,
            t = t,
            onFlip = actions.onFlip,
            onSpeak = actions.onSpeak,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        )
        if (state.isFlipped) {
            GradeButtons(state = state, t = t, onGrade = actions.onGrade)
        } else {
            Button(
                onClick = actions.onFlip,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
            ) {
                Text(t(UiTextKey.ReviewShowAnswer))
            }
        }
    }
}

/** Four buttons share one row, so they use less side padding than the default. */
private val GradeButtonPadding = PaddingValues(horizontal = AppSpacing.extraSmall, vertical = AppSpacing.small)

internal fun gradeLabelKey(grade: ReviewGrade): UiTextKey = when (grade) {
    ReviewGrade.Again -> UiTextKey.ReviewGradeAgain
    ReviewGrade.Hard -> UiTextKey.ReviewGradeHard
    ReviewGrade.Good -> UiTextKey.ReviewGradeGood
    ReviewGrade.Easy -> UiTextKey.ReviewGradeEasy
}

/** Again / Hard / Good / Easy, each with the time until the card comes back. */
@Composable
private fun GradeButtons(state: ReviewUiState, t: (UiTextKey) -> String, onGrade: (ReviewGrade) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        Text(
            t(UiTextKey.ReviewGradePrompt),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { liveRegion = LiveRegionMode.Polite },
        )
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            ReviewGrade.entries.forEach { grade ->
                val days = state.nextIntervals[grade] ?: 1
                val content: @Composable () -> Unit = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(t(gradeLabelKey(grade)), maxLines = 1)
                        Text(
                            t(UiTextKey.ReviewIntervalDaysTemplate).replace("{days}", days.toString()),
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                        )
                    }
                }
                val buttonModifier = Modifier
                    .weight(1f)
                    .heightIn(min = 56.dp)
                if (grade == ReviewGrade.Good) {
                    Button(
                        onClick = { onGrade(grade) },
                        modifier = buttonModifier,
                        contentPadding = GradeButtonPadding,
                    ) { content() }
                } else {
                    FilledTonalButton(
                        onClick = { onGrade(grade) },
                        modifier = buttonModifier,
                        contentPadding = GradeButtonPadding,
                    ) { content() }
                }
            }
        }
    }
}
