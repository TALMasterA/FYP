package com.translator.TalknLearn.screens.favorites

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.FavoriteSession
import com.translator.TalknLearn.model.FavoriteSessionRecord
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Width cap for a conversation bubble inside a saved session. */
private val SessionBubbleMaxWidth = 300.dp

/** Whether a card shows its delete checkbox, and if so, whether it is ticked. */
enum class DeleteSelection { Hidden, Unselected, Selected }

/** Picks the [DeleteSelection] for one item. */
fun deleteSelection(isDeleteMode: Boolean, isSelected: Boolean): DeleteSelection = when {
    !isDeleteMode -> DeleteSelection.Hidden
    isSelected -> DeleteSelection.Selected
    else -> DeleteSelection.Unselected
}

/** What the Favorites lists can do. Each lambda is one kind of tap. */
data class FavoritesListActions(
    val onSpeak: (text: String, languageCode: String, speakingId: String) -> Unit = { _, _, _ -> },
    val onToggleRecord: (String) -> Unit = {},
    val onToggleSession: (String) -> Unit = {},
    val onEditNote: (FavoriteRecord) -> Unit = {},
    val onSelectPair: (String?) -> Unit = {},
    val onLoadMore: () -> Unit = {},
    val onSelectTab: (Int) -> Unit = {},
    val onRefresh: () -> Unit = {},
)

/**
 * "All" plus one chip per language pair, so a long phrasebook can be cut
 * down to one trip. Hidden by the caller when there is only one pair.
 */
@Composable
fun FavoritePairFilter(
    pairs: List<FavoriteLanguagePair>,
    activeKey: String?,
    languageNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    onSelect: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        item {
            FilterChip(
                selected = activeKey == null,
                onClick = { onSelect(null) },
                label = { Text(t(UiTextKey.FavoritesFilterAll)) },
            )
        }
        items(pairs, key = { it.key }) { pair ->
            FilterChip(
                selected = activeKey == pair.key,
                onClick = { onSelect(pair.key) },
                label = { Text("${languageNameFor(pair.source)} → ${languageNameFor(pair.target)}") },
            )
        }
    }
}

/**
 * One phrasebook entry: the language pair, both texts with Speak, and the
 * note. In delete mode a tap anywhere on the card ticks it, and the note
 * cannot be edited.
 */
@Composable
fun FavoriteCard(
    favorite: FavoriteRecord,
    languageNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    speakingId: String?,
    selection: DeleteSelection,
    actions: FavoritesListActions,
    modifier: Modifier = Modifier,
) {
    val isSelected = selection == DeleteSelection.Selected
    val toggle = { actions.onToggleRecord(favorite.id) }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (selection == DeleteSelection.Hidden) {
                    Modifier
                } else {
                    Modifier.toggleable(value = isSelected, role = Role.Checkbox, onValueChange = { toggle() })
                },
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.errorContainer
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            },
        ),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${languageNameFor(favorite.sourceLang)} → ${languageNameFor(favorite.targetLang)}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                )
                if (selection != DeleteSelection.Hidden) {
                    Checkbox(checked = isSelected, onCheckedChange = null)
                }
            }
            SpeakableText(
                text = favorite.sourceText,
                isSpeaking = speakingId == favorite.id + SOURCE_SUFFIX,
                description = t(UiTextKey.A11ySpeakOriginal),
                emphasized = true,
                onSpeak = { actions.onSpeak(favorite.sourceText, favorite.sourceLang, favorite.id + SOURCE_SUFFIX) },
            )
            SpeakableText(
                text = favorite.targetText,
                isSpeaking = speakingId == favorite.id + TARGET_SUFFIX,
                description = t(UiTextKey.A11ySpeakTranslation),
                emphasized = false,
                onSpeak = { actions.onSpeak(favorite.targetText, favorite.targetLang, favorite.id + TARGET_SUFFIX) },
            )
            FavoriteNote(
                note = favorite.note,
                t = t,
                canEdit = selection == DeleteSelection.Hidden,
                onEdit = { actions.onEditNote(favorite) },
            )
        }
    }
}

/** Suffixes that make a Speak button's id unique inside one card. */
private const val SOURCE_SUFFIX = "_source"
private const val TARGET_SUFFIX = "_target"

@Composable
private fun SpeakableText(
    text: String,
    isSpeaking: Boolean,
    description: String,
    emphasized: Boolean,
    onSpeak: () -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = text,
            style = if (emphasized) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyLarge,
            color = if (emphasized) Color.Unspecified else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        IconButton(onClick = onSpeak) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = description,
                tint = if (isSpeaking) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** The note as a tappable chip of text, or an "Add note" button when there is none. */
@Composable
private fun FavoriteNote(note: String, t: (UiTextKey) -> String, canEdit: Boolean, onEdit: () -> Unit) {
    when {
        note.isNotBlank() -> Surface(
            onClick = onEdit,
            enabled = canEdit,
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier.padding(AppSpacing.medium),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = t(UiTextKey.FavoritesEditNote),
                    modifier = Modifier.size(NoteIconSize),
                )
                Text(text = note, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            }
        }

        canEdit -> TextButton(onClick = onEdit) {
            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(NoteIconSize))
            Text(text = t(UiTextKey.FavoritesAddNote), modifier = Modifier.padding(start = AppSpacing.small))
        }
    }
}

private val NoteIconSize = 18.dp

/**
 * Add or change a favorite's note. An empty note removes it. The text is
 * cut to [MAX_FAVORITE_NOTE_LENGTH] while typing, with a counter below.
 */
@Composable
fun FavoriteNoteDialog(
    initialNote: String,
    t: (UiTextKey) -> String,
    onSave: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    var text by rememberSaveable { mutableStateOf(initialNote) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(if (initialNote.isBlank()) UiTextKey.FavoritesAddNote else UiTextKey.FavoritesEditNote)) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.take(MAX_FAVORITE_NOTE_LENGTH) },
                label = { Text(t(UiTextKey.FavoritesNoteLabel)) },
                supportingText = { Text("${text.length}/$MAX_FAVORITE_NOTE_LENGTH") },
                maxLines = 4,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        confirmButton = {
            TextButton(onClick = { onSave(text) }) { Text(t(UiTextKey.ActionSave)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionCancel)) }
        },
    )
}

/** A saved conversation: its name and size, expanding to view-only bubbles. */
@Composable
fun FavoriteSessionCard(
    session: FavoriteSession,
    t: (UiTextKey) -> String,
    speakingId: String?,
    selection: DeleteSelection,
    actions: FavoritesListActions,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val isSelected = selection == DeleteSelection.Selected
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.errorContainer
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            },
        ),
    ) {
        Column(modifier = Modifier.padding(AppSpacing.medium)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (selection != DeleteSelection.Hidden) {
                    Checkbox(checked = isSelected, onCheckedChange = { actions.onToggleSession(session.id) })
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = session.sessionName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = t(UiTextKey.FavoritesSessionItemsTemplate)
                            .replace("{count}", session.records.size.toString()),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (selection == DeleteSelection.Hidden) {
                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = t(UiTextKey.ActionOpen),
                        )
                    }
                }
            }
            AnimatedVisibility(visible = expanded, enter = expandVertically(), exit = shrinkVertically()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppSpacing.small),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
                ) {
                    session.records.sortedBy { it.sequence }.forEachIndexed { index, record ->
                        SessionBubble(
                            record = record,
                            idPrefix = "${session.id}_$index",
                            t = t,
                            speakingId = speakingId,
                            onSpeak = actions.onSpeak,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SessionBubble(
    record: FavoriteSessionRecord,
    idPrefix: String,
    t: (UiTextKey) -> String,
    speakingId: String?,
    onSpeak: (text: String, languageCode: String, speakingId: String) -> Unit,
) {
    val isPersonA = record.speaker == "A"
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isPersonA) Alignment.Start else Alignment.End,
    ) {
        Text(
            text = t(if (isPersonA) UiTextKey.ContinuousSpeakerAName else UiTextKey.ContinuousSpeakerBName),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = AppSpacing.small),
        )
        Card(
            modifier = Modifier.widthIn(max = SessionBubbleMaxWidth),
            colors = CardDefaults.cardColors(
                containerColor = if (isPersonA) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
            ),
        ) {
            Column(modifier = Modifier.padding(horizontal = AppSpacing.medium, vertical = AppSpacing.small)) {
                if (record.sourceLang.isNotBlank()) {
                    SpeakableText(
                        text = record.sourceText,
                        isSpeaking = speakingId == idPrefix + SOURCE_SUFFIX,
                        description = t(UiTextKey.SpeakScriptButton),
                        emphasized = true,
                        onSpeak = { onSpeak(record.sourceText, record.sourceLang, idPrefix + SOURCE_SUFFIX) },
                    )
                } else {
                    Text(text = record.sourceText, style = MaterialTheme.typography.bodyMedium)
                }
                if (record.targetText.isNotBlank() && record.targetLang.isNotBlank()) {
                    SpeakableText(
                        text = record.targetText,
                        isSpeaking = speakingId == idPrefix + TARGET_SUFFIX,
                        description = t(UiTextKey.A11ySpeakTranslation),
                        emphasized = false,
                        onSpeak = { onSpeak(record.targetText, record.targetLang, idPrefix + TARGET_SUFFIX) },
                    )
                } else if (record.targetText.isNotBlank()) {
                    Text(
                        text = record.targetText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
