package com.translator.TalknLearn.screenshots

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.login.LoginCallbacks
import com.translator.TalknLearn.screens.login.LoginContent
import com.translator.TalknLearn.screens.login.LoginFormState
import com.translator.TalknLearn.screens.login.LoginStatus
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * The Login form (Phase 6 part 2): the empty form in light and dark, an
 * error under its field, a general error, and the loading button.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h914dp-xxhdpi")
class LoginScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val filled = LoginFormState(email = "mia@example.com", password = "secret12")

    @Test
    fun loginLight() = capture("login_light", darkTheme = false, form = LoginFormState(), status = LoginStatus())

    @Test
    fun loginDark() = capture("login_dark", darkTheme = true, form = LoginFormState(), status = LoginStatus())

    @Test
    fun loginFieldError() = capture(
        "login_field_error",
        darkTheme = false,
        form = filled,
        status = LoginStatus(error = StatusText(UiTextKey.ErrAuthWrongPassword)),
    )

    @Test
    fun loginGeneralErrorLoading() = capture(
        "login_general_error_loading",
        darkTheme = false,
        form = filled,
        status = LoginStatus(error = StatusText(UiTextKey.ErrAuthTooManyRequests), isLoading = true),
    )

    @Test
    fun registerMismatch() = capture(
        "login_register_mismatch",
        darkTheme = false,
        form = filled.copy(isLogin = false, confirmPassword = "secret13"),
        status = LoginStatus(error = StatusText(UiTextKey.AuthErrorPasswordsMismatch)),
    )

    private fun capture(name: String, darkTheme: Boolean, form: LoginFormState, status: LoginStatus) {
        // Stop the clock part-way so the loading spinner shows as an arc, not frame 0.
        composeRule.mainClock.autoAdvance = false
        composeRule.setContent {
            ScreenshotTheme(darkTheme = darkTheme) {
                LoginContent(
                    form = form,
                    status = status,
                    t = { BaseUiTexts[it.ordinal] },
                    callbacks = LoginCallbacks(),
                )
            }
        }
        composeRule.mainClock.advanceTimeBy(SPINNER_FRAME_MS)
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    private companion object {
        const val SPINNER_FRAME_MS = 400L
    }
}
