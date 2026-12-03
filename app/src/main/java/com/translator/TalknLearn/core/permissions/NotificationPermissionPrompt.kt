package com.translator.TalknLearn.core.permissions

import android.Manifest
import android.content.Context
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey

private const val PERMISSION_PREFS = "permission_prefs"
private const val KEY_NOTIFICATION_PROMPT_DONE = "notification_prompt_done"

/**
 * True when the app should explain notifications and offer to turn them on.
 * Android 13+ needs the permission; older versions allow notifications by default.
 * The offer is made once: after "Not now" or any answer to the Android dialog,
 * the user can still turn notifications on in the phone's settings.
 */
internal fun shouldOfferNotificationPermission(
    sdkInt: Int,
    loggedIn: Boolean,
    step: PermissionStep,
    answeredBefore: Boolean,
): Boolean = sdkInt >= Build.VERSION_CODES.TIRAMISU && loggedIn && step == PermissionStep.Explain && !answeredBefore

/**
 * After sign-in, explains why the app sends notifications (friend messages,
 * requests and shared items) before Android asks. Call it once, near the root.
 */
@Composable
fun NotificationPermissionPrompt(loggedIn: Boolean, appLanguageState: AppLanguageState) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences(PERMISSION_PREFS, Context.MODE_PRIVATE) }
    var answered by remember { mutableStateOf(prefs.getBoolean(KEY_NOTIFICATION_PROMPT_DONE, false)) }
    val markAnswered = {
        answered = true
        prefs.edit().putBoolean(KEY_NOTIFICATION_PROMPT_DONE, true).apply()
    }
    val flow = rememberPermissionFlow(Manifest.permission.POST_NOTIFICATIONS) { markAnswered() }

    if (shouldOfferNotificationPermission(Build.VERSION.SDK_INT, loggedIn, flow.step, answered)) {
        val t = rememberTranslator(appLanguageState)
        PermissionExplainDialog(
            copy = PermissionCopy(t(UiTextKey.NotifPermissionTitle), t(UiTextKey.NotifPermissionMessage)),
            blocked = false,
            t = t,
            onAction = {
                markAnswered()
                flow.request()
            },
            onDismiss = markAnswered,
            dismissLabel = t(UiTextKey.ActionNotNow),
        )
    }
}
