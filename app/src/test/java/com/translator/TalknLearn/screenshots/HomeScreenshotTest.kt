package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.screens.home.HomeActions
import com.translator.TalknLearn.screens.home.HomeContent
import com.translator.TalknLearn.screens.home.HomeUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Home dashboard: signed in with today's goal (light and dark) and as a guest. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class HomeScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val signedIn = HomeUiState(
        authState = AuthState.LoggedIn(User(uid = "u1", email = "amy@example.com")),
        recentTranslations = listOf(
            sample("1", "Where is the station?", "駅はどこですか", seconds = 30),
            sample("2", "Thank you very much", "どうもありがとうございます", seconds = 20),
            sample("3", "How much is this?", "これはいくらですか", seconds = 10),
        ),
        summary = LearningSummary(todayCount = 6, dailyGoal = 10, currentStreak = 4, bestStreak = 9),
    )

    private fun sample(id: String, source: String, target: String, seconds: Long) =
        TranslationRecord(id = id, sourceText = source, targetText = target, timestamp = Timestamp(seconds, 0))

    @Test
    fun homeSignedInLight() = capture("home_light", darkTheme = false) { Home(signedIn, "Amy") }

    @Test
    fun homeSignedInDark() = capture("home_dark", darkTheme = true) { Home(signedIn, "Amy") }

    @Test
    fun homeGuestLight() = capture("home_guest_light", darkTheme = false) {
        Home(HomeUiState(authState = AuthState.LoggedOut), displayName = null)
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Home(state: HomeUiState, displayName: String?) {
        HomeContent(
            state = state,
            displayName = displayName,
            t = { BaseUiTexts[it.ordinal] },
            actions = HomeActions(),
        )
    }
}
