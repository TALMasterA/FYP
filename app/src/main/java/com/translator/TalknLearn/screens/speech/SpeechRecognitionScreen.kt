package com.translator.TalknLearn.screens.speech

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.UiConstants
import com.translator.TalknLearn.core.rememberConnectivityState
import com.translator.TalknLearn.core.rememberHapticFeedback
import com.translator.TalknLearn.core.rememberMicrophonePermissionGate
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.data.azure.AzureLanguageConfig
import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.screens.friends.SendToFriendHost
import com.translator.TalknLearn.screens.friends.SendToFriendViewModel
import com.translator.TalknLearn.screens.speech.photo.PhotoPhase
import com.translator.TalknLearn.screens.speech.photo.PhotoTranslateHost
import com.translator.TalknLearn.screens.speech.photo.PhotoTranslateViewModel
import com.translator.TalknLearn.screens.speech.photo.photoActions
import com.translator.TalknLearn.screens.speech.photo.photoBlockActions
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.theme.AppSpacing
import kotlinx.coroutines.delay

/** Target used when nothing is saved and the supported list is too short. */
private const val FALLBACK_TARGET_LANGUAGE = "zh-HK"

@Composable
fun SpeechRecognitionScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    onOpenConversation: (() -> Unit)? = null,
    onOpenOfflineLanguages: () -> Unit = {},
) {
    val viewModel: SpeechViewModel = hiltViewModel()
    val tools: TranslateToolsViewModel = hiltViewModel()
    val sender: SendToFriendViewModel = hiltViewModel()

    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    val haptic = rememberHapticFeedback()
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    val supportedLanguages = remember { AzureLanguageConfig.loadSupportedLanguages(context) }
    val sourceLanguageOptions = remember(supportedLanguages) { listOf(AUTO_DETECT_LANGUAGE) + supportedLanguages }
    val defaultLanguages = remember(supportedLanguages) {
        TranslateLanguages(AUTO_DETECT_LANGUAGE, supportedLanguages.getOrNull(1) ?: FALLBACK_TARGET_LANGUAGE)
    }
    val languages = rememberTranslateLanguageSelection(tools, supportedLanguages, defaultLanguages)
    val sourceLanguageNameFor: (String) -> String = { code ->
        if (code == AUTO_DETECT_LANGUAGE) t(UiTextKey.LanguageDetectAuto) else uiLanguageNameFor(code)
    }

    val authState by viewModel.authState.collectAsStateWithLifecycle()
    val recent by tools.recentTranslations.collectAsStateWithLifecycle()
    val isSaving by tools.isSaving.collectAsStateWithLifecycle()
    val toolsMessage by tools.message.collectAsStateWithLifecycle()
    val autoTranslate by tools.autoTranslate.collectAsStateWithLifecycle()
    AppSnackbarEffect(message = toolsMessage?.resolve(t), onShown = tools::clearMessage)
    SendToFriendHost(viewModel = sender, t = t)

    val capture = remember { ImageCaptureState() }
    val image = ImageFlow(capture, authState is AuthState.LoggedIn, rememberConnectivityState().value, languages)
    if (imageFlowShown(image, viewModel, t, onOpenOfflineLanguages)) return // the camera or the photo fills the screen

    var showInfoDialog by remember { mutableStateOf(false) }
    if (showInfoDialog) SpeechInfoDialog(t = t, onDismiss = { showInfoDialog = false })

    val bodyState = TranslateBodyState(
        sourceLanguage = languages.source,
        targetLanguage = languages.target,
        sourceOptions = sourceLanguageOptions,
        targetOptions = supportedLanguages,
        sourceText = viewModel.recognizedText,
        translatedText = viewModel.translatedText,
        recognizePhase = viewModel.recognizePhase,
        isTtsRunning = viewModel.isTtsRunning,
        isLoggedIn = authState is AuthState.LoggedIn,
        canSave = languages.knownSource != null && !isSaving,
        autoTranslate = autoTranslate,
        recent = recent,
        isOnline = image.isOnline,
        isOnDeviceResult = viewModel.isOnDeviceResult,
        needsOfflinePacks = viewModel.needsOfflinePacks,
    )
    val platform = TranslatePlatform(
        click = haptic::click,
        copy = { clipboardManager.setText(AnnotatedString(it)) },
        share = { source, target -> shareTranslation(context, source, target) },
    )
    val baseActions =
        translateBodyActions(viewModel, tools, languages, supportedLanguages, capture, platform, sender::start)
    val onMic = rememberMicrophonePermissionGate(onGranted = baseActions.onMic)
    val actions = baseActions.copy(onMic = onMic, onOpenOfflineLanguages = onOpenOfflineLanguages)

    SpeechScreenScaffold(
        t = t,
        onBack = onBack,
        onRefresh = {
            languages.detected = null
            viewModel.refreshQuickTranslateState()
        },
        onInfo = { showInfoDialog = true },
        onOpenConversation = onOpenConversation,
        isOnline = bodyState.isOnline,
        statusLines = listOfNotNull(capture.errorMessage, viewModel.statusMessage?.resolve(t)) +
            viewModel.ttsStatus?.resolve(t).orEmpty(),
    ) {
        TranslateBody(
            state = bodyState,
            sourceNameFor = sourceLanguageNameFor,
            targetNameFor = uiLanguageNameFor,
            t = t,
            actions = actions,
            modifier = Modifier.weight(1f),
        )
    }
}

/** The Translate screen frame: top bar, body, conversation link and status lines. */
@OptIn(ExperimentalMaterial3Api::class)
@Suppress("LongParameterList") // a stateless frame: every slot and callback is a parameter
@Composable
private fun SpeechScreenScaffold(
    t: (UiTextKey) -> String,
    onBack: () -> Unit,
    onRefresh: () -> Unit,
    onInfo: () -> Unit,
    onOpenConversation: (() -> Unit)?,
    isOnline: Boolean,
    statusLines: List<String>,
    body: @Composable ColumnScope.() -> Unit,
) {
    StandardScreenScaffold(
        title = t(UiTextKey.SpeechTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        hasBottomNav = true,
        actions = {
            IconButton(onClick = onRefresh) {
                Icon(Icons.Filled.Refresh, contentDescription = t(UiTextKey.A11yRefreshAutoDetect))
            }
            IconButton(onClick = onInfo) {
                Icon(Icons.Filled.Info, contentDescription = t(UiTextKey.A11yInstructions))
            }
        },
    ) { innerPadding ->
        // No screen-wide mic gate: typing and the camera work without the
        // microphone. The mic button asks for it (rememberMicrophonePermissionGate).
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            body()

            if (onOpenConversation != null) {
                // Live conversation is speech, so it needs internet (plan §2.1).
                OutlinedButton(onClick = onOpenConversation, enabled = isOnline, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        if (isOnline) {
                            t(UiTextKey.SpeechSwitchToConversation)
                        } else {
                            "${t(UiTextKey.SpeechSwitchToConversation)} (${t(UiTextKey.OfflineNeedsInternet)})"
                        }
                    )
                }
            }

            BottomStatusText(statusLines = statusLines)
        }
    }
}

/** Everything the Translate body shows. Built by the screen; fixed in screenshot tests. */
data class TranslateBodyState(
    val sourceLanguage: String,
    val targetLanguage: String,
    val sourceOptions: List<String>,
    val targetOptions: List<String>,
    val sourceText: String = "",
    val translatedText: String = "",
    val recognizePhase: RecognizePhase = RecognizePhase.Idle,
    val isTtsRunning: Boolean = false,
    val isLoggedIn: Boolean = false,
    val canSave: Boolean = false,
    val autoTranslate: Boolean = true,
    val recent: List<TranslationRecord> = emptyList(),
    /** False offline: speech and listening are off, typed text is translated on the phone. */
    val isOnline: Boolean = true,
    val isOnDeviceResult: Boolean = false,
    val needsOfflinePacks: Boolean = false,
)

/** The Translate body's callbacks. */
data class TranslateBodyActions(
    val onSourceLanguage: (String) -> Unit = {},
    val onTargetLanguage: (String) -> Unit = {},
    val onSwap: () -> Unit = {},
    val onMic: () -> Unit = {},
    val onCamera: () -> Unit = {},
    val onAutoTranslateChange: (Boolean) -> Unit = {},
    val onSourceTextChange: (String) -> Unit = {},
    val onCopySource: () -> Unit = {},
    val onSpeakSource: () -> Unit = {},
    val onTranslate: () -> Unit = {},
    val result: TranslationResultActions = TranslationResultActions(),
    val onOpenRecent: (TranslationRecord) -> Unit = {},
    val onOpenOfflineLanguages: () -> Unit = {},
)

/**
 * The scrollable part of the Translate screen: languages, input, the
 * Translate button, then the result card, or the recent list while there
 * is no result.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun TranslateBody(
    state: TranslateBodyState,
    sourceNameFor: (String) -> String,
    targetNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    actions: TranslateBodyActions,
    modifier: Modifier = Modifier,
) {
    val bringIntoViewRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(state.translatedText) {
        if (state.translatedText.isNotBlank()) {
            delay(UiConstants.SPEECH_LISTENING_DEBOUNCE_MS.toLong()) // let the card lay out first
            bringIntoViewRequester.bringIntoView()
        }
    }

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        LanguageBar(
            state = state,
            sourceNameFor = sourceNameFor,
            targetNameFor = targetNameFor,
            t = t,
            actions = actions,
        )

        CaptureButtons(
            recognizePhase = state.recognizePhase,
            isOnline = state.isOnline,
            t = t,
            onMic = actions.onMic,
            onCamera = actions.onCamera,
        )
        AutoTranslateSwitch(
            checked = state.autoTranslate,
            label = t(UiTextKey.TranslateAutoTranslate),
            onCheckedChange = actions.onAutoTranslateChange,
        )

        SourceTextEditor(
            value = state.sourceText,
            onValueChange = actions.onSourceTextChange,
            t = t,
            isTtsRunning = state.isTtsRunning,
            onCopy = actions.onCopySource,
            onSpeak = actions.onSpeakSource,
            isOnline = state.isOnline,
        )

        Button(
            onClick = actions.onTranslate,
            enabled = state.isLoggedIn && state.sourceText.isNotBlank(),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(t(UiTextKey.TranslateButton))
        }

        if (state.needsOfflinePacks) {
            OfflinePacksHint(t = t, onOpenOfflineLanguages = actions.onOpenOfflineLanguages)
        }

        if (state.translatedText.isNotBlank()) {
            TranslationResultCard(
                text = state.translatedText,
                t = t,
                isTtsRunning = state.isTtsRunning,
                canSave = state.canSave,
                actions = actions.result,
                modifier = Modifier.bringIntoViewRequester(bringIntoViewRequester),
                isOnline = state.isOnline,
                isOnDevice = state.isOnDeviceResult,
            )
        } else if (state.recent.isNotEmpty()) {
            RecentTranslationsSection(records = state.recent, t = t, onOpen = actions.onOpenRecent)
        }
    }
}

/** Microphone and camera, side by side. The mic shows a "live" label while listening. */
@Composable
private fun CaptureButtons(
    recognizePhase: RecognizePhase,
    isOnline: Boolean,
    t: (UiTextKey) -> String,
    onMic: () -> Unit,
    onCamera: () -> Unit,
) {
    val isRecognizing = recognizePhase != RecognizePhase.Idle
    val isListening = recognizePhase == RecognizePhase.Listening
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        // Speech needs internet (Azure); offline the button says so instead of failing later.
        Button(
            onClick = onMic,
            enabled = !isRecognizing && isOnline,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = 14.dp),
            // Azure's one-shot recognition has no stop call, so the button is
            // disabled while listening. The disabled colours show a clear "live"
            // state instead of a grey button.
            colors = if (isListening) {
                ButtonDefaults.buttonColors(
                    disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
                    disabledContentColor = MaterialTheme.colorScheme.onErrorContainer,
                )
            } else {
                ButtonDefaults.buttonColors()
            },
        ) {
            Icon(
                imageVector = if (isOnline) Icons.Filled.Mic else Icons.Filled.MicOff,
                contentDescription = if (isListening) null else t(UiTextKey.AzureRecognizeButton),
            )
            if (isListening) {
                Spacer(modifier = Modifier.width(AppSpacing.small))
                Text(text = t(UiTextKey.SpeechListeningLabel))
            } else if (!isOnline) {
                Spacer(modifier = Modifier.width(AppSpacing.small))
                Text(text = t(UiTextKey.OfflineNeedsInternet))
            }
        }

        OutlinedButton(
            onClick = onCamera,
            enabled = !isRecognizing,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = 14.dp),
        ) {
            Icon(imageVector = Icons.Filled.CameraAlt, contentDescription = t(UiTextKey.ImageRecognitionButton))
        }
    }
}

@Composable
private fun SpeechInfoDialog(t: (UiTextKey) -> String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.SpeechTitle)) },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 300.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Text(t(UiTextKey.SpeechInstructions))
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionConfirm)) }
        },
    )
}

/** Opens the Android share sheet with the original and the translation. */
private fun shareTranslation(context: Context, source: String, target: String) {
    val send = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, translationShareText(source, target))
    }
    context.startActivity(Intent.createChooser(send, null))
}

/** What the image steps need to know about the Translate screen. */
private class ImageFlow(
    val capture: ImageCaptureState,
    val isLoggedIn: Boolean,
    val isOnline: Boolean,
    val languages: TranslateLanguageSelection,
)

/**
 * The camera and gallery steps, then the Photo translation screen (Round 2)
 * for signed-in users; guests keep the old way, where the text goes to the
 * box. Returns true while the camera or the photo fills the screen.
 */
@Composable
private fun imageFlowShown(
    flow: ImageFlow,
    viewModel: SpeechViewModel,
    t: (UiTextKey) -> String,
    onOpenOfflineLanguages: () -> Unit,
): Boolean {
    val photo: PhotoTranslateViewModel = hiltViewModel()
    ImageCaptureHost(state = flow.capture, t = t) { uri ->
        if (flow.isLoggedIn) {
            photo.start(uri, flow.languages.source, flow.languages.target)
        } else {
            viewModel.recognizeTextFromImage(uri, flow.languages.source)
        }
    }
    if (flow.capture.showCamera) return true
    val state by photo.state.collectAsStateWithLifecycle()
    if (!state.isOpen) return false
    val clipboardManager = LocalClipboardManager.current
    PhotoTranslateHost(
        state = state,
        viewModel = photo,
        t = t,
        isOnline = flow.isOnline,
        actions = photoActions(photo, onOpenOfflineLanguages) { text -> viewModel.updateSourceText(text) },
        blockActions = photoBlockActions(
            photo,
            copy = { clipboardManager.setText(AnnotatedString(it)) },
            listen = { viewModel.speakText(flow.languages.target, it.translated) },
        ) { block ->
            val onDevice = (state.phase as? PhotoPhase.Ready)?.result?.onDevice == true
            viewModel.showTranslation(block.original, block.translated, onDevice)
        },
    )
    return true
}
