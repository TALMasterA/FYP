package com.translator.TalknLearn.screenshots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.ui.components.AppSnackbarHost
import com.translator.TalknLearn.ui.components.ChoiceCard
import com.translator.TalknLearn.ui.components.ErrorStateView
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.components.SettingsRow
import com.translator.TalknLearn.ui.components.showAppSnackbar
import com.translator.TalknLearn.ui.theme.AppSpacing
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/**
 * Screenshots of the Phase 2c component kit, in light and dark mode:
 * a tab-root scaffold (large title, no back arrow) with the error state,
 * a detail scaffold with choice cards and an error snackbar, and a
 * settings-style list (section headers, rows and switch rows).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class ComponentKitScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun capture(name: String) {
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Test
    fun tabRootLight() {
        composeRule.setContent { ScreenshotTheme(darkTheme = false) { TabRoot() } }
        capture("kit_tab_root_light")
    }

    @Test
    fun tabRootDark() {
        composeRule.setContent { ScreenshotTheme(darkTheme = true) { TabRoot() } }
        capture("kit_tab_root_dark")
    }

    @Test
    fun detailLight() {
        composeRule.setContent { ScreenshotTheme(darkTheme = false) { Detail() } }
        capture("kit_detail_light")
    }

    @Test
    fun detailDark() {
        composeRule.setContent { ScreenshotTheme(darkTheme = true) { Detail() } }
        capture("kit_detail_dark")
    }

    @Test
    fun settingsListLight() {
        composeRule.setContent { ScreenshotTheme(darkTheme = false) { SettingsList() } }
        capture("kit_settings_list_light")
    }

    @Test
    fun settingsListDark() {
        composeRule.setContent { ScreenshotTheme(darkTheme = true) { SettingsList() } }
        capture("kit_settings_list_dark")
    }

    @Composable
    private fun TabRoot() {
        StandardScreenScaffold(
            title = "History",
            onBack = {},
            hasBottomNav = true,
            actions = {
                IconButton(onClick = {}) { Icon(Icons.Default.Info, contentDescription = null) }
            },
        ) { padding ->
            ErrorStateView(
                message = "Could not load your history. Check your connection.",
                retryLabel = "Retry",
                onRetry = {},
                modifier = Modifier.padding(padding).fillMaxSize(),
            )
        }
    }

    @Composable
    private fun Detail() {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
            hostState.showAppSnackbar(
                message = "Could not share. Try again.",
                isError = true,
                duration = SnackbarDuration.Indefinite,
            )
        }
        Box(Modifier.fillMaxSize()) {
            StandardScreenScaffold(title = "Quiz", onBack = {}) { padding ->
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(AppSpacing.screenGutter)
                        .selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
                ) {
                    listOf("Thank you", "Good morning", "Excuse me", "Goodbye").forEachIndexed { index, option ->
                        ChoiceCard(text = option, selected = index == 0, onClick = {})
                    }
                }
            }
            AppSnackbarHost(hostState, Modifier.align(Alignment.BottomCenter))
        }
    }

    @Composable
    private fun SettingsList() {
        StandardScreenScaffold(title = "Settings", onBack = {}) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(AppSpacing.screenGutter),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
            ) {
                SectionHeader(title = "Quick links", description = "Your profile, the shop and feedback.")
                ListGroup {
                    ListRow(headline = "Profile", leadingIcon = Icons.Outlined.ManageAccounts, onClick = {})
                    ListRow(
                        headline = "Shop",
                        supporting = "120 coins",
                        leadingIcon = Icons.Outlined.Storefront,
                        onClick = {},
                    )
                }
                SectionHeader(title = "Push notifications", modifier = Modifier.padding(top = AppSpacing.medium))
                ListGroup {
                    SettingsRow(headline = "New messages", checked = true, onCheckedChange = {})
                    SettingsRow(headline = "Friend requests", checked = false, onCheckedChange = {})
                    SettingsRow(
                        headline = "Shared inbox",
                        supporting = "Words and notes from friends",
                        checked = true,
                        onCheckedChange = {},
                    )
                }
            }
        }
    }
}
