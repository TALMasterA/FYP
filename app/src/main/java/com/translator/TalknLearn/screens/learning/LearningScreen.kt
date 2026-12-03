package com.translator.TalknLearn.screens.learning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.ConfirmationDialog
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.UiConstants
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.EmptyStates
import com.translator.TalknLearn.ui.components.LearningSheetSkeleton
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing
import kotlinx.coroutines.delay

/** How long the pull-to-refresh spinner shows; the counts update from the live listener. */
private const val REFRESH_SPINNER_MS = 500L

/**
 * The Learn hub: one card per language with its translation count, the
 * reason Generate is on or off, and one main action (see [learnCardState]).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    onOpenSheet: (primaryCode: String, targetCode: String) -> Unit,
    viewModel: LearningViewModel = hiltViewModel(),
    onOpenWordBank: (() -> Unit)? = null,
    onReview: (primaryCode: String, targetCode: String) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    var pendingGenerateLang by remember { mutableStateOf<String?>(null) }
    var showScreenInfo by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(uiState.error) {
        if (uiState.error != null) {
            // Show the error card even when the user has scrolled down, then hide it.
            listState.animateScrollToItem(0)
            delay(UiConstants.ERROR_AUTO_DISMISS_MS)
            viewModel.clearError()
        }
    }
    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            delay(REFRESH_SPINNER_MS)
            isRefreshing = false
        }
    }

    pendingGenerateLang?.let { code ->
        ConfirmationDialog(
            title = t(UiTextKey.DialogGenerateOverwriteTitle),
            message = t(UiTextKey.DialogGenerateOverwriteMessageTemplate)
                .replace("{speclanguage}", uiLanguageNameFor(code)),
            confirmText = t(UiTextKey.ActionConfirm),
            cancelText = t(UiTextKey.ActionCancel),
            onConfirm = {
                pendingGenerateLang = null
                viewModel.generateFor(code)
            },
            onDismiss = { pendingGenerateLang = null }
        )
    }
    if (showScreenInfo) {
        LearnInfoDialog(t = t, onDismiss = { showScreenInfo = false })
    }

    StandardScreenScaffold(
        title = t(UiTextKey.LearningTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        hasBottomNav = true,
        actions = {
            LearnTopBarActions(
                t = t,
                onOpenWordBank = onOpenWordBank,
                onRefresh = viewModel::refreshLanguageCounts,
                onInfo = { showScreenInfo = true },
            )
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = {
                isRefreshing = true
                viewModel.refreshLanguageCounts()
            },
            modifier = Modifier.padding(padding),
        ) {
            LearnHubList(uiState = uiState, listState = listState, t = t) { card ->
                LearnLanguageCard(
                    card = card,
                    languageName = uiLanguageNameFor(card.languageCode),
                    t = t,
                    onGenerate = { pendingGenerateLang = card.languageCode },
                    onCancel = viewModel::cancelGenerate,
                    onOpenSheet = { onOpenSheet(uiState.primaryLanguageCode, card.languageCode) },
                    onReview = { onReview(uiState.primaryLanguageCode, card.languageCode) },
                )
            }
        }
    }
}

/** Skeletons while loading, an empty state, an error card, then one card per language. */
@Composable
internal fun LearnHubList(
    uiState: LearningUiState,
    t: (UiTextKey) -> String,
    listState: LazyListState = rememberLazyListState(),
    cardContent: @Composable (LearnCardState) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        contentPadding = PaddingValues(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        if (uiState.isLoading) {
            items(SKELETON_COUNT, key = { "skeleton_$it" }) { LearningSheetSkeleton() }
        }
        if (!uiState.isLoading && uiState.clusters.isEmpty() && uiState.error == null) {
            item {
                EmptyStates.NoLearningSheets(
                    t = t,
                    message = t(UiTextKey.LearningEmptyMessage),
                    modifier = Modifier.fillParentMaxSize()
                )
            }
        }
        uiState.error?.let { error ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    shape = RoundedCornerShape(AppCorners.medium),
                ) {
                    Text(
                        text = t(UiTextKey.LearningErrorTemplate).format(error.resolve(t)),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(AppSpacing.large)
                    )
                }
            }
        }
        items(uiState.clusters, key = { it.languageCode }) { cluster ->
            cardContent(learnCardState(cluster, uiState))
        }
    }
}

private const val SKELETON_COUNT = 3

@Composable
private fun LearnTopBarActions(
    t: (UiTextKey) -> String,
    onOpenWordBank: (() -> Unit)?,
    onRefresh: () -> Unit,
    onInfo: () -> Unit,
) {
    if (onOpenWordBank != null) {
        IconButton(onClick = onOpenWordBank) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                contentDescription = t(UiTextKey.WordBankTitle),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
    IconButton(onClick = onRefresh) {
        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = t(UiTextKey.ErrorRetryButton),
            tint = MaterialTheme.colorScheme.primary
        )
    }
    IconButton(onClick = onInfo) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = t(UiTextKey.LearningInfoTitle),
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun LearnInfoDialog(t: (UiTextKey) -> String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.LearningInfoTitle)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
            ) {
                Text(t(UiTextKey.LearningInfoMessage))
                Text(
                    t(UiTextKey.LearningHintCount),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    t(UiTextKey.LearningRegenInfoMessage),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text(t(UiTextKey.LearningInfoGotItButton)) }
        }
    )
}
