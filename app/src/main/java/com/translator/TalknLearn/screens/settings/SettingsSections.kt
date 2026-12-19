package com.translator.TalknLearn.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import com.translator.TalknLearn.BuildConfig
import com.translator.TalknLearn.core.AppLanguageDropdown
import com.translator.TalknLearn.core.LanguageDropdownField
import com.translator.TalknLearn.core.MAX_SCALE
import com.translator.TalknLearn.core.MIN_SCALE
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.core.validateScale
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.ChoiceCard
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.components.StackOnLargeFont
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing
import kotlin.math.roundToInt
import com.translator.TalknLearn.ui.theme.Typography as BaseTypography

/** One step of the text-size slider: 10 %. */
private const val SCALE_STEP = 0.1f

/** Where the Settings rows lead. The navigation graph fills these in. */
data class SettingsActions(
    val onOpenLogin: () -> Unit = {},
    val onOpenProfile: () -> Unit = {},
    val onOpenMyProfile: () -> Unit = {},
    val onOpenShop: () -> Unit = {},
    val onOpenResetPassword: () -> Unit = {},
    val onOpenNotifications: () -> Unit = {},
    val onOpenOfflineLanguages: () -> Unit = {},
    val onOpenFeedback: () -> Unit = {},
    val onLogout: () -> Unit = {},
)

/** The changes a user makes on the Settings screen; each one is saved by [SettingsViewModel]. */
internal data class SettingsChanges(
    val onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit = { _, _ -> },
    val onPickPrimaryLanguage: (String) -> Unit = {},
    val onThemeMode: (String) -> Unit = {},
    val onFontScale: (Float) -> Unit = {},
    val onDailyGoal: (Int) -> Unit = {},
    val onVoice: (languageCode: String, voiceName: String) -> Unit = { _, _ -> },
    val onTesterFeedback: () -> Unit = {},
)

/** What the screen shows but never changes: the language lists the dropdowns offer and the app version. */
internal data class SettingsOptions(
    val uiLanguages: List<Pair<String, String>> = emptyList(),
    val primary: List<String> = emptyList(),
    val voice: List<String> = emptyList(),
    val appVersion: String = "",
)

/**
 * The Settings body in five groups: Account, Appearance, Learning,
 * Notifications and About. Guests see Appearance and About, plus a sign-in card.
 * Has no view model, so screenshot tests can show it.
 */
@Composable
internal fun SettingsContent(
    state: SettingsUiState,
    options: SettingsOptions,
    appLanguageState: AppLanguageState,
    primarySelection: String,
    actions: SettingsActions,
    changes: SettingsChanges,
    modifier: Modifier = Modifier,
) {
    val (uiText, nameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    val isLoggedIn = state.uid != null
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.screenGutter),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.xxLarge),
    ) {
        if (isLoggedIn) {
            AccountSection(isGoogleUser = state.isGoogleUser, actions = actions, t = t)
        } else {
            GuestCard(t = t, onOpenLogin = actions.onOpenLogin)
        }
        SettingsSection(
            title = t(UiTextKey.SettingsAppearanceTitle),
            description = if (isLoggedIn) null else t(UiTextKey.SettingsAppearanceGuestDesc),
        ) {
            AppLanguageDropdown(
                uiLanguages = options.uiLanguages,
                appLanguageState = appLanguageState,
                onUpdateAppLanguage = changes.onUpdateAppLanguage,
                uiText = uiText,
            )
            ThemeSection(state = state, t = t, onSelect = changes.onThemeMode)
            FontSizeSection(savedScale = state.settings.fontSizeScale, t = t, onScaleChosen = changes.onFontScale)
            if (isLoggedIn) {
                ListGroup {
                    ListRow(
                        headline = t(UiTextKey.ShopColorPaletteTitle),
                        supporting = t(UiTextKey.ShopColorPaletteDesc),
                        leadingIcon = Icons.Outlined.Palette,
                        onClick = actions.onOpenShop,
                    )
                }
            }
        }
        if (isLoggedIn) {
            LearningSection(
                state = state,
                options = options,
                primarySelection = primarySelection,
                changes = changes,
                t = t,
                nameFor = nameFor,
                onOpenOfflineLanguages = actions.onOpenOfflineLanguages,
            )
            SettingsSection(title = t(UiTextKey.FriendsNotifSettingsTitle)) {
                ListGroup {
                    ListRow(
                        headline = t(UiTextKey.FriendsNotifSettingsTitle),
                        leadingIcon = Icons.Outlined.Notifications,
                        onClick = actions.onOpenNotifications,
                    )
                }
            }
        }
        AboutSection(
            isLoggedIn = isLoggedIn,
            appVersion = options.appVersion,
            onOpenFeedback = actions.onOpenFeedback,
            onTesterFeedback = changes.onTesterFeedback,
            t = t,
        )
    }
}

/** A [SectionHeader] with the section's controls below it. */
@Composable
private fun SettingsSection(
    title: String,
    description: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
        SectionHeader(title = title, description = description)
        content()
    }
}

/** Guests: why to sign in, and a button that does it. */
@Composable
private fun GuestCard(t: (UiTextKey) -> String, onOpenLogin: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.secondaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            Text(
                text = t(UiTextKey.SettingsNotLoggedInWarning),
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                style = MaterialTheme.typography.bodyMedium,
            )
            Button(onClick = onOpenLogin) { Text(t(UiTextKey.NavLogin)) }
        }
    }
}

@Composable
private fun AccountSection(isGoogleUser: Boolean, actions: SettingsActions, t: (UiTextKey) -> String) {
    SettingsSection(title = t(UiTextKey.SettingsAccountTitle)) {
        ListGroup {
            ListRow(
                headline = t(UiTextKey.ProfileTitle),
                leadingIcon = Icons.Outlined.ManageAccounts,
                onClick = actions.onOpenProfile,
            )
            ListRow(
                headline = t(UiTextKey.MyProfileTitle),
                leadingIcon = Icons.Outlined.AccountCircle,
                onClick = actions.onOpenMyProfile,
            )
            ListRow(
                headline = t(UiTextKey.ShopEntry),
                leadingIcon = Icons.Outlined.Storefront,
                onClick = actions.onOpenShop,
            )
            // Google accounts manage their password at Google.
            if (isGoogleUser) {
                ListItem(
                    headlineContent = { Text(t(UiTextKey.SettingsPasswordManagedByGoogle)) },
                    leadingContent = { Icon(Icons.Outlined.Lock, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
            } else {
                ListRow(
                    headline = t(UiTextKey.SettingsResetPW),
                    leadingIcon = Icons.Outlined.Lock,
                    onClick = actions.onOpenResetPassword,
                )
            }
            LogoutRow(text = t(UiTextKey.NavLogout), onClick = actions.onLogout)
        }
    }
}

/** Log out, in the error color so it stands apart from the links above it. */
@Composable
private fun LogoutRow(text: String, onClick: () -> Unit) {
    val color = MaterialTheme.colorScheme.error
    ListItem(
        headlineContent = { Text(text) },
        leadingContent = { Icon(Icons.AutoMirrored.Outlined.Logout, contentDescription = null) },
        modifier = Modifier
            .heightIn(min = AppSizes.minTouchTarget)
            .clickable(role = Role.Button, onClick = onClick),
        colors = ListItemDefaults.colors(
            containerColor = Color.Transparent,
            headlineColor = color,
            leadingIconColor = color,
        ),
    )
}

@Composable
private fun ThemeSection(state: SettingsUiState, t: (UiTextKey) -> String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        Text(t(UiTextKey.SettingsThemeTitle), style = MaterialTheme.typography.titleSmall)
        ThemeModeChoices(
            themeMode = state.settings.themeMode,
            autoThemeEnabled = state.settings.autoThemeEnabled,
            t = t,
            onSelect = onSelect,
        )
        if (state.settings.autoThemeEnabled) {
            Text(
                text = t(UiTextKey.SettingsAutoThemePreview),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = AppSpacing.extraSmall),
            )
        }
    }
}

/**
 * The four theme modes as radio cards in a 2 × 2 grid (one column at a large font size). "Scheduled" is
 * stored as a flag, so the other three are selected only when it is off.
 */
@Composable
private fun ThemeModeChoices(
    themeMode: String,
    autoThemeEnabled: Boolean,
    t: (UiTextKey) -> String,
    onSelect: (String) -> Unit,
) {
    val rows = listOf(
        listOf("system" to UiTextKey.SettingsThemeSystem, "scheduled" to UiTextKey.SettingsThemeScheduled),
        listOf("light" to UiTextKey.SettingsThemeLight, "dark" to UiTextKey.SettingsThemeDark),
    )
    Column(
        modifier = Modifier.selectableGroup(),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        rows.forEach { row ->
            // One card per row at a large font size, so "Scheduled" is not cut in two.
            StackOnLargeFont(spacing = AppSpacing.medium) { item ->
                row.forEach { (mode, key) ->
                    val selected = if (mode == "scheduled") autoThemeEnabled else !autoThemeEnabled && themeMode == mode
                    ChoiceCard(
                        text = t(key),
                        selected = selected,
                        onClick = { onSelect(mode) },
                        modifier = item,
                    )
                }
            }
        }
    }
}

/** A scale as a whole percent, e.g. 0.9 → 90. Rounds, so 0.9f does not show as 89. */
internal fun scalePercent(scale: Float): Int = (scale * 100).roundToInt()

/** How many stops the slider has between [MIN_SCALE] and [MAX_SCALE], one per [SCALE_STEP]. */
internal fun fontScaleSteps(): Int = ((MAX_SCALE - MIN_SCALE) / SCALE_STEP).roundToInt() - 1

/**
 * Text size: the current percent, a preview, and a slider from [MIN_SCALE]
 * to [MAX_SCALE] in 10 % steps. The preview starts from the unscaled type
 * scale, because the app theme is already scaled by the saved value.
 */
@Composable
private fun FontSizeSection(savedScale: Float, t: (UiTextKey) -> String, onScaleChosen: (Float) -> Unit) {
    var sliderValue by remember(savedScale) { mutableFloatStateOf(validateScale(savedScale)) }
    val percentText = t(UiTextKey.SettingsScaleTemplate).replace("{pct}", scalePercent(sliderValue).toString())
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        Text(t(UiTextKey.SettingsFontSizeTitle), style = MaterialTheme.typography.titleSmall)
        Text(
            text = t(UiTextKey.SettingsFontSizeDesc),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Column(
                modifier = Modifier.padding(AppSpacing.medium),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
            ) {
                PreviewLine(t(UiTextKey.SettingsPreviewHeadline), BaseTypography.headlineSmall, sliderValue)
                PreviewLine(t(UiTextKey.SettingsPreviewBody), BaseTypography.bodyMedium, sliderValue)
                PreviewLine(t(UiTextKey.SettingsPreviewLabel), BaseTypography.labelSmall, sliderValue)
            }
        }
        Text(text = percentText, style = MaterialTheme.typography.labelLarge)
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = validateScale(it) },
            onValueChangeFinished = { onScaleChosen(sliderValue) },
            valueRange = MIN_SCALE..MAX_SCALE,
            steps = fontScaleSteps(),
            modifier = Modifier
                .fillMaxWidth()
                .semantics { stateDescription = percentText },
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf(MIN_SCALE, MAX_SCALE).forEach { end ->
                Text(
                    text = "${scalePercent(end)}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** One preview line: [baseSize] from the unscaled type scale, times [scale]. */
@Composable
private fun PreviewLine(text: String, base: TextStyle, scale: Float) {
    // Scale the line height too, or wrapped lines of the bigger samples overlap.
    Text(text = text, style = base.copy(fontSize = base.fontSize * scale, lineHeight = base.lineHeight * scale))
}

@Composable
private fun LearningSection(
    state: SettingsUiState,
    options: SettingsOptions,
    primarySelection: String,
    changes: SettingsChanges,
    t: (UiTextKey) -> String,
    nameFor: (String) -> String,
    onOpenOfflineLanguages: () -> Unit,
) {
    SettingsSection(title = t(UiTextKey.SettingsLearningTitle)) {
        SubSection(t(UiTextKey.SettingsPrimaryLanguageTitle), t(UiTextKey.SettingsPrimaryLanguageDesc)) {
            LanguageDropdownField(
                label = t(UiTextKey.SettingsPrimaryLanguageLabel),
                selectedCode = primarySelection,
                options = options.primary,
                nameFor = nameFor,
                onSelected = changes.onPickPrimaryLanguage,
            )
        }
        SubSection(t(UiTextKey.StatsDailyGoalTitle), t(UiTextKey.StatsDailyGoalHint)) {
            DailyGoalPicker(goal = state.dailyGoal, onSelect = changes.onDailyGoal)
        }
        SubSection(t(UiTextKey.VoiceSettingsTitle), t(UiTextKey.VoiceSettingsDesc)) {
            VoiceSettingsSelector(
                voiceSettings = state.settings.voiceSettings,
                supportedLanguages = options.voice,
                onVoiceSelected = changes.onVoice,
                languageNameFor = nameFor,
                t = t,
            )
        }
        ListGroup {
            ListRow(
                headline = t(UiTextKey.OfflineLanguagesTitle),
                supporting = t(UiTextKey.OfflineLanguagesRowDesc),
                leadingIcon = Icons.Outlined.CloudDownload,
                onClick = onOpenOfflineLanguages,
            )
        }
    }
}

/** A titled block inside a section, one level below [SectionHeader]. */
@Composable
private fun SubSection(title: String, description: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        content()
    }
}

/** The goal options as chips; the chosen one is marked selected for TalkBack too. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DailyGoalPicker(goal: Int, onSelect: (Int) -> Unit) {
    FlowRow(
        modifier = Modifier.selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        LearningProgress.GOAL_OPTIONS.forEach { option ->
            FilterChip(
                selected = option == goal,
                onClick = { onSelect(option) },
                label = { Text(option.toString()) },
            )
        }
    }
}

@Composable
private fun AboutSection(
    isLoggedIn: Boolean,
    appVersion: String,
    onOpenFeedback: () -> Unit,
    onTesterFeedback: () -> Unit,
    t: (UiTextKey) -> String,
) {
    SettingsSection(title = t(UiTextKey.SettingsAboutTitle)) {
        if (isLoggedIn) {
            ListGroup {
                ListRow(
                    headline = t(UiTextKey.FeedbackTitle),
                    leadingIcon = Icons.Outlined.Feedback,
                    onClick = onOpenFeedback,
                )
                // Firebase App Distribution is in debug builds only, so the row would do nothing in release.
                if (BuildConfig.DEBUG) {
                    ListRow(
                        headline = t(UiTextKey.SettingsTesterFeedback),
                        leadingIcon = Icons.Outlined.BugReport,
                        onClick = onTesterFeedback,
                    )
                }
            }
        }
        Text(
            text = "${t(UiTextKey.SettingsAppVersion)}$appVersion",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = AppSpacing.extraSmall),
        )
    }
}
