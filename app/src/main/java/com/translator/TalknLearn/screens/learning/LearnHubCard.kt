package com.translator.TalknLearn.screens.learning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing

/**
 * One language on the Learn hub: its name and translation count, a status
 * line that says why Generate is on or off, and one main action (open the
 * sheet when there is one, otherwise generate it).
 */
@Composable
internal fun LearnLanguageCard(
    card: LearnCardState,
    languageName: String,
    t: (UiTextKey) -> String,
    onGenerate: () -> Unit,
    onCancel: () -> Unit,
    onOpenSheet: () -> Unit,
    onReview: () -> Unit,
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppCorners.large),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall)) {
                Text(
                    languageName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    t(UiTextKey.LearningCardCountTemplate).replace("{count}", card.count.toString()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            LearnCardStatusLine(card = card, t = t)
            LearnCardActions(
                card = card,
                t = t,
                onGenerate = onGenerate,
                onCancel = onCancel,
                onOpenSheet = onOpenSheet,
            )
            FilledTonalButton(onClick = onReview, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Style, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
                Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                Text(t(UiTextKey.LearningCardReview))
            }
        }
    }
}

@Composable
private fun LearnCardStatusLine(card: LearnCardState, t: (UiTextKey) -> String) {
    val text = when (card.status) {
        LearnCardStatus.Loading -> return
        LearnCardStatus.Generating -> t(UiTextKey.LearningGenerating)
        LearnCardStatus.WaitingForOther -> t(UiTextKey.LearningCardWaitOther)
        LearnCardStatus.NeedMoreRecords ->
            t(UiTextKey.LearningProgressNeededTemplate).replace("{needed}", card.recordsNeeded.toString())
        LearnCardStatus.Ready ->
            t(if (card.hasSheet) UiTextKey.LearningCardReadyRegen else UiTextKey.LearningCardReadyFirst)
    }
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall)) {
        when (card.status) {
            LearnCardStatus.Generating -> LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            LearnCardStatus.NeedMoreRecords -> LinearProgressIndicator(
                progress = { card.progress },
                modifier = Modifier.fillMaxWidth(),
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
            else -> Unit
        }
        Text(
            text,
            style = MaterialTheme.typography.bodySmall,
            color = if (card.status == LearnCardStatus.Ready) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            // TalkBack reads the new reason when generation starts or ends.
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
    }
}

@Composable
private fun LearnCardActions(
    card: LearnCardState,
    t: (UiTextKey) -> String,
    onGenerate: () -> Unit,
    onCancel: () -> Unit,
    onOpenSheet: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        if (card.hasSheet) {
            Button(onClick = onOpenSheet, enabled = card.canOpenSheet, modifier = Modifier.weight(1f)) {
                Text(t(UiTextKey.LearningCardOpenSheet))
            }
        }
        when {
            card.status == LearnCardStatus.Generating ->
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                    Text(t(UiTextKey.ActionCancel))
                }
            card.hasSheet ->
                OutlinedButton(onClick = onGenerate, enabled = card.canGenerate, modifier = Modifier.weight(1f)) {
                    Text(t(UiTextKey.LearningRegenerate))
                }
            else ->
                Button(onClick = onGenerate, enabled = card.canGenerate, modifier = Modifier.weight(1f)) {
                    Text(t(UiTextKey.LearningGenerate))
                }
        }
    }
}
