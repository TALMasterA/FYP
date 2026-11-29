package com.translator.TalknLearn.domain.learning

import com.translator.TalknLearn.domain.learning.ReviewScheduler.MAX_INTERVAL_DAYS
import com.translator.TalknLearn.domain.learning.ReviewScheduler.MAX_NEW_PER_SESSION
import com.translator.TalknLearn.domain.learning.ReviewScheduler.MAX_SESSION_SIZE
import com.translator.TalknLearn.domain.learning.ReviewScheduler.MAX_TRACKED_CARDS
import com.translator.TalknLearn.domain.learning.ReviewScheduler.MIN_EASE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tests for the SM-2 scheduler and the session picker. */
class ReviewSchedulerTest {

    private val today = 20_000L

    // ── schedule ─────────────────────────────────────────────────────

    @Test
    fun `new card graded Good is due tomorrow`() {
        val c = ReviewScheduler.schedule(null, ReviewGrade.Good, today)
        assertEquals(1, c.intervalDays)
        assertEquals(1, c.repetitions)
        assertEquals(today + 1, c.dueEpochDay)
        assertEquals(2.5, c.ease, 1e-9)
    }

    @Test
    fun `second Good is six days then grows by ease`() {
        val first = ReviewScheduler.schedule(null, ReviewGrade.Good, today)
        val second = ReviewScheduler.schedule(first, ReviewGrade.Good, today + 1)
        assertEquals(6, second.intervalDays)
        val third = ReviewScheduler.schedule(second, ReviewGrade.Good, today + 7)
        assertEquals(15, third.intervalDays) // 6 * 2.5
        assertEquals(3, third.repetitions)
        assertEquals(today + 7 + 15, third.dueEpochDay)
    }

    @Test
    fun `Again resets repetitions and lowers ease`() {
        val card = ReviewCard(intervalDays = 15, ease = 2.5, repetitions = 3, dueEpochDay = today)
        val c = ReviewScheduler.schedule(card, ReviewGrade.Again, today)
        assertEquals(0, c.repetitions)
        assertEquals(1, c.intervalDays)
        assertEquals(today + 1, c.dueEpochDay)
        assertEquals(2.5 - 0.54, c.ease, 1e-9)
    }

    @Test
    fun `ease never goes below the minimum`() {
        var card: ReviewCard? = null
        repeat(10) { card = ReviewScheduler.schedule(card, ReviewGrade.Again, today) }
        assertEquals(MIN_EASE, card!!.ease, 1e-9)
    }

    @Test
    fun `Easy raises ease and Hard lowers it`() {
        assertEquals(2.6, ReviewScheduler.schedule(null, ReviewGrade.Easy, today).ease, 1e-9)
        assertEquals(2.36, ReviewScheduler.schedule(null, ReviewGrade.Hard, today).ease, 1e-9)
    }

    @Test
    fun `buttons show different times once a card has been seen`() {
        val seen = ReviewCard(intervalDays = 1, ease = 2.5, repetitions = 1, dueEpochDay = today)
        val hard = ReviewScheduler.previewInterval(seen, ReviewGrade.Hard)
        val good = ReviewScheduler.previewInterval(seen, ReviewGrade.Good)
        val easy = ReviewScheduler.previewInterval(seen, ReviewGrade.Easy)
        assertEquals(1, ReviewScheduler.previewInterval(seen, ReviewGrade.Again))
        assertTrue("$hard < $good < $easy", hard < good && good < easy)
    }

    @Test
    fun `Easy on a new card is longer than Good`() {
        assertEquals(1, ReviewScheduler.previewInterval(null, ReviewGrade.Good))
        assertEquals(2, ReviewScheduler.previewInterval(null, ReviewGrade.Easy))
        assertEquals(1, ReviewScheduler.previewInterval(null, ReviewGrade.Hard))
    }

    @Test
    fun `interval is capped`() {
        val card = ReviewCard(intervalDays = 300, ease = 2.5, repetitions = 8, dueEpochDay = today)
        assertEquals(MAX_INTERVAL_DAYS, ReviewScheduler.schedule(card, ReviewGrade.Easy, today).intervalDays)
    }

    @Test
    fun `isDue on and after the due day`() {
        val card = ReviewCard(dueEpochDay = today)
        assertTrue(ReviewScheduler.isDue(card, today))
        assertTrue(ReviewScheduler.isDue(card, today + 3))
        assertFalse(ReviewScheduler.isDue(card, today - 1))
    }

    // ── pickSession ──────────────────────────────────────────────────

    private fun due(day: Long) = ReviewCard(intervalDays = 1, repetitions = 1, dueEpochDay = day)

    @Test
    fun `due cards come first, most overdue first, then new words`() {
        val deck = listOf("a", "b", "c", "d", "e")
        val cards = mapOf("a" to due(today), "b" to due(today + 5), "c" to due(today - 3))
        assertEquals(listOf("c", "a", "d", "e"), ReviewScheduler.pickSession(deck, cards, today))
    }

    @Test
    fun `new words are limited per session`() {
        val deck = (1..50).map { "w$it" }
        val session = ReviewScheduler.pickSession(deck, emptyMap(), today)
        assertEquals(deck.take(MAX_NEW_PER_SESSION), session)
    }

    @Test
    fun `session size is capped and due cards fill it first`() {
        val deck = (1..40).map { "w$it" }
        val cards = deck.take(30).associateWith { due(today) }
        val session = ReviewScheduler.pickSession(deck, cards, today)
        assertEquals(MAX_SESSION_SIZE, session.size)
        assertTrue(session.all { it in cards })
    }

    @Test
    fun `no new words once the tracked cap is reached`() {
        val deck = (1..MAX_TRACKED_CARDS + 5).map { "w$it" }
        val cards = deck.take(MAX_TRACKED_CARDS).associateWith { due(today + 10) }
        assertTrue(ReviewScheduler.pickSession(deck, cards, today).isEmpty())
    }

    @Test
    fun `cards no longer in the deck are ignored`() {
        val cards = mapOf("gone" to due(today - 1))
        assertEquals(listOf("a"), ReviewScheduler.pickSession(listOf("a"), cards, today))
    }

    @Test
    fun `daysUntilNextDue uses the earliest deck card`() {
        val deck = listOf("a", "b")
        val cards = mapOf("a" to due(today + 4), "b" to due(today + 2), "gone" to due(today))
        assertEquals(2L, ReviewScheduler.daysUntilNextDue(deck, cards, today))
        assertNull(ReviewScheduler.daysUntilNextDue(deck, emptyMap(), today))
    }
}
