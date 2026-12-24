package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.user.UserSettings
import com.translator.TalknLearn.screens.settings.SettingsActions
import com.translator.TalknLearn.screens.settings.SettingsChanges
import com.translator.TalknLearn.screens.settings.SettingsContent
import com.translator.TalknLearn.screens.settings.SettingsOptions
import com.translator.TalknLearn.screens.settings.SettingsUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * The regrouped Settings screen (Phase 6 part 1): a signed-in user in light
 * and dark, and a guest, who sees Appearance and About plus a sign-in card.
 * The screen is tall, so the device is too.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h2400dp-xxhdpi")
class SettingsScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val options = SettingsOptions(
        uiLanguages = listOf("en-US" to "English"),
        primary = listOf("en-US", "ja-JP", "zh-HK"),
        voice = listOf("en-US", "ja-JP"),
        appVersion = "1.0.0",
    )

    private val signedIn = SettingsUiState(
        isLoading = false,
        uid = "u1",
        settings = UserSettings(primaryLanguageCode = "en-US", themeMode = "system", fontSizeScale = 1.1f),
        dailyGoal = 10,
    )

    private val guest = SettingsUiState(isLoading = false, uid = null)

    @Test
    fun settingsLight() = capture("settings_light", darkTheme = false) { Settings(signedIn) }

    @Test
    fun settingsDark() = capture("settings_dark", darkTheme = true) { Settings(signedIn) }

    @Test
    fun settingsGuestLight() = capture("settings_guest_light", darkTheme = false) { Settings(guest) }

    /** At 200% font the page is longer than the class default, so this screen is taller to show all of it. */
    @Test
    @Config(qualifiers = "w411dp-h3000dp-xxhdpi")
    fun settingsLargeFont() = capture("font200_settings", darkTheme = false) { LargeFont { Settings(signedIn) } }

    @Composable
    private fun Settings(state: SettingsUiState) {
        SettingsContent(
            state = state,
            options = options,
            appLanguageState = englishLanguageState,
            primarySelection = state.settings.primaryLanguageCode.ifBlank { "en-US" },
            actions = SettingsActions(),
            changes = SettingsChanges(),
        )
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }
}
