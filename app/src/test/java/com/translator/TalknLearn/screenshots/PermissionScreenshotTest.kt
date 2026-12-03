package com.translator.TalknLearn.screenshots

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.core.permissions.PermissionCopy
import com.translator.TalknLearn.core.permissions.PermissionExplainCard
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.settings.ShopCoinHeader
import com.translator.TalknLearn.ui.theme.AppSpacing
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Phase 6 part 3: the microphone explanation shown before Android asks, the
 * same card when the permission is blocked, and the Shop coin explainer.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h914dp-xxhdpi")
class PermissionScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val t: (UiTextKey) -> String = { BaseUiTexts[it.ordinal] }

    @Test
    fun micExplainLight() = micCard("permission_mic_light", darkTheme = false, blocked = false)

    @Test
    fun micBlockedDark() = micCard("permission_mic_blocked_dark", darkTheme = true, blocked = true)

    @Test
    fun shopCoinHeaderLight() {
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                ShopCoinHeader(coinBalance = 42, t = t, modifier = Modifier.padding(AppSpacing.large))
            }
        }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/shop_coin_header_light.png")
    }

    private fun micCard(name: String, darkTheme: Boolean, blocked: Boolean) {
        composeRule.setContent {
            ScreenshotTheme(darkTheme = darkTheme) {
                PermissionExplainCard(
                    icon = Icons.Filled.Mic,
                    copy = PermissionCopy(t(UiTextKey.MicPermissionTitle), t(UiTextKey.MicPermissionMessage)),
                    blocked = blocked,
                    t = t,
                    onAction = {},
                )
            }
        }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }
}
