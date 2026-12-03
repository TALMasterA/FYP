package com.translator.TalknLearn.screens.stats

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningProgressRepository
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.domain.learning.QuizRepository
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.screens.home.progressFor
import com.translator.TalknLearn.screens.home.translationDays
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject
import kotlin.math.roundToInt

/** How many recent quiz attempts the score chart shows. */
internal const val STATS_QUIZ_LIMIT = 10

/** How many languages the language chart shows. */
internal const val STATS_TOP_LANGUAGES = 5

/** What the Stats screen shows. [summary] is null while the progress loads. */
data class StatsUiState(
    val summary: LearningSummary? = null,
    /** Quiz scores in percent, oldest first. */
    val quizScores: List<Int> = emptyList(),
    /** Language code to translation count, largest first, without the primary language. */
    val languages: List<Pair<String, Int>> = emptyList(),
) {
    val isLoading: Boolean get() = summary == null
}

/**
 * State for the Stats screen. It reuses the listeners Home already has
 * (history and learning progress), reads the cached language counts
 * (1 read, debounced) and loads the latest quiz attempts once per user.
 */
@HiltViewModel
class StatsViewModel @Inject constructor(
    private val authRepository: FirebaseAuthRepository,
    private val sharedHistoryDataSource: SharedHistoryDataSource,
    private val sharedSettings: SharedSettingsDataSource,
    private val progressRepository: LearningProgressRepository,
    private val quizRepository: QuizRepository,
) : ViewModel() {

    private val quizScores = MutableStateFlow<List<Int>>(emptyList())
    private var currentUid: String? = null

    val uiState: StateFlow<StatsUiState> =
        combine(
            progressFor(authRepository.currentUserState, progressRepository),
            sharedHistoryDataSource.historyRecords,
            sharedHistoryDataSource.languageCounts,
            sharedSettings.settings.map { it.primaryLanguageCode },
            quizScores,
        ) { progress, records, counts, primary, scores ->
            buildStatsUiState(
                progress = progress,
                translationDays = translationDays(records),
                languageCounts = counts,
                primaryLanguageCode = primary,
                quizScores = scores,
                today = LocalDate.now().toEpochDay(),
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), StatsUiState())

    init {
        viewModelScope.launch {
            sharedSettings.settings
                .map { it.primaryLanguageCode }
                .distinctUntilChanged()
                .collectLatest { primary ->
                    if (primary.isNotBlank()) sharedHistoryDataSource.refreshLanguageCounts(primary)
                }
        }
        viewModelScope.launch {
            authRepository.currentUserState
                .map { (it as? AuthState.LoggedIn)?.user?.uid }
                .distinctUntilChanged()
                .collectLatest { uid ->
                    currentUid = uid
                    quizScores.value = if (uid == null) emptyList() else loadQuizScores(uid)
                }
        }
    }

    /** Saves a new daily goal; Home and this screen update from the listener. */
    fun setDailyGoal(goal: Int) {
        val uid = currentUid ?: return
        if (goal <= 0) return
        progressRepository.setDailyGoal(UserId(uid), goal)
    }

    // Any failure only hides the chart; the rest of the screen still works.
    @Suppress("TooGenericExceptionCaught")
    private suspend fun loadQuizScores(uid: String): List<Int> = try {
        quizScores(quizRepository.getRecentAttempts(UserId(uid), STATS_QUIZ_LIMIT.toLong()))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.w(TAG, "Loading quiz scores failed", e)
        emptyList()
    }

    private companion object {
        const val TAG = "StatsViewModel"
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

/** Builds the Stats state. Pure, so it is unit-tested without Firebase. */
internal fun buildStatsUiState(
    progress: LearningProgress?,
    translationDays: List<Long>,
    languageCounts: Map<String, Int>,
    primaryLanguageCode: String,
    quizScores: List<Int>,
    today: Long,
): StatsUiState = StatsUiState(
    summary = progress?.let { LearningStreak.summarize(it, translationDays, today) },
    quizScores = quizScores,
    languages = topLanguages(languageCounts, primaryLanguageCode),
)

/** The [limit] languages with the most translations, without the primary language (it is in every pair). */
internal fun topLanguages(
    counts: Map<String, Int>,
    primaryLanguageCode: String,
    limit: Int = STATS_TOP_LANGUAGES,
): List<Pair<String, Int>> =
    counts
        .filter { (code, count) -> code != primaryLanguageCode && count > 0 }
        .toList()
        .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })
        .take(limit)

/** Scores in whole percent, oldest first. The repository returns newest first. */
internal fun quizScores(attempts: List<QuizAttempt>): List<Int> =
    attempts.reversed().map { it.percentage.roundToInt().coerceIn(0, 100) }
