package com.translator.TalknLearn.screens.friends

import com.translator.TalknLearn.model.friends.FriendMessage
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/** Messages from the same sender closer than this join one group of bubbles. */
internal const val CHAT_GROUP_GAP_SECONDS = 5 * 60L

/** One row of the chat list: a day header, or a message bubble. */
sealed interface ChatTimelineItem {
    /** A stable key for the `LazyColumn`. */
    val key: String

    data class DayHeader(val date: LocalDate) : ChatTimelineItem {
        override val key: String = "day_$date"
    }

    /**
     * A message and its place in a group. Only the first bubble of a group
     * has a little space above it; only the last one shows the time and the
     * pointed corner.
     */
    data class Message(
        val message: FriendMessage,
        val isMine: Boolean,
        val isFirstInGroup: Boolean,
        val isLastInGroup: Boolean,
    ) : ChatTimelineItem {
        override val key: String = message.messageId
    }
}

/** How a day header reads: "Today", "Yesterday", or a date (with the year only when it is not this year). */
sealed interface ChatDayLabel {
    data object Today : ChatDayLabel
    data object Yesterday : ChatDayLabel
    data class Date(val date: LocalDate, val showYear: Boolean) : ChatDayLabel
}

/**
 * Turns messages (oldest first) into list rows: a [ChatTimelineItem.DayHeader]
 * before the first message of each day, then each message marked with its
 * place in a group. A group is a run of messages from one sender on one day,
 * each within [CHAT_GROUP_GAP_SECONDS] of the one before.
 */
fun buildChatTimeline(
    messages: List<FriendMessage>,
    currentUserId: String,
    zone: ZoneId = ZoneId.systemDefault(),
): List<ChatTimelineItem> {
    val days = messages.map { it.localDate(zone) }
    val items = ArrayList<ChatTimelineItem>(messages.size + days.distinct().size)
    messages.forEachIndexed { i, message ->
        if (i == 0 || days[i] != days[i - 1]) items += ChatTimelineItem.DayHeader(days[i])
        val joinsPrevious = i > 0 && sameGroup(messages[i - 1], message, days[i - 1], days[i])
        val joinsNext = i < messages.lastIndex && sameGroup(message, messages[i + 1], days[i], days[i + 1])
        items += ChatTimelineItem.Message(
            message = message,
            isMine = message.senderId == currentUserId,
            isFirstInGroup = !joinsPrevious,
            isLastInGroup = !joinsNext,
        )
    }
    return items
}

/** The label for a day header, compared with [today]. */
fun chatDayLabel(date: LocalDate, today: LocalDate): ChatDayLabel = when (date) {
    today -> ChatDayLabel.Today
    today.minusDays(1) -> ChatDayLabel.Yesterday
    else -> ChatDayLabel.Date(date, showYear = date.year != today.year)
}

/**
 * Puts loaded older messages and the live window together: one copy of each
 * message (the live one wins, as it may be newer, for example now read),
 * oldest first. The live listener only covers the newest messages, so
 * without this a new message would drop the older pages the user loaded.
 */
fun mergeChatMessages(older: List<FriendMessage>, live: List<FriendMessage>): List<FriendMessage> {
    if (older.isEmpty()) return live
    val liveIds = live.mapTo(HashSet()) { it.messageId }
    return (older.filter { it.messageId !in liveIds } + live).sortedBy { it.createdAt }
}

private fun sameGroup(a: FriendMessage, b: FriendMessage, dayA: LocalDate, dayB: LocalDate): Boolean =
    a.senderId == b.senderId &&
        dayA == dayB &&
        b.createdAt.seconds - a.createdAt.seconds <= CHAT_GROUP_GAP_SECONDS

private fun FriendMessage.localDate(zone: ZoneId): LocalDate =
    Instant.ofEpochSecond(createdAt.seconds, createdAt.nanoseconds.toLong()).atZone(zone).toLocalDate()
