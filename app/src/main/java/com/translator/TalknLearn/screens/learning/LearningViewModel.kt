package com.translator.TalknLearn.screens.learning

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.AiConfig
import com.translator.TalknLearn.core.ErrorMessages
import com.translator.TalknLearn.data.azure.AzureLanguageConfig
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.learning.QuizParser
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.learning.GenerateLearningMaterialsUseCase
import com.translator.TalknLearn.domain.learning.GenerateQuizUseCase
import com.translator.TalknLearn.domain.learning.GenerationEligibility
import com.translator.TalknLearn.domain.learning.LearningSheetsRepository
import com.translator.TalknLearn.domain.learning.PromptRecordSelector
import com.translator.TalknLearn.domain.learning.QuizRepository
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.Collections
import javax.inject.Inject

data class LearningUiState(
    val isLoading: Boolean = true,
    val error: StatusText? = null,
    val isSheetMetaLoading: Boolean = true,
    val primaryLanguageCode: String = "en-US",
    val clusters: List<LanguageClusterUi> = emptyList(),
    val generatingLanguageCode: String? = null,

    // languageCode -> whether a sheet exists in Firestore for current primaryLanguageCode
    val sheetExistsByLanguage: Map<String, Boolean> = emptyMap(),

    // languageCode -> count saved in Firestore when sheet was generated (for unchanged-count rule)
    val sheetCountByLanguage: Map<String, Int> = emptyMap(),

    // Quiz generation state (survives navigation)
    val generatingQuizLanguageCode: String? = null,
    // languageCode -> history count when quiz was generated
    val quizCountByLanguage: Map<String, Int> = emptyMap(),
    // languageCode -> history count when last coins were awarded (for anti-cheat)
    val lastAwardedQuizCountByLanguage: Map<String, Int> = emptyMap(),

    // Generation completion events (consumed once by the banner)
    val sheetGenerationCompleted: String? = null,   // languageCode of completed sheet
    val quizGenerationCompleted: String? = null,    // languageCode of completed quiz
)

/**
 * ViewModel for the Learning screen.
 *
 * Groups translation history by target language into clusters, checks
 * generation eligibility, triggers AI-based learning-sheet and quiz
 * generation via Cloud Functions, and tracks per-language sheet/quiz
 * status. Enforces the "unchanged count" rule to prevent redundant
 * regeneration.
 */
@HiltViewModel
class LearningViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val authRepo: FirebaseAuthRepository,
    private val sheetsRepo: LearningSheetsRepository,
    private val sharedHistoryDataSource: SharedHistoryDataSource,
    private val sharedSettings: SharedSettingsDataSource,
    private val generateLearningMaterials: GenerateLearningMaterialsUseCase,
    private val generateQuizUseCase: GenerateQuizUseCase,
    private val quizRepo: QuizRepository,
) : ViewModel() {

    private companion object {
        /** Maximum number of entries in the sheet metadata cache */
        const val MAX_SHEET_CACHE_SIZE = 30

        /** Number of quiz questions to generate and store */
        const val QUIZ_QUESTIONS_COUNT = 10

        /** Maximum number of language pairs to fetch metadata for in parallel (prevents quota exhaustion) */
        const val METADATA_BATCH_SIZE = 5

        /** Debounce duration for quiz generation to prevent accidental double-clicks (milliseconds) */
        const val QUIZ_GENERATION_DEBOUNCE_MS = 2000L
    }

    // Cached supported languages - loaded once and reused
    val supportedLanguages: List<String> by lazy {
        AzureLanguageConfig.loadSupportedLanguages(context)
    }

    private val _uiState = MutableStateFlow(LearningUiState())
    val uiState: StateFlow<LearningUiState> = _uiState.asStateFlow()

    private val json = Json { ignoreUnknownKeys = true }
    private var uid: String? = null
    private var historyJob: Job? = null
    private var countsJob: Job? = null
    private var settingsJob: Job? = null
    private var generationJob: Job? = null
    private var quizGenerationJob: Job? = null
    private var sheetMetaJob: Job? = null

    // Debounce tracking for quiz generation
    private var lastQuizGenerationTime = 0L

    // Cache for sheet metadata to avoid repeated Firestore reads
    // Using synchronized LRU cache with max entries to prevent memory leaks
    private val sheetMetaCache: MutableMap<String, SheetMetaCache> = Collections.synchronizedMap(
        object : LinkedHashMap<String, SheetMetaCache>(
            16,  // Initial capacity
            0.75f,  // Load factor
            true  // Access order (for LRU)
        ) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, SheetMetaCache>): Boolean {
                return size > MAX_SHEET_CACHE_SIZE
            }
        }
    )
    private var lastPrimaryForCache: String? = null

    init {
        viewModelScope.launch {
            authRepo.currentUserState.collect { auth ->
                when (auth) {
                    is AuthState.LoggedIn -> start(auth.user.uid)
                    AuthState.Loading -> {
                        stopJobs()
                        _uiState.value = LearningUiState(isLoading = true)
                    }
                    AuthState.LoggedOut -> {
                        stopJobs()
                        sharedHistoryDataSource.stopObserving()
                        _uiState.value = LearningUiState(isLoading = false, error = StatusText(UiTextKey.ErrorNotLoggedIn))
                    }
                }
            }
        }
    }

    private fun stopJobs() {
        historyJob?.cancel()
        countsJob?.cancel()
        settingsJob?.cancel()
        generationJob?.cancel()
        quizGenerationJob?.cancel()
        sheetMetaJob?.cancel()
        historyJob = null
        countsJob = null
        settingsJob = null
        generationJob = null
        quizGenerationJob = null
        sheetMetaJob = null
    }

    private fun start(uid: String) {
        val switchedUser = this.uid != null && this.uid != uid
        stopJobs()
        this.uid = uid
        if (switchedUser) {
            sheetMetaCache.clear()
            lastPrimaryForCache = null
        }
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            isSheetMetaLoading = true,
            error = null
        )

        settingsJob = viewModelScope.launch {
            sharedSettings.settings.collect { s ->
                val primary = s.primaryLanguageCode.ifBlank { "en-US" }

                val prevPrimary = _uiState.value.primaryLanguageCode
                val primaryChanged = prevPrimary != primary

                _uiState.value = _uiState.value.copy(
                    primaryLanguageCode = primary,
                    isLoading = false,
                    isSheetMetaLoading = if (primaryChanged) true else _uiState.value.isSheetMetaLoading,
                    // Critical: reset meta when switching primary language
                    generatingLanguageCode = if (primaryChanged) null else _uiState.value.generatingLanguageCode,
                    generatingQuizLanguageCode = if (primaryChanged) null else _uiState.value.generatingQuizLanguageCode,
                    sheetExistsByLanguage = if (primaryChanged) emptyMap() else _uiState.value.sheetExistsByLanguage,
                    sheetCountByLanguage = if (primaryChanged) emptyMap() else _uiState.value.sheetCountByLanguage,
                    quizCountByLanguage = if (primaryChanged) emptyMap() else _uiState.value.quizCountByLanguage,
                )

                // When primary language changes, force refresh (bypass debounce)
                if (primaryChanged) {
                    sharedHistoryDataSource.forceRefreshLanguageCounts(primary)
                    refreshClusters()
                }
            }
        }

        // Use shared history data source (single listener shared across ViewModels)
        sharedHistoryDataSource.startObserving(uid)

        // Rebuild the language cards whenever the shared counts change, whoever loaded them.
        // The counts are shared with WordBankViewModel and StatsViewModel, and only the newest
        // count request may publish its result. Reading `languageCounts.value` once after our own
        // request could see the empty start value when another screen's request was newer, and
        // the cards stayed empty until a manual refresh.
        countsJob = viewModelScope.launch {
            sharedHistoryDataSource.languageCounts.collect { refreshClusters() }
        }

        // Force the first load of the counts; countsJob shows them when they arrive.
        viewModelScope.launch {
            sharedHistoryDataSource.forceRefreshLanguageCounts(_uiState.value.primaryLanguageCode)
        }

        // Refresh generation metadata when the shared history changes.
        historyJob = viewModelScope.launch {
            sharedHistoryDataSource.historyRecords.collect {
                _uiState.value = _uiState.value.copy(isLoading = false)
                // Debounced (5 s) — guards against back-to-back reads from co-running WordBankViewModel
                sharedHistoryDataSource.refreshLanguageCounts(_uiState.value.primaryLanguageCode)
                // Also retries sheet metadata that failed to load last time.
                refreshClusters()
            }
        }
    }

    private fun refreshClusters() {
        viewModelScope.launch {
            val primaryCode = _uiState.value.primaryLanguageCode
            // Use TOTAL language counts from all records, not limited display records
            val languageCounts = sharedHistoryDataSource.languageCounts.value
            val clusters = buildLanguageClustersFromCounts(languageCounts, primaryCode)
            // Re-read state at write time to avoid overwriting concurrent updates
            _uiState.value = _uiState.value.copy(clusters = clusters)

            refreshSheetMetaForClusters()
        }
    }

    /**
     * Build language clusters from total counts (not limited records).
     * Excludes the primary language and calculates directional counts.
     *
     * IMPORTANT: For learning materials, we want to count records where:
     * - The language appears WITH the primary language in the same record
     * - This represents actual translatable content between primary ↔ target
     * - Count BOTH source and target languages (consistent with backend cache logic)
     *
     * For example, if primary is Cantonese:
     * - Cantonese→English: counts for English (learning English from Cantonese)
     * - English→Cantonese: also counts for English (learning English to Cantonese)
     * - Spanish→French: does NOT count (neither side is Cantonese)
     */
    private fun buildLanguageClustersFromCounts(
        languageCounts: Map<String, Int>,
        primaryLanguageCode: String
    ): List<LanguageClusterUi> {
        // Use the total language counts from ALL history records (not just the limited display set).
        // `languageCounts` is fetched from the Firestore language-counts cache via
        // SharedHistoryDataSource.refreshLanguageCounts(), so it always reflects the true total.
        val allLanguageCounts = languageCounts.toMutableMap()

        // Display logic: Show ALL languages except primary language
        // Exception: If primary language has no records, show ALL languages
        val primaryHasRecords = (allLanguageCounts[primaryLanguageCode] ?: 0) > 0

        val directionalCounts = if (primaryHasRecords) {
            // Primary has records: exclude it from display
            allLanguageCounts.filterKeys { it != primaryLanguageCode }
        } else {
            // Primary has no records: show ALL languages
            allLanguageCounts
        }

        return directionalCounts
            .filter { (code, _) -> code.isNotBlank() }
            .map { (code, count) -> LanguageClusterUi(code, count) }
            .sortedWith(compareByDescending<LanguageClusterUi> { it.count }.thenBy { it.languageCode })
    }

    private data class SheetMetaCache(
        val exists: Boolean,
        val sheetCount: Int?,
        val quizCount: Int?,
        val lastAwardedCount: Int?
    )

    private fun refreshSheetMetaForClusters() {
        val uid = this.uid ?: return
        val s = _uiState.value
        val primary = s.primaryLanguageCode
        val languages = s.clusters.map { it.languageCode }
        if (languages.isEmpty()) {
            _uiState.value = _uiState.value.copy(
                sheetExistsByLanguage = emptyMap(),
                sheetCountByLanguage = emptyMap(),
                quizCountByLanguage = emptyMap(),
                lastAwardedQuizCountByLanguage = emptyMap(),
                isSheetMetaLoading = false
            )
            return
        }

        // Clear cache if primary language changed
        if (lastPrimaryForCache != primary) {
            sheetMetaCache.clear()
            lastPrimaryForCache = primary
        }

        sheetMetaJob?.cancel()
        _uiState.value = _uiState.value.copy(isSheetMetaLoading = true)
        sheetMetaJob = viewModelScope.launch {
            val existsMap = mutableMapOf<String, Boolean>()
            val countMap = mutableMapOf<String, Int>()
            val quizCountMap = mutableMapOf<String, Int>()
            val lastAwardedCountMap = mutableMapOf<String, Int>()
            var firstError: StatusText? = null

            // Only fetch metadata for languages not in cache
            val languagesToFetch = languages.filter { it !in sheetMetaCache }

            // OPTIMIZATION: Use batch reads to reduce Firestore operations from 3N to ~N/5
            if (languagesToFetch.isNotEmpty()) {
                try {
                    // Process languages in batches to prevent Firebase quota exhaustion
                    val batches = languagesToFetch.chunked(METADATA_BATCH_SIZE)

                    for (batch in batches) {
                        try {
                            // Batch fetch all metadata for this batch in 2 queries instead of 3N queries
                            val sheetMeta = sheetsRepo.getBatchSheetMetadata(UserId(uid), LanguageCode(primary), batch)
                            val quizMeta = quizRepo.getBatchQuizMetadata(UserId(uid), LanguageCode(primary), batch)

                            // Build cache from batch results
                            for (lang in batch) {
                                val sheet = sheetMeta[lang]
                                val quiz = quizMeta[lang]
                                
                                sheetMetaCache[lang] = SheetMetaCache(
                                    exists = sheet?.exists ?: false,
                                    sheetCount = sheet?.historyCountAtGenerate,
                                    quizCount = quiz?.quizHistoryCount,
                                    lastAwardedCount = quiz?.lastAwardedCount
                                )
                            }
                        } catch (ce: CancellationException) {
                            // A newer refresh replaced this one. That is not a load error,
                            // and this job must stop here without writing its partial result.
                            throw ce
                        } catch (e: Exception) {
                            if (firstError == null) firstError = ErrorMessages.statusFromException(e, UiTextKey.LearningMsgLoadFailed)
                        }
                    }
                } catch (ce: CancellationException) {
                    throw ce
                } catch (e: Exception) {
                    if (firstError == null) firstError = ErrorMessages.statusFromException(e, UiTextKey.LearningMsgLoadFailed)
                }
            }

            // Build result maps from cache
            for (lang in languages) {
                val cached = sheetMetaCache[lang]
                if (cached != null) {
                    existsMap[lang] = cached.exists
                    cached.sheetCount?.let { countMap[lang] = it }
                    cached.quizCount?.let { quizCountMap[lang] = it }
                    cached.lastAwardedCount?.let { lastAwardedCountMap[lang] = it }
                }
            }

            _uiState.value = _uiState.value.copy(
                sheetExistsByLanguage = existsMap,
                sheetCountByLanguage = countMap,
                quizCountByLanguage = quizCountMap,
                lastAwardedQuizCountByLanguage = lastAwardedCountMap,
                isSheetMetaLoading = false,
                error = firstError
            )
        }
    }

    /**
     * Invalidate cache for a specific language (e.g., after generating materials/quiz)
     */
    fun invalidateSheetCache(languageCode: String) {
        sheetMetaCache.remove(languageCode)
    }

    fun generateFor(languageCode: String) {
        val uid = this.uid ?: run {
            _uiState.value = uiState.value.copy(error = StatusText(UiTextKey.ErrorNotLoggedIn))
            return
        }

        val current = uiState.value
        val primary = current.primaryLanguageCode

        // Guard against interactions before account metadata has loaded.
        if (current.isSheetMetaLoading || !current.sheetExistsByLanguage.containsKey(languageCode)) {
            return
        }

        val countNow = current.clusters.firstOrNull { it.languageCode == languageCode }?.count ?: 0
        val lastCount = current.sheetCountByLanguage[languageCode]

        if (countNow == 0) return
        if (lastCount != null && lastCount == countNow) return

        // ANTI-CHEAT: Use domain logic for eligibility check
        // First generation always allowed (lastCount == null)
        if (lastCount != null && !GenerationEligibility.canRegenerateLearningSheet(countNow, lastCount)) return

        if (current.generatingLanguageCode != null) return

        generationJob = viewModelScope.launch {
            _uiState.value = uiState.value.copy(generatingLanguageCode = languageCode, error = null)

            try {
                val generated = generateLearningMaterials(
                    deployment = AiConfig.DEFAULT_DEPLOYMENT,
                    primaryLanguageCode = primary,
                    targetLanguageCode = languageCode,
                    records = sharedHistoryDataSource.getRecordsForLanguage(
                        uid,
                        languageCode,
                        PromptRecordSelector.LEARNING_SHEET_LIMIT,
                    ),
                )

                ensureActive()

                val materialOnly = com.translator.TalknLearn.data.learning.ContentCleaner
                    .removeQuizFromContent(generated.content)

                sheetsRepo.upsertSheet(
                    uid = UserId(uid),
                    primary = LanguageCode(primary),
                    target = LanguageCode(languageCode),
                    content = materialOnly,
                    historyCountAtGenerate = countNow,
                    model = generated.model
                )

                // Invalidate cache so next refresh fetches fresh data
                invalidateSheetCache(languageCode)

                _uiState.value = uiState.value.copy(
                    generatingLanguageCode = null,
                    sheetExistsByLanguage = uiState.value.sheetExistsByLanguage + (languageCode to true),
                    sheetCountByLanguage = uiState.value.sheetCountByLanguage + (languageCode to countNow),
                    sheetGenerationCompleted = languageCode,
                    error = null
                )
            } catch (ce: CancellationException) {
                _uiState.value = uiState.value.copy(
                    generatingLanguageCode = null,
                    error = StatusText(UiTextKey.LearningMsgSheetGenerateCancelled)
                )
            } catch (e: Exception) {
                _uiState.value = uiState.value.copy(
                    generatingLanguageCode = null,
                    error = ErrorMessages.statusFromException(e, UiTextKey.LearningMsgSheetGenerateFailed)
                )
            } finally {
                generationJob = null
            }
        }
    }

    /** Generate quiz in background (survives navigation like materials generation) */
    fun generateQuizFor(languageCode: String, sheetContent: String, sheetHistoryCount: Int) {
        // Debounce: Prevent rapid clicks that could trigger multiple generations
        val now = System.currentTimeMillis()
        if (now - lastQuizGenerationTime < QUIZ_GENERATION_DEBOUNCE_MS) {
            return // Ignore rapid clicks
        }
        lastQuizGenerationTime = now

        val uid = this.uid ?: run {
            _uiState.value = uiState.value.copy(error = StatusText(UiTextKey.ErrorNotLoggedIn))
            return
        }

        val current = uiState.value
        val primary = current.primaryLanguageCode
        val lastQuizCount = current.quizCountByLanguage[languageCode]

        // Use domain logic for quiz regeneration eligibility
        if (!GenerationEligibility.canRegenerateQuiz(sheetHistoryCount, lastQuizCount)) {
            _uiState.value = current.copy(
                generatingQuizLanguageCode = null
            )
            return
        }
        if (current.generatingQuizLanguageCode != null) return

        val materialOnly = com.translator.TalknLearn.data.learning.ContentCleaner
            .removeQuizFromContent(sheetContent).trim()
        if (materialOnly.isBlank()) return

        quizGenerationJob = viewModelScope.launch {
            _uiState.value = uiState.value.copy(generatingQuizLanguageCode = languageCode, error = null)

            try {
                val generatedQuiz = generateQuizUseCase(
                    deployment = AiConfig.DEFAULT_DEPLOYMENT,
                    primaryLanguageCode = primary,
                    targetLanguageCode = languageCode,
                    records = sharedHistoryDataSource.getRecordsForLanguage(
                        uid,
                        languageCode,
                        PromptRecordSelector.QUIZ_CANDIDATE_LIMIT,
                    ),
                    learningMaterial = materialOnly
                )

                ensureActive()

                val questions = QuizParser.parseQuizFromContent(generatedQuiz.content)
                if (questions.size < QUIZ_QUESTIONS_COUNT) {
                    _uiState.value = uiState.value.copy(
                        generatingQuizLanguageCode = null,
                        error = StatusText(
                            UiTextKey.LearningMsgQuizParseIncomplete,
                            mapOf("parsed" to questions.size.toString(), "total" to QUIZ_QUESTIONS_COUNT.toString())
                        )
                    )
                    return@launch
                }

                quizRepo.upsertGeneratedQuiz(
                    uid = UserId(uid),
                    primaryCode = LanguageCode(primary),
                    targetCode = LanguageCode(languageCode),
                    quizData = json.encodeToString(questions.take(QUIZ_QUESTIONS_COUNT)),
                    historyCountAtGenerate = sheetHistoryCount,
                    generatedModel = generatedQuiz.model
                )

                _uiState.value = uiState.value.copy(
                    generatingQuizLanguageCode = null,
                    quizCountByLanguage = uiState.value.quizCountByLanguage + (languageCode to sheetHistoryCount),
                    quizGenerationCompleted = languageCode,
                    error = null
                )
            } catch (ce: CancellationException) {
                _uiState.value = uiState.value.copy(
                    generatingQuizLanguageCode = null,
                    error = StatusText(UiTextKey.LearningMsgQuizGenerateCancelled)
                )
            } catch (e: Exception) {
                _uiState.value = uiState.value.copy(
                    generatingQuizLanguageCode = null,
                    error = ErrorMessages.statusFromException(e, UiTextKey.LearningMsgQuizGenerateFailed)
                )
            } finally {
                quizGenerationJob = null
            }
        }
    }

    fun cancelQuizGenerate() {
        quizGenerationJob?.cancel()
        quizGenerationJob = null
        _uiState.value = uiState.value.copy(generatingQuizLanguageCode = null)
    }

    fun consumeSheetGenerationCompleted() {
        _uiState.value = uiState.value.copy(sheetGenerationCompleted = null)
    }

    fun consumeQuizGenerationCompleted() {
        _uiState.value = uiState.value.copy(quizGenerationCompleted = null)
    }

    fun cancelGenerate() {
        generationJob?.cancel()
        generationJob = null
        _uiState.value = uiState.value.copy(generatingLanguageCode = null)
    }

    fun refreshLanguageCounts() {
        viewModelScope.launch {
            sharedHistoryDataSource.forceRefreshLanguageCounts(_uiState.value.primaryLanguageCode)
            // One rebuild is enough: refreshClusters() also refreshes the sheet metadata.
            refreshClusters()
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    override fun onCleared() {
        super.onCleared()
        stopJobs()
    }
}
