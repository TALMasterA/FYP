package com.translator.TalknLearn.core.permissions

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionState
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.accompanist.permissions.shouldShowRationale
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Where the user is in giving one runtime permission. */
internal enum class PermissionStep {
    Granted,

    /** Show why the app needs it, with a button that opens the Android dialog. */
    Explain,

    /** Android will not show its dialog again, so the user must allow it in the system Settings. */
    OpenSettings,
}

/**
 * The rule behind every permission screen: explain first, then ask.
 *
 * After the user was asked in this session, a denied permission with no
 * rationale means Android blocks the dialog ("Don't allow" twice, or "Don't
 * ask again"), so the only way left is the system Settings page.
 */
internal fun permissionStep(granted: Boolean, shouldShowRationale: Boolean, askedBefore: Boolean): PermissionStep =
    when {
        granted -> PermissionStep.Granted
        askedBefore && !shouldShowRationale -> PermissionStep.OpenSettings
        else -> PermissionStep.Explain
    }

/** One runtime permission: its current [step], and [request] to open the Android dialog. */
@OptIn(ExperimentalPermissionsApi::class)
@Stable
internal class PermissionFlow(
    private val state: PermissionState,
    private val asked: MutableState<Boolean>,
) {
    val step: PermissionStep
        get() = permissionStep(state.status.isGranted, state.status.shouldShowRationale, asked.value)

    fun request() = state.launchPermissionRequest()
}

/** Remembers a [PermissionFlow] for [permission]. [onResult] gets the answer from the Android dialog. */
@OptIn(ExperimentalPermissionsApi::class)
@Composable
internal fun rememberPermissionFlow(permission: String, onResult: (Boolean) -> Unit = {}): PermissionFlow {
    val asked = rememberSaveable(permission) { mutableStateOf(false) }
    val currentOnResult by rememberUpdatedState(onResult)
    val state = rememberPermissionState(permission) { granted ->
        asked.value = true
        currentOnResult(granted)
    }
    return remember(state, asked) { PermissionFlow(state, asked) }
}

/** Opens this app's page in the system Settings, where the user can allow a blocked permission. */
internal fun openAppSettings(context: Context) {
    val appUri = Uri.fromParts("package", context.packageName, null)
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, appUri)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}

/** What a permission explanation says. */
internal data class PermissionCopy(val title: String, val message: String)

/**
 * A full-area explanation shown in place of a screen that needs a permission.
 * When [blocked] the button opens the system Settings instead of the dialog.
 */
@Composable
internal fun PermissionExplainCard(
    icon: ImageVector,
    copy: PermissionCopy,
    blocked: Boolean,
    t: (UiTextKey) -> String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(AppSpacing.xxLarge),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
        ) {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier
                        .padding(AppSpacing.large)
                        .size(ICON_SIZE),
                )
            }
            Text(
                text = copy.title,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.semantics { heading() },
            )
            Text(
                text = permissionMessage(copy.message, blocked, t),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Button(onClick = onAction, modifier = Modifier.fillMaxWidth()) {
                Text(permissionActionLabel(blocked, t))
            }
        }
    }
}

/** The same explanation as a dialog, for a permission asked from inside a screen. */
@Composable
internal fun PermissionExplainDialog(
    copy: PermissionCopy,
    blocked: Boolean,
    t: (UiTextKey) -> String,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
    dismissLabel: String = t(UiTextKey.ActionCancel),
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(copy.title) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(permissionMessage(copy.message, blocked, t))
            }
        },
        confirmButton = { Button(onClick = onAction) { Text(permissionActionLabel(blocked, t)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(dismissLabel) } },
    )
}

private fun permissionMessage(message: String, blocked: Boolean, t: (UiTextKey) -> String): String =
    if (blocked) "$message\n\n${t(UiTextKey.PermissionBlockedMessage)}" else message

private fun permissionActionLabel(blocked: Boolean, t: (UiTextKey) -> String): String =
    if (blocked) t(UiTextKey.PermissionOpenSettings) else t(UiTextKey.CameraPermissionGrant)

private val ICON_SIZE = AppSizes.minTouchTarget
