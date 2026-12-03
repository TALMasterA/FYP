package com.translator.TalknLearn.screens.friends

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.EmptyStateView
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

/** Start loading older messages when the user is this close to the oldest one. */
private const val LOAD_OLDER_THRESHOLD = 3

/** Fewer messages than this means the chat is short and has nothing older. */
private const val MIN_MESSAGES_FOR_OLDER = 25

/** Show "go to latest" once the newest message is this many rows away. */
private const val JUMP_BUTTON_THRESHOLD = 3

/** The longest bubble, so a message never runs the full width. */
private val BubbleMaxWidth = 300.dp

/** The corner on the sender's side between bubbles of one group, and on the last one. */
private val BubbleJoinCorner = 4.dp

/** What the chat body needs to format dates and times. */
data class ChatClock(val today: LocalDate, val zone: ZoneId, val locale: Locale)

/** Everything the user can do in the chat body. */
data class ChatActions(
    val onMessageTextChange: (String) -> Unit = {},
    val onSend: () -> Unit = {},
    val onLoadOlder: () -> Unit = {},
    val onToggleOriginal: (messageId: String) -> Unit = {},
)

/**
 * The chat body under the top bar: the message list (newest at the bottom,
 * with day headers and grouped bubbles) and the input row. Stateless, so it
 * can be screenshot-tested.
 *
 * @param expandedOriginals messages whose original text is shown under the translation.
 */
@Composable
fun ChatContent(
    state: ChatUiState,
    clock: ChatClock,
    expandedOriginals: Set<String>,
    actions: ChatActions,
    t: (UiTextKey) -> String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        if (state.isBlockedBy) BlockedBanner(t(UiTextKey.ChatBlockedMessage))
        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            when {
                state.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                state.messages.isEmpty() -> EmptyStateView(
                    icon = Icons.AutoMirrored.Outlined.Chat,
                    title = t(UiTextKey.ChatEmpty),
                    message = t(UiTextKey.ChatEmptyHint),
                    modifier = Modifier.align(Alignment.Center),
                )
                else -> ChatMessageList(state, clock, expandedOriginals, actions, t)
            }
        }
        ChatInputRow(
            text = state.messageText,
            isSending = state.isSending,
            isBlocked = state.isBlockedBy,
            onTextChange = actions.onMessageTextChange,
            onSend = actions.onSend,
            t = t,
        )
    }
}

@Composable
private fun BlockedBanner(text: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
    ) {
        Text(text = text, modifier = Modifier.padding(AppSpacing.large), style = MaterialTheme.typography.bodyMedium)
    }
}

/**
 * The list is drawn bottom-up (`reverseLayout`), so it stays pinned to the
 * newest message when the keyboard opens, and older pages are added at the
 * far end without moving what the user is reading.
 */
@Composable
private fun ChatMessageList(
    state: ChatUiState,
    clock: ChatClock,
    expandedOriginals: Set<String>,
    actions: ChatActions,
    t: (UiTextKey) -> String,
) {
    val rows = remember(state.messages, state.currentUserId, clock.zone) {
        buildChatTimeline(state.messages, state.currentUserId, clock.zone).asReversed()
    }
    val listState = rememberLazyListState()
    ChatScrollEffects(listState, state, actions.onLoadOlder)

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            reverseLayout = true,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
        ) {
            items(rows, key = { it.key }) { row ->
                when (row) {
                    is ChatTimelineItem.DayHeader -> DayHeader(row.date, clock, t)
                    is ChatTimelineItem.Message -> ChatBubble(
                        row = row,
                        translated = state.translatedMessages[row.message.content]
                            ?.takeIf { state.showTranslation && !row.isMine && it != row.message.content },
                        showOriginal = row.message.messageId in expandedOriginals,
                        clock = clock,
                        onToggleOriginal = { actions.onToggleOriginal(row.message.messageId) },
                        t = t,
                    )
                }
            }
            if (state.isLoadingOlder) {
                item(key = "__loading_older__") {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(AppSpacing.small),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(AppSizes.icon), strokeWidth = 2.dp)
                    }
                }
            }
        }
        JumpToLatestButton(listState, t(UiTextKey.ChatJumpToLatest), Modifier.align(Alignment.BottomEnd))
    }
}

/**
 * Scrolls to a new message when it is the user's own or the user is already
 * at the bottom (so reading old messages is never interrupted), and asks for
 * older messages near the top. Loading older messages adds rows at the far
 * end of the reversed list, so it never moves the list.
 */
@Composable
private fun ChatScrollEffects(
    listState: LazyListState,
    state: ChatUiState,
    onLoadOlder: () -> Unit,
) {
    val newest = state.messages.lastOrNull()
    LaunchedEffect(newest?.messageId) {
        // A new message (and maybe a new day header) was just added at the
        // bottom, so "at the bottom" here means within those first rows.
        val atBottom = listState.firstVisibleItemIndex <= 2
        if (newest != null && (atBottom || newest.senderId == state.currentUserId)) {
            listState.animateScrollToItem(0)
        }
    }
    // A short chat already shows everything, so it skips the extra read.
    val canLoadOlder = state.hasMoreMessages && !state.isLoadingOlder && state.messages.size >= MIN_MESSAGES_FOR_OLDER
    LaunchedEffect(listState, canLoadOlder) {
        if (!canLoadOlder) return@LaunchedEffect
        snapshotFlow {
            val info = listState.layoutInfo
            val lastVisible = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            info.totalItemsCount > 0 && lastVisible >= info.totalItemsCount - LOAD_OLDER_THRESHOLD
        }
            .distinctUntilChanged()
            .filter { it }
            .collect { onLoadOlder() }
    }
}

@Composable
private fun JumpToLatestButton(listState: LazyListState, label: String, modifier: Modifier) {
    val scope = rememberCoroutineScope()
    val show by remember { derivedStateOf { listState.firstVisibleItemIndex >= JUMP_BUTTON_THRESHOLD } }
    AnimatedVisibility(
        visible = show,
        enter = fadeIn() + scaleIn(),
        exit = fadeOut() + scaleOut(),
        modifier = modifier.padding(AppSpacing.large),
    ) {
        SmallFloatingActionButton(onClick = { scope.launch { listState.animateScrollToItem(0) } }) {
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = label)
        }
    }
}

@Composable
private fun DayHeader(date: LocalDate, clock: ChatClock, t: (UiTextKey) -> String) {
    Box(
        modifier = Modifier.fillMaxWidth().padding(top = AppSpacing.large, bottom = AppSpacing.small),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(AppCorners.extraLarge),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ) {
            Text(
                text = formatChatDay(chatDayLabel(date, clock.today), clock.locale, t),
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier
                    .padding(horizontal = AppSpacing.medium, vertical = AppSpacing.extraSmall)
                    .semantics { heading() },
            )
        }
    }
}

/** A day header's text in the UI language. */
fun formatChatDay(label: ChatDayLabel, locale: Locale, t: (UiTextKey) -> String): String = when (label) {
    ChatDayLabel.Today -> t(UiTextKey.ChatDateToday)
    ChatDayLabel.Yesterday -> t(UiTextKey.ChatDateYesterday)
    is ChatDayLabel.Date -> {
        val skeleton = if (label.showYear) "yMMMEd" else "MMMEd"
        val pattern = android.text.format.DateFormat.getBestDateTimePattern(locale, skeleton)
        DateTimeFormatter.ofPattern(pattern, locale).format(label.date)
    }
}

@Composable
private fun ChatBubble(
    row: ChatTimelineItem.Message,
    translated: String?,
    showOriginal: Boolean,
    clock: ChatClock,
    onToggleOriginal: () -> Unit,
    t: (UiTextKey) -> String,
) {
    val colors = MaterialTheme.colorScheme
    val container = if (row.isMine) colors.primaryContainer else colors.surfaceContainerHigh
    val content = if (row.isMine) colors.onPrimaryContainer else colors.onSurface
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = if (row.isFirstInGroup) AppSpacing.small else 2.dp),
        horizontalArrangement = if (row.isMine) Arrangement.End else Arrangement.Start,
    ) {
        Surface(
            modifier = Modifier.widthIn(max = BubbleMaxWidth),
            shape = bubbleShape(row),
            color = container,
            contentColor = content,
        ) {
            Column(modifier = Modifier.padding(horizontal = AppSpacing.medium, vertical = AppSpacing.small)) {
                Text(text = translated ?: row.message.content, style = MaterialTheme.typography.bodyLarge)
                if (translated != null) {
                    OriginalText(row.message.content, showOriginal, onToggleOriginal, t)
                }
                if (row.isLastInGroup) {
                    BubbleFooter(row, translated != null, clock, t)
                }
            }
        }
    }
}

/** The original under a translated message, behind a small "Show original" toggle. */
@Composable
private fun ColumnScope.OriginalText(
    original: String,
    showOriginal: Boolean,
    onToggle: () -> Unit,
    t: (UiTextKey) -> String,
) {
    if (showOriginal) {
        Text(
            text = original,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = AppSpacing.extraSmall),
        )
    }
    TextButton(
        onClick = onToggle,
        contentPadding = PaddingValues(horizontal = 0.dp),
        modifier = Modifier.align(Alignment.Start),
    ) {
        Text(
            text = t(if (showOriginal) UiTextKey.ChatHideOriginal else UiTextKey.ChatShowOriginal),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Composable
private fun ColumnScope.BubbleFooter(
    row: ChatTimelineItem.Message,
    isTranslated: Boolean,
    clock: ChatClock,
    t: (UiTextKey) -> String,
) {
    val time = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)
        .withLocale(clock.locale)
        .format(Instant.ofEpochSecond(row.message.createdAt.seconds).atZone(clock.zone))
    Text(
        text = if (isTranslated) "${t(UiTextKey.ChatTranslatedLabel)} · $time" else time,
        style = MaterialTheme.typography.labelSmall,
        color = if (row.isMine) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .align(Alignment.End)
            .padding(top = AppSpacing.extraSmall),
    )
}

/**
 * Round bubbles. On the sender's side the corners between bubbles of one
 * group are small, and the last bubble has a small bottom corner, like a tail.
 */
private fun bubbleShape(row: ChatTimelineItem.Message): RoundedCornerShape {
    val round = AppCorners.large
    val top = if (row.isFirstInGroup) round else BubbleJoinCorner
    return if (row.isMine) {
        RoundedCornerShape(topStart = round, topEnd = top, bottomEnd = BubbleJoinCorner, bottomStart = round)
    } else {
        RoundedCornerShape(topStart = top, topEnd = round, bottomEnd = round, bottomStart = BubbleJoinCorner)
    }
}

/**
 * The input row. The field stays enabled while a message is sent, so it
 * keeps focus and the keyboard stays open for the next message. The
 * keyboard's Send key sends too.
 */
@Composable
private fun ChatInputRow(
    text: String,
    isSending: Boolean,
    isBlocked: Boolean,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit,
    t: (UiTextKey) -> String,
) {
    val canSend = text.isNotBlank() && !isSending && !isBlocked
    Surface(modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceContainer) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.medium, vertical = AppSpacing.small),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text(t(if (isBlocked) UiTextKey.ChatBlockedCannotSend else UiTextKey.ChatInputPlaceholder))
                },
                maxLines = 4,
                enabled = !isBlocked,
                shape = RoundedCornerShape(AppCorners.extraLarge),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Send,
                ),
                keyboardActions = KeyboardActions(onSend = { if (canSend) onSend() }),
            )
            FilledIconButton(
                onClick = onSend,
                enabled = canSend,
                modifier = Modifier.size(AppSizes.minTouchTarget),
            ) {
                if (isSending) {
                    CircularProgressIndicator(modifier = Modifier.size(AppSizes.iconSmall), strokeWidth = 2.dp)
                } else {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = t(UiTextKey.ChatSendButton))
                }
            }
        }
    }
}
