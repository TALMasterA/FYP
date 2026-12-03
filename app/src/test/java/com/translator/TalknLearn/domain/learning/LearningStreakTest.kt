package com.translator.TalknLearn.domain.learning

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZoneOffset

/** Streak and daily-goal maths behind Home and the Stats screen (Phase 4 part 4). */
class LearningStreakTest {

    private val today = LocalDate.of(2026, 11, 29).toEpochDay()

    @Test
    fun `streak counts days in a row ending today`() {
        assertEquals(3, LearningStreak.currentStreak(setOf(today, today - 1, today - 2, today - 4), today))
    }

    @Test
    fun `streak that ended yesterday is still current`() {
        assertEquals(2, LearningStreak.currentStreak(setOf(today - 1, today - 2), today))
    }

    @Test
    fun `streak is lost after a missed day`() {
        assertEquals(0, LearningStreak.currentStreak(setOf(today - 2, today - 3), today))
    }

    @Test
    fun `no activity means no streak`() {
        assertEquals(0, LearningStreak.currentStreak(emptySet(), today))
        assertEquals(0, LearningStreak.longestStreak(emptySet()))
    }

    @Test
    fun `longest streak finds the longest run`() {
        val days = setOf(1L, 2L, 3L, 10L, 11L, 12L, 13L, 20L)
        assertEquals(4, LearningStreak.longestStreak(days))
    }

    @Test
    fun `merge adds one action per translation`() {
        val merged = LearningStreak.mergeActivity(mapOf(today to 2, today - 1 to 0), listOf(today, today, today - 3))
        assertEquals(mapOf(today to 4, today - 3 to 1), merged)
    }

    @Test
    fun `last days are oldest first and end today`() {
        val values = LearningStreak.lastDays(mapOf(today to 5, today - 2 to 1), today, 3)
        assertEquals(listOf(1, 0, 5), values)
    }

    @Test
    fun `summary fills the week and the calendar`() {
        val summary = LearningStreak.summarize(
            LearningProgress(dailyGoal = 3, activity = mapOf(today to 1, today - 1 to 3)),
            translationDays = listOf(today),
            today = today,
        )
        assertEquals(2, summary.todayCount)
        assertEquals(2, summary.currentStreak)
        assertEquals(2, summary.bestStreak)
        assertEquals(LearningStreak.WEEK_DAYS, summary.lastWeek.size)
        assertEquals(LearningStreak.CALENDAR_DAYS, summary.calendar.size)
        assertEquals(listOf(3, 2), summary.lastWeek.takeLast(2))
        assertFalse(summary.goalReached)
    }

    @Test
    fun `goal progress is capped at one`() {
        val reached = LearningSummary(todayCount = 15, dailyGoal = 10)
        assertTrue(reached.goalReached)
        assertEquals(1f, reached.goalProgress)
        assertEquals(0.5f, LearningSummary(todayCount = 5, dailyGoal = 10).goalProgress)
    }

    @Test
    fun `epoch day follows the time zone`() {
        // 2026-01-01 23:30 UTC is already 2 January in Tokyo.
        val millis = LocalDate.of(2026, 1, 1).atTime(23, 30).toInstant(ZoneOffset.UTC).toEpochMilli()
        assertEquals(LocalDate.of(2026, 1, 1).toEpochDay(), LearningStreak.epochDayOf(millis, ZoneOffset.UTC))
        assertEquals(LocalDate.of(2026, 1, 2).toEpochDay(), LearningStreak.epochDayOf(millis, ZoneId.of("Asia/Tokyo")))
    }
}
