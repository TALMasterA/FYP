package com.translator.TalknLearn.core

import android.Manifest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.translator.TalknLearn.core.permissions.PermissionCopy
import com.translator.TalknLearn.core.permissions.PermissionExplainCard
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
