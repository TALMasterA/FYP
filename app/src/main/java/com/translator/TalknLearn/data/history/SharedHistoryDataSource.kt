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
class SharedHistoryDataSource @Inject constructor(
    private val historyRepo: FirestoreHistoryRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var currentUserId: String? = null
    private var currentLimit: Long = UserSettings.BASE_HISTORY_LIMIT.toLong()
    private var historyJob: Job? = null
    private var countRequest = 0L

    // Cached history records - shared across all subscribers
    private val _historyRecords = MutableStateFlow<List<TranslationRecord>>(emptyList())
    val historyRecords: StateFlow<List<TranslationRecord>> = _historyRecords.asStateFlow()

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

    private suspend fun refreshTranslationDays(userId: String, limit: Long, records: List<TranslationRecord>) {
        val visibleDays = records.map { LearningStreak.epochDayOf(it.timestamp.toDate().time) }
        if (records.size.toLong() < limit) {
            _translationDays.value = visibleDays
            return
        }
        try {
            delay(ACTIVITY_REFRESH_DEBOUNCE_MS)
            _translationDays.value = historyRepo.getTranslationDays(UserId(userId))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (_translationDays.value == null) _translationDays.value = visibleDays
            Log.w("SharedHistoryDataSource", "Failed to load translation activity", e)
        }
    }

    // Debounce cache to prevent excessive Firestore reads when multiple ViewModels trigger refresh
    @Volatile
    private var lastCountRefreshTime: Long = 0

    companion object {
        private const val COUNT_REFRESH_DEBOUNCE_MS = 5_000L // 5-second debounce
        private const val ACTIVITY_REFRESH_DEBOUNCE_MS = 750L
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
