package com.translator.TalknLearn.screens.speech

import android.net.Uri
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.RequestCameraPermission
import com.translator.TalknLearn.core.UiConstants
import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import kotlinx.coroutines.delay

/** Maximum number of candidate languages for auto-detection (Azure SDK limit). */
private const val MAX_AUTO_DETECT_LANGUAGES = 4

/** Languages Azure may hear when the source is "auto" (the target is left out). */
private val COMMON_SPOKEN_LANGUAGES = listOf("en-US", "zh-CN", "ja-JP", "ko-KR")

/**
 * The Translate screen's language choice: the selected pair and the language
 * Azure detected while the source is "auto". The rules live here, not in the
 * screen, so they can be unit-tested without Compose.
 */
@Stable
internal class TranslateLanguageSelection(
    sourceState: MutableState<String>,
    targetState: MutableState<String>,
    detectedState: MutableState<String?> = mutableStateOf(null),
    editedState: MutableState<Boolean> = mutableStateOf(false),
) {
    private var edited by editedState

    var source by sourceState
        private set
    var target by targetState
        private set

    /** The language Azure detected for the current text, when the source is "auto". */
    var detected by detectedState

    /** The real source language, or null while it is still unknown ("auto"). */
    val knownSource: String? get() = knownSourceLanguage(source, detected)

    /** Azure takes at most 4 candidates; the target is left out, since the user speaks the other language. */
    val autoDetectCandidates: List<String>
        get() = COMMON_SPOKEN_LANGUAGES.filter { it != target }.take(MAX_AUTO_DETECT_LANGUAGES)

    fun selectSource(code: String) {
        edited = true
        source = code
        if (code != AUTO_DETECT_LANGUAGE) detected = null
    }

    fun selectTarget(code: String) {
        edited = true
        target = code
    }

    fun restore(languages: TranslateLanguages) {
        if (edited) return
        source = languages.source
        target = languages.target
    }

    /** Swaps the pair. Returns false (and changes nothing) while the source is "auto". */
    fun swap(): Boolean {
        if (source == AUTO_DETECT_LANGUAGE) return false
        edited = true
        detected = null
        val previousSource = source
        source = target
        target = previousSource
        return true
    }

    /** A typed edit: a language detected for the old text no longer applies. */
    fun onSourceTextEdited() {
        if (source == AUTO_DETECT_LANGUAGE) detected = null
    }

    /** Shows a recent item again with its own languages, if they are still supported. */
    fun openRecent(record: TranslationRecord, supported: List<String>) {
        if (record.sourceLang in supported) selectSource(record.sourceLang)
        if (record.targetLang in supported) selectTarget(record.targetLang)
        detected = record.sourceLang.takeIf { it.isNotBlank() }
    }
}

/**
 * Remembers the language choice across rotation, restores the pair saved on
 * this device once it is loaded, then saves every change.
 */
@Composable
internal fun rememberTranslateLanguageSelection(
    tools: TranslateToolsViewModel,
    supported: List<String>,
    defaults: TranslateLanguages,
): TranslateLanguageSelection {
    val source = rememberSaveable { mutableStateOf(defaults.source) }
    val target = rememberSaveable { mutableStateOf(defaults.target) }
    val detected = remember { mutableStateOf<String?>(null) }
    var restored by rememberSaveable { mutableStateOf(false) }
    val edited = rememberSaveable { mutableStateOf(false) }
    val selection = remember { TranslateLanguageSelection(source, target, detected, edited) }

    val isLoaded by tools.isLanguagesLoaded.collectAsStateWithLifecycle()
    LaunchedEffect(isLoaded) {
        if (isLoaded && !restored) {
            selection.restore(resolveTranslateLanguages(tools.savedLanguages.value, supported, defaults))
            restored = true
        }
    }
    LaunchedEffect(selection.source, selection.target, restored) {
        if (restored) tools.saveLanguages(TranslateLanguages(selection.source, selection.target))
    }
    return selection
}

/** Which image-capture step is showing: the source dialog, the permission request or the camera. */
@Stable
internal class ImageCaptureState {
    var showSourceDialog by mutableStateOf(false)
    var showCamera by mutableStateOf(false)
    var requestPermission by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
}

/**
 * Shows the image-capture steps for [state] and passes the chosen image to
 * [onImage]. While [ImageCaptureState.showCamera] is true the camera fills
 * the screen, so the caller should show nothing else.
 */
@Composable
internal fun ImageCaptureHost(
    state: ImageCaptureState,
    t: (UiTextKey) -> String,
    onImage: (Uri) -> Unit,
) {
    val launchImagePicker = rememberImagePickerLauncher { uri -> uri?.let(onImage) }

    if (state.requestPermission) {
        RequestCameraPermission(
            onPermissionGranted = {
                state.requestPermission = false
                state.showCamera = true
            },
            onPermissionDenied = { state.requestPermission = false },
        )
    }

    if (state.showSourceDialog) {
        ImageSourceDialog(
            onCamera = { state.requestPermission = true },
            onGallery = { launchImagePicker() },
            onDismiss = { state.showSourceDialog = false },
            accuracyWarning = t(UiTextKey.ImageRecognitionAccuracyWarning),
            languageHint = t(UiTextKey.CameraLanguageHint),
            title = t(UiTextKey.ImageSourceTitle),
            cameraLabel = t(UiTextKey.ImageSourceCamera),
            galleryLabel = t(UiTextKey.ImageSourceGallery),
            cancelLabel = t(UiTextKey.ImageSourceCancel),
        )
    }

    if (state.showCamera) {
        CameraCaptureScreen(
            onImageCaptured = { uri ->
                state.showCamera = false
                onImage(uri)
            },
            onError = { error ->
                state.showCamera = false
                // The camera's own message is technical English, so log it and show a localized one.
                Log.w("TranslateCamera", "Camera capture failed", error)
                state.errorMessage = t(UiTextKey.ErrOcrFailed)
            },
            onCancel = { state.showCamera = false },
            captureContentDesc = t(UiTextKey.CameraCaptureContentDesc),
            cancelLabel = t(UiTextKey.ImageSourceCancel),
        )
    }

    LaunchedEffect(state.errorMessage) {
        if (state.errorMessage != null) {
            delay(UiConstants.ERROR_AUTO_DISMISS_MS)
            state.errorMessage = null
        }
    }
}

/** The Android pieces the Translate actions need, so the action builder stays a plain function. */
internal class TranslatePlatform(
    val click: () -> Unit,
    val copy: (String) -> Unit,
    val share: (source: String, target: String) -> Unit,
)

/** Wires the Translate body's buttons to the two ViewModels and the language choice. */
internal fun translateBodyActions(
    viewModel: SpeechViewModel,
    tools: TranslateToolsViewModel,
    languages: TranslateLanguageSelection,
    supported: List<String>,
    capture: ImageCaptureState,
    platform: TranslatePlatform,
    sendToFriend: (TranslationToSave) -> Unit,
): TranslateBodyActions {
    val onDetected: (String) -> Unit = { languages.detected = it }
    fun currentTranslation() = languages.knownSource?.let {
        TranslationToSave(viewModel.recognizedText, viewModel.translatedText, it, languages.target)
    }
    fun copy(text: String) {
        platform.copy(text)
        tools.showMessage(UiTextKey.TranslateCopied)
    }
    return TranslateBodyActions(
        onSourceLanguage = languages::selectSource,
        onTargetLanguage = languages::selectTarget,
        onSwap = { if (languages.swap()) viewModel.swapTexts() },
        onMic = {
            platform.click()
            val source = languages.source
            val translateAfter: ((String) -> Unit)? =
                if (tools.autoTranslate.value && viewModel.authState.value is AuthState.LoggedIn) {
                    { recognizedLanguage -> viewModel.translate(recognizedLanguage, languages.target) }
                } else {
                    null
                }
            if (source == AUTO_DETECT_LANGUAGE) {
                viewModel.recognizeWithAutoDetect(languages.autoDetectCandidates, onDetected, translateAfter)
            } else {
                viewModel.recognize(source, translateAfter?.let { translate -> { translate(source) } })
            }
        },
        onCamera = { capture.showSourceDialog = true },
        onAutoTranslateChange = tools::setAutoTranslate,
        onSourceTextChange = { newText ->
            languages.onSourceTextEdited()
            viewModel.updateSourceText(newText)
        },
        onCopySource = { copy(viewModel.recognizedText) },
        onSpeakSource = { viewModel.speakOriginal(languages.detected ?: languages.source, onDetected) },
        onTranslate = {
            platform.click()
            viewModel.translate(languages.source, languages.target, onDetected)
        },
        result = TranslationResultActions(
            onCopy = { copy(viewModel.translatedText) },
            onSpeak = { viewModel.speakTranslation(languages.target) },
            onShare = { platform.share(viewModel.recognizedText, viewModel.translatedText) },
            onSaveFavorite = { currentTranslation()?.let(tools::saveFavorite) },
            onAddToWords = { currentTranslation()?.let(tools::addToMyWords) },
            onSendToFriend = { currentTranslation()?.let(sendToFriend) },
        ),
        onOpenRecent = { record ->
            languages.openRecent(record, supported)
            viewModel.showTranslation(
                record.sourceText,
                record.targetText,
                onDevice = record.engine == TranslationRecord.ENGINE_ON_DEVICE,
            )
        },
    )
}
