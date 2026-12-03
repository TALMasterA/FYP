package com.translator.TalknLearn.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing
import java.time.Instant
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

/**
 * The inbox list: a count of new items, then one card per item. It has no
 * ViewModel, so screenshot tests can draw it. Loading and empty states stay
 * in [SharedInboxScreen].
 */
@Composable
fun SharedInboxList(
    state: SharedInboxUiState,
    clock: ChatClock,
    languageName: (String) -> String,
    actions: SharedInboxActions,
    t: (UiTextKey) -> String,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(AppSpacing.screenGutter),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        if (state.newItemCount > 0) {
            item(key = "new_count") {
                Text(
                    text = t(UiTextKey.ShareNewItemsTemplate).replace("{count}", "${state.newItemCount}"),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.semantics { heading() },
                )
            }
        }
        items(state.sharedItems, key = { it.itemId }) { item ->
            SharedItemCard(
                item = item,
                preview = sharedItemPreview(item, languageName),
                time = sharedItemTime(item.createdAt, clock, t),
                isNew = item.itemId in state.newItemIds,
                enabled = !state.isProcessing,
                actions = actions,
                t = t,
            )
        }
    }
}

/** What the inbox cards can do. Every action takes the item's ID. */
data class SharedInboxActions(
    val onAccept: (String) -> Unit = {},
    val onDismiss: (String) -> Unit = {},
    val onDelete: (String) -> Unit = {},
    val onView: (String) -> Unit = {},
)

/** The time on a card: the clock time for today, otherwise the day ("Yesterday", "Tue, Dec 1"). */
private fun sharedItemTime(timestamp: Timestamp, clock: ChatClock, t: (UiTextKey) -> String): String {
    val time = Instant.ofEpochSecond(timestamp.seconds).atZone(clock.zone)
    val label = chatDayLabel(time.toLocalDate(), clock.today)
    return if (label == ChatDayLabel.Today) {
        DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT).withLocale(clock.locale).format(time)
    } else {
        formatChatDay(label, clock.locale, t)
    }
}

@Composable
private fun SharedItemCard(
    item: SharedItem,
    preview: SharedItemPreview,
    time: String,
    isNew: Boolean,
    enabled: Boolean,
    actions: SharedInboxActions,
    t: (UiTextKey) -> String,
) {
    var confirm by remember { mutableStateOf(false) }
    if (confirm) {
        SharedItemConfirmDialog(
            type = item.type,
            onConfirm = {
                confirm = false
                when (item.type) {
                    SharedItemType.WORD -> actions.onDismiss(item.itemId)
                    SharedItemType.LEARNING_SHEET -> actions.onDelete(item.itemId)
                }
            },
            onCancel = { confirm = false },
            t = t,
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            SharedItemHeader(item = item, time = time, isNew = isNew, t = t)
            when (preview) {
                is SharedItemPreview.Word -> WordPreview(preview)
                is SharedItemPreview.Sheet -> SheetPreview(preview, t)
            }
            SharedItemButtons(
                type = item.type,
                enabled = enabled,
                onPrimary = {
                    when (item.type) {
                        SharedItemType.WORD -> actions.onAccept(item.itemId)
                        SharedItemType.LEARNING_SHEET -> actions.onView(item.itemId)
                    }
                },
                onSecondary = { confirm = true },
                t = t,
            )
        }
    }
}

@Composable
private fun SharedItemHeader(item: SharedItem, time: String, isNew: Boolean, t: (UiTextKey) -> String) {
    val type = when (item.type) {
        SharedItemType.WORD -> t(UiTextKey.ShareTypeWord)
        SharedItemType.LEARNING_SHEET -> t(UiTextKey.ShareTypeLearningSheet)
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        InitialAvatar(name = item.fromUsername)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = t(UiTextKey.ShareReceivedFrom).replace("{username}", item.fromUsername),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "$type · $time",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (isNew) NewPill(t(UiTextKey.ShareNewLabel))
    }
}

/** A round avatar with the first letter of [name]. Screen readers skip it; the name is shown next to it. */
@Composable
internal fun InitialAvatar(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(AppSizes.avatar)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clearAndSetSemantics {},
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = name.trim().take(1).uppercase().ifEmpty { "?" },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

/** A small "New" label, so new items are not marked by colour alone. */
@Composable
internal fun NewPill(text: String) {
    Surface(
        shape = RoundedCornerShape(AppCorners.extraLarge),
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = AppSpacing.small, vertical = AppSpacing.extraSmall / 2),
        )
    }
}

@Composable
private fun PreviewSurface(content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(AppCorners.medium),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
        ) { content() }
    }
}

@Composable
private fun WordPreview(preview: SharedItemPreview.Word) {
    PreviewSurface {
        if (preview.languages.isNotEmpty()) {
            Text(
                text = preview.languages,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(text = preview.source, style = MaterialTheme.typography.titleMedium)
        Text(
            text = preview.target,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        if (preview.notes.isNotEmpty()) {
            Text(
                text = preview.notes,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun SheetPreview(preview: SharedItemPreview.Sheet, t: (UiTextKey) -> String) {
    PreviewSurface {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Article,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(AppSizes.iconSmall),
            )
            Text(text = preview.languages, style = MaterialTheme.typography.titleSmall)
        }
        Text(
            text = preview.excerpt.ifEmpty { t(UiTextKey.ShareViewFullMaterial) },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun SharedItemButtons(
    type: SharedItemType,
    enabled: Boolean,
    onPrimary: () -> Unit,
    onSecondary: () -> Unit,
    t: (UiTextKey) -> String,
) {
    val isWord = type == SharedItemType.WORD
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small, Alignment.End),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TextButton(
            onClick = onSecondary,
            enabled = enabled,
            colors = if (isWord) {
                ButtonDefaults.textButtonColors()
            } else {
                ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
            },
        ) {
            Text(t(if (isWord) UiTextKey.ShareDismissButton else UiTextKey.ShareDeleteButton))
        }
        FilledTonalButton(onClick = onPrimary, enabled = enabled) {
            Icon(
                imageVector = if (isWord) Icons.Default.Add else Icons.Default.Visibility,
                contentDescription = null,
                modifier = Modifier.size(AppSizes.iconSmall),
            )
            Spacer(Modifier.width(AppSpacing.small))
            Text(t(if (isWord) UiTextKey.ShareAddToMyWords else UiTextKey.ShareViewButton))
        }
    }
}

/** Asks before a word is dismissed or a sheet is deleted. */
@Composable
private fun SharedItemConfirmDialog(
    type: SharedItemType,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    t: (UiTextKey) -> String,
) {
    val isWord = type == SharedItemType.WORD
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(t(if (isWord) UiTextKey.ShareDismissWordTitle else UiTextKey.ShareDeleteItemTitle)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(t(if (isWord) UiTextKey.ShareDismissWordMessage else UiTextKey.ShareDeleteItemMessage))
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                ),
            ) {
                Text(t(if (isWord) UiTextKey.ShareDismissButton else UiTextKey.ShareDeleteButton))
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onCancel) { Text(t(UiTextKey.FriendsCancelButton)) }
        },
    )
}
