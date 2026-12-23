package com.translator.TalknLearn.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.ConfirmationDialog
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.data.offline.PackStatus
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.SettingsRow
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/** The size shown before a download. ML Kit gives no size; about 30 MB per language is Google's figure. */
private const val PACK_SIZE_MB = 30

/** What the Offline languages screen can do; each lambda is one control. */
internal data class OfflineLanguagesActions(
    val onDownload: (OfflineLanguage) -> Unit = {},
    val onDelete: (OfflineLanguage) -> Unit = {},
    val onWifiOnlyChange: (Boolean) -> Unit = {},
)

/** Settings → Offline languages: download and delete the packs for offline translation. */
@Composable
fun OfflineLanguagesScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    viewModel: OfflineLanguagesViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val messageKey by viewModel.messageKey.collectAsStateWithLifecycle()
    val (uiText) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    AppSnackbarEffect(message = messageKey?.let(t), isError = true, onShown = viewModel::clearMessage)

    StandardScreenScaffold(
        title = t(UiTextKey.OfflineLanguagesTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
    ) { padding ->
        OfflineLanguagesContent(
            state = state,
            t = t,
            actions = OfflineLanguagesActions(
                onDownload = viewModel::download,
                onDelete = viewModel::delete,
                onWifiOnlyChange = viewModel::setWifiOnly,
            ),
            modifier = Modifier.padding(padding),
        )
    }
}

/**
 * The screen body: a short intro, one row per language, the Wi-Fi switch and
 * the notes Google's attribution rules and the Cantonese limit need. Has no
 * view model, so screenshot tests can show every row state.
 */
@Composable
internal fun OfflineLanguagesContent(
    state: OfflineLanguagesUiState,
    t: (UiTextKey) -> String,
    actions: OfflineLanguagesActions,
    modifier: Modifier = Modifier,
) {
    var pendingDelete by remember { mutableStateOf<OfflineLanguage?>(null) }
    pendingDelete?.let { language ->
        val name = offlineLanguageName(language, t)
        ConfirmationDialog(
            title = t(UiTextKey.OfflinePackDeleteTitle).replace("{language}", name),
            message = t(UiTextKey.OfflinePackDeleteMessage),
            confirmText = t(UiTextKey.ActionDelete),
            cancelText = t(UiTextKey.ActionCancel),
            onConfirm = {
                pendingDelete = null
                actions.onDelete(language)
            },
            onDismiss = { pendingDelete = null },
            confirmColor = MaterialTheme.colorScheme.error,
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        Text(
            text = t(UiTextKey.OfflineLanguagesIntro),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        ListGroup {
            state.packs.forEachIndexed { index, row ->
                if (index > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                PackRow(
                    row = row,
                    isWaitingForWifi = state.isWaitingForWifi(row),
                    enabled = !state.isLoading,
                    t = t,
                    onDownload = { actions.onDownload(row.language) },
                    onDelete = { pendingDelete = row.language },
                )
            }
        }
        ListGroup {
            SettingsRow(
                headline = t(UiTextKey.OfflineWifiOnly),
                supporting = if (state.hasInFlightDownload) t(UiTextKey.OfflineWifiOnlyActiveNote) else null,
                checked = state.wifiOnly,
                onCheckedChange = actions.onWifiOnlyChange,
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            FootNote(t(UiTextKey.OfflineCantoneseNote))
            FootNote(t(UiTextKey.OfflineByGoogle))
        }
    }
}

/** One language: its name, its state as an icon and a word, and the one action that fits. */
@Composable
private fun PackRow(
    row: OfflinePackRow,
    isWaitingForWifi: Boolean,
    enabled: Boolean,
    t: (UiTextKey) -> String,
    onDownload: () -> Unit,
    onDelete: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Text(
            text = offlineLanguageName(row.language, t),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics { heading() },
        )
        if (row.language.isPivot) {
            Text(
                text = t(UiTextKey.OfflineLangEnglishNote),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            PackStatusLabel(row.status, isWaitingForWifi, t, modifier = Modifier.weight(1f))
            when (row.status) {
                PackStatus.NotDownloaded -> FilledTonalButton(onClick = onDownload, enabled = enabled) {
                    Text(t(UiTextKey.OfflinePackDownload))
                }
                PackStatus.Failed -> FilledTonalButton(onClick = onDownload, enabled = enabled) {
                    Text(t(UiTextKey.ErrorRetryButton))
                }
                PackStatus.Downloaded -> if (row.canDelete) {
                    OutlinedButton(onClick = onDelete, enabled = enabled) {
                        Text(t(UiTextKey.ActionDelete))
                    }
                }
                PackStatus.Downloading -> Unit
            }
        }
    }
}

/** The state as an icon (or a spinner) and a word, never colour alone (AGENTS.md §4). */
@Composable
private fun PackStatusLabel(
    status: PackStatus,
    isWaitingForWifi: Boolean,
    t: (UiTextKey) -> String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        when (status) {
            PackStatus.NotDownloaded -> {
                StatusIcon(Icons.Outlined.CloudDownload, MaterialTheme.colorScheme.onSurfaceVariant)
                StatusText(t(UiTextKey.OfflinePackSize).replace("{size}", PACK_SIZE_MB.toString()))
            }
            PackStatus.Downloading -> {
                CircularProgressIndicator(modifier = Modifier.size(AppSizes.iconSmall), strokeWidth = 2.dp)
                val key = if (isWaitingForWifi) UiTextKey.OfflinePackWaitingWifi else UiTextKey.OfflinePackDownloading
                StatusText(t(key))
            }
            PackStatus.Downloaded -> {
                StatusIcon(Icons.Outlined.CheckCircle, MaterialTheme.colorScheme.primary)
                StatusText(t(UiTextKey.OfflinePackDownloaded))
            }
            PackStatus.Failed -> {
                StatusIcon(Icons.Outlined.ErrorOutline, MaterialTheme.colorScheme.error)
                StatusText(t(UiTextKey.OfflinePackFailed))
            }
        }
    }
}

@Composable
private fun StatusIcon(icon: ImageVector, tint: Color) {
    Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(AppSizes.iconSmall))
}

@Composable
private fun StatusText(text: String) {
    Text(text = text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun FootNote(text: String) {
    Text(text = text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

/** The row title for [language] in the user's UI language. */
internal fun offlineLanguageName(language: OfflineLanguage, t: (UiTextKey) -> String): String = when (language) {
    OfflineLanguage.ENGLISH -> t(UiTextKey.LangEnUs)
    OfflineLanguage.CHINESE -> t(UiTextKey.OfflineLangChinese)
    OfflineLanguage.JAPANESE -> t(UiTextKey.LangJaJp)
}
