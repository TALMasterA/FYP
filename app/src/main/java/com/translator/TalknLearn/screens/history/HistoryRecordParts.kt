package com.translator.TalknLearn.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.UiTextKey

/** What the buttons on one History record do. Shared by the list and the session bubbles. */
data class HistoryRecordActions(
    val onSpeakOriginal: (TranslationRecord) -> Unit = {},
    val onSpeakTranslation: (TranslationRecord) -> Unit = {},
    val onDelete: (TranslationRecord) -> Unit = {},
    val onToggleFavorite: (TranslationRecord) -> Unit = {},
    val onSendToFriend: (TranslationRecord) -> Unit = {},
)

/** The speech and favorite state that the record buttons show. */
data class HistoryRecordState(
    val speakingRecordId: String? = null,
    val speakingType: String? = null,
    val isTtsRunning: Boolean = false,
    val ttsStatus: String = "",
    val favoritedTexts: Set<String> = emptySet(),
    val addingFavoriteId: String? = null,
    val deleteLabel: String = "",
) {
    /** True while [rec] is being read aloud; [type] is "O" (original) or "T" (translation). */
    fun isSpeaking(rec: TranslationRecord, type: String): Boolean =
        isTtsRunning && speakingRecordId == rec.id && speakingType == type

    fun isFavorited(rec: TranslationRecord): Boolean = "${rec.sourceText}|${rec.targetText}" in favoritedTexts
}

/**
 * The top row of a record: a label, then "Send to friend" and the favorite toggle.
 * [compact] uses the smaller buttons of the conversation bubbles.
 */
@Composable
internal fun HistoryRecordHeader(
    rec: TranslationRecord,
    state: HistoryRecordState,
    actions: HistoryRecordActions,
    t: (UiTextKey) -> String,
    compact: Boolean = false,
    label: @Composable RowScope.() -> Unit,
) {
    val buttonModifier = if (compact) Modifier.size(32.dp) else Modifier
    val iconModifier = if (compact) Modifier.size(18.dp) else Modifier
    val isAdding = state.addingFavoriteId == rec.id
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        label()
        IconButton(onClick = { actions.onSendToFriend(rec) }, modifier = buttonModifier) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = t(UiTextKey.ShareSendToFriend),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = iconModifier,
            )
        }
        IconButton(onClick = { actions.onToggleFavorite(rec) }, enabled = !isAdding, modifier = buttonModifier) {
            when {
                isAdding -> CircularProgressIndicator(
                    modifier = Modifier.size(if (compact) 16.dp else 20.dp),
                    strokeWidth = 2.dp,
                )
                state.isFavorited(rec) -> Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = t(UiTextKey.A11yRemoveFavorite),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = iconModifier,
                )
                else -> Icon(
                    imageVector = Icons.Filled.FavoriteBorder,
                    contentDescription = t(UiTextKey.A11yAddFavorite),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = iconModifier,
                )
            }
        }
    }
}

/** The texts of a record, then its speak and delete buttons, then the speech status while it plays. */
@Composable
internal fun HistoryRecordBody(
    rec: TranslationRecord,
    state: HistoryRecordState,
    actions: HistoryRecordActions,
    t: (UiTextKey) -> String,
    textGap: Dp,
) {
    val busyOriginal = state.isSpeaking(rec, "O")
    val busyTranslation = state.isSpeaking(rec, "T")
    Spacer(Modifier.height(6.dp))
    Text(text = rec.sourceText)
    Spacer(Modifier.height(textGap))
    Text(text = rec.targetText, style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(10.dp))
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(onClick = { actions.onSpeakOriginal(rec) }, enabled = !state.isTtsRunning) {
            Text(if (busyOriginal) t(UiTextKey.StatusWaiting) else "🗣️O")
        }
        Button(onClick = { actions.onSpeakTranslation(rec) }, enabled = !state.isTtsRunning) {
            Text(if (busyTranslation) t(UiTextKey.StatusWaiting) else "🔊T")
        }
        Button(
            onClick = { actions.onDelete(rec) },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError,
            ),
        ) { Text(state.deleteLabel) }
    }
    if (busyOriginal || busyTranslation) {
        Spacer(Modifier.height(8.dp))
        Text(
            text = state.ttsStatus.ifBlank { t(UiTextKey.StatusWaiting) },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
