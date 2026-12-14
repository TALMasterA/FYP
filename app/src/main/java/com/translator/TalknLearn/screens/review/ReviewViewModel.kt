package com.translator.TalknLearn.screens.review

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.UiConstants
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.wordbank.CustomWordsSnapshot
import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.data.wordbank.FirestoreWordBankRepository
import com.translator.TalknLearn.domain.learning.LearningProgressRepository
import com.translator.TalknLearn.domain.learning.ReviewCard
import com.translator.TalknLearn.domain.learning.ReviewGrade
import com.translator.TalknLearn.domain.learning.ReviewRepository
import com.translator.TalknLearn.domain.learning.ReviewScheduler
import com.translator.TalknLearn.domain.speech.SpeakTextUseCase
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.screens.wordbank.WordBank
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

/** Which view the Review screen shows. */
enum class ReviewPhase {
    Loading,

    /** The pair has no word bank words and no custom words. */
    NoWords,

    /** Nothing is due and no new words can be added today. */
    CaughtUp,
    Reviewing,
    Finished,
    Error,
}

data class ReviewUiState(
    val phase: ReviewPhase = ReviewPhase.Loading,
    val current: ReviewItem? = null,
    /** True when [current] has never been reviewed. */
    val isNew: Boolean = false,
    val isFlipped: Boolean = false,
    /**
     * Goes up by one each time a card is shown, also when Again brings the
     * same word back. The flashcard starts a fresh, face-down turn when it
     * changes, so the next card never shows its answer while turning back.
     */
    val shownCount: Int = 0,
    /** Days until due again for each grade button, for [current]. */
    val nextIntervals: Map<ReviewGrade, Int> = emptyMap(),
    /** Cards finished in this session (graded anything but Again). */
    val done: Int = 0,
    /** Cards picked for this session. */
    val total: Int = 0,
    val gradeCounts: Map<ReviewGrade, Int> = emptyMap(),
    /** For [ReviewPhase.CaughtUp]: days until the next card is due, if any. */
    val daysUntilNextDue: Long? = null,
    val isSpeaking: Boolean = false,
)

/** Everything the review views can do; the screen wires these to [ReviewViewModel]. */
internal data class ReviewActions(
    val onFlip: () -> Unit = {},
    val onGrade: (ReviewGrade) -> Unit = {},
    val onSpeak: () -> Unit = {},
    val onRetry: () -> Unit = {},
    val onOpenWordBank: () -> Unit = {},
    val onDone: () -> Unit = {},
)

/**
 * One review session for a language pair: loads the deck and the saved
 * cards, picks due and new cards ([ReviewScheduler.pickSession]) and saves
 * each grade at once. "Again" puts the card back at the end of the session.
 */
@HiltViewModel
class ReviewViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepo: FirebaseAuthRepository,
    private val wordBankRepo: FirestoreWordBankRepository,
    private val customWordsRepo: FirestoreCustomWordsRepository,
    private val reviewRepo: ReviewRepository,
    private val progressRepo: LearningProgressRepository,
    private val speakTextUseCase: SpeakTextUseCase,
    private val sharedSettings: SharedSettingsDataSource,
) : ViewModel() {

    val primaryCode: String = savedStateHandle.get<String>(ARG_PRIMARY).orEmpty()
    val targetCode: String = savedStateHandle.get<String>(ARG_TARGET).orEmpty()

    private val _uiState = MutableStateFlow(ReviewUiState())
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()

    private val queue = ArrayDeque<ReviewItem>()
    private val cards = mutableMapOf<String, ReviewCard>()
    private var today = LocalDate.now().toEpochDay()
    private var uid: String? = null

    init {
        load()
    }

    /** Loads the deck and starts a new session. Also used by Retry. */
    @Suppress("TooGenericExceptionCaught")
    fun load() {
        _uiState.value = ReviewUiState()
        val userId = authRepo.currentUser?.uid
        uid = userId
        if (userId == null || primaryCode.isBlank() || targetCode.isBlank()) {
            _uiState.value = ReviewUiState(phase = ReviewPhase.Error)
            return
        }
        sharedSettings.startObserving(userId)
        viewModelScope.launch {
            try {
                val wordBank = wordBankRepo.getWordBank(userId, primaryCode, targetCode)
                val customWords = loadCustomWords(userId)
                val saved = reviewRepo.getCards(UserId(userId), LanguageCode(primaryCode), LanguageCode(targetCode))
                val deck = buildReviewDeck(wordBank, customWords.words, primaryCode, targetCode)
                startSession(userId, deck, saved, wordBank, canPruneCustomWords = customWords.isComplete)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.w(TAG, "Loading the review deck failed", e)
                _uiState.value = ReviewUiState(phase = ReviewPhase.Error)
            }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private suspend fun loadCustomWords(userId: String): CustomWordsSnapshot = try {
        customWordsRepo.readCustomWordsSnapshot(userId)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        android.util.Log.w(TAG, "Loading custom words for review failed", e)
        CustomWordsSnapshot(emptyList(), isComplete = false)
    }

    private fun startSession(
        userId: String,
        deck: List<ReviewItem>,
        saved: Map<String, ReviewCard>,
        wordBank: WordBank?,
        canPruneCustomWords: Boolean,
    ) {
        today = LocalDate.now().toEpochDay()
        cards.clear()
        cards.putAll(saved)
        queue.clear()
        removeDeletedWords(userId, deck, wordBank, canPruneCustomWords)
        if (deck.isEmpty()) {
            _uiState.value = ReviewUiState(phase = ReviewPhase.NoWords)
            return
        }
        val keys = deck.map { it.key }
        val byKey = deck.associateBy { it.key }
        ReviewScheduler.pickSession(keys, cards, today).mapNotNullTo(queue) { byKey[it] }
        if (queue.isEmpty()) {
            _uiState.value = ReviewUiState(
                phase = ReviewPhase.CaughtUp,
                daysUntilNextDue = ReviewScheduler.daysUntilNextDue(keys, cards, today),
            )
            return
        }
        _uiState.value = ReviewUiState(phase = ReviewPhase.Reviewing, total = queue.size)
        showFirst()
    }

    /**
     * Drops saved cards missing from the loaded word bank or a complete custom-word snapshot.
     */
    private fun removeDeletedWords(
        userId: String,
        deck: List<ReviewItem>,
        wordBank: WordBank?,
        canPruneCustomWords: Boolean,
    ) {
        val deckKeys = deck.mapTo(HashSet()) { it.key }
        val stale = cards.keys.filter { key ->
            key !in deckKeys && (
                (key.startsWith(WORD_BANK_KEY_PREFIX) && wordBank != null) ||
                    (key.startsWith(CUSTOM_WORD_KEY_PREFIX) && canPruneCustomWords)
                )
        }
        if (stale.isEmpty()) return
        stale.forEach(cards::remove)
        reviewRepo.removeCards(UserId(userId), LanguageCode(primaryCode), LanguageCode(targetCode), stale)
    }

    fun flip() {
        if (_uiState.value.current != null) _uiState.update { it.copy(isFlipped = true) }
    }

    fun grade(grade: ReviewGrade) {
        val state = _uiState.value
        val item = state.current ?: return
        if (!state.isFlipped) return
        val updated = ReviewScheduler.schedule(cards[item.key], grade, today)
        cards[item.key] = updated
        uid?.let {
            reviewRepo.saveCard(
                uid = UserId(it),
                primary = LanguageCode(primaryCode),
                target = LanguageCode(targetCode),
                key = item.key,
                card = updated,
            )
            // Each graded card counts toward the daily goal and the streak.
            progressRepo.recordActivity(UserId(it), today, 1)
        }

        queue.removeFirst()
        if (grade == ReviewGrade.Again) queue.addLast(item)
        val counts = state.gradeCounts + (grade to (state.gradeCounts[grade] ?: 0) + 1)
        val done = if (grade == ReviewGrade.Again) state.done else state.done + 1
        _uiState.update { it.copy(done = done, gradeCounts = counts) }
        if (queue.isEmpty()) {
            _uiState.update { it.copy(phase = ReviewPhase.Finished, current = null, isFlipped = false) }
        } else {
            showFirst()
        }
    }

    /** Speaks the front (target-language) word with the user's chosen voice. */
    fun speakFront() {
        val item = _uiState.value.current ?: return
        if (_uiState.value.isSpeaking) return
        viewModelScope.launch {
            _uiState.update { it.copy(isSpeaking = true) }
            try {
                val voice = sharedSettings.settings.value.voiceSettings[targetCode]
                if (speakTextUseCase(item.front, targetCode, voice) is SpeechResult.Success) {
                    delay(UiConstants.TTS_FINISH_DELAY_MS)
                }
            } finally {
                _uiState.update { it.copy(isSpeaking = false) }
            }
        }
    }

    private fun showFirst() {
        val item = queue.first()
        val card = cards[item.key]
        _uiState.update {
            it.copy(
                current = item,
                isNew = card == null,
                isFlipped = false,
                shownCount = it.shownCount + 1,
                nextIntervals = ReviewGrade.entries.associateWith { g -> ReviewScheduler.previewInterval(card, g) },
            )
        }
    }

    companion object {
        const val ARG_PRIMARY = "primaryCode"
        const val ARG_TARGET = "targetCode"
        private const val TAG = "ReviewViewModel"
    }
}
