package com.translator.TalknLearn.core

import android.Manifest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.translator.TalknLearn.core.permissions.PermissionCopy
import com.translator.TalknLearn.core.permissions.PermissionExplainCard
import com.translator.TalknLearn.core.permissions.PermissionExplainDialog
import com.translator.TalknLearn.core.permissions.PermissionStep
import com.translator.TalknLearn.core.permissions.openAppSettings
import com.translator.TalknLearn.core.permissions.rememberPermissionFlow
import com.translator.TalknLearn.model.ui.UiTextKey

/**
 * Shows [onPermissionGranted] when the app may use the microphone. Before
 * that it explains why the microphone is needed; the Android dialog opens only
 * when the user taps the button (see [permissionStep]).
 */
@Composable
fun RecordAudioPermissionRequest(
    modifier: Modifier = Modifier,
    onPermissionGranted: @Composable () -> Unit,
) {
    val flow = rememberPermissionFlow(Manifest.permission.RECORD_AUDIO)
    val t = rememberTranslator(LocalAppLanguageState.current)
    val context = LocalContext.current

    when (val step = flow.step) {
        PermissionStep.Granted -> onPermissionGranted()
        PermissionStep.Explain, PermissionStep.OpenSettings -> {
            val blocked = step == PermissionStep.OpenSettings
            PermissionExplainCard(
                icon = Icons.Filled.Mic,
                copy = PermissionCopy(t(UiTextKey.MicPermissionTitle), t(UiTextKey.MicPermissionMessage)),
                blocked = blocked,
                t = t,
                onAction = { if (blocked) openAppSettings(context) else flow.request() },
                modifier = modifier,
            )
        }
    }
}

/**
 * Wraps [onGranted], a mic action inside a screen that also works without the
 * microphone (Translate: typing and the camera still work). The returned
 * function runs [onGranted] at once when the mic is allowed. Otherwise it
 * explains why in a dialog; the Android dialog opens from its button, and
 * [onGranted] runs as soon as the user allows it.
 */
@Composable
fun rememberMicrophonePermissionGate(onGranted: () -> Unit): () -> Unit {
    var explaining by rememberSaveable { mutableStateOf(false) }
    val currentOnGranted by rememberUpdatedState(onGranted)
    val flow = rememberPermissionFlow(Manifest.permission.RECORD_AUDIO) { granted ->
        if (granted && explaining) {
            explaining = false
            currentOnGranted()
        }
    }
    val t = rememberTranslator(LocalAppLanguageState.current)
    val context = LocalContext.current

    val step = flow.step
    if (explaining && step != PermissionStep.Granted) {
        val blocked = step == PermissionStep.OpenSettings
        PermissionExplainDialog(
            copy = PermissionCopy(t(UiTextKey.MicPermissionTitle), t(UiTextKey.MicPermissionMessage)),
            blocked = blocked,
            t = t,
            onAction = {
                if (blocked) {
                    openAppSettings(context)
                    explaining = false
                } else {
                    flow.request()
                }
            },
            onDismiss = { explaining = false },
        )
    }
    return { if (flow.step == PermissionStep.Granted) currentOnGranted() else explaining = true }
}
