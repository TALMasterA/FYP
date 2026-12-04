package com.translator.TalknLearn.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.ErrorMessages
import com.translator.TalknLearn.core.performance.OperationBatcher
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.user.FirestoreFavoritesRepository
import com.translator.TalknLearn.domain.speech.SpeakTextUseCase
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.FavoriteSession
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.UserSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavoritesUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val favorites: List<FavoriteRecord> = emptyList(),
    val sessions: List<FavoriteSession> = emptyList(),
    val error: StatusText? = null,
    /** A short success message for the app snackbar, such as "Note saved". */
    val message: StatusText? = null,
    val speakingId: String? = null,
    val visibleCount: Int = 20, // Initial visible count for lazy loading
    val hasMore: Boolean = false, // Whether there are more favorites to load
    val isDeleteMode: Boolean = false,
    val selectedRecordIds: Set<String> = emptySet(),
    val selectedSessionIds: Set<String> = emptySet(),
    val isDeleting: Boolean = false
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val authRepo: FirebaseAuthRepository,
    private val favoritesRepo: FirestoreFavoritesRepository,
    private val speakTextUseCase: SpeakTextUseCase,
    private val sharedSettings: SharedSettingsDataSource
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    private var settingsJob: Job? = null
    private var currentUserId: String? = null
    private var userSettings = UserSettings()

    init {
        viewModelScope.launch {
            authRepo.currentUserState.collect { auth ->
                when (auth) {
                    is AuthState.LoggedIn -> {
                        currentUserId = auth.user.uid
                        loadFavorites(auth.user.uid)
                        // Use shared settings instead of creating new listener
                        sharedSettings.startObserving(auth.user.uid)
                        settingsJob?.cancel()
                        settingsJob = launch {
                            sharedSettings.settings.collect { settings ->
                                userSettings = settings
                            }
                        }
                    }
                    AuthState.LoggedOut -> {
                        settingsJob?.cancel()
                        currentUserId = null
                        userSettings = UserSettings()
                        _uiState.value = FavoritesUiState(isLoading = false)
                    }
                    AuthState.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }

    /**
     * Load favorites with lazy loading support (Priority 2 #9: Lazy Loading for Favorites).
     * Initially loads only visibleCount items to improve performance.
     */
    private fun loadFavorites(userId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val allFavorites = favoritesRepo.getAllFavoritesOnce(userId)
                val allSessions = favoritesRepo.getAllFavoriteSessionsOnce(userId)
                val visibleCount = _uiState.value.visibleCount
                val visibleFavorites = allFavorites.take(visibleCount)
                val hasMore = allFavorites.size > visibleCount

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    favorites = visibleFavorites,
                    sessions = allSessions,
                    hasMore = hasMore,
                    error = null
                )
            } catch (e: Exception) {
                android.util.Log.e("FavoritesViewModel", "Failed to load favorites", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = ErrorMessages.statusFromException(e, UiTextKey.FavoritesMsgLoadFailed)
                )
            }
        }
    }

    /**
     * Load more favorites (for infinite scroll or "Load More" button).
     */
    fun loadMoreFavorites() {
        val userId = currentUserId ?: return
        viewModelScope.launch {
            try {
                val allFavorites = favoritesRepo.getAllFavoritesOnce(userId)
                val newVisibleCount = _uiState.value.visibleCount + 20
                val visibleFavorites = allFavorites.take(newVisibleCount)
                val hasMore = allFavorites.size > newVisibleCount

                _uiState.value = _uiState.value.copy(
                    favorites = visibleFavorites,
                    visibleCount = newVisibleCount,
                    hasMore = hasMore
                )
            } catch (e: Exception) {
                android.util.Log.e("FavoritesViewModel", "Failed to load more favorites", e)
                _uiState.value = _uiState.value.copy(
                    error = ErrorMessages.statusFromException(e, UiTextKey.FavoritesMsgLoadMoreFailed)
                )
            }
        }
    }

    /**
     * Refresh favorites - call when screen becomes visible or user pulls to refresh.
     */
    fun refresh() {
        val userId = currentUserId ?: return
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true)
            try {
                val allFavorites = favoritesRepo.getAllFavoritesOnce(userId)
                val allSessions = favoritesRepo.getAllFavoriteSessionsOnce(userId)
                val visibleCount = _uiState.value.visibleCount
                val visibleFavorites = allFavorites.take(visibleCount)
                val hasMore = allFavorites.size > visibleCount

                _uiState.value = _uiState.value.copy(
                    isRefreshing = false,
                    favorites = visibleFavorites,
                    sessions = allSessions,
                    hasMore = hasMore,
                    error = null
                )
            } catch (e: Exception) {
                android.util.Log.e("FavoritesViewModel", "Failed to refresh favorites", e)
                _uiState.value = _uiState.value.copy(
                    isRefreshing = false,
                    error = ErrorMessages.statusFromException(e, UiTextKey.FavoritesMsgRefreshFailed)
                )
            }
        }
    }

    fun removeFavorite(favoriteId: String) {
        val userId = currentUserId ?: return
        viewModelScope.launch {
            try {
                favoritesRepo.removeFavorite(userId, favoriteId)
                // Update local state immediately instead of waiting for listener
                _uiState.value = _uiState.value.copy(
                    favorites = _uiState.value.favorites.filter { it.id != favoriteId }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = ErrorMessages.statusFromException(e, UiTextKey.FavoritesMsgRemoveFailed)
                )
            }
        }
    }

    fun speak(text: String, languageCode: String, speakingId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(speakingId = speakingId)
            val voiceName = userSettings.voiceSettings[languageCode]
            when (val result = speakTextUseCase(text, languageCode, voiceName)) {
                is SpeechResult.Success -> {
                    _uiState.value = _uiState.value.copy(speakingId = null)
                }
                is SpeechResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        speakingId = null,
                        error = result.status(UiTextKey.StatusRaw)
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    /**
     * Saves the note on one favorite (an empty note removes it). The text is
     * cleaned and cut to [MAX_FAVORITE_NOTE_LENGTH]; an unchanged note is not written.
     */
    fun saveNote(favoriteId: String, note: String) {
        val userId = currentUserId ?: return
        val clean = cleanFavoriteNote(note)
        val current = _uiState.value.favorites.firstOrNull { it.id == favoriteId } ?: return
        if (current.note == clean) return
        viewModelScope.launch {
            favoritesRepo.updateFavoriteNote(userId, favoriteId, clean).fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(
                        favorites = _uiState.value.favorites.map {
                            if (it.id == favoriteId) it.copy(note = clean) else it
                        },
                        message = StatusText(UiTextKey.FavoritesNoteSaved),
                        error = null,
                    )
                },
                onFailure = {
                    _uiState.value = _uiState.value.copy(error = StatusText(UiTextKey.FavoritesNoteSaveFailed))
                },
            )
        }
    }

    fun toggleDeleteMode() {
        val state = _uiState.value
        if (state.isDeleteMode) {
            // Already in delete mode — exit it
            _uiState.value = state.copy(
                isDeleteMode = false,
                selectedRecordIds = emptySet(),
                selectedSessionIds = emptySet()
            )
        } else {
            _uiState.value = state.copy(
                isDeleteMode = true,
                selectedRecordIds = emptySet(),
                selectedSessionIds = emptySet()
            )
        }
    }

    fun exitDeleteMode() {
        _uiState.value = _uiState.value.copy(
            isDeleteMode = false,
            selectedRecordIds = emptySet(),
            selectedSessionIds = emptySet()
        )
    }

    fun toggleRecordSelection(id: String) {
        val current = _uiState.value.selectedRecordIds
        _uiState.value = _uiState.value.copy(
            selectedRecordIds = if (id in current) current - id else current + id
        )
    }

    fun toggleSessionSelection(id: String) {
        val current = _uiState.value.selectedSessionIds
        _uiState.value = _uiState.value.copy(
            selectedSessionIds = if (id in current) current - id else current + id
        )
    }

    fun deleteSelected() {
        val userId = currentUserId ?: return
        val state = _uiState.value
        if (state.selectedRecordIds.isEmpty() && state.selectedSessionIds.isEmpty()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isDeleting = true)
            try {
                val recordBatcher = OperationBatcher<String, Unit>(batchSize = 10) { batch ->
                    batch.map { id -> favoritesRepo.removeFavorite(userId, id).getOrThrow() }
                }
                state.selectedRecordIds.forEach { id -> recordBatcher.submit(id) }
                recordBatcher.flush()

                state.selectedSessionIds.forEach { id ->
                    favoritesRepo.removeFavoriteSession(userId, id).getOrThrow()
                }
                _uiState.value = _uiState.value.copy(
                    favorites = _uiState.value.favorites.filter { it.id !in state.selectedRecordIds },
                    sessions = _uiState.value.sessions.filter { it.id !in state.selectedSessionIds },
                    isDeleteMode = false,
                    selectedRecordIds = emptySet(),
                    selectedSessionIds = emptySet(),
                    isDeleting = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isDeleting = false,
                    error = StatusText(UiTextKey.FavoritesMsgDeleteSelectedFailed)
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        settingsJob?.cancel()
    }
}
