package com.translator.TalknLearn.core

import android.Manifest
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import com.translator.TalknLearn.core.permissions.PermissionCopy
import com.translator.TalknLearn.core.permissions.PermissionExplainDialog
import com.translator.TalknLearn.core.permissions.PermissionStep
import com.translator.TalknLearn.core.permissions.openAppSettings
import com.translator.TalknLearn.core.permissions.rememberPermissionFlow
import com.translator.TalknLearn.model.ui.UiTextKey

/**
 * Asks for the camera after the user chose "Camera". A dialog explains why
 * first; the Android dialog opens from its button. If the camera is blocked,
 * the button opens the system Settings. Closing the dialog calls
 * [onPermissionDenied], so the caller stops asking.
 */
@Composable
fun RequestCameraPermission(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit,
) {
    val flow = rememberPermissionFlow(Manifest.permission.CAMERA)
    val t = rememberTranslator(LocalAppLanguageState.current)
    val context = LocalContext.current
    val granted by rememberUpdatedState(onPermissionGranted)
    val step = flow.step

    LaunchedEffect(step) {
        if (step == PermissionStep.Granted) granted()
    }

    if (step != PermissionStep.Granted) {
        val blocked = step == PermissionStep.OpenSettings
        PermissionExplainDialog(
            copy = PermissionCopy(t(UiTextKey.CameraPermissionTitle), t(UiTextKey.CameraPermissionMessage)),
            blocked = blocked,
            t = t,
            onAction = {
                if (blocked) {
                    openAppSettings(context)
                    onPermissionDenied()
                } else {
                    flow.request()
                }
            },
            onDismiss = onPermissionDenied,
        )
    }
}
