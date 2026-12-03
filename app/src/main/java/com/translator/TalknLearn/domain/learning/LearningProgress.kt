package com.translator.TalknLearn.domain.learning

import java.time.Instant
import java.time.ZoneId

/**
 * The saved part of the learning progress: the daily goal and how many
 * review cards and quiz answers were done on each day.
 *
 * Translations are not saved here. They are counted from the history
 * records the app already listens to, so the translate path needs no extra
 * write (see [LearningStreak.summarize]).
 */
data class LearningProgress(
    val dailyGoal: Int = DEFAULT_DAILY_GOAL,
    /** Local epoch day to the number of review cards graded and quiz answers on that day. */
    val activity: Map<Long, Int> = emptyMap(),
) {
    companion object {
        const val DEFAULT_DAILY_GOAL = 10

        /** The goals the user can pick on the Stats screen. */
        val GOAL_OPTIONS = listOf(5, 10, 20, 30)
    }
}

/** What Home and the Stats screen show, built by [LearningStreak.summarize]. */
data class LearningSummary(
    val todayCount: Int = 0,
    val dailyGoal: Int = LearningProgress.DEFAULT_DAILY_GOAL,
    /** Days in a row with any activity, ending today (or yesterday, so the streak is not lost before today's first action). */
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    /** Activity for the last [LearningStreak.WEEK_DAYS] days, oldest first; the last item is today. */
    val lastWeek: List<Int> = List(LearningStreak.WEEK_DAYS) { 0 },
    /** Activity for the last [LearningStreak.CALENDAR_DAYS] days, oldest first; the last item is today. */
    val calendar: List<Int> = List(LearningStreak.CALENDAR_DAYS) { 0 },
) {
    val goalReached: Boolean get() = todayCount >= dailyGoal

    /** Today's share of the goal, from 0 to 1. */
    val goalProgress: Float get() = if (dailyGoal <= 0) 1f else (todayCount.toFloat() / dailyGoal).coerceIn(0f, 1f)
}

/** Pure streak and daily-goal maths. Days are local epoch days ([java.time.LocalDate.toEpochDay]). */
object LearningStreak {
    const val WEEK_DAYS = 7
    const val CALENDAR_WEEKS = 12
    const val CALENDAR_DAYS = CALENDAR_WEEKS * WEEK_DAYS

    /** The local epoch day of a time in milliseconds. */
    fun epochDayOf(epochMillis: Long, zone: ZoneId = ZoneId.systemDefault()): Long =
        Instant.ofEpochMilli(epochMillis).atZone(zone).toLocalDate().toEpochDay()

    /** Adds one action for each translation day to the saved activity. */
    fun mergeActivity(saved: Map<Long, Int>, translationDays: List<Long>): Map<Long, Int> {
        val merged = saved.filterValues { it > 0 }.toMutableMap()
        translationDays.forEach { day -> merged[day] = (merged[day] ?: 0) + 1 }
        return merged
    }

    /**
     * Days in a row with activity, ending today. If today has nothing yet,
     * the streak ending yesterday still counts.
     */
    fun currentStreak(activeDays: Set<Long>, today: Long): Int {
        var day = if (today in activeDays) today else today - 1
        var count = 0
        while (day in activeDays) {
            count++
            day--
        }
        return count
    }

    /** The longest run of days in a row in [activeDays]. */
    fun longestStreak(activeDays: Set<Long>): Int {
        var best = 0
        var run = 0
        var previous: Long? = null
        activeDays.sorted().forEach { day ->
            run = if (previous == day - 1) run + 1 else 1
            best = maxOf(best, run)
            previous = day
        }
        return best
    }

    /** The counts for the [count] days ending [today], oldest first. */
    fun lastDays(activity: Map<Long, Int>, today: Long, count: Int): List<Int> =
        (count - 1 downTo 0).map { activity[today - it] ?: 0 }

    /** Builds the summary from the saved progress and the days of the loaded translations. */
    fun summarize(progress: LearningProgress, translationDays: List<Long>, today: Long): LearningSummary {
        val activity = mergeActivity(progress.activity, translationDays)
        val activeDays = activity.keys
        return LearningSummary(
            todayCount = activity[today] ?: 0,
            dailyGoal = progress.dailyGoal,
            currentStreak = currentStreak(activeDays, today),
            bestStreak = longestStreak(activeDays),
            lastWeek = lastDays(activity, today, WEEK_DAYS),
            calendar = lastDays(activity, today, CALENDAR_DAYS),
        )
    }
}
