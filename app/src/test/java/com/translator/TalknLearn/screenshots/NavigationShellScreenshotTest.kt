package com.translator.TalknLearn.screenshots

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.AppScreen
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.navigation.AppBottomBar
import com.translator.TalknLearn.navigation.BottomNavItem
import com.translator.TalknLearn.ui.theme.AppSpacing
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * The Phase 2d bottom bar, in light and dark mode: a signed-in bar with a
 * Friends badge above a guest bar, where Translate, Learn and Friends show a
 * lock instead of being greyed out.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w412dp-h200dp-xxhdpi")
class NavigationShellScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun bottomBarLight() {
        composeRule.setContent { ScreenshotTheme(darkTheme = false) { Bars() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/nav_bottom_bar_light.png")
    }

    @Test
    fun bottomBarDark() {
        composeRule.setContent { ScreenshotTheme(darkTheme = true) { Bars() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/nav_bottom_bar_dark.png")
    }

    @Composable
    private fun Bars() {
        Surface(color = MaterialTheme.colorScheme.background) {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
                Bar(isLoggedIn = true, currentRoute = AppScreen.Learning.route)
                Bar(isLoggedIn = false, currentRoute = AppScreen.Home.route)
            }
        }
    }

    @Composable
    private fun Bar(isLoggedIn: Boolean, currentRoute: String) {
        AppBottomBar(
            currentRoute = currentRoute,
            authState = if (isLoggedIn) AuthState.LoggedIn(User(uid = "user")) else AuthState.LoggedOut,
            friendsBadgeCount = 4,
            label = BottomNavItem::defaultLabel,
            lockedDescription = "Locked",
            onTabClick = { _, _ -> },
        )
    }
}
