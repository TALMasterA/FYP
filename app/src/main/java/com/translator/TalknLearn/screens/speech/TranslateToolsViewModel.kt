package com.translator.TalknLearn.screens.speech

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.security.sanitizeInput
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.data.settings.TranslatePreferencesStore
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.user.FirestoreFavoritesRepository
import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.UserSettings
import com.translator.TalknLearn.screens.home.recentTranslations
import com.translator.TalknLearn.screens.wordbank.validateCustomWordInput
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/** One finished translation that the user wants to keep. */
data class TranslationToSave(
    val sourceText: String,
    val targetText: String,
    val sourceLang: String,
    val targetLang: String,
)

/**
 * The Translate screen's extra tools: the saved language pair, the
 * "Translate after speaking" switch, the recent list, and the Save / Add to
 * my words actions.
 *
 * It is separate from [SpeechViewModel] so the speech and translation flow
 * stays as it is. Recent translations come from the shared history listener
 * (started by AppViewModel on login), so this adds no Firestore listener.
 * Saving reads Firestore only when the user taps a button.
 */
@HiltViewModel
class TranslateToolsViewModel @Inject constructor(
    private val authRepository: FirebaseAuthRepository,
    sharedHistoryDataSource: SharedHistoryDataSource,
    private val favoritesRepo: FirestoreFavoritesRepository,
    private val customWordsRepo: FirestoreCustomWordsRepository,
    private val preferencesStore: TranslatePreferencesStore,
) : ViewModel() {

    /** Newest translations for the signed-in user; empty for guests. */
    val recentTranslations: StateFlow<List<TranslationRecord>> =
        combine(authRepository.currentUserState, sharedHistoryDataSource.historyRecords) { auth, records ->
            if (auth is AuthState.LoggedIn) recentTranslations(records, TRANSLATE_RECENT_LIMIT) else emptyList()
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

    private val _savedLanguages = MutableStateFlow<TranslateLanguages?>(null)

    /** The pair saved on this device; null until loaded, or if none was saved. */
    val savedLanguages: StateFlow<TranslateLanguages?> = _savedLanguages.asStateFlow()

    private val _isLanguagesLoaded = MutableStateFlow(false)

    /** True once [savedLanguages] has been read, even if nothing was saved. */
    val isLanguagesLoaded: StateFlow<Boolean> = _isLanguagesLoaded.asStateFlow()

    private val _autoTranslate = MutableStateFlow(true)

    /** "Translate after speaking": on by default, so a mic result is translated without a second tap. */
    val autoTranslate: StateFlow<Boolean> = _autoTranslate.asStateFlow()

    private val _message = MutableStateFlow<StatusText?>(null)

    /** A short result message for the app snackbar. */
    val message: StateFlow<StatusText?> = _message.asStateFlow()

    private val _isSaving = MutableStateFlow(false)

    /** True while a Save or Add to my words request runs, so a second tap does nothing. */
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    init {
        viewModelScope.launch {
            _savedLanguages.value = preferencesStore.load()
            _isLanguagesLoaded.value = true
            preferencesStore.loadAutoTranslate()?.let { _autoTranslate.value = it }
        }
    }

    fun saveLanguages(languages: TranslateLanguages) {
        if (languages == _savedLanguages.value) return
        _savedLanguages.value = languages
        viewModelScope.launch { preferencesStore.save(languages) }
    }

    fun setAutoTranslate(enabled: Boolean) {
        if (enabled == _autoTranslate.value) return
        _autoTranslate.value = enabled
        viewModelScope.launch { preferencesStore.saveAutoTranslate(enabled) }
    }

    fun clearMessage() {
        _message.value = null
    }

    /** Shows a message that does not need the ViewModel's work, such as "Copied". */
    fun showMessage(key: UiTextKey) {
        _message.value = StatusText(key)
    }

    /** Saves the translation to Favorites, unless it is already there or the list is full. */
    fun saveFavorite(item: TranslationToSave) = runSave { uid ->
        when {
            favoritesRepo.findFavorite(uid, item.sourceText, item.targetText) != null ->
                StatusText(UiTextKey.TranslateAlreadyFavorite)

            favoritesRepo.getTotalFavoriteRecordCount(uid) >= UserSettings.MAX_FAVORITE_RECORDS ->
                StatusText(UiTextKey.TranslateFavoritesFull)

            else -> favoritesRepo.addFavorite(
                userId = uid,
                sourceText = item.sourceText,
                targetText = item.targetText,
                sourceLang = item.sourceLang,
                targetLang = item.targetLang,
            ).fold(
                onSuccess = { StatusText(UiTextKey.TranslateSavedFavorite) },
                onFailure = { StatusText(UiTextKey.HistoryErrorAddFavoriteFailed) },
            )
        }
    }

    /**
     * Adds the translation to the user's own word bank. It uses the same
     * clean-up, length rules and duplicate check as the Custom words screen.
     */
    fun addToMyWords(item: TranslationToSave) = runSave { uid ->
        val original = sanitizeInput(item.sourceText)
        val translated = sanitizeInput(item.targetText)
        validateCustomWordInput(original, translated, pronunciation = "", example = "")
            ?: if (customWordsRepo.wordExists(uid, original, item.sourceLang, item.targetLang)) {
                StatusText(UiTextKey.CustomWordsMsgDuplicate)
            } else {
                customWordsRepo.addCustomWord(
                    userId = uid,
                    originalWord = original,
                    translatedWord = translated,
                    sourceLang = item.sourceLang,
                    targetLang = item.targetLang,
                ).fold(
                    onSuccess = { StatusText(UiTextKey.TranslateAddedToWords) },
                    onFailure = { StatusText(UiTextKey.CustomWordsMsgAddFailed) },
                )
            }
    }

    private fun runSave(block: suspend (uid: String) -> StatusText) {
        val uid = authRepository.currentUser?.uid ?: return
        if (_isSaving.value) return
        _isSaving.value = true
        viewModelScope.launch {
            try {
                _message.value = block(uid)
            } finally {
                _isSaving.value = false
            }
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}
