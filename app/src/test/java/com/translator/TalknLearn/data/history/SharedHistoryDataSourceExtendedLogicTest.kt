package com.translator.TalknLearn.data.history

import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.MutableStateFlow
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
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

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
        val displayed = List(30) { TranslationRecord(id = "record-$it") }
        val activity = List(42) { 50L } + 49L
        whenever(repo.getHistory(UserId("u1"), 30L)).thenReturn(flowOf(displayed))
        whenever(repo.getTranslationDays(UserId("u1"))).thenReturn(activity)
        val history = SharedHistoryDataSource(repo)

        history.startObserving("u1")
        advanceUntilIdle()

        assertEquals(displayed, history.historyRecords.value)
        assertEquals(activity, history.translationDays.value)
        verify(repo).getHistory(UserId("u1"), 30L)
        history.stopObserving()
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
}
