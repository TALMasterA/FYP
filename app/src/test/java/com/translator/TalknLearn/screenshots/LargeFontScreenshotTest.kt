package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Density
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.screens.home.HomeActions
import com.translator.TalknLearn.screens.home.HomeContent
import com.translator.TalknLearn.screens.home.HomeUiState
import com.translator.TalknLearn.screens.login.LoginCallbacks
import com.translator.TalknLearn.screens.login.LoginContent
import com.translator.TalknLearn.screens.login.LoginFormState
import com.translator.TalknLearn.screens.login.LoginStatus
import com.translator.TalknLearn.screens.onboarding.OnboardingContent
import com.translator.TalknLearn.screens.onboarding.OnboardingLanguages
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/**
 * The accessibility check at 200% system font size (Phase 6 part 4): the first
 * screens a new user sees, with every `sp` size doubled. Text must wrap or
 * scroll, never be cut off or overlap.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class LargeFontScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val t: (UiTextKey) -> String = { BaseUiTexts[it.ordinal] }

    @Test
    fun onboardingLanguagePage() = capture("font200_onboarding_language") { Onboarding(page = 0) }

    @Test
    fun onboardingInfoPage() = capture("font200_onboarding_info") { Onboarding(page = 1) }

    @Test
    fun login() = capture("font200_login") {
        LoginContent(form = LoginFormState(), status = LoginStatus(), t = t, callbacks = LoginCallbacks())
    }

    @Test
    fun home() = capture("font200_home") {
        HomeContent(
            state = HomeUiState(
                authState = AuthState.LoggedIn(User(uid = "u1", email = "amy@example.com")),
                recentTranslations = listOf(
                    TranslationRecord(
                        id = "1",
                        sourceText = "Where is the station?",
                        targetText = "駅はどこですか",
                        timestamp = Timestamp(30, 0),
                    ),
                ),
                summary = LearningSummary(todayCount = 6, dailyGoal = 10, currentStreak = 4, bestStreak = 9),
            ),
            displayName = "Amy",
            t = t,
            actions = HomeActions(),
        )
    }

    @Composable
    private fun Onboarding(page: Int) {
        OnboardingContent(
            languages = OnboardingLanguages(
                codes = sampleUiLanguages.map { it.first },
                selected = "en-US",
                localNameFor = { it },
                onPick = {},
            ),
            t = t,
            onFinish = {},
            initialPage = page,
        )
    }

    private fun capture(name: String, content: @Composable () -> Unit) {
        composeRule.setContent {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale = FONT_SCALE)) {
                ScreenshotTheme(darkTheme = false) { content() }
            }
        }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    private companion object {
        const val FONT_SCALE = 2f
    }
}
