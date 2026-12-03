package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.screens.history.HistoryList
import com.translator.TalknLearn.screens.history.HistoryRecordActions
import com.translator.TalknLearn.screens.history.HistoryRecordState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Phase 5 History list: each record has a "Send to friend" button next to the favorite. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class HistoryScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val names = mapOf("en-US" to "English", "ja-JP" to "Japanese", "fr-FR" to "French")
    private val fixedTime = Timestamp(1_764_300_000L, 0)

    private val records = listOf(
        TranslationRecord(
            id = "1",
            sourceText = "Where is the station?",
            targetText = "駅はどこですか",
            sourceLang = "en-US",
            targetLang = "ja-JP",
            timestamp = fixedTime,
        ),
        TranslationRecord(
            id = "2",
            sourceText = "The bill, please",
            targetText = "L'addition, s'il vous plaît",
            sourceLang = "en-US",
            targetLang = "fr-FR",
            timestamp = fixedTime,
        ),
    )

    @Test
    fun historyLight() = capture("history_list_light", darkTheme = false) { Content() }

    @Test
    fun historyDark() = capture("history_list_dark", darkTheme = true) { Content() }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Content() {
        HistoryList(
            records = records,
            languageNameFor = { names[it] ?: it },
            state = HistoryRecordState(
                favoritedTexts = setOf("The bill, please|L'addition, s'il vous plaît"),
                deleteLabel = "Delete",
            ),
            actions = HistoryRecordActions(),
        )
    }
}
