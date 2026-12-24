package com.translator.TalknLearn.screens.speech

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.LibraryAdd
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.LanguageDropdownField
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.home.homePreview
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.components.isLargeFontScale
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Size of the small spinner shown in place of the Speak icon while audio plays. */
private val SpeakProgressSize = 20.dp

/**
 * Source and target pickers with an icon-only swap button between them.
 * Swap is off while the source is "auto", because a detected language has
 * no fixed code to move to the target side.
 */
@Composable
fun LanguageBar(
    state: TranslateBodyState,
    sourceNameFor: (String) -> String,
    targetNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    actions: TranslateBodyActions,
    modifier: Modifier = Modifier,
) {
    val source = @Composable {
        LanguageDropdownField(
            label = t(UiTextKey.DetectLanguageLabel),
            selectedCode = state.sourceLanguage,
            options = state.sourceOptions,
            nameFor = sourceNameFor,
            onSelected = actions.onSourceLanguage,
        )
    }
    val target = @Composable {
        LanguageDropdownField(
            label = t(UiTextKey.TranslateToLabel),
            selectedCode = state.targetLanguage,
            options = state.targetOptions,
            nameFor = targetNameFor,
            onSelected = actions.onTargetLanguage,
        )
    }
    val canSwap = state.sourceLanguage != AUTO_DETECT_LANGUAGE
    if (isLargeFontScale()) {
        // Large font: half the width cuts language names off, so each field gets a full row.
        Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            source()
            IconButton(onClick = actions.onSwap, enabled = canSwap) {
                Icon(Icons.Filled.SwapVert, contentDescription = t(UiTextKey.TranslateSwapLanguages))
            }
            target()
        }
    } else {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.weight(1f)) { source() }
            IconButton(onClick = actions.onSwap, enabled = canSwap) {
                Icon(Icons.Filled.SwapHoriz, contentDescription = t(UiTextKey.TranslateSwapLanguages))
            }
            Box(modifier = Modifier.weight(1f)) { target() }
        }
    }
}

/** "Translate after speaking": a full-width row, so the label is also the touch target. */
@Composable
fun AutoTranslateSwitch(
    checked: Boolean,
    label: String,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppSizes.minTouchTarget)
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
        Switch(checked = checked, onCheckedChange = null)
    }
}

/** The typed or recognised text, with Clear, Copy and Speak. Speak is off while offline. */
@Suppress("LongParameterList") // a stateless composable: every control is a parameter
@Composable
fun SourceTextEditor(
    value: String,
    onValueChange: (String) -> Unit,
    t: (UiTextKey) -> String,
    isTtsRunning: Boolean,
    onCopy: () -> Unit,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier,
    isOnline: Boolean = true,
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(t(UiTextKey.SpeechInputPlaceholder)) },
            minLines = 3,
            textStyle = MaterialTheme.typography.bodyLarge,
            trailingIcon = if (value.isNotEmpty()) {
                {
                    IconButton(onClick = { onValueChange("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = t(UiTextKey.A11yClearText))
                    }
                }
            } else {
                null
            },
        )
        if (value.isNotBlank()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                ActionIcon(Icons.Filled.ContentCopy, t(UiTextKey.CopyButton), onClick = onCopy)
                SpeakIcon(
                    speakLabel(t(UiTextKey.SpeakScriptButton), isOnline, t),
                    isTtsRunning,
                    isOnline,
                    onClick = onSpeak,
                )
            }
        }
    }
}

/** What the result card can do; each lambda is one button. */
data class TranslationResultActions(
    val onCopy: () -> Unit = {},
    val onSpeak: () -> Unit = {},
    val onShare: () -> Unit = {},
    val onSaveFavorite: () -> Unit = {},
    val onAddToWords: () -> Unit = {},
    val onSendToFriend: () -> Unit = {},
)

/**
 * The translation, with Copy, Speak and Share as icons and the "keep it"
 * actions (Save, Add to my words, Send to friend) as labelled chips. [canSave] is false while the source language is
 * still unknown or a save is running.
 */
@OptIn(ExperimentalLayoutApi::class)
@Suppress("LongParameterList") // a stateless composable: every control is a parameter
@Composable
fun TranslationResultCard(
    text: String,
    t: (UiTextKey) -> String,
    isTtsRunning: Boolean,
    canSave: Boolean,
    actions: TranslationResultActions,
    modifier: Modifier = Modifier,
    isOnline: Boolean = true,
    isOnDevice: Boolean = false,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
    ) {
        Column(modifier = Modifier.padding(AppSpacing.large)) {
            SelectionContainer {
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (isOnDevice) {
                // Google's attribution rules for ML Kit translation (plan §2.8).
                Spacer(modifier = Modifier.height(AppSpacing.extraSmall))
                OfflineResultLabel(t(UiTextKey.OfflineByGoogle))
            }
            Spacer(modifier = Modifier.height(AppSpacing.small))
            Row(verticalAlignment = Alignment.CenterVertically) {
                ActionIcon(Icons.Filled.ContentCopy, t(UiTextKey.CopyTranslationButton), onClick = actions.onCopy)
                SpeakIcon(
                    speakLabel(t(UiTextKey.SpeakTranslationButton), isOnline, t),
                    isTtsRunning,
                    isOnline,
                    onClick = actions.onSpeak,
                )
                ActionIcon(Icons.Filled.Share, t(UiTextKey.TranslateShare), onClick = actions.onShare)
            }
            FlowRow(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
                AssistChip(
                    onClick = actions.onSaveFavorite,
                    enabled = canSave,
                    label = { Text(t(UiTextKey.TranslateSaveFavorite)) },
                    leadingIcon = { Icon(Icons.Filled.StarBorder, contentDescription = null) },
                )
                AssistChip(
                    onClick = actions.onAddToWords,
                    enabled = canSave,
                    label = { Text(t(UiTextKey.TranslateAddToWords)) },
                    leadingIcon = { Icon(Icons.Filled.LibraryAdd, contentDescription = null) },
                )
                AssistChip(
                    onClick = actions.onSendToFriend,
                    enabled = canSave,
                    label = { Text(t(UiTextKey.ShareSendToFriend)) },
                    leadingIcon = { Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null) },
                )
            }
        }
    }
}

/** The newest translations; a tap shows one again without a new Azure call. */
@Composable
fun RecentTranslationsSection(
    records: List<TranslationRecord>,
    t: (UiTextKey) -> String,
    onOpen: (TranslationRecord) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        SectionHeader(title = t(UiTextKey.HomeRecentTitle))
        ListGroup {
            records.forEach { record ->
                ListRow(
                    headline = homePreview(record.sourceText),
                    supporting = homePreview(record.targetText),
                    onClick = { onOpen(record) },
                )
            }
        }
    }
}

@Composable
private fun ActionIcon(icon: ImageVector, description: String, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(icon, contentDescription = description)
    }
}

/** "Speak … , Needs internet" while offline, so TalkBack says why the button is off. */
private fun speakLabel(label: String, isOnline: Boolean, t: (UiTextKey) -> String): String =
    if (isOnline) label else "$label, ${t(UiTextKey.OfflineNeedsInternet)}"

/** "Offline translation by Google" under a result made on the phone. */
@Composable
private fun OfflineResultLabel(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
    ) {
        Icon(
            imageVector = Icons.Filled.CloudOff,
            contentDescription = null,
            modifier = Modifier.size(AppSizes.iconSmall),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Shown after an offline translation needs a pack: what to do, and a button to the Offline languages screen. */
@Composable
fun OfflinePacksHint(t: (UiTextKey) -> String, onOpenOfflineLanguages: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Text(
                text = t(UiTextKey.OfflinePackMissing),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            // Not a tonal button: that has the card's own colour, so it would look like plain text.
            Button(onClick = onOpenOfflineLanguages) {
                Text(t(UiTextKey.OfflineLanguagesTitle))
            }
        }
    }
}

@Composable
private fun SpeakIcon(description: String, isTtsRunning: Boolean, isOnline: Boolean, onClick: () -> Unit) {
    IconButton(onClick = onClick, enabled = !isTtsRunning && isOnline) {
        if (isTtsRunning) {
            CircularProgressIndicator(modifier = Modifier.size(SpeakProgressSize), strokeWidth = 2.dp)
        } else {
            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = description)
        }
    }
}

/** Short status lines (detected language, errors, audio state) under the Translate body; blank lines are skipped. */
@Composable
fun BottomStatusText(
    statusLines: List<String>,
    modifier: Modifier = Modifier,
) {
    val bottomStatus = statusLines.filter { it.isNotBlank() }.joinToString("\n")
    if (bottomStatus.isNotBlank()) {
        Text(
            text = bottomStatus,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier.padding(vertical = AppSpacing.extraSmall),
        )
    }
}
