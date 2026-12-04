package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.learning.LanguageClusterUi
import com.translator.TalknLearn.screens.learning.LearnHubList
import com.translator.TalknLearn.screens.learning.LearnLanguageCard
import com.translator.TalknLearn.screens.learning.LearningUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/**
 * The Phase 4 Learn hub: a card that is generating, one ready for its first
 * sheet, and one that needs more translations, in light and dark.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class LearnHubScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val names = mapOf("ja-JP" to "Japanese", "fr-FR" to "French", "ko-KR" to "Korean")

    private val state = LearningUiState(
        isLoading = false,
        isSheetMetaLoading = false,
        clusters = listOf(
            LanguageClusterUi("ja-JP", 42),
            LanguageClusterUi("fr-FR", 12),
            LanguageClusterUi("ko-KR", 7),
        ),
        generatingLanguageCode = "ja-JP",
        sheetExistsByLanguage = mapOf("ja-JP" to true, "fr-FR" to false, "ko-KR" to true),
        sheetCountByLanguage = mapOf("ja-JP" to 30, "ko-KR" to 5),
    )

    @Test
    fun learnHubLight() = capture("learn_hub_light", darkTheme = false) { Content(state) }

    @Test
    fun learnHubDark() = capture("learn_hub_dark", darkTheme = true) { Content(state) }

    /** Nothing generating: French can make its first sheet, Korean needs 3 more. */
    @Test
    fun learnHubIdleLight() =
        capture("learn_hub_idle_light", darkTheme = false) { Content(state.copy(generatingLanguageCode = null)) }

    @Test
    fun learnHubLargeFont() = capture("font200_learn_hub", darkTheme = false) { LargeFont { Content(state) } }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Content(uiState: LearningUiState) {
        val t: (UiTextKey) -> String = { BaseUiTexts[it.ordinal] }
        LearnHubList(uiState = uiState, t = t) { card ->
            LearnLanguageCard(
                card = card,
                languageName = names[card.languageCode] ?: card.languageCode,
                t = t,
                onGenerate = {},
                onCancel = {},
                onOpenSheet = {},
                onReview = {},
            )
        }
    }
}
