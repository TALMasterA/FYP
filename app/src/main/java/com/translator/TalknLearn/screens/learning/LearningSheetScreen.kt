package com.translator.TalknLearn.screens.learning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.domain.learning.GenerationEligibility
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AiModelAttribution
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.FriendSelectorDialog
import com.translator.TalknLearn.ui.components.MarkdownText
import com.translator.TalknLearn.ui.theme.AppSpacing

internal fun resolveDisplayedSavedCount(
    latestSheetCount: Int?,
    loadedSheetCount: Int?
): Int? = latestSheetCount ?: loadedSheetCount

/** The regenerate rules for one sheet, worked out from both view models. */
internal data class SheetRegenState(
    val countNow: Int,
    val savedCount: Int?,
    val isGeneratingThis: Boolean,
    val isAnyGenerationOngoing: Boolean,
    val regenEnabled: Boolean,
    /** Ready except for "not enough new records": tapping explains how many are needed. */
    val regenBlockedByRecords: Boolean,
) {
    val recordsNeeded: Int
        get() = savedCount?.let {
            (it + GenerationEligibility.MIN_RECORDS_FOR_LEARNING_SHEET - countNow).coerceAtLeast(0)
        } ?: 0
}

internal fun sheetRegenState(
    learningUiState: LearningUiState,
    sheetUiState: LearningSheetUiState,
    targetCode: String,
): SheetRegenState {
    val isAnyGenerationOngoing = learningUiState.generatingLanguageCode != null ||
        learningUiState.generatingQuizLanguageCode != null
    // Same count source as the Learn screen, so both show the same number.
    val countNow = learningUiState.clusters.firstOrNull { it.languageCode == targetCode }?.count ?: 0
    // Prefer the in-memory metadata so the count updates right after generation.
    val savedCount = resolveDisplayedSavedCount(
        learningUiState.sheetCountByLanguage[targetCode],
        sheetUiState.historyCountAtGenerate,
    )
    val metaReady = !learningUiState.isSheetMetaLoading &&
        learningUiState.sheetExistsByLanguage.containsKey(targetCode)
    val ready = metaReady && !sheetUiState.isLoading && !isAnyGenerationOngoing && countNow > 0
    val regenEnabled = ready && hasEnoughNewRecords(countNow, savedCount)
    return SheetRegenState(
        countNow = countNow,
        savedCount = savedCount,
        isGeneratingThis = learningUiState.generatingLanguageCode == targetCode,
        isAnyGenerationOngoing = isAnyGenerationOngoing,
        regenEnabled = regenEnabled,
        regenBlockedByRecords = ready && !regenEnabled,
    )
}

/**
 * True when there are enough new translations since the last sheet: always
 * for the first sheet, otherwise the count must be higher and pass the
 * minimum-new-records rule.
 */
private fun hasEnoughNewRecords(countNow: Int, savedCount: Int?): Boolean {
    if (savedCount == null) return true
    return countNow > savedCount && GenerationEligibility.canRegenerateLearningSheet(countNow, savedCount)
}

/**
 * The AI learning sheet for one language, shown as formatted Markdown, with
 * a "Start quiz" button that stays at the bottom while the sheet scrolls.
 */
@Composable
fun LearningSheetScreen(
    appLanguageState: AppLanguageState,
    primaryCode: String,
    targetCode: String,
    onBack: () -> Unit,
    learningViewModel: LearningViewModel,
    onOpenQuiz: () -> Unit,
    viewModel: LearningSheetViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val learningUiState by learningViewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    val targetName = uiLanguageNameFor(targetCode)
    val regen = sheetRegenState(learningUiState, uiState, targetCode)

    var showConfirm by remember { mutableStateOf(false) }
    var showRegenBlockedAlert by remember { mutableStateOf(false) }
    var showRegenInfo by remember { mutableStateOf(false) }

    // Reload when the language pair changes or a generation finishes (the
    // saved count moves). One effect, so the first composition reads once.
    LaunchedEffect(primaryCode, targetCode, learningUiState.sheetCountByLanguage[targetCode]) {
        viewModel.loadSheet()
    }

    SheetShareEffects(uiState = uiState, viewModel = viewModel, t = t)
    if (showConfirm) {
        ConfirmationDialog(
            title = t(UiTextKey.DialogGenerateOverwriteTitle),
            message = t(UiTextKey.DialogGenerateOverwriteMessageTemplate).replace("{speclanguage}", targetName),
            confirmText = t(UiTextKey.ActionConfirm),
            cancelText = t(UiTextKey.ActionCancel),
            onConfirm = {
                showConfirm = false
                learningViewModel.generateFor(targetCode)
            },
            onDismiss = { showConfirm = false }
        )
    }
    if (showRegenBlockedAlert) {
        InfoDialog(
            title = t(UiTextKey.LearningRegenBlockedTitle),
            body = t(UiTextKey.LearningRegenBlockedMessage).replace("{needed}", regen.recordsNeeded.toString()),
            confirmText = t(UiTextKey.ActionConfirm),
            onDismiss = { showRegenBlockedAlert = false },
        )
    }
    if (showRegenInfo) {
        InfoDialog(
            title = t(UiTextKey.LearningSheetWhatIsThisTitle),
            body = t(UiTextKey.LearningSheetWhatIsThisDesc),
            subtitle = t(UiTextKey.LearningRegenInfoTitle),
            subtitleBody = t(UiTextKey.LearningRegenInfoMessage),
            confirmText = t(UiTextKey.ActionConfirm),
            onDismiss = { showRegenInfo = false },
        )
    }

    StandardScreenScaffold(
        title = t(UiTextKey.LearningSheetTitleTemplate).replace("{speclanguage}", targetName),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            SheetTopBarActions(
                canShare = !uiState.content.isNullOrBlank(),
                t = t,
                onInfo = { showRegenInfo = true },
                onShare = viewModel::showShareDialog,
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            LearningSheetBody(
                uiState = uiState,
                regen = regen,
                primaryName = uiLanguageNameFor(primaryCode),
                t = t,
                onRegenerate = {
                    when {
                        regen.regenEnabled -> showConfirm = true
                        regen.regenBlockedByRecords -> showRegenBlockedAlert = true
                    }
                },
                onCancelGenerate = { learningViewModel.cancelGenerate() },
                onOpenQuiz = onOpenQuiz,
            )
        }
    }
}

/** Share feedback goes to the app-wide snackbar host; the friend picker shows on demand. */
@Composable
private fun SheetShareEffects(
    uiState: LearningSheetUiState,
    viewModel: LearningSheetViewModel,
    t: (UiTextKey) -> String,
) {
    AppSnackbarEffect(uiState.shareSuccessKey?.let(t)) { viewModel.clearShareMessages() }
    AppSnackbarEffect(uiState.shareError?.resolve(t), isError = true) { viewModel.clearShareMessages() }
    if (uiState.showShareDialog) {
        FriendSelectorDialog(
            friends = uiState.friends,
            isLoading = uiState.isSharing,
            t = t,
            onFriendSelected = { friendId -> viewModel.shareSheet(friendId) },
            onSaveToSelf = { viewModel.saveSheetToSelf() },
            onDismiss = { viewModel.dismissShareDialog() }
        )
    }
}

@Composable
private fun SheetTopBarActions(
    canShare: Boolean,
    t: (UiTextKey) -> String,
    onInfo: () -> Unit,
    onShare: () -> Unit,
) {
    IconButton(onClick = onInfo) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = t(UiTextKey.LearningRegenInfoTitle),
            tint = MaterialTheme.colorScheme.primary
        )
    }
    if (canShare) {
        IconButton(onClick = onShare) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = t(UiTextKey.ShareMaterialButton),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/** The scrolling sheet plus the sticky "Start quiz" bar. Stateless, so screenshot tests can show it. */
@Composable
internal fun LearningSheetBody(
    uiState: LearningSheetUiState,
    regen: SheetRegenState,
    primaryName: String,
    t: (UiTextKey) -> String,
    onRegenerate: () -> Unit,
    onCancelGenerate: () -> Unit,
    onOpenQuiz: () -> Unit,
) {
    val content = uiState.content
    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            Text(
                text = t(UiTextKey.LearningSheetPrimaryTemplate).replace("{speclanguage}", primaryName),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = t(UiTextKey.LearningSheetHistoryCountTemplate)
                    .replace("{nowCount}", regen.countNow.toString())
                    .replace("{savedCount}", regen.savedCount?.toString() ?: "-"),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            uiState.error?.let { err ->
                Text(t(UiTextKey.LearningErrorTemplate).format(err.resolve(t)), color = MaterialTheme.colorScheme.error)
            }
            RegenControls(regen = regen, t = t, onRegenerate = onRegenerate, onCancelGenerate = onCancelGenerate)
            uiState.quizError?.let { err ->
                Text(err.resolve(t), color = MaterialTheme.colorScheme.error)
            }
            HorizontalDivider()
            if (content.isNullOrBlank()) {
                Text(t(UiTextKey.LearningSheetNoContent))
            } else {
                AiModelAttribution(uiState.generatedModel)
                MarkdownText(markdown = content, modifier = Modifier.fillMaxWidth())
            }
        }
        StartQuizBar(
            enabled = !content.isNullOrBlank() && !uiState.isLoading,
            label = t(UiTextKey.LearningSheetStartQuiz),
            onClick = onOpenQuiz,
        )
    }
}

@Composable
private fun RegenControls(
    regen: SheetRegenState,
    t: (UiTextKey) -> String,
    onRegenerate: () -> Unit,
    onCancelGenerate: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)
    ) {
        OutlinedButton(
            onClick = onRegenerate,
            enabled = regen.regenEnabled || regen.regenBlockedByRecords,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                when {
                    regen.isGeneratingThis -> t(UiTextKey.LearningSheetGenerating)
                    regen.isAnyGenerationOngoing -> t(UiTextKey.QuizWait)
                    else -> t(UiTextKey.LearningSheetRegenerate)
                }
            )
        }
        OutlinedButton(
            onClick = onCancelGenerate,
            enabled = regen.isGeneratingThis,
            modifier = Modifier.weight(1f)
        ) { Text(t(UiTextKey.ActionCancel)) }
    }
}

@Composable
private fun StartQuizBar(enabled: Boolean, label: String, onClick: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
        Button(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.large, vertical = AppSpacing.medium),
            contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
        ) {
            Icon(
                imageVector = Icons.Filled.Quiz,
                contentDescription = null,
                modifier = Modifier.padding(end = AppSpacing.small),
            )
            Text(label)
        }
    }
}

@Composable
private fun InfoDialog(
    title: String,
    body: String,
    confirmText: String,
    onDismiss: () -> Unit,
    subtitle: String? = null,
    subtitleBody: String? = null,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
            ) {
                Text(body)
                subtitle?.let { Text(text = it, style = MaterialTheme.typography.titleSmall) }
                subtitleBody?.let { Text(it) }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text(confirmText) }
        }
    )
}
