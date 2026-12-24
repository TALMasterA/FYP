package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.speech.TranslateBody
import com.translator.TalknLearn.screens.speech.TranslateBodyActions
import com.translator.TalknLearn.screens.speech.TranslateBodyState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Phase 3 Translate screen: with a result (light and dark) and with the recent list. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class TranslateScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val names = mapOf("auto" to "Detect language", "en-US" to "English", "ja-JP" to "Japanese")

    private val base = TranslateBodyState(
        sourceLanguage = "en-US",
        targetLanguage = "ja-JP",
        sourceOptions = listOf("auto", "en-US", "ja-JP"),
        targetOptions = listOf("en-US", "ja-JP"),
        isLoggedIn = true,
    )

    private val withResult = base.copy(
        sourceText = "Where is the station?",
        translatedText = "駅はどこですか",
        canSave = true,
    )

    private val withRecent = base.copy(
        recent = listOf(
            sample("1", "Thank you very much", "どうもありがとうございます", seconds = 20),
            sample("2", "How much is this?", "これはいくらですか", seconds = 10),
        ),
    )

    private fun sample(id: String, source: String, target: String, seconds: Long) =
        TranslationRecord(id = id, sourceText = source, targetText = target, timestamp = Timestamp(seconds, 0))

    @Test
    fun translateResultLight() = capture("translate_result_light", darkTheme = false) { Body(withResult) }

    @Test
    fun translateResultDark() = capture("translate_result_dark", darkTheme = true) { Body(withResult) }

    @Test
    fun translateRecentLight() = capture("translate_recent_light", darkTheme = false) { Body(withRecent) }

    // Offline (Round 1 of offline translation): speech off with "Needs internet",
    // a phone result with Google's label, and the missing-pack card.
    private val offlineResult = withResult.copy(isOnline = false, isOnDeviceResult = true)

    private val offlineNeedsPack = base.copy(
        sourceText = "Where is the station?",
        isOnline = false,
        needsOfflinePacks = true,
    )

    @Test
    fun translateOfflineResultLight() =
        capture("translate_offline_result_light", darkTheme = false) { Body(offlineResult) }

    @Test
    fun translateOfflineNeedsPackDark() =
        capture("translate_offline_pack_dark", darkTheme = true) { Body(offlineNeedsPack) }

    @Test
    fun translateResultLargeFont() = capture("font200_translate", darkTheme = false) { LargeFont { Body(withResult) } }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Body(state: TranslateBodyState) {
        TranslateBody(
            state = state,
            sourceNameFor = { names[it] ?: it },
            targetNameFor = { names[it] ?: it },
            t = { BaseUiTexts[it.ordinal] },
            actions = TranslateBodyActions(),
        )
    }
}
