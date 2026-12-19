package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.data.offline.PackStatus
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.settings.OfflineLanguagesActions
import com.translator.TalknLearn.screens.settings.OfflineLanguagesContent
import com.translator.TalknLearn.screens.settings.OfflineLanguagesUiState
import com.translator.TalknLearn.screens.settings.OfflinePackRow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * The Offline languages screen (offline translation, Round 1): every row
 * state at once (downloaded, downloading, failed), plus the first visit and
 * a download waiting for Wi-Fi, and 200% font.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h1200dp-xxhdpi")
class OfflineLanguagesScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun row(language: OfflineLanguage, status: PackStatus) =
        OfflinePackRow(language, status, canDelete = !language.isPivot)

    private val firstVisit = OfflineLanguagesUiState(
        isLoading = false,
        packs = listOf(
            row(OfflineLanguage.ENGLISH, PackStatus.NotDownloaded),
            row(OfflineLanguage.CHINESE, PackStatus.NotDownloaded),
            row(OfflineLanguage.JAPANESE, PackStatus.NotDownloaded),
        ),
    )

    private val mixed = OfflineLanguagesUiState(
        isLoading = false,
        packs = listOf(
            row(OfflineLanguage.ENGLISH, PackStatus.Downloaded),
            row(OfflineLanguage.CHINESE, PackStatus.Downloading),
            row(OfflineLanguage.JAPANESE, PackStatus.Failed),
        ),
    )

    private val waitingForWifi = mixed.copy(
        packs = listOf(
            row(OfflineLanguage.ENGLISH, PackStatus.Downloaded),
            row(OfflineLanguage.CHINESE, PackStatus.Downloaded),
            row(OfflineLanguage.JAPANESE, PackStatus.Downloading),
        ),
        isOnWifi = false,
    )

    @Test
    fun offlineLanguagesFirstVisitLight() =
        capture("offline_languages_light", darkTheme = false) { Content(firstVisit) }

    @Test
    fun offlineLanguagesStatesDark() = capture("offline_languages_states_dark", darkTheme = true) { Content(mixed) }

    @Test
    fun offlineLanguagesWaitingForWifiLight() =
        capture("offline_languages_wifi_wait_light", darkTheme = false) { Content(waitingForWifi) }

    @Test
    fun offlineLanguagesLargeFont() =
        capture("font200_offline_languages", darkTheme = false) {
            LargeFont { Content(mixed) }
        }

    @Composable
    private fun Content(state: OfflineLanguagesUiState) {
        OfflineLanguagesContent(
            state = state,
            t = { BaseUiTexts[it.ordinal] },
            actions = OfflineLanguagesActions(),
        )
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }
}
