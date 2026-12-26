package com.translator.TalknLearn.screens.speech.photo

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.AppLogger
import com.translator.TalknLearn.data.azure.LanguageDisplayNames
import com.translator.TalknLearn.data.history.FirestoreHistoryRepository
import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.UiTextKey
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

/** What the Photo translation screen shows. */
sealed interface PhotoPhase {
    /** No photo: the screen is closed and Translate shows as normal. */
    data object Closed : PhotoPhase

    data class Working(val step: PhotoStep) : PhotoPhase

    data class Ready(val result: PhotoResult) : PhotoPhase

    /** [allText] is the text that was read, if any, for "Use all text in Translate". */
    data class Failed(val key: UiTextKey, val allText: String?) : PhotoPhase
}

data class PhotoTranslateUiState(
    val phase: PhotoPhase = PhotoPhase.Closed,
    val showOriginal: Boolean = false,
    val showTextList: Boolean = false,
    val selectedBlockId: Int? = null,
    val savedBlockIds: Set<Int> = emptySet(),
    val messageKey: UiTextKey? = null,
) {
    val isOpen: Boolean get() = phase !is PhotoPhase.Closed

    val selectedBlock: PhotoBlock?
        get() = (phase as? PhotoPhase.Ready)?.result?.blocks?.firstOrNull { it.id == selectedBlockId }
}

/**
 * The Photo translation screen (Round 2, plan §3). It has its own ViewModel
 * because SpeechViewModel is already large. A block goes to history only when
 * the user taps "Save to history" (plan §7, decision 7).
 */
@HiltViewModel
class PhotoTranslateViewModel @Inject constructor(
    private val pipeline: PhotoTranslationPipeline,
    private val translation: TranslationRepository,
    private val authRepo: FirebaseAuthRepository,
    private val historyRepo: FirestoreHistoryRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PhotoTranslateUiState())
    val state: StateFlow<PhotoTranslateUiState> = _state.asStateFlow()

    private var job: Job? = null
    private var lastRequest: Request? = null

    private data class Request(val uri: Uri, val from: String, val to: String)

    /** Opens the screen and translates the photo at [uri] from [from] to [to]. */
    fun start(uri: Uri, from: String, to: String) {
        lastRequest = Request(uri, from, to)
        run(Request(uri, from, to))
    }

    fun retry() {
        lastRequest?.let(::run)
    }

    private fun run(request: Request) {
        job?.cancel()
        _state.value = PhotoTranslateUiState(phase = PhotoPhase.Working(PhotoStep.Reading))
        job = viewModelScope.launch {
            // Issue #181: cancel only takes effect at a suspension point, so a run that
            // was closed or replaced checks before each write and drops its result.
            val outcome = pipeline.run(request.uri, request.from, request.to) { step ->
                if (isActive) _state.update { it.copy(phase = PhotoPhase.Working(step)) }
            }
            if (!isActive) return@launch
            _state.update {
                it.copy(
                    phase = when (outcome) {
                        is PhotoOutcome.Done -> PhotoPhase.Ready(outcome.result)
                        is PhotoOutcome.Failed -> PhotoPhase.Failed(outcome.key, outcome.allText)
                    },
                )
            }
        }
    }

    /** Closes the screen. The bitmaps are dropped with the state. */
    fun close() {
        job?.cancel()
        job = null
        lastRequest = null
        _state.value = PhotoTranslateUiState()
    }

    fun toggleOriginal() = _state.update { it.copy(showOriginal = !it.showOriginal) }

    fun setShowTextList(show: Boolean) = _state.update { it.copy(showTextList = show) }

    fun selectBlock(id: Int?) = _state.update { it.copy(selectedBlockId = id) }

    fun clearMessage() = _state.update { it.copy(messageKey = null) }

    /** Saves one block to history, as the user asked (never automatically). */
    @Suppress("TooGenericExceptionCaught") // Firestore fails with several exception types
    fun saveBlock(id: Int) {
        val result = (_state.value.phase as? PhotoPhase.Ready)?.result ?: return
        val block = result.blocks.firstOrNull { it.id == id } ?: return
        // Firestore rules need a non-empty translation.
        if (block.translated.isBlank()) return message(UiTextKey.PhotoSaveFailed)
        val uid = authRepo.currentUser?.uid ?: return message(UiTextKey.SpeechStatusLoginRequired)
        viewModelScope.launch {
            val sourceLang = sourceLanguageFor(block, result.sourceLanguage)
                ?: return@launch message(UiTextKey.PhotoSaveNeedsLanguage)
            val record = TranslationRecord(
                id = UUID.randomUUID().toString(),
                userId = uid,
                sourceText = block.original.take(MAX_HISTORY_TEXT),
                targetText = block.translated.take(MAX_HISTORY_TEXT),
                sourceLang = sourceLang,
                targetLang = result.targetLanguage,
                mode = HISTORY_MODE,
                engine = TranslationRecord.ENGINE_ON_DEVICE.takeIf { result.onDevice },
            )
            try {
                historyRepo.save(record)
                _state.update {
                    it.copy(savedBlockIds = it.savedBlockIds + id, messageKey = UiTextKey.PhotoSavedToHistory)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                AppLogger.w(TAG, "Saving a photo block to history failed", e)
                message(UiTextKey.PhotoSaveFailed)
            }
        }
    }

    /**
     * History needs a real language code. With "Detect language" the block's
     * language is detected (Azure online, a script guess offline).
     */
    private suspend fun sourceLanguageFor(block: PhotoBlock, chosen: String): String? {
        val code = if (chosen.isBlank() || chosen.equals(AUTO, ignoreCase = true)) {
            translation.detectLanguage(block.original)
                ?.language
                ?.let(LanguageDisplayNames::mapDetectedToSupportedCode)
        } else {
            chosen
        }
        return code?.takeIf { it.matches(HISTORY_LANGUAGE_PATTERN) }
    }

    private fun message(key: UiTextKey) = _state.update { it.copy(messageKey = key) }

    private companion object {
        const val TAG = "PhotoTranslate"
        const val AUTO = "auto"
        const val HISTORY_MODE = "discrete"

        /** Firestore rules allow up to 5,000 characters per text. */
        const val MAX_HISTORY_TEXT = 5000

        /** The language codes Firestore rules accept for history ("en", "zh-HK"). */
        val HISTORY_LANGUAGE_PATTERN = Regex("^[a-z]{2}(-[A-Z]{2})?$")
    }
}
