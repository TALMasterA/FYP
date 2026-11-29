package com.translator.TalknLearn.screens.learning

import androidx.lifecycle.SavedStateHandle
import com.translator.TalknLearn.data.friends.SharedFriendsDataSource
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.learning.LearningSheetDoc
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.friends.LearningMaterialToShare
import com.translator.TalknLearn.domain.friends.ShareLearningMaterialUseCase
import com.translator.TalknLearn.domain.learning.FakeLearningProgressRepository
import com.translator.TalknLearn.domain.learning.GeneratedQuizDoc
import com.translator.TalknLearn.domain.learning.LearningSheetsRepository
import com.translator.TalknLearn.domain.learning.ParseAndStoreQuizUseCase
import com.translator.TalknLearn.domain.learning.QuizRepository
import com.translator.TalknLearn.model.GeneratedLearningContent
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.QuizAnswer
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.observability.PerformanceTracer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*
import java.time.LocalDate

/**
 * Unit tests for LearningSheetViewModel.
 *
 * Tests:
 *  1. LoggedOut sets error and resets quiz state
 *  2. Loading sets isLoading
 *  3. LoggedIn loads sheet
 *  4. loadSheet success sets content
 *  5. loadSheet failure sets error
 *  6. loadSheet returns early when codes are blank
 *  7. initializeQuiz no doc sets error
 *  8. initializeQuiz empty questions sets corrupted error
 *  9. initializeQuiz success sets questions and attempt
 * 10. initializeQuiz exception sets quizError
 * 11. recordQuizAnswer no attempt is no-op
 * 12. submitQuiz failure sets quizError
 * 13. resetQuiz clears quiz state
 * 14. shareSheet with blank content sets error
 * 15. shareSheet success sets shareSuccessKey
 * 16. shareSheet failure sets shareError
 * 17. showShareDialog and dismissShareDialog toggle state
 * 18. clearShareMessages clears both messages
 * 19. saveSheetToSelf uses own uid
 * 20. a locked question ignores a second answer
 * 21. practice rounds keep missed questions and are never saved
 * 22. loadQuizIfNeeded keeps the attempt for the same quiz version
 * 23. submitQuiz counts answered questions toward the daily goal
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LearningSheetViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val authStateFlow = MutableStateFlow<AuthState>(AuthState.Loading)
    private val historyRecordsFlow = MutableStateFlow<List<TranslationRecord>>(emptyList())
    private val friendsFlow = MutableStateFlow<List<FriendRelation>>(emptyList())

    private val testUserId = "user123"
    private val testUser = User(uid = testUserId, email = "test@test.com")
    private val primaryCode = "en-US"
    private val targetCode = "ja-JP"

    // Concrete value class instances to avoid Mockito any() NPE with inlined value classes
    private val uid = UserId(testUserId)
    private val primary = LanguageCode(primaryCode)
    private val target = LanguageCode(targetCode)

    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var sheetsRepo: LearningSheetsRepository
    private lateinit var sharedHistoryDataSource: SharedHistoryDataSource
    private lateinit var parseAndStoreQuiz: ParseAndStoreQuizUseCase
    private lateinit var quizRepo: QuizRepository
    private lateinit var progressRepo: FakeLearningProgressRepository
    private lateinit var shareLearningMaterialUseCase: ShareLearningMaterialUseCase
    private lateinit var sharedFriendsDataSource: SharedFriendsDataSource

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        authRepo = mock { on { currentUserState } doReturn authStateFlow }
        sheetsRepo = mock()
        sharedHistoryDataSource = mock {
            on { historyRecords } doReturn historyRecordsFlow
        }
        parseAndStoreQuiz = mock()
        quizRepo = mock()
        progressRepo = FakeLearningProgressRepository()
        shareLearningMaterialUseCase = mock()
        sharedFriendsDataSource = mock {
            on { friends } doReturn friendsFlow
        }

        whenever(sharedHistoryDataSource.getCountForLanguage(any())).thenReturn(0)
        whenever(sharedFriendsDataSource.getCachedUsername(any())).thenReturn(null)
    }

    private fun buildSavedStateHandle(): SavedStateHandle = SavedStateHandle(
        mapOf("primaryCode" to primaryCode, "targetCode" to targetCode)
    )

    private fun buildViewModel(
        savedState: SavedStateHandle = buildSavedStateHandle()
    ): LearningSheetViewModel {
        authStateFlow.value = AuthState.LoggedIn(testUser)
        return LearningSheetViewModel(
            savedStateHandle = savedState,
            authRepo = authRepo,
            sheetsRepo = sheetsRepo,
            sharedHistoryDataSource = sharedHistoryDataSource,
            parseAndStoreQuiz = parseAndStoreQuiz,
            quizRepo = quizRepo,
            progressRepo = progressRepo,
            shareLearningMaterialUseCase = shareLearningMaterialUseCase,
            sharedFriendsDataSource = sharedFriendsDataSource,
            performanceTracer = PerformanceTracer(),
            funnelTracker = mock()
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ── Auth lifecycle ──

    @Test
    fun `LoggedOut sets error and resets quiz state`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = LearningSheetViewModel(
            buildSavedStateHandle(), authRepo, sheetsRepo, sharedHistoryDataSource,
            parseAndStoreQuiz, quizRepo, progressRepo, shareLearningMaterialUseCase, sharedFriendsDataSource,
            PerformanceTracer(), mock()
        )

        assertEquals(StatusText(UiTextKey.ErrorNotLoggedIn), vm.uiState.value.error)
        assertFalse(vm.uiState.value.isLoading)
        assertTrue(vm.uiState.value.quizQuestions.isEmpty())
        assertNull(vm.uiState.value.currentAttempt)
    }

    @Test
    fun `Loading sets isLoading true`() = runTest {
        authStateFlow.value = AuthState.Loading
        val vm = LearningSheetViewModel(
            buildSavedStateHandle(), authRepo, sheetsRepo, sharedHistoryDataSource,
            parseAndStoreQuiz, quizRepo, progressRepo, shareLearningMaterialUseCase, sharedFriendsDataSource,
            PerformanceTracer(), mock()
        )

        assertTrue(vm.uiState.value.isLoading)
    }

    @Test
    fun `LoggedIn calls loadSheet`() = runTest {
        val doc = LearningSheetDoc(content = "Test content", historyCountAtGenerate = 10)
        sheetsRepo.stub {
            onBlocking { getSheet(uid, primary, target) } doReturn doc
        }

        val vm = buildViewModel()

        verify(sheetsRepo).getSheet(uid, primary, target)
    }

    // ── loadSheet ──

    @Test
    fun `loadSheet success sets content and generation metadata`() = runTest {
        val doc = LearningSheetDoc(
            content = "Lesson content here",
            historyCountAtGenerate = 15,
            generatedModel = "gpt-6-luna"
        )
        sheetsRepo.stub {
            onBlocking { getSheet(uid, primary, target) } doReturn doc
        }

        val vm = buildViewModel()

        assertEquals("Lesson content here", vm.uiState.value.content)
        assertEquals(15, vm.uiState.value.historyCountAtGenerate)
        assertEquals("gpt-6-luna", vm.uiState.value.generatedModel)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test
    fun `loadSheet failure sets error`() = runTest {
        sheetsRepo.stub {
            onBlocking { getSheet(uid, primary, target) } doThrow RuntimeException("Network error")
        }

        val vm = buildViewModel()

        // "Network error" is classified as a network problem.
        assertEquals(StatusText(UiTextKey.ErrNoInternet), vm.uiState.value.error)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test
    fun `loadSheet returns early when codes are blank`() = runTest {
        val blankSavedState = SavedStateHandle(mapOf("primaryCode" to "", "targetCode" to ""))
        authStateFlow.value = AuthState.LoggedIn(testUser)
        val vm = LearningSheetViewModel(
            blankSavedState, authRepo, sheetsRepo, sharedHistoryDataSource,
            parseAndStoreQuiz, quizRepo, progressRepo, shareLearningMaterialUseCase, sharedFriendsDataSource,
            PerformanceTracer(), mock()
        )

        // Sheet content should be null since loadSheet skipped the fetch
        assertNull(vm.uiState.value.content)
    }

    // ── initializeQuiz ──

    @Test
    fun `initializeQuiz no doc sets quizError`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doReturn null
        }

        val vm = buildViewModel()
        vm.initializeQuiz()

        assertEquals(StatusText(UiTextKey.QuizMsgNotGenerated), vm.uiState.value.quizError)
        assertTrue(vm.uiState.value.quizQuestions.isEmpty())
    }

    @Test
    fun `initializeQuiz empty questions sets corrupted error`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val doc = GeneratedQuizDoc(questionsJson = "[]", historyCountAtGenerate = 5)
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doReturn doc
        }

        val vm = buildViewModel()
        vm.initializeQuiz()

        assertEquals(StatusText(UiTextKey.QuizMsgCorrupted), vm.uiState.value.quizError)
        assertTrue(vm.uiState.value.isQuizOutdated)
    }

    @Test
    fun `initializeQuiz success sets questions and attempt with the saved model`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }

        val questionsJson = """[{"id":"q1","question":"What?","options":["A","B","C","D"],"correctOptionIndex":0}]"""
        val doc = GeneratedQuizDoc(
            questionsJson = questionsJson,
            historyCountAtGenerate = 5,
            generatedModel = "gpt-6-luna-2026-09-22"
        )
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doReturn doc
        }

        val mockAttempt = QuizAttempt(
            userId = testUserId,
            primaryLanguageCode = primaryCode,
            targetLanguageCode = targetCode
        )
        parseAndStoreQuiz.stub {
            on { createAttempt(any(), any(), any(), any(), any()) } doReturn mockAttempt
        }

        val vm = buildViewModel()
        vm.initializeQuiz()

        assertFalse(vm.uiState.value.quizLoading)
        assertNotNull(vm.uiState.value.currentAttempt)
        assertEquals(doc.generatedModel, vm.uiState.value.currentAttempt?.generatedModel)
        assertFalse(vm.uiState.value.isQuizTaken)
        assertNull(vm.uiState.value.quizError)
    }

    @Test
    fun `initializeQuiz exception sets quizError`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doThrow RuntimeException("DB fail")
        }

        val vm = buildViewModel()
        vm.initializeQuiz()

        assertEquals(StatusText(UiTextKey.QuizMsgLoadFailed), vm.uiState.value.quizError)
    }

    // ── recordQuizAnswer ──

    @Test
    fun `recordQuizAnswer with no attempt is no-op`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val vm = buildViewModel()

        vm.recordQuizAnswer("q1", 0) // should not throw

        verifyNoInteractions(parseAndStoreQuiz)
    }

    private val q1 = QuizQuestion(id = "q1", question = "One?", options = listOf("A", "B"), correctOptionIndex = 0)
    private val q2 = QuizQuestion(id = "q2", question = "Two?", options = listOf("A", "B"), correctOptionIndex = 1)

    /** Loads a quiz whose attempt is [attempt], made from sheet version [version]. */
    private fun loadedViewModel(attempt: QuizAttempt, version: Int = 5): LearningSheetViewModel {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val questionsJson = """[{"id":"q1","question":"One?","options":["A","B"],"correctOptionIndex":0}]"""
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doReturn
                GeneratedQuizDoc(questionsJson = questionsJson, historyCountAtGenerate = version)
        }
        parseAndStoreQuiz.stub {
            on { createAttempt(any(), any(), any(), any(), any()) } doReturn attempt
        }
        return buildViewModel().also { it.initializeQuiz() }
    }

    @Test
    fun `recordQuizAnswer ignores a second answer to a locked question`() = runTest {
        val answered = QuizAttempt(
            questions = listOf(q1),
            answers = listOf(QuizAnswer(questionId = "q1", selectedOptionIndex = 1, isCorrect = false)),
            maxScore = 1
        )
        val vm = loadedViewModel(answered)

        vm.recordQuizAnswer("q1", 0)

        verify(parseAndStoreQuiz, never()).recordAnswer(any(), any(), any(), any())
        assertEquals(1, vm.uiState.value.currentAttempt?.answers?.single()?.selectedOptionIndex)
    }

    @Test
    fun `practice round keeps only missed questions and is never saved`() = runTest {
        val finished = QuizAttempt(
            questions = listOf(q1, q2),
            answers = listOf(QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true)),
            maxScore = 2
        )
        val vm = loadedViewModel(finished)
        parseAndStoreQuiz.stub { on { completeAttempt(any()) } doAnswer { it.getArgument(0) } }

        vm.startPracticeRound()
        val practice = vm.uiState.value.currentAttempt
        assertTrue(vm.uiState.value.isPracticeRound)
        assertEquals(listOf(q2), practice?.questions)
        assertEquals(1, practice?.maxScore)
        assertTrue(practice?.answers.orEmpty().isEmpty())

        vm.submitQuiz()

        assertTrue(vm.uiState.value.isQuizTaken)
        assertFalse(vm.uiState.value.coinsAwarded)
        verifyBlocking(parseAndStoreQuiz, never()) { saveAttempt(any(), any()) }
        assertTrue("practice does not count toward the goal", progressRepo.recorded.isEmpty())
    }

    @Test
    fun `startPracticeRound does nothing when every answer was right`() = runTest {
        val perfect = QuizAttempt(
            questions = listOf(q1),
            answers = listOf(QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true)),
            maxScore = 1
        )
        val vm = loadedViewModel(perfect)

        vm.startPracticeRound()

        assertFalse(vm.uiState.value.isPracticeRound)
        assertEquals(perfect, vm.uiState.value.currentAttempt)
    }

    @Test
    fun `loadQuizIfNeeded keeps the attempt for the same quiz and reloads for a new one`() = runTest {
        val attempt = QuizAttempt(questions = listOf(q1), maxScore = 1, generatedHistoryCountAtGenerate = 5)
        val vm = loadedViewModel(attempt, version = 5)
        clearInvocations(quizRepo)

        vm.loadQuizIfNeeded(5)
        vm.loadQuizIfNeeded(null)
        verifyBlocking(quizRepo, never()) { getGeneratedQuizDoc(uid, primary, target) }

        vm.loadQuizIfNeeded(6)
        verifyBlocking(quizRepo) { getGeneratedQuizDoc(uid, primary, target) }
    }

    @Test
    fun `resetQuiz ends a practice round`() = runTest {
        val finished = QuizAttempt(questions = listOf(q1), maxScore = 1)
        val vm = loadedViewModel(finished)
        vm.startPracticeRound()

        vm.resetQuiz()

        assertFalse(vm.uiState.value.isPracticeRound)
    }

    // ── submitQuiz ──

    @Test
    fun `submitQuiz failure sets quizError`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }

        val questionsJson = """[{"id":"q1","question":"What?","options":["A","B"],"correctOptionIndex":0}]"""
        val doc = GeneratedQuizDoc(questionsJson = questionsJson, historyCountAtGenerate = 5)
        quizRepo.stub {
            onBlocking { getGeneratedQuizDoc(uid, primary, target) } doReturn doc
        }

        val mockAttempt = QuizAttempt(userId = testUserId, primaryLanguageCode = primaryCode, targetLanguageCode = targetCode)
        parseAndStoreQuiz.stub {
            on { createAttempt(any(), any(), any(), any(), any()) } doReturn mockAttempt
            on { completeAttempt(any()) } doThrow RuntimeException("Submit failed")
        }

        val vm = buildViewModel()
        vm.initializeQuiz()
        vm.submitQuiz()

        assertEquals(StatusText(UiTextKey.QuizMsgSubmitFailed), vm.uiState.value.quizError)
    }

    @Test
    fun `submitQuiz counts each answered question toward the daily goal`() = runTest {
        val answered = QuizAttempt(
            questions = listOf(q1, q2),
            answers = listOf(
                QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true),
                QuizAnswer(questionId = "q2", selectedOptionIndex = -1),
            ),
            maxScore = 2
        )
        val vm = loadedViewModel(answered)
        parseAndStoreQuiz.stub {
            on { completeAttempt(any()) } doAnswer { it.getArgument(0) }
            onBlocking { saveAttempt(any(), any()) } doReturn "attempt1"
        }

        vm.submitQuiz()

        assertEquals(listOf(Triple(testUserId, LocalDate.now().toEpochDay(), 1)), progressRepo.recorded)
    }

    // ── resetQuiz ──

    @Test
    fun `resetQuiz clears quiz state`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val vm = buildViewModel()

        vm.resetQuiz()

        assertTrue(vm.uiState.value.quizQuestions.isEmpty())
        assertNull(vm.uiState.value.currentAttempt)
        assertFalse(vm.uiState.value.isQuizTaken)
        assertNull(vm.uiState.value.quizError)
    }

    // ── Share feature ──

    @Test
    fun `shareSheet with blank content sets error`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }

        val vm = buildViewModel()
        vm.shareSheet(UserId("friend1"))

        assertEquals(StatusText(UiTextKey.LearningMsgShareNotReady), vm.uiState.value.shareError)
    }

    @Test
    fun `shareSheet success sets shareSuccessKey`() = runTest {
        val doc = LearningSheetDoc(
            content = "Full content",
            historyCountAtGenerate = 5,
            generatedModel = "gpt-6-luna"
        )
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn doc }
        val sharedItem = SharedItem(itemId = "shared1", fromUserId = testUserId)

        // Stub with all concrete values - no matchers to avoid mixing issues with value classes
        shareLearningMaterialUseCase.stub {
            onBlocking {
                invoke(
                    fromUserId = uid,
                    fromUsername = "",
                    toUserId = UserId("friend1"),
                    type = SharedItemType.LEARNING_SHEET,
                    material = LearningMaterialToShare(
                        materialId = "${primaryCode}_${targetCode}",
                        title = "Learning Sheet: $primaryCode \u2192 $targetCode",
                        description = "Full content",
                        fullContent = GeneratedLearningContent("Full content", "gpt-6-luna")
                    )
                )
            } doReturn Result.success(sharedItem)
        }

        val vm = buildViewModel()
        vm.shareSheet(UserId("friend1"))

        assertEquals(UiTextKey.ShareSuccess, vm.uiState.value.shareSuccessKey)
        assertFalse(vm.uiState.value.isSharing)
    }

    @Test
    fun `shareSheet failure sets shareError`() = runTest {
        val doc = LearningSheetDoc(content = "Content", historyCountAtGenerate = 5)
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn doc }

        shareLearningMaterialUseCase.stub {
            onBlocking {
                invoke(
                    fromUserId = uid,
                    fromUsername = "",
                    toUserId = UserId("friend1"),
                    type = SharedItemType.LEARNING_SHEET,
                    material = LearningMaterialToShare(
                        materialId = "${primaryCode}_${targetCode}",
                        title = "Learning Sheet: $primaryCode \u2192 $targetCode",
                        description = "Content",
                        fullContent = GeneratedLearningContent("Content", null)
                    )
                )
            } doReturn Result.failure(RuntimeException("Share failed"))
        }

        val vm = buildViewModel()
        vm.shareSheet(UserId("friend1"))

        assertEquals(StatusText(UiTextKey.ShareMsgFailed), vm.uiState.value.shareError)
    }

    @Test
    fun `showShareDialog and dismissShareDialog toggle state`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val vm = buildViewModel()

        vm.showShareDialog()
        assertTrue(vm.uiState.value.showShareDialog)

        vm.dismissShareDialog()
        assertFalse(vm.uiState.value.showShareDialog)
    }

    @Test
    fun `clearShareMessages clears both success and error`() = runTest {
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn null }
        val vm = buildViewModel()

        vm.clearShareMessages()

        assertNull(vm.uiState.value.shareSuccessKey)
        assertNull(vm.uiState.value.shareError)
    }

    @Test
    fun `saveSheetToSelf shares to own uid`() = runTest {
        val doc = LearningSheetDoc(content = "My content", historyCountAtGenerate = 3)
        sheetsRepo.stub { onBlocking { getSheet(uid, primary, target) } doReturn doc }
        val sharedItem = SharedItem(itemId = "shared2", fromUserId = testUserId)

        shareLearningMaterialUseCase.stub {
            onBlocking {
                invoke(
                    fromUserId = uid,
                    fromUsername = "",
                    toUserId = uid,
                    type = SharedItemType.LEARNING_SHEET,
                    material = LearningMaterialToShare(
                        materialId = "${primaryCode}_${targetCode}",
                        title = "Learning Sheet: $primaryCode \u2192 $targetCode",
                        description = "My content",
                        fullContent = GeneratedLearningContent("My content", null)
                    )
                )
            } doReturn Result.success(sharedItem)
        }

        val vm = buildViewModel()
        vm.saveSheetToSelf()

        assertEquals(UiTextKey.ShareSavedToSelf, vm.uiState.value.shareSuccessKey)
    }
}
