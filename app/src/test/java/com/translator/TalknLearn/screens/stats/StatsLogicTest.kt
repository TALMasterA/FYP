package com.translator.TalknLearn.screens.stats

import com.translator.TalknLearn.domain.learning.FakeLearningProgressRepository
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.screens.home.progressFor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/** Rules behind the Stats screen and the shared progress flow (Phase 4 part 4). */
class StatsLogicTest {

    private val today = LocalDate.of(2026, 11, 29).toEpochDay()

    @Test
    fun `top languages skip the primary language and sort by count`() {
        val counts = mapOf("en-US" to 50, "ja-JP" to 10, "fr-FR" to 30, "de-DE" to 10, "ko-KR" to 0)
        assertEquals(
            listOf("fr-FR" to 30, "de-DE" to 10, "ja-JP" to 10),
            topLanguages(counts, primaryLanguageCode = "en-US"),
        )
    }

    @Test
    fun `top languages keep only the limit`() {
        val counts = (1..8).associate { "l$it" to it }
        assertEquals(listOf("l8", "l7"), topLanguages(counts, "en-US", limit = 2).map { it.first })
    }

    @Test
    fun `quiz scores are oldest first in whole percent`() {
        val newestFirst = listOf(QuizAttempt(percentage = 87.6f), QuizAttempt(percentage = 40f))
        assertEquals(listOf(40, 88), quizScores(newestFirst))
    }

    @Test
    fun `stats state is loading until the progress arrives`() {
        val loading = buildStatsUiState(null, emptyList(), emptyMap(), "en-US", emptyList(), today)
        assertTrue(loading.isLoading)
        assertNull(loading.summary)

        val loaded = buildStatsUiState(
            progress = LearningProgress(dailyGoal = 5),
            translationDays = listOf(today),
            languageCounts = emptyMap(),
            primaryLanguageCode = "en-US",
            quizScores = listOf(70),
            today = today,
        )
        assertEquals(1, loaded.summary?.todayCount)
        assertEquals(listOf(70), loaded.quizScores)
    }

    @Test
    fun `week labels are the days of the month, oldest first`() {
        assertEquals(listOf("23", "24", "25", "26", "27", "28", "29"), weekDayLabels(today))
    }

    @Test
    fun `calendar level follows the goal`() {
        assertEquals(CalendarLevel.None, calendarLevel(0, 10))
        assertEquals(CalendarLevel.Some, calendarLevel(4, 10))
        assertEquals(CalendarLevel.Goal, calendarLevel(10, 10))
    }

    @Test
    fun `progress flow is null for guests and starts with null for users`() = runTest {
        val repo = FakeLearningProgressRepository(LearningProgress(dailyGoal = 20))
        val guest = progressFor(MutableStateFlow(AuthState.LoggedOut), repo).take(1).toList()
        assertEquals(listOf<LearningProgress?>(null), guest)

        val user = AuthState.LoggedIn(User(uid = "u1"))
        val values = progressFor(MutableStateFlow(user), repo).take(2).toList()
        assertEquals(listOf(null, LearningProgress(dailyGoal = 20)), values)
        assertEquals(listOf("u1"), repo.observedUids)
    }
}
