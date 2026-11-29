package com.translator.TalknLearn.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.BuildConfig
import com.translator.TalknLearn.R
import com.translator.TalknLearn.core.AppLanguageDropdown
import com.translator.TalknLearn.core.LanguageDropdownField
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.core.validateScale
import com.translator.TalknLearn.data.azure.AzureLanguageConfig
import com.translator.TalknLearn.data.azure.AzureVoiceConfig
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.ChoiceCard
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.theme.AppSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiLanguages: List<Pair<String, String>>,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    onBack: () -> Unit,
    onOpenResetPassword: () -> Unit = {},
    onOpenProfile: () -> Unit = {},
    onOpenMyProfile: () -> Unit = {},
    onOpenShop: () -> Unit = {},
    onOpenFeedback: () -> Unit = {},
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isLoggedIn = uiState.uid != null

    val context = LocalContext.current
    val supportedLanguages = remember { AzureLanguageConfig.loadSupportedLanguages(context) }
    val supportedVoiceLanguages = remember {
        val voiceSupportedSet = AzureVoiceConfig.getSupportedLanguages()
        supportedLanguages.filter { it in voiceSupportedSet }
    }

    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    var selected by remember(uiState.settings.primaryLanguageCode) {
        mutableStateOf(uiState.settings.primaryLanguageCode.ifBlank { "en-US" })
    }

    var sliderValue by remember { mutableFloatStateOf(validateScale(uiState.settings.fontSizeScale)) }

    LaunchedEffect(uiState.settings.fontSizeScale) {
        sliderValue = validateScale(uiState.settings.fontSizeScale)
    }

    // Errors after an action go to the app-wide snackbar. The "not logged in"
    // key is skipped: guests already see the sign-in card below.
    AppSnackbarEffect(
        message = uiState.errorKey?.takeIf { it != UiTextKey.SettingsNotLoggedInWarning }?.let { t(it) },
        isError = true,
        onShown = viewModel::clearError
    )

    // Pending language code for the confirmation dialog (set when user selects a new language)
    var pendingLanguageCode by remember { mutableStateOf<String?>(null) }
    var showInfoDialog by remember { mutableStateOf(false) }

    val settingsInfoMessage = if (isLoggedIn) {
        t(UiTextKey.SettingsSyncInfo)
    } else {
        "${t(UiTextKey.SettingsNotLoggedInWarning)}\n\n${t(UiTextKey.SettingsSyncInfo)}"
    }

    // ── Primary language change confirmation dialog ──
    pendingLanguageCode?.let { pendingCode ->
        AlertDialog(
            onDismissRequest = {
                selected = uiState.settings.primaryLanguageCode.ifBlank { "en-US" }
                pendingLanguageCode = null
            },
            title = { Text(t(UiTextKey.SettingsPrimaryLanguageConfirmTitle)) },
            text = { Text(t(UiTextKey.SettingsPrimaryLanguageConfirmMessage)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.updatePrimaryLanguage(pendingCode)
                    pendingLanguageCode = null
                }) {
                    Text(t(UiTextKey.ActionConfirm))
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    selected = uiState.settings.primaryLanguageCode.ifBlank { "en-US" }
                    pendingLanguageCode = null
                }) {
                    Text(t(UiTextKey.ActionCancel))
                }
            }
        )
    }

    // ── Primary language cooldown alert dialog ──
    uiState.primaryLanguageCooldownDays?.let { days ->
        val hours = uiState.primaryLanguageCooldownHours ?: 0
        // Reset dropdown to current saved language since the change was rejected
        selected = uiState.settings.primaryLanguageCode.ifBlank { "en-US" }
        AlertDialog(
            onDismissRequest = { viewModel.dismissCooldownDialog() },
            title = { Text(t(UiTextKey.SettingsPrimaryLanguageCooldownTitle)) },
            text = {
                Text(
                    if (days > 0) {
                        t(UiTextKey.SettingsPrimaryLanguageCooldownMessage)
                            .replace("{days}", days.toString())
                    } else {
                        t(UiTextKey.SettingsPrimaryLanguageCooldownMessageHours)
                            .replace("{hours}", hours.toString())
                    }
                )
            },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissCooldownDialog() }) {
                    Text(t(UiTextKey.ActionConfirm))
                }
            }
        )
    }

    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text(t(UiTextKey.SettingsTitle)) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(settingsInfoMessage)
                }
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text(t(UiTextKey.ActionConfirm))
                }
            }
        )
    }

    StandardScreenScaffold(
        title = t(UiTextKey.SettingsTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            IconButton(onClick = { showInfoDialog = true }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.SettingsTitle),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        },
        hasBottomNav = true
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(AppSpacing.screenGutter),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.xxLarge)
        ) {
            AppLanguageDropdown(
                uiLanguages = uiLanguages,
                appLanguageState = appLanguageState,
                onUpdateAppLanguage = onUpdateAppLanguage,
                uiText = uiText,
                enabled = true,
                isLoggedIn = isLoggedIn
            )

            if (!isLoggedIn) {
                // Sign-in prompt
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = t(UiTextKey.SettingsNotLoggedInWarning),
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(AppSpacing.large)
                    )
                }
            }

            // Primary Language — only for logged-in users
            if (isLoggedIn) {
                SettingsSection(
                    title = t(UiTextKey.SettingsPrimaryLanguageTitle),
                    description = t(UiTextKey.SettingsPrimaryLanguageDesc)
                ) {
                    LanguageDropdownField(
                        label = t(UiTextKey.SettingsPrimaryLanguageLabel),
                        selectedCode = selected,
                        options = supportedLanguages,
                        nameFor = { code -> uiLanguageNameFor(code) },
                        onSelected = { code ->
                            if (code != uiState.settings.primaryLanguageCode) {
                                selected = code
                                pendingLanguageCode = code
                            }
                        }
                    )
                }
            }

            // Quick Links for logged in users
            if (isLoggedIn) {
                SettingsSection(title = t(UiTextKey.SettingsQuickLinks)) {
                    ListGroup {
                        ListRow(
                            headline = t(UiTextKey.ProfileTitle),
                            leadingIcon = Icons.Outlined.ManageAccounts,
                            onClick = onOpenProfile
                        )
                        ListRow(
                            headline = t(UiTextKey.MyProfileTitle),
                            leadingIcon = Icons.Outlined.AccountCircle,
                            onClick = onOpenMyProfile
                        )
                        ListRow(
                            headline = t(UiTextKey.ShopEntry),
                            leadingIcon = Icons.Outlined.Storefront,
                            onClick = onOpenShop
                        )
                        // Reset Password: only for signed-in email accounts. Google accounts
                        // manage their password at Google; guests have no password.
                        if (uiState.isGoogleUser) {
                            ListItem(
                                headlineContent = { Text(t(UiTextKey.SettingsPasswordManagedByGoogle)) },
                                leadingContent = { Icon(Icons.Outlined.Lock, contentDescription = null) },
                                colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                            )
                        } else {
                            ListRow(
                                headline = t(UiTextKey.SettingsResetPW),
                                leadingIcon = Icons.Outlined.Lock,
                                onClick = onOpenResetPassword
                            )
                        }
                        ListRow(
                            headline = t(UiTextKey.FeedbackTitle),
                            leadingIcon = Icons.Outlined.Feedback,
                            onClick = onOpenFeedback
                        )
                        // Tester Feedback (Firebase App Distribution — debug builds only).
                        // The SDK is debugImplementation, so the row would do nothing in release.
                        if (BuildConfig.DEBUG) {
                            ListRow(
                                headline = t(UiTextKey.SettingsTesterFeedback),
                                leadingIcon = Icons.Outlined.BugReport,
                                onClick = ::startTesterFeedback
                            )
                        }
                    }
                }
            }

            // Font size — only for logged-in users
            if (isLoggedIn) {
                SettingsSection(
                    title = t(UiTextKey.SettingsFontSizeTitle),
                    description = t(UiTextKey.SettingsFontSizeDesc)
                ) {
                    Text(
                        t(UiTextKey.SettingsScaleTemplate)
                            .replace("{pct}", (sliderValue * 100).toInt().toString())
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(AppSpacing.medium),
                            verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
                        ) {
                            Text(
                                text = t(UiTextKey.SettingsPreviewHeadline),
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontSize = MaterialTheme.typography.headlineSmall.fontSize * sliderValue
                                )
                            )
                            Text(
                                text = t(UiTextKey.SettingsPreviewBody),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = MaterialTheme.typography.bodyMedium.fontSize * sliderValue
                                )
                            )
                            Text(
                                text = t(UiTextKey.SettingsPreviewLabel),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = MaterialTheme.typography.labelSmall.fontSize * sliderValue
                                )
                            )
                        }
                    }

                    Slider(
                        value = sliderValue,
                        onValueChange = { newScale -> sliderValue = validateScale(newScale) },
                        onValueChangeFinished = { viewModel.updateFontSizeScale(sliderValue) },
                        valueRange = 0.8f..1.5f,
                        steps = 6,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppSpacing.small),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("80%", "100%", "120%", "150%").forEach { label ->
                            Text(
                                label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Voice settings — only for logged-in users (moved from separate screen)
            if (isLoggedIn) {
                SettingsSection(
                    title = t(UiTextKey.VoiceSettingsTitle),
                    description = t(UiTextKey.VoiceSettingsDesc)
                ) {
                    VoiceSettingsSelector(
                        voiceSettings = uiState.settings.voiceSettings,
                        supportedLanguages = supportedVoiceLanguages,
                        onVoiceSelected = { languageCode, voice ->
                            viewModel.updateVoiceForLanguage(languageCode, voice)
                        },
                        languageNameFor = uiLanguageNameFor,
                        t = t
                    )
                }
            }

            // Theme — only for logged-in users
            if (isLoggedIn) {
                SettingsSection(
                    title = t(UiTextKey.SettingsThemeTitle),
                    description = t(UiTextKey.SettingsThemeDesc)
                ) {
                    ThemeModeChoices(
                        themeMode = uiState.settings.themeMode,
                        autoThemeEnabled = uiState.settings.autoThemeEnabled,
                        t = t,
                        onSelect = viewModel::updateThemeMode
                    )
                    // Show schedule info when enabled
                    if (uiState.settings.autoThemeEnabled) {
                        Text(
                            text = t(UiTextKey.SettingsAutoThemePreview),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = AppSpacing.extraSmall)
                        )
                    }
                }
            }

            // About
            SettingsSection(title = t(UiTextKey.SettingsAboutTitle)) {
                val versionName = remember {
                    try {
                        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
                    } catch (_: Exception) { "?" }
                }
                Text(
                    text = "${t(UiTextKey.SettingsAppVersion)}$versionName",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = AppSpacing.extraSmall)
                )
            }
        }
    }
}

/** A [SectionHeader] with the section's controls below it. */
@Composable
private fun SettingsSection(
    title: String,
    description: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
        SectionHeader(title = title, description = description)
        content()
    }
}

/**
 * The four theme modes as radio cards in a 2 × 2 grid. "Scheduled" is
 * stored as a flag, so the other three are selected only when it is off.
 */
@Composable
private fun ThemeModeChoices(
    themeMode: String,
    autoThemeEnabled: Boolean,
    t: (UiTextKey) -> String,
    onSelect: (String) -> Unit
) {
    val rows = listOf(
        listOf("system" to UiTextKey.SettingsThemeSystem, "scheduled" to UiTextKey.SettingsThemeScheduled),
        listOf("light" to UiTextKey.SettingsThemeLight, "dark" to UiTextKey.SettingsThemeDark)
    )
    Column(
        modifier = Modifier.selectableGroup(),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)
    ) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium)
            ) {
                row.forEach { (mode, key) ->
                    val selected = if (mode == "scheduled") autoThemeEnabled else !autoThemeEnabled && themeMode == mode
                    ChoiceCard(
                        text = t(key),
                        selected = selected,
                        onClick = { onSelect(mode) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

/**
 * Opens the Firebase App Distribution feedback form. Uses reflection so this
 * compiles in release builds, where the SDK is not included.
 */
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
