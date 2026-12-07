package com.translator.TalknLearn.data.history

import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.doSuspendableAnswer
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.stub
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.util.Date

@OptIn(ExperimentalCoroutinesApi::class)
class SharedHistoryDataSourceExtendedLogicTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `a default start preserves an expanded history limit until it is reset explicitly`() = runTest(dispatcher) {
        val repo = mock<FirestoreHistoryRepository>()
        whenever(repo.getHistory(UserId("u1"), 60L)).thenReturn(MutableStateFlow(emptyList()))
        whenever(repo.getHistory(UserId("u1"), 30L)).thenReturn(flowOf(emptyList()))
        val history = SharedHistoryDataSource(repo)
        history.startObserving("u1", 60)
        runCurrent()

        history.startObserving("u1")
        runCurrent()

        verify(repo, never()).getHistory(UserId("u1"), 30L)
        history.updateLimit(30)
        runCurrent()
        verify(repo).getHistory(UserId("u1"), 30L)
        history.stopObserving()
    }

    @Test
    fun `daily activity reads beyond the display limit without expanding the live listener`() = runTest(dispatcher) {
        val repo = mock<FirestoreHistoryRepository>()
        val displayed = List(30) { record("record-$it", day = 50) }
        val older = List(12) { "old-$it" to millis(day = 50) }.toMap() + ("older" to millis(day = 49))
        val full = displayed.associate { it.id to it.timestamp.toDate().time } + older
        whenever(repo.getHistory(UserId("u1"), 30L)).thenReturn(flowOf(displayed))
        whenever(repo.getTranslationTimes(UserId("u1"))).thenReturn(full)
        val history = SharedHistoryDataSource(repo)

        history.startObserving("u1")
        advanceUntilIdle()

        assertEquals(displayed, history.historyRecords.value)
        assertEquals(List(42) { 50L } + 49L, history.translationDays.value!!.sorted().reversed())
        verify(repo).getHistory(UserId("u1"), 30L)
        history.stopObserving()
    }

    @Test
    fun `new translations are merged in without reading the whole history again`() = runTest(dispatcher) {
        val repo = mock<FirestoreHistoryRepository>()
        val first = List(30) { record("r$it", day = 50) }
        val live = MutableStateFlow(first)
        whenever(repo.getHistory(UserId("u1"), 30L)).thenReturn(live)
        whenever(repo.getTranslationTimes(UserId("u1")))
            .thenReturn(first.associate { it.id to it.timestamp.toDate().time } + ("old" to millis(day = 40)))
        var now = 0L
        val history = SharedHistoryDataSource(repo) { now }
        history.startObserving("u1")
        advanceUntilIdle()

        // Two new translations on day 51 push the two oldest visible records out.
        live.value = listOf(record("n1", day = 51), record("n2", day = 51)) + first.take(28)
        advanceUntilIdle()

        verify(repo, times(1)).getTranslationTimes(UserId("u1"))
        val days = history.translationDays.value!!
        assertEquals(2, days.count { it == 51L })
        assertEquals(30, days.count { it == 50L })
        assertEquals(1, days.count { it == 40L })

        // After the refresh window, the next change reads the full history again.
        now = SharedHistoryDataSource.FULL_ACTIVITY_REFRESH_MS
        live.value = listOf(record("n3", day = 51)) + live.value.take(29)
        advanceUntilIdle()
        verify(repo, times(2)).getTranslationTimes(UserId("u1"))
        history.stopObserving()
    }

    @Test
    fun `merge drops deleted records in the visible range and keeps older ones`() {
        val baseline = mapOf("a" to millis(10), "b" to millis(20), "c" to millis(30), "gone" to millis(25))
        val visible = listOf(record("c", day = 30), record("b", day = 20), record("new", day = 31))

        val merged = SharedHistoryDataSource.mergeActivityTimes(baseline, visible)

        assertEquals(setOf("a", "b", "c", "new"), merged.keys)
        assertEquals(baseline, SharedHistoryDataSource.mergeActivityTimes(baseline, emptyList()))
    }

    @Test
    fun `switching accounts clears history and ignores a late count response`() = runTest(dispatcher) {
        val repo = mock<FirestoreHistoryRepository>()
        val response = CompletableDeferred<Map<String, Int>>()
        whenever(repo.getHistory(UserId("old"), 30L))
            .thenReturn(flowOf(listOf(TranslationRecord(id = "old-record"))))
        whenever(repo.getHistory(UserId("new"), 30L)).thenReturn(flowOf(emptyList()))
        whenever(repo.getLanguageCounts(UserId("old"), LanguageCode("en"))).thenReturn(mapOf("ja" to 8))
        whenever(repo.getLanguageCounts(UserId("new"), LanguageCode("en"))).thenReturn(mapOf("fr" to 2))
        val history = SharedHistoryDataSource(repo)
        history.startObserving("old")
        runCurrent()
        history.refreshLanguageCounts("en")
        assertEquals(mapOf("ja" to 8), history.languageCounts.value)

        repo.stub {
            onBlocking { getLanguageCounts(UserId("old"), LanguageCode("en")) } doSuspendableAnswer { response.await() }
        }
        val pending = launch { history.forceRefreshLanguageCounts("en") }
        runCurrent()

        history.startObserving("new")
        assertTrue(history.historyRecords.value.isEmpty())
        assertTrue(history.languageCounts.value.isEmpty())
        assertNull(history.translationDays.value)
        history.refreshLanguageCounts("en")
        response.complete(mapOf("ja" to 20))
        pending.join()

        assertEquals(mapOf("fr" to 2), history.languageCounts.value)
        history.stopObserving()
    }

    private fun millis(day: Long): Long = day * DAY_MS + DAY_MS / 2

    private fun record(id: String, day: Long) =
        TranslationRecord(id = id, timestamp = Timestamp(Date(millis(day))))

    private companion object {
        const val DAY_MS = 24 * 60 * 60 * 1000L
    }
}
