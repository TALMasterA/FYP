package com.translator.TalknLearn.screens.friends

import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.friends.FriendMessage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset

class ChatTimelineTest {

    private val zone = ZoneOffset.UTC
    private val me = "me"
    private val friend = "friend"

    private fun msg(id: String, sender: String, at: LocalDateTime) = FriendMessage(
        messageId = id,
        senderId = sender,
        content = id,
        createdAt = Timestamp(at.toEpochSecond(zone), 0),
    )

    private fun day(d: Int, h: Int, m: Int) = LocalDateTime.of(2026, 12, d, h, m)

    /** Short text for the rows: "#date" for a header, "id[first,last]" for a message. */
    private fun shape(items: List<ChatTimelineItem>) = items.map {
        when (it) {
            is ChatTimelineItem.DayHeader -> "#${it.date}"
            is ChatTimelineItem.Message -> {
                val first = if (it.isFirstInGroup) "F" else ""
                val last = if (it.isLastInGroup) "L" else ""
                "${it.message.messageId}[$first$last]"
            }
        }
    }

    @Test
    fun `no messages give no rows`() {
        assertTrue(buildChatTimeline(emptyList(), me, zone).isEmpty())
    }

    @Test
    fun `a day header comes before the first message of each day`() {
        val rows = buildChatTimeline(
            listOf(msg("a", friend, day(1, 23, 58)), msg("b", friend, day(2, 0, 1))),
            me,
            zone,
        )
        // Three minutes apart, but on different days, so they are two groups.
        assertEquals(listOf("#2026-12-01", "a[FL]", "#2026-12-02", "b[FL]"), shape(rows))
    }

    @Test
    fun `messages from one sender within five minutes form one group`() {
        val rows = buildChatTimeline(
            listOf(
                msg("a", me, day(3, 10, 0)),
                msg("b", me, day(3, 10, 4)),
                msg("c", me, day(3, 10, 9)),
                msg("d", friend, day(3, 10, 10)),
                msg("e", me, day(3, 10, 11)),
            ),
            me,
            zone,
        )
        assertEquals(listOf("#2026-12-03", "a[F]", "b[]", "c[L]", "d[FL]", "e[FL]"), shape(rows))
        val first = rows[1] as ChatTimelineItem.Message
        val friends = rows[4] as ChatTimelineItem.Message
        assertTrue(first.isMine)
        assertEquals(false, friends.isMine)
    }

    @Test
    fun `a gap of more than five minutes starts a new group`() {
        val rows = buildChatTimeline(
            listOf(msg("a", me, day(3, 10, 0)), msg("b", me, day(3, 10, 6))),
            me,
            zone,
        )
        assertEquals(listOf("#2026-12-03", "a[FL]", "b[FL]"), shape(rows))
    }

    @Test
    fun `row keys are unique and stable`() {
        val rows = buildChatTimeline(listOf(msg("a", me, day(3, 10, 0))), me, zone)
        assertEquals(listOf("day_2026-12-03", "a"), rows.map { it.key })
    }

    @Test
    fun `day labels say today, yesterday, or the date with the year only when needed`() {
        val today = LocalDate.of(2026, 1, 2)
        assertSame(ChatDayLabel.Today, chatDayLabel(today, today))
        assertSame(ChatDayLabel.Yesterday, chatDayLabel(LocalDate.of(2026, 1, 1), today))
        // The day before yesterday is last year here, so it shows the year.
        val lastYear = LocalDate.of(2025, 12, 31)
        assertEquals(ChatDayLabel.Date(lastYear, showYear = true), chatDayLabel(lastYear, today))
        val march = LocalDate.of(2026, 3, 1)
        assertEquals(ChatDayLabel.Date(march, showYear = false), chatDayLabel(march, LocalDate.of(2026, 3, 9)))
    }

    @Test
    fun `merge keeps one copy of each message, live copy first, oldest first`() {
        val older = listOf(msg("a", me, day(1, 9, 0)), msg("b", me, day(1, 9, 1)).copy(isRead = false))
        val live = listOf(msg("b", me, day(1, 9, 1)).copy(isRead = true), msg("c", me, day(1, 9, 2)))
        val merged = mergeChatMessages(older, live)
        assertEquals(listOf("a", "b", "c"), merged.map { it.messageId })
        assertTrue(merged[1].isRead)
        assertSame(live, mergeChatMessages(emptyList(), live))
    }
}
