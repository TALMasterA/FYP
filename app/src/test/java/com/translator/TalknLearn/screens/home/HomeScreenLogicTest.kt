package com.translator.TalknLearn.screens.home

import com.google.firebase.Timestamp
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/** Rules behind the Home dashboard (Phase 3). */
class HomeScreenLogicTest {

    private fun record(id: String, seconds: Long, source: String = "hello", target: String = "你好") =
        TranslationRecord(id = id, sourceText = source, targetText = target, timestamp = Timestamp(seconds, 0))

    private val loggedIn = AuthState.LoggedIn(User(uid = "u1", email = "amy@example.com"))

    @Test
    fun `recent translations are the newest three`() {
        val records = listOf(record("a", 10), record("b", 40), record("c", 20), record("d", 30))
        assertEquals(listOf("b", "d", "c"), recentTranslations(records).map { it.id })
    }

    @Test
    fun `recent translations skip records without text`() {
        val records = listOf(record("empty", 50, target = " "), record("ok", 10))
        assertEquals(listOf("ok"), recentTranslations(records).map { it.id })
    }

    @Test
    fun `guests never see history`() {
        val state = buildHomeUiState(AuthState.LoggedOut, listOf(record("a", 1)))
        assertFalse(state.isLoggedIn)
        assertTrue(state.recentTranslations.isEmpty())
    }

    @Test
    fun `signed-in users see their recent history`() {
        val state = buildHomeUiState(loggedIn, listOf(record("a", 1)))
        assertTrue(state.isLoggedIn)
        assertEquals(listOf("a"), state.recentTranslations.map { it.id })
    }

    @Test
    fun `loading state is not signed in`() {
        assertFalse(HomeUiState().isLoggedIn)
    }

    @Test
    fun `display name prefers the username`() {
        assertEquals("amy_l", homeDisplayName("amy_l", "amy@example.com"))
    }

    @Test
    fun `display name falls back to the email prefix`() {
        assertEquals("amy", homeDisplayName(" ", "amy@example.com"))
        assertEquals("amy", homeDisplayName(null, "amy@example.com"))
    }

    @Test
    fun `no display name without username or email`() {
        assertNull(homeDisplayName(null, null))
        assertNull(homeDisplayName(null, "@example.com"))
    }

    @Test
    fun `preview keeps short text on one line`() {
        assertEquals("good morning", homePreview("  good\n morning "))
    }

    @Test
    fun `preview cuts long text with an ellipsis`() {
        val preview = homePreview("a".repeat(100), maxChars = 10)
        assertEquals("aaaaaaaaaa…", preview)
    }

    // ── Today's goal and streak (Phase 4 part 4) ─────────────────────

    @Test
    fun `no summary until the progress has loaded`() {
        assertNull(buildHomeUiState(loggedIn, listOf(record("a", 1)), progress = null).summary)
    }

    @Test
    fun `guests never get a summary`() {
        assertNull(buildHomeUiState(AuthState.LoggedOut, emptyList(), progress = LearningProgress()).summary)
    }

    @Test
    fun `summary counts saved activity and today's translations`() {
        val today = LocalDate.of(2026, 11, 29)
        val todayDay = today.toEpochDay()
        val progress = LearningProgress(dailyGoal = 5, activity = mapOf(todayDay to 2, todayDay - 1 to 4))

        val summary = buildHomeUiState(loggedIn, emptyList(), progress, todayDay, listOf(todayDay)).summary!!

        assertEquals(3, summary.todayCount)
        assertEquals(5, summary.dailyGoal)
        assertEquals(2, summary.currentStreak)
    }

    @Test
    fun `summary includes activity beyond the visible history limit`() {
        val today = LocalDate.of(2026, 11, 29).toEpochDay()
        val days = List(42) { today } + listOf(today - 1, today - 2)

        val summary = buildHomeUiState(loggedIn, emptyList(), LearningProgress(), today, days).summary!!

        assertEquals(42, summary.todayCount)
        assertEquals(3, summary.currentStreak)
        assertEquals(listOf(1, 1, 42), summary.calendar.takeLast(3))
    }
}
