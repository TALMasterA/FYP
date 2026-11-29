package com.translator.TalknLearn.screens.learning

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.ErrorMessages
import com.translator.TalknLearn.core.decodeOrDefault
import com.translator.TalknLearn.data.friends.SharedFriendsDataSource
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.friends.LearningMaterialToShare
import com.translator.TalknLearn.domain.friends.ShareLearningMaterialUseCase
import com.translator.TalknLearn.domain.learning.LearningProgressRepository
import com.translator.TalknLearn.domain.learning.LearningSheetsRepository
import com.translator.TalknLearn.domain.learning.ParseAndStoreQuizUseCase
import com.translator.TalknLearn.domain.learning.QuizRepository
import com.translator.TalknLearn.model.GeneratedLearningContent
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.observability.FunnelAnalyticsTracker
import com.translator.TalknLearn.observability.PerformanceTracer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.time.LocalDate
import javax.inject.Inject

data class LearningSheetUiState(
    val isLoading: Boolean = true,
    val error: StatusText? = null,
    val primaryLanguageCode: String = "en-US",
    val targetLanguageCode: String = "",
    val content: String? = null,
    val generatedModel: String? = null,

    // Sheet regeneration marker (version)
    val historyCountAtGenerate: Int? = null,

    val countNow: Int = 0,

    val quizQuestions: List<QuizQuestion> = emptyList(),
    val isQuizTaken: Boolean = false,
    val currentAttempt: QuizAttempt? = null,
    val quizLoading: Boolean = false,
    val quizError: StatusText? = null,
    /** True after a submit that awarded coins; the screen then shows the coins dialog. */
    val coinsAwarded: Boolean = false,
    /** A "practice wrong answers" round: not saved and never earns coins. */
    val isPracticeRound: Boolean = false,

    // Generated quiz metadata
    val generatedQuizHistoryCountAtGenerate: Int? = null,
    val isQuizOutdated: Boolean = false,

    // Share feature
    val friends: List<FriendRelation> = emptyList(),
    val isSharing: Boolean = false,
    val shareSuccessKey: UiTextKey? = null,
    val shareError: StatusText? = null,
    val showShareDialog: Boolean = false,
)

@HiltViewModel
class LearningSheetViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepo: FirebaseAuthRepository,
    private val sheetsRepo: LearningSheetsRepository,
    private val sharedHistoryDataSource: SharedHistoryDataSource,
    private val parseAndStoreQuiz: ParseAndStoreQuizUseCase,
    private val quizRepo: QuizRepository,
    private val progressRepo: LearningProgressRepository,
    private val shareLearningMaterialUseCase: ShareLearningMaterialUseCase,
    private val sharedFriendsDataSource: SharedFriendsDataSource,
    private val performanceTracer: PerformanceTracer,
    private val funnelTracker: FunnelAnalyticsTracker,
) : ViewModel() {

    private val primaryCode: String = savedStateHandle.get<String>("primaryCode").orEmpty()
    private val targetCode: String = savedStateHandle.get<String>("targetCode").orEmpty()

    private val json = Json { ignoreUnknownKeys = true }
    private var latestRelatedRecords: List<TranslationRecord> = emptyList()

    private val _uiState = MutableStateFlow(
        LearningSheetUiState(
            primaryLanguageCode = primaryCode,
            targetLanguageCode = targetCode
        )
    )
    val uiState: StateFlow<LearningSheetUiState> = _uiState.asStateFlow()

    private var uid: String? = null
    private var historyJob: Job? = null
    private var friendsJob: Job? = null
    private var pendingInitQuiz: Boolean = false

    init {
        viewModelScope.launch {
            authRepo.currentUserState.collect { auth ->
                when (auth) {
                    is AuthState.LoggedIn -> start(auth.user.uid)
                    AuthState.Loading -> {
                        stopJobs()
                        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                    }
                    AuthState.LoggedOut -> {
                        stopJobs()
                        uid = null
                        pendingInitQuiz = false
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = StatusText(UiTextKey.ErrorNotLoggedIn),
                            quizQuestions = emptyList(),
                            currentAttempt = null,
                            isQuizTaken = false,
                            quizLoading = false,
                            quizError = null,
                            generatedQuizHistoryCountAtGenerate = null,
                            isQuizOutdated = false
                        )
                    }
                }
            }
        }
    }

    private fun stopJobs() {
        historyJob?.cancel()
        friendsJob?.cancel()
        historyJob = null
        friendsJob = null
    }

    private fun start(uid: String) {
        stopJobs()
        this.uid = uid
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)

        loadSheet()

        // Mirror friends from the shared in-memory source (no new Firestore listener).
        friendsJob?.cancel()
        friendsJob = viewModelScope.launch {
            sharedFriendsDataSource.friends.collect { friends ->
                _uiState.value = _uiState.value.copy(friends = friends)
            }
        }

        if (pendingInitQuiz) {
            pendingInitQuiz = false
            initializeQuiz()
        }

        // Mirror history from the shared data source (no new Firestore listener).
        // countNow is exposed in uiState for use by QuizScreen / quiz logic;
        // LearningSheetScreen reads countNow from learningViewModel.clusters instead.
        historyJob = viewModelScope.launch {
            sharedHistoryDataSource.historyRecords.collect { records ->
                val related = records.filter {
                    it.sourceLang == targetCode || it.targetLang == targetCode
                }
                latestRelatedRecords = related
                // Use the authoritative total count (all records, not just the display limit)
                val count = sharedHistoryDataSource.getCountForLanguage(targetCode)
                    .takeIf { it > 0 } ?: related.size
                _uiState.value = _uiState.value.copy(countNow = count)
            }
        }
    }

    fun loadSheet() {
        val uidNow = uid ?: return
        if (primaryCode.isBlank() || targetCode.isBlank()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            // Item 50 (Observability): bracket the Firestore read with a custom
            // Performance trace so we can spot regressions in sheet load latency.
            val trace = performanceTracer.start(PerformanceTracer.TraceName.LEARNING_SHEET_GENERATION)
            try {
                runCatching { sheetsRepo.getSheet(UserId(uidNow), LanguageCode(primaryCode), LanguageCode(targetCode)) }
                    .onSuccess { doc ->
                        val newSheetVersion = doc?.historyCountAtGenerate
                        val generatedVersion = _uiState.value.generatedQuizHistoryCountAtGenerate
                        val newOutdated =
                            (newSheetVersion != null && generatedVersion != null && generatedVersion != newSheetVersion)

                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            content = doc?.content,
                            generatedModel = doc?.generatedModel,
                            historyCountAtGenerate = newSheetVersion,
                            isQuizOutdated = newOutdated
                        )
                    }
                    .onFailure { e ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = ErrorMessages.statusFromException(e, UiTextKey.LearningMsgSheetLoadFailed)
                        )
                    }
            } finally {
                trace.stop()
            }
        }
    }

    fun initializeQuiz() {
        val uidNow = uid
        if (uidNow == null) {
            pendingInitQuiz = true
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(quizLoading = true, quizError = null)

            // Item 50: bracket quiz initialisation with a Performance trace so
            // "open quiz screen → questions visible" latency is observable.
            val quizReadyTrace = performanceTracer.start(PerformanceTracer.TraceName.TIME_TO_QUIZ_READY)
            try {
                // Single Firestore read — parse questions from the same doc object.
                val doc = quizRepo.getGeneratedQuizDoc(
                    UserId(uidNow), LanguageCode(primaryCode), LanguageCode(targetCode)
                )
                if (doc == null) {
                    _uiState.value = _uiState.value.copy(
                        quizLoading = false,
                        quizError = StatusText(UiTextKey.QuizMsgNotGenerated),
                        quizQuestions = emptyList(),
                        currentAttempt = null,
                        generatedQuizHistoryCountAtGenerate = null,
                        isQuizOutdated = false
                    )
                    return@launch
                }

                // Parse questions from the already-fetched doc (no second Firestore read).
                val questions = json.decodeOrDefault<List<QuizQuestion>>(doc.questionsJson, emptyList())

                if (questions.isEmpty()) {
                    _uiState.value = _uiState.value.copy(
                        quizLoading = false,
                        quizError = StatusText(UiTextKey.QuizMsgCorrupted),
                        quizQuestions = emptyList(),
                        currentAttempt = null,
                        generatedQuizHistoryCountAtGenerate = doc.historyCountAtGenerate,
                        isQuizOutdated = true
                    )
                    return@launch
                }

                val sheetVersion = _uiState.value.historyCountAtGenerate
                val isOutdated = (sheetVersion != null && doc.historyCountAtGenerate != sheetVersion)

                val attempt = parseAndStoreQuiz.createAttempt(
                    userId = uidNow,
                    primaryLanguageCode = primaryCode,
                    targetLanguageCode = targetCode,
                    questions = questions,
                    generatedHistoryCountAtGenerate = doc.historyCountAtGenerate
                ).copy(generatedModel = doc.generatedModel)

                _uiState.value = _uiState.value.copy(
                    quizLoading = false,
                    quizQuestions = questions,
                    currentAttempt = attempt,
                    isQuizTaken = false,
                    isPracticeRound = false,
                    quizError = null,
                    generatedQuizHistoryCountAtGenerate = doc.historyCountAtGenerate,
                    isQuizOutdated = isOutdated
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    quizLoading = false,
                    quizError = ErrorMessages.statusFromException(e, UiTextKey.QuizMsgLoadFailed)
                )
            } finally {
                quizReadyTrace.stop()
            }
        }
    }

    /**
     * Loads the quiz unless the one on screen already belongs to [quizVersion]
     * (the sheet history count it was made from). The screen calls this every
     * time it is composed, so a rotation or a late version update keeps the
     * answers instead of starting the quiz again. Null means "not known yet".
     */
    fun loadQuizIfNeeded(quizVersion: Int?) {
        val attempt = _uiState.value.currentAttempt
        val sameQuiz = attempt != null &&
            (quizVersion == null || quizVersion == attempt.generatedHistoryCountAtGenerate)
        if (!sameQuiz) initializeQuiz()
    }

    /**
     * Records an answer. A question that already has one is locked, because
     * the right answer is shown as soon as the first choice is made.
     */
    fun recordQuizAnswer(questionId: String, selectedOptionIndex: Int) {
        val attempt = _uiState.value.currentAttempt ?: return
        if (attempt.isAnswered(questionId)) return
        val updatedAttempt = parseAndStoreQuiz.recordAnswer(attempt, questionId, selectedOptionIndex)
        _uiState.value = _uiState.value.copy(currentAttempt = updatedAttempt)
    }

    /** Starts a practice round with the questions that were wrong or skipped. */
    fun startPracticeRound() {
        val attempt = _uiState.value.currentAttempt ?: return
        val practice = practiceAttemptFrom(attempt) ?: return
        _uiState.value = _uiState.value.copy(
            currentAttempt = practice,
            isQuizTaken = false,
            isPracticeRound = true,
            coinsAwarded = false,
            quizError = null
        )
    }

    fun submitQuiz() {
        val uidNow = uid ?: return
        val attempt = _uiState.value.currentAttempt ?: return

        if (_uiState.value.isPracticeRound) {
            // Practice is only scored on the device: no saved attempt, no coins,
            // so it cannot change the first-attempt coin rules or the stats.
            _uiState.value = _uiState.value.copy(
                currentAttempt = parseAndStoreQuiz.completeAttempt(attempt),
                isQuizTaken = true,
                quizError = null,
                coinsAwarded = false
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(quizLoading = true)
            try {
                val completedAttempt = parseAndStoreQuiz.completeAttempt(attempt)
                val attemptId = parseAndStoreQuiz.saveAttempt(uidNow, completedAttempt)
                // Each answered question counts toward the daily goal and the streak.
                progressRepo.recordActivity(
                    UserId(uidNow),
                    LocalDate.now().toEpochDay(),
                    completedAttempt.answers.count { it.selectedOptionIndex >= 0 },
                )

                // Item 51: emit the first_quiz funnel event (one-shot per install)
                // after the attempt has successfully been persisted.
                funnelTracker.logFirstQuiz()

                val finalAttempt = completedAttempt.copy(id = attemptId)

                // Award coins (first-attempt only) if all conditions are met
                // The latestSheetCount must match the quiz's generatedHistoryCountAtGenerate
                val latestSheetCount = _uiState.value.historyCountAtGenerate
                val coinsAwarded = quizRepo.awardCoinsIfEligible(UserId(uidNow), finalAttempt, latestSheetCount)

                // Only show coins alert if coins were actually awarded
                val showCoins = coinsAwarded && finalAttempt.totalScore > 0

                _uiState.value = _uiState.value.copy(
                    quizLoading = false,
                    currentAttempt = finalAttempt,
                    isQuizTaken = true,
                    quizError = null,
                    coinsAwarded = showCoins
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    quizLoading = false,
                    quizError = ErrorMessages.statusFromException(e, UiTextKey.QuizMsgSubmitFailed)
                )
            }
        }
    }

    fun resetQuiz() {
        _uiState.value = _uiState.value.copy(
            quizQuestions = emptyList(),
            currentAttempt = null,
            isQuizTaken = false,
            quizError = null,
            coinsAwarded = false,
            isPracticeRound = false
        )
    }

    // ============================================
    // Share Feature
    // ============================================

    fun showShareDialog() {
        _uiState.value = _uiState.value.copy(showShareDialog = true, shareError = null, shareSuccessKey = null)
    }

    fun dismissShareDialog() {
        _uiState.value = _uiState.value.copy(showShareDialog = false)
    }

    /** Share the current sheet with a friend. */
    fun shareSheet(toUserId: UserId) {
        shareSheetInternal(toUserId = toUserId, successKey = UiTextKey.ShareSuccess)
    }

    /**
     * Save a snapshot of the current learning sheet to the user's own shared inbox.
     * This lets the user archive the current version for later reading.
     */
    fun saveSheetToSelf() {
        val selfId = uid ?: return
        shareSheetInternal(toUserId = UserId(selfId), successKey = UiTextKey.ShareSavedToSelf)
    }

    private fun shareSheetInternal(toUserId: UserId, successKey: UiTextKey) {
        val fromId = uid ?: return
        val state = _uiState.value

        val title = "Learning Sheet: ${state.primaryLanguageCode} → ${state.targetLanguageCode}"
        val materialId = "${state.primaryLanguageCode}_${state.targetLanguageCode}"

        // Resolve username from in-memory cache — avoids a Firestore profile read
        val fromUsername = sharedFriendsDataSource.getCachedUsername(fromId) ?: ""

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSharing = true, shareError = null, shareSuccessKey = null, showShareDialog = false)

            // Guard: content must be loaded before sharing. Sharing with empty content
            // would produce an inbox item the recipient cannot read (no full text stored).
            if (state.content.isNullOrBlank()) {
                _uiState.value = _uiState.value.copy(isSharing = false, shareError = StatusText(UiTextKey.LearningMsgShareNotReady))
                return@launch
            }

            shareLearningMaterialUseCase(
                fromUserId = UserId(fromId),
                fromUsername = fromUsername,
                toUserId = toUserId,
                type = SharedItemType.LEARNING_SHEET,
                material = LearningMaterialToShare(
                    materialId = materialId,
                    title = title,
                    description = state.content.take(200),
                    fullContent = GeneratedLearningContent(state.content, state.generatedModel)
                )
            ).onSuccess {
                _uiState.value = _uiState.value.copy(isSharing = false, shareSuccessKey = successKey)
            }.onFailure { e ->
                _uiState.value = _uiState.value.copy(
                    isSharing = false,
                    shareError = ErrorMessages.statusFromException(e, UiTextKey.ShareMsgFailed)
                )
            }
        }
    }

    fun clearShareMessages() {
        _uiState.value = _uiState.value.copy(shareSuccessKey = null, shareError = null)
    }

    override fun onCleared() {
        super.onCleared()
        historyJob?.cancel()
        friendsJob?.cancel()
    }
}
