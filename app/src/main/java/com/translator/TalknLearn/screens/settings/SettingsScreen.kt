package com.translator.TalknLearn.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.BuildConfig
import com.translator.TalknLearn.R
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.data.azure.AzureLanguageConfig
import com.translator.TalknLearn.data.azure.AzureVoiceConfig
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect

/**
 * Settings, grouped into Account, Appearance, Learning, Notifications and About
 * (see [SettingsContent]). This wrapper holds the dialogs and the view model.
 */
@Composable
fun SettingsScreen(
    uiLanguages: List<Pair<String, String>>,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    onBack: () -> Unit,
    actions: SettingsActions = SettingsActions(),
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val t = rememberTranslator(appLanguageState)
    val options = rememberSettingsOptions(uiLanguages)
    val savedPrimary = uiState.settings.primaryLanguageCode.ifBlank { "en-US" }

    // Errors after an action go to the app-wide snackbar. The "not logged in"
    // key is skipped: guests already see the sign-in card.
    AppSnackbarEffect(
        message = uiState.errorKey?.takeIf { it != UiTextKey.SettingsNotLoggedInWarning }?.let { t(it) },
        isError = true,
        onShown = viewModel::clearError,
    )

    val dialogs = remember { SettingsDialogState() }

    SettingsDialogs(
        uiState = uiState,
        t = t,
        dialogs = dialogs,
        onConfirmLogout = actions.onLogout,
        viewModel = viewModel,
    )

    StandardScreenScaffold(
        title = t(UiTextKey.SettingsTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            IconButton(onClick = { dialogs.showInfo = true }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.SettingsTitle),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        },
        hasBottomNav = true,
    ) { padding ->
        SettingsContent(
            state = uiState,
            options = options,
            appLanguageState = appLanguageState,
            // While a change waits for confirmation the dropdown shows it; otherwise the saved one.
            primarySelection = dialogs.pendingLanguageCode ?: savedPrimary,
            actions = actions.copy(onLogout = { dialogs.showLogout = true }),
            changes = SettingsChanges(
                onUpdateAppLanguage = onUpdateAppLanguage,
                onPickPrimaryLanguage = { code -> if (code != savedPrimary) dialogs.pendingLanguageCode = code },
                onThemeMode = viewModel::updateThemeMode,
                onFontScale = viewModel::updateFontSizeScale,
                onDailyGoal = viewModel::updateDailyGoal,
                onVoice = viewModel::updateVoiceForLanguage,
                onTesterFeedback = ::startTesterFeedback,
            ),
            modifier = Modifier.padding(padding),
        )
    }
}

/** Which Settings dialogs are open. */
private class SettingsDialogState {
    /** The language picked in the dropdown, waiting for the user to confirm it. */
    var pendingLanguageCode by mutableStateOf<String?>(null)
    var showInfo by mutableStateOf(false)
    var showLogout by mutableStateOf(false)
}

/** The confirm, cooldown, info and logout dialogs. Each shows only while [dialogs] says so. */
@Composable
private fun SettingsDialogs(
    uiState: SettingsUiState,
    t: (UiTextKey) -> String,
    dialogs: SettingsDialogState,
    onConfirmLogout: () -> Unit,
    viewModel: SettingsViewModel,
) {
    dialogs.pendingLanguageCode?.let { code ->
        PrimaryLanguageConfirmDialog(
            t = t,
            onConfirm = {
                viewModel.updatePrimaryLanguage(code)
                dialogs.pendingLanguageCode = null
            },
            onDismiss = { dialogs.pendingLanguageCode = null },
        )
    }
    uiState.primaryLanguageCooldownDays?.let { days ->
        CooldownDialog(
            days = days,
            hours = uiState.primaryLanguageCooldownHours ?: 0,
            t = t,
            onDismiss = viewModel::dismissCooldownDialog,
        )
    }
    if (dialogs.showInfo) {
        InfoDialog(
            message = if (uiState.uid != null) {
                t(UiTextKey.SettingsSyncInfo)
            } else {
                "${t(UiTextKey.SettingsNotLoggedInWarning)}\n\n${t(UiTextKey.SettingsSyncInfo)}"
            },
            t = t,
            onDismiss = { dialogs.showInfo = false },
        )
    }
    if (dialogs.showLogout) {
        LogoutDialog(
            t = t,
            onConfirm = {
                dialogs.showLogout = false
                onConfirmLogout()
            },
            onDismiss = { dialogs.showLogout = false },
        )
    }
}

/** The language lists and app version, read once. */
@Composable
private fun rememberSettingsOptions(uiLanguages: List<Pair<String, String>>): SettingsOptions {
    val context = LocalContext.current
    return remember(uiLanguages) {
        val primary = AzureLanguageConfig.loadSupportedLanguages(context)
        val voiceSet = AzureVoiceConfig.getSupportedLanguages()
        SettingsOptions(
            uiLanguages = uiLanguages,
            primary = primary,
            voice = primary.filter { it in voiceSet },
            appVersion = BuildConfig.VERSION_NAME,
        )
    }
}

@Composable
private fun PrimaryLanguageConfirmDialog(t: (UiTextKey) -> String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.SettingsPrimaryLanguageConfirmTitle)) },
        text = { Text(t(UiTextKey.SettingsPrimaryLanguageConfirmMessage)) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(t(UiTextKey.ActionConfirm)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionCancel)) } },
    )
}

/** The primary language was changed less than 30 days ago, so this change was refused. */
@Composable
private fun CooldownDialog(days: Int, hours: Int, t: (UiTextKey) -> String, onDismiss: () -> Unit) {
    val message = if (days > 0) {
        t(UiTextKey.SettingsPrimaryLanguageCooldownMessage).replace("{days}", days.toString())
    } else {
        t(UiTextKey.SettingsPrimaryLanguageCooldownMessageHours).replace("{hours}", hours.toString())
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.SettingsPrimaryLanguageCooldownTitle)) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionConfirm)) } },
    )
}

@Composable
private fun InfoDialog(message: String, t: (UiTextKey) -> String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.SettingsTitle)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(message)
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionConfirm)) } },
    )
}

@Composable
private fun LogoutDialog(t: (UiTextKey) -> String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.DialogLogoutTitle)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(t(UiTextKey.DialogLogoutMessage))
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                ),
            ) { Text(t(UiTextKey.NavLogout)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionCancel)) } },
    )
}

/**
 * Opens the Firebase App Distribution feedback form. Uses reflection so this
 * compiles in release builds, where the SDK is not included.
 */
@Suppress("TooGenericExceptionCaught")
private fun startTesterFeedback() {
    try {
        val cls = Class.forName("com.google.firebase.appdistribution.FirebaseAppDistribution")
        val instance = cls.getMethod("getInstance").invoke(null)
        val startFeedback = cls.getMethod("startFeedback", Int::class.javaPrimitiveType)
        startFeedback.invoke(instance, R.string.feedback_additional_info)
    } catch (e: Exception) {
        // Only available in debug/tester builds.
        android.util.Log.e("SettingsScreen", "Firebase App Distribution not available: ${e.message}")
    }
}
