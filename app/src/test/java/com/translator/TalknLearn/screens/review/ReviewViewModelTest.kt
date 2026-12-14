package com.translator.TalknLearn.screens.review

import androidx.lifecycle.SavedStateHandle
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.wordbank.CustomWordsSnapshot
import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.data.wordbank.FirestoreWordBankRepository
import com.translator.TalknLearn.domain.learning.FakeLearningProgressRepository
import com.translator.TalknLearn.domain.learning.ReviewCard
import com.translator.TalknLearn.domain.learning.ReviewGrade
import com.translator.TalknLearn.domain.learning.ReviewRepository
import com.translator.TalknLearn.domain.speech.SpeakTextUseCase
import com.translator.TalknLearn.model.CustomWord
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.model.user.UserSettings
import com.translator.TalknLearn.screens.wordbank.WordBank
import com.translator.TalknLearn.screens.wordbank.WordBankItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class ReviewViewModelTest {

    /** In-memory repository; avoids Mockito matchers on the value-class arguments. */
    private class FakeReviewRepository(initial: Map<String, ReviewCard> = emptyMap()) : ReviewRepository {
        val cards = initial.toMutableMap()
        val removed = mutableListOf<String>()
        var failRead = false
        override suspend fun getCards(
            uid: UserId,
            primary: LanguageCode,
            target: LanguageCode,
        ): Map<String, ReviewCard> {
            if (failRead) error("offline")
            return cards.toMap()
        }
        override fun saveCard(uid: UserId, primary: LanguageCode, target: LanguageCode, key: String, card: ReviewCard) {
            cards[key] = card
        }
        override fun removeCards(uid: UserId, primary: LanguageCode, target: LanguageCode, keys: Collection<String>) {
            removed += keys
            keys.forEach(cards::remove)
        }
    }

    private val dispatcher = StandardTestDispatcher()
    private val today = LocalDate.now().toEpochDay()
    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var wordBankRepo: FirestoreWordBankRepository
    private lateinit var customWordsRepo: FirestoreCustomWordsRepository
    private lateinit var speak: SpeakTextUseCase
    private lateinit var settingsSource: SharedSettingsDataSource

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        authRepo = mock { on { currentUser } doReturn User(uid = "u1") }
        wordBankRepo = mock()
        customWordsRepo = mock()
        speak = mock()
        settingsSource = mock { on { settings } doReturn MutableStateFlow(UserSettings()) }
    }

    @After
    fun tearDown() = Dispatchers.resetMain()

    private fun word(id: String) = WordBankItem(id = id, originalWord = "front$id", translatedWord = "back$id")

    private suspend fun givenWords(vararg ids: String, custom: List<CustomWord> = emptyList()) {
        val bank = WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja-JP", words = ids.map(::word))
        whenever(wordBankRepo.getWordBank("u1", "en-US", "ja-JP")).thenReturn(bank)
        whenever(customWordsRepo.readCustomWordsSnapshot("u1"))
            .thenReturn(CustomWordsSnapshot(custom, isComplete = true))
    }

    private val progressRepo = FakeLearningProgressRepository()

    private fun viewModel(repo: ReviewRepository, primary: String = "en-US") = ReviewViewModel(
        savedStateHandle = SavedStateHandle(mapOf("primaryCode" to primary, "targetCode" to "ja-JP")),
        authRepo = authRepo,
        wordBankRepo = wordBankRepo,
        customWordsRepo = customWordsRepo,
        reviewRepo = repo,
        progressRepo = progressRepo,
        speakTextUseCase = speak,
        sharedSettings = settingsSource,
    )

    @Test
    fun `new words start a session with the first card face down`() = runTest(dispatcher) {
        givenWords("1", "2")
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        val s = vm.uiState.value
        assertEquals(ReviewPhase.Reviewing, s.phase)
        assertEquals("w_1", s.current?.key)
        assertTrue(s.isNew)
        assertFalse(s.isFlipped)
        assertEquals(2, s.total)
        assertEquals(1, s.nextIntervals[ReviewGrade.Good])
    }

    @Test
    fun `grading before flipping does nothing`() = runTest(dispatcher) {
        givenWords("1")
        val repo = FakeReviewRepository()
        val vm = viewModel(repo)
        advanceUntilIdle()
        vm.grade(ReviewGrade.Good)
        assertTrue(repo.cards.isEmpty())
        assertEquals(0, vm.uiState.value.done)
    }

    @Test
    fun `Good saves the card and moves on, then the session finishes`() = runTest(dispatcher) {
        givenWords("1", "2")
        val repo = FakeReviewRepository()
        val vm = viewModel(repo)
        advanceUntilIdle()
        vm.flip()
        vm.grade(ReviewGrade.Good)
        assertEquals(today + 1, repo.cards.getValue("w_1").dueEpochDay)
        assertEquals("w_2", vm.uiState.value.current?.key)
        assertFalse(vm.uiState.value.isFlipped)
        vm.flip()
        vm.grade(ReviewGrade.Easy)
        val s = vm.uiState.value
        assertEquals(ReviewPhase.Finished, s.phase)
        assertEquals(2, s.done)
        assertEquals(mapOf(ReviewGrade.Good to 1, ReviewGrade.Easy to 1), s.gradeCounts)
    }

    @Test
    fun `each grade counts one action toward the daily goal`() = runTest(dispatcher) {
        givenWords("1")
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        vm.flip()
        vm.grade(ReviewGrade.Again)
        vm.flip()
        vm.grade(ReviewGrade.Good)
        assertEquals(List(2) { Triple("u1", today, 1) }, progressRepo.recorded)
    }

    @Test
    fun `Again puts the card back at the end of the session`() = runTest(dispatcher) {
        givenWords("1", "2")
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        vm.flip()
        vm.grade(ReviewGrade.Again)
        assertEquals("w_2", vm.uiState.value.current?.key)
        assertEquals(0, vm.uiState.value.done)
        vm.flip()
        vm.grade(ReviewGrade.Good)
        assertEquals("w_1", vm.uiState.value.current?.key)
        assertFalse("seen once this session", vm.uiState.value.isNew)
    }

    @Test
    fun `each shown card gets a new shownCount, also the same word after Again`() = runTest(dispatcher) {
        givenWords("1")
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        val first = vm.uiState.value.shownCount
        vm.flip()
        vm.grade(ReviewGrade.Again)
        val s = vm.uiState.value
        assertEquals("w_1", s.current?.key)
        assertFalse(s.isFlipped)
        assertEquals("the flashcard must start a fresh face-down turn", first + 1, s.shownCount)
    }

    @Test
    fun `nothing due shows caught up with the days until the next card`() = runTest(dispatcher) {
        givenWords("1")
        val later = ReviewCard(intervalDays = 3, repetitions = 1, dueEpochDay = today + 3)
        val vm = viewModel(FakeReviewRepository(mapOf("w_1" to later)))
        advanceUntilIdle()
        assertEquals(ReviewPhase.CaughtUp, vm.uiState.value.phase)
        assertEquals(3L, vm.uiState.value.daysUntilNextDue)
    }

    @Test
    fun `due cards come before new words`() = runTest(dispatcher) {
        givenWords("1", "2")
        val due = ReviewCard(intervalDays = 1, repetitions = 1, dueEpochDay = today)
        val vm = viewModel(FakeReviewRepository(mapOf("w_2" to due)))
        advanceUntilIdle()
        assertEquals("w_2", vm.uiState.value.current?.key)
        assertFalse(vm.uiState.value.isNew)
    }

    @Test
    fun `no words shows the empty state`() = runTest(dispatcher) {
        whenever(wordBankRepo.getWordBank("u1", "en-US", "ja-JP")).thenReturn(null)
        whenever(customWordsRepo.readCustomWordsSnapshot("u1"))
            .thenReturn(CustomWordsSnapshot(emptyList(), isComplete = true))
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        assertEquals(ReviewPhase.NoWords, vm.uiState.value.phase)
    }

    @Test
    fun `a failed read shows the error state and retry loads again`() = runTest(dispatcher) {
        givenWords("1")
        val repo = FakeReviewRepository().apply { failRead = true }
        val vm = viewModel(repo)
        advanceUntilIdle()
        assertEquals(ReviewPhase.Error, vm.uiState.value.phase)
        repo.failRead = false
        vm.load()
        advanceUntilIdle()
        assertEquals(ReviewPhase.Reviewing, vm.uiState.value.phase)
    }

    @Test
    fun `not logged in shows the error state`() = runTest(dispatcher) {
        authRepo = mock { on { currentUser } doReturn null }
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        assertEquals(ReviewPhase.Error, vm.uiState.value.phase)
    }

    @Test
    fun `cards for deleted word bank words are removed`() = runTest(dispatcher) {
        givenWords("1")
        val card = ReviewCard(dueEpochDay = today + 5)
        val repo = FakeReviewRepository(mapOf("w_gone" to card, "w_1" to card))
        viewModel(repo)
        advanceUntilIdle()
        assertEquals(listOf("w_gone"), repo.removed)
    }

    @Test
    fun `custom word cards are kept when the custom words read fails`() = runTest(dispatcher) {
        givenWords("1")
        whenever(customWordsRepo.readCustomWordsSnapshot("u1")).thenThrow(IllegalStateException("offline"))
        val repo = FakeReviewRepository(mapOf("c_mine" to ReviewCard(dueEpochDay = today + 5)))
        viewModel(repo)
        advanceUntilIdle()
        assertTrue(repo.removed.isEmpty())
    }

    @Test
    fun `deleting the last custom word prunes its card even with an empty deck`() = runTest(dispatcher) {
        whenever(customWordsRepo.readCustomWordsSnapshot("u1"))
            .thenReturn(CustomWordsSnapshot(emptyList(), isComplete = true))
        val repo = FakeReviewRepository(mapOf("c_mine" to ReviewCard(dueEpochDay = today + 5)))
        val vm = viewModel(repo)
        advanceUntilIdle()
        assertEquals(listOf("c_mine"), repo.removed)
        assertEquals(ReviewPhase.NoWords, vm.uiState.value.phase)
    }

    @Test
    fun `custom word cards are kept when the custom word snapshot is incomplete`() = runTest(dispatcher) {
        givenWords("1")
        whenever(customWordsRepo.readCustomWordsSnapshot("u1"))
            .thenReturn(CustomWordsSnapshot(emptyList(), isComplete = false))
        val repo = FakeReviewRepository(mapOf("c_mine" to ReviewCard(dueEpochDay = today + 5)))
        viewModel(repo)
        advanceUntilIdle()
        assertTrue(repo.removed.isEmpty())
    }

    @Test
    fun `speakFront speaks the front word in the target language`() = runTest(dispatcher) {
        givenWords("1")
        whenever(speak.invoke("front1", "ja-JP", null)).thenReturn(SpeechResult.Success(text = "front1"))
        val vm = viewModel(FakeReviewRepository())
        advanceUntilIdle()
        vm.speakFront()
        advanceUntilIdle()
        verify(speak).invoke("front1", "ja-JP", null)
        assertFalse(vm.uiState.value.isSpeaking)
    }

    @Test
    fun `blank language codes show the error state without loading`() = runTest(dispatcher) {
        val vm = viewModel(FakeReviewRepository(), primary = "")
        advanceUntilIdle()
        assertEquals(ReviewPhase.Error, vm.uiState.value.phase)
        verify(wordBankRepo, never()).getWordBank(any(), any(), any())
        assertNull(vm.uiState.value.current)
    }
}
