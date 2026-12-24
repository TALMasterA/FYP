package com.translator.TalknLearn.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.offline.LanguagePackRepository
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.data.offline.PackStatus
import com.translator.TalknLearn.data.settings.TranslatePreferencesStore
import com.translator.TalknLearn.model.ui.UiTextKey
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/** One row of the Offline languages screen. */
data class OfflinePackRow(
    val language: OfflineLanguage,
    val status: PackStatus,
    /** False for English: every offline pair needs it (ML Kit translates through English). */
    val canDelete: Boolean,
    /** Actual Wi-Fi rule of an active/queued download, or null when idle (uses [OfflineLanguagesUiState.wifiOnly]). */
    val requiresWifi: Boolean? = null,
    /** True once handed to ML Kit (cannot be reconfigured mid-transfer). */
    val isInFlight: Boolean = false,
)

/** Everything the Offline languages screen shows. */
data class OfflineLanguagesUiState(
    val isLoading: Boolean = true,
    val packs: List<OfflinePackRow> = OfflineLanguage.entries.map {
        OfflinePackRow(it, PackStatus.NotDownloaded, canDelete = !it.isPivot)
    },
    val wifiOnly: Boolean = true,
    val isOnWifi: Boolean = true,
) {
    /** True for a download that the app queue or ML Kit holds until the phone is on Wi-Fi. */
    fun isWaitingForWifi(row: OfflinePackRow): Boolean =
        row.status == PackStatus.Downloading && (row.requiresWifi ?: wifiOnly) && !isOnWifi

    /** True when at least one active ML Kit transfer has already locked in its Wi-Fi setting. */
    val hasInFlightDownload: Boolean
        get() = packs.any { it.status == PackStatus.Downloading && it.isInFlight }
}

/**
 * The Offline languages screen (plan §2.6): the packs on this phone, download
 * and delete, and the "Download over Wi-Fi only" switch. Pack state comes from
 * ML Kit through [LanguagePackRepository]; nothing here is account data.
 */
@HiltViewModel
class OfflineLanguagesViewModel @Inject constructor(
    private val languagePacks: LanguagePackRepository,
    private val preferences: TranslatePreferencesStore,
    network: NetworkStatus,
) : ViewModel() {

    private val loaded = MutableStateFlow(false)
    private val wifiOnly = MutableStateFlow(true)
    private val _messageKey = MutableStateFlow<UiTextKey?>(null)

    /** A short message for the app snackbar, or null. */
    val messageKey: StateFlow<UiTextKey?> = _messageKey.asStateFlow()

    val uiState: StateFlow<OfflineLanguagesUiState> = combine(
        languagePacks.packs,
        languagePacks.pendingDownloads,
        wifiOnly,
        network.isOnWifi,
        loaded,
    ) { packs, pending, wifiOnlySetting, onWifi, isLoaded ->
        OfflineLanguagesUiState(
            isLoading = !isLoaded,
            packs = OfflineLanguage.entries.map { language ->
                val active = pending[language]
                OfflinePackRow(
                    language = language,
                    status = packs[language] ?: PackStatus.NotDownloaded,
                    canDelete = !language.isPivot,
                    requiresWifi = active?.requiresWifi,
                    isInFlight = active?.inFlight == true,
                )
            },
            wifiOnly = wifiOnlySetting,
            isOnWifi = onWifi,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), OfflineLanguagesUiState())

    init {
        viewModelScope.launch {
            val savedWifiOnly = preferences.loadOfflineWifiOnly()
            wifiOnly.value = savedWifiOnly
            languagePacks.setWifiOnly(savedWifiOnly)
            languagePacks.refresh()
            loaded.value = true
        }
    }

    fun download(language: OfflineLanguage) {
        languagePacks.download(language, wifiOnly = wifiOnly.value)
    }

    fun delete(language: OfflineLanguage) {
        viewModelScope.launch {
            if (!languagePacks.delete(language)) _messageKey.value = UiTextKey.OfflinePackDeleteFailed
        }
    }

    fun setWifiOnly(enabled: Boolean) {
        wifiOnly.value = enabled
        languagePacks.setWifiOnly(enabled)
        viewModelScope.launch { preferences.saveOfflineWifiOnly(enabled) }
    }

    fun clearMessage() {
        _messageKey.value = null
    }

    private companion object {
        const val STOP_TIMEOUT_MS = 5_000L
    }
}
