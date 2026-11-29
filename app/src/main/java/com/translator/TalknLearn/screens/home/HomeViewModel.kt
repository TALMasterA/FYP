package com.translator.TalknLearn.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * State for the Home dashboard.
 *
 * It only combines flows that already exist: the auth state and the shared
 * history listener (started by AppViewModel on login). It never starts a
 * listener or reads Firestore itself.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    authRepository: FirebaseAuthRepository,
    sharedHistoryDataSource: SharedHistoryDataSource,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> =
        combine(authRepository.currentUserState, sharedHistoryDataSource.historyRecords, ::buildHomeUiState)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), HomeUiState())

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}
