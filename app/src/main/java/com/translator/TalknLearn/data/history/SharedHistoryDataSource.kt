package com.translator.TalknLearn.data.history

import android.util.Log
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.user.UserSettings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Shared data source for history records.
 * This prevents multiple ViewModels from creating separate Firestore listeners
 * for the same data, reducing database reads significantly.
 *
 * Instead of each ViewModel observing Firestore directly:
 * - HistoryViewModel
 * - LearningViewModel
 * - WordBankViewModel
 *
 * All now share this single data source.
 */
@Singleton
class SharedHistoryDataSource internal constructor(
    private val historyRepo: FirestoreHistoryRepository,
    private val clock: () -> Long,
) {
    @Inject constructor(historyRepo: FirestoreHistoryRepository) : this(historyRepo, System::currentTimeMillis)

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var currentUserId: String? = null
    private var currentLimit: Long = UserSettings.BASE_HISTORY_LIMIT.toLong()
    private var historyJob: Job? = null
    private var countRequest = 0L

    // Cached history records - shared across all subscribers
    private val _historyRecords = MutableStateFlow<List<TranslationRecord>>(emptyList())
    val historyRecords: StateFlow<List<TranslationRecord>> = _historyRecords.asStateFlow()

    // Time of every history record (id → epoch millis) from the last full read,
    // kept up to date from listener snapshots. Null until the first read.
    private var activityTimes: Map<String, Long>? = null
    private var activityLoadedAt = 0L

    private val _translationDays = MutableStateFlow<List<Long>?>(null)
    val translationDays: StateFlow<List<Long>?> = _translationDays.asStateFlow()

    // Loading and error states
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // Track history count separately (for learning/quiz generation eligibility)
    private val _historyCount = MutableStateFlow(0)
    val historyCount: StateFlow<Int> = _historyCount.asStateFlow()

    // Total language counts (ALL records, not limited) - used for generation eligibility
    private val _languageCounts = MutableStateFlow<Map<String, Int>>(emptyMap())
    val languageCounts: StateFlow<Map<String, Int>> = _languageCounts.asStateFlow()

    /**
     * Shares one listener across screens. Default starts keep the same user's current display limit.
     * To change the limit explicitly, call [updateLimit].
     */
    fun startObserving(userId: String, limit: Long = UserSettings.BASE_HISTORY_LIMIT.toLong()) {
        if (userId != currentUserId) {
            stopObserving()
        } else if (limit <= currentLimit && historyJob?.isActive == true) {
            return
        }
        observe(userId, if (userId == currentUserId) maxOf(limit, currentLimit) else limit)
    }

    private fun observe(userId: String, limit: Long) {
        historyJob?.cancel()
        currentUserId = userId
        currentLimit = limit
        _isLoading.value = true
        _error.value = null

        historyJob = scope.launch {
            historyRepo.getHistory(UserId(userId), limit)
                .catch { error ->
                    _isLoading.value = false
                    _error.value = error.message ?: error.javaClass.simpleName
                }
                .collectLatest { records ->
                    _historyRecords.value = records
                    _historyCount.value = records.size
                    _isLoading.value = false
                    _error.value = null
                    refreshTranslationDays(userId, limit, records)
                }
        }
    }

    /**
     * Keeps [translationDays] up to date without re-reading the whole history on
     * every change. The full read runs once per user, then again only after
     * [FULL_ACTIVITY_REFRESH_MS]. In between, each listener snapshot is merged into
     * the last full result with [mergeActivityTimes], which costs no reads.
     */
    private suspend fun refreshTranslationDays(userId: String, limit: Long, records: List<TranslationRecord>) {
        if (records.size.toLong() < limit) {
            // The listener holds the whole history, so it is already complete.
            activityTimes = records.associate { it.id to it.timestamp.toDate().time }
            activityLoadedAt = clock()
            publishActivity()
            return
        }
        val baseline = activityTimes
        if (baseline != null && clock() - activityLoadedAt < FULL_ACTIVITY_REFRESH_MS) {
            activityTimes = mergeActivityTimes(baseline, records)
            publishActivity()
            return
        }
        try {
            delay(ACTIVITY_REFRESH_DEBOUNCE_MS)
            // A switch of account cancels this job (stopObserving), so the result is this user's.
            val full = historyRepo.getTranslationTimes(UserId(userId))
            activityTimes = mergeActivityTimes(full, records)
            activityLoadedAt = clock()
            publishActivity()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            activityTimes = baseline?.let { mergeActivityTimes(it, records) }
            if (activityTimes != null) {
                publishActivity()
            } else if (_translationDays.value == null) {
                _translationDays.value = records.map { LearningStreak.epochDayOf(it.timestamp.toDate().time) }
            }
            Log.w("SharedHistoryDataSource", "Failed to load translation activity", e)
        }
    }

    private fun publishActivity() {
        _translationDays.value = activityTimes.orEmpty().values.map(LearningStreak::epochDayOf)
    }

    // Debounce cache to prevent excessive Firestore reads when multiple ViewModels trigger refresh
    @Volatile
    private var lastCountRefreshTime: Long = 0

    companion object {
        private const val COUNT_REFRESH_DEBOUNCE_MS = 5_000L // 5-second debounce
        private const val ACTIVITY_REFRESH_DEBOUNCE_MS = 750L

        /** How long a full history read stays fresh. Between reads, snapshots are merged in. */
        internal const val FULL_ACTIVITY_REFRESH_MS = 6 * 60 * 60 * 1000L

        /**
         * Merges a listener snapshot into [baseline] (id → epoch millis).
         * [visible] holds the newest records, so any baseline record newer than the
         * oldest visible one that is missing from [visible] was deleted, and is
         * dropped. Older records keep their baseline value.
         */
        internal fun mergeActivityTimes(
            baseline: Map<String, Long>,
            visible: List<TranslationRecord>,
        ): Map<String, Long> {
            if (visible.isEmpty()) return baseline
            val visibleTimes = visible.associate { it.id to it.timestamp.toDate().time }
            val oldestVisible = visibleTimes.values.min()
            return baseline.filterValues { it <= oldestVisible } + visibleTimes
        }
    }

    /**
     * Refresh total language counts (for generation eligibility).
     * This fetches counts from ALL records, not just the limited display records.
     * Debounced to prevent excessive reads when multiple ViewModels trigger refreshes.
     */
    suspend fun refreshLanguageCounts(primaryLanguageCode: String) {
        val uid = currentUserId ?: return
        val now = System.currentTimeMillis()
        // Skip if refreshed recently (multiple ViewModels may trigger this simultaneously)
        if (lastCountRefreshTime != 0L && now - lastCountRefreshTime < COUNT_REFRESH_DEBOUNCE_MS) return
        // Update timestamp immediately to prevent retry storms on transient failures
        lastCountRefreshTime = now
        val request = ++countRequest
        try {
            val counts = historyRepo.getLanguageCounts(UserId(uid), LanguageCode(primaryLanguageCode))
            if (request == countRequest) _languageCounts.value = counts
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Keep existing counts on error, but log for debugging
            Log.w("SharedHistoryDataSource", "Failed to refresh language counts", e)
        }
    }

    /**
     * Force refresh language counts, bypassing the debounce.
     * Use when the user explicitly changes primary language.
     */
    suspend fun forceRefreshLanguageCounts(primaryLanguageCode: String) {
        lastCountRefreshTime = 0
        refreshLanguageCounts(primaryLanguageCode)
    }

    /**
     * Update the limit and restart observing if needed
     */
    fun updateLimit(newLimit: Long) {
        val uid = currentUserId ?: return
        if (newLimit != currentLimit) {
            observe(uid, newLimit)
        }
    }

    /**
     * Stop observing and clear data (e.g., on logout).
     */
    fun stopObserving() {
        historyJob?.cancel()
        historyJob = null
        currentUserId = null
        _historyRecords.value = emptyList()
        _historyCount.value = 0
        _isLoading.value = false
        _error.value = null
        _translationDays.value = null
        activityTimes = null
        activityLoadedAt = 0L
        _languageCounts.value = emptyMap()
        lastCountRefreshTime = 0
        ++countRequest
    }

    suspend fun getRecordsForLanguage(userId: String, language: String, limit: Int): List<TranslationRecord> {
        check(currentUserId == userId) { "History account changed" }
        val records = historyRepo.getRecordsForLanguage(UserId(userId), language, limit)
        check(currentUserId == userId) { "History account changed" }
        return records
    }

    /**
     * Get count of records for a specific language.
     * Uses languageCounts which fetches ALL records, not just limited display records.
     * This ensures consistency with generation count saved in database.
     */
    fun getCountForLanguage(languageCode: String): Int {
        return _languageCounts.value[languageCode] ?: 0
    }
}
