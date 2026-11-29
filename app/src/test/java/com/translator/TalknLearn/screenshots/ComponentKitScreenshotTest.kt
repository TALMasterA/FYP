package com.translator.TalknLearn.screenshots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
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
 * and a detail scaffold with choice cards and an error snackbar.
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
}
