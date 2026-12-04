package com.translator.TalknLearn.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningProgressRepository
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.user.AuthState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import javax.inject.Inject

/**
 * State for the Home dashboard.
 *
 * It combines the auth state, the shared history listener (started by
 * AppViewModel on login) and one small listener on the learning progress
 * document, for the streak and the daily goal.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    authRepository: FirebaseAuthRepository,
    sharedHistoryDataSource: SharedHistoryDataSource,
    progressRepository: LearningProgressRepository,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> =
        combine(
            authRepository.currentUserState,
            sharedHistoryDataSource.historyRecords,
            progressFor(authRepository.currentUserState, progressRepository),
            sharedHistoryDataSource.translationDays,
        ) { auth, records, progress, days ->
            buildHomeUiState(auth, records, progress, LocalDate.now().toEpochDay(), days)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), HomeUiState())

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

/**
 * The progress of the logged-in user, or null while it loads and for guests.
 * Shared with the Stats screen so both follow the same user.
 */
@OptIn(ExperimentalCoroutinesApi::class)
internal fun progressFor(
    authState: Flow<AuthState>,
    repository: LearningProgressRepository,
): Flow<LearningProgress?> =
    authState
        .map { (it as? AuthState.LoggedIn)?.user?.uid }
        .distinctUntilChanged()
        .flatMapLatest { uid ->
            if (uid == null) {
                flowOf(null)
            } else {
                repository.observe(UserId(uid)).onStart<LearningProgress?> { emit(null) }
            }
        }
