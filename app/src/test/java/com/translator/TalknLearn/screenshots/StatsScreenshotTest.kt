package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.stats.StatsContent
import com.translator.TalknLearn.screens.stats.StatsUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.time.LocalDate

/** The Stats screen (Phase 4 part 4) with a few weeks of activity, in light and dark, and with no quiz yet. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h1220dp-xxhdpi")
class StatsScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val today = LocalDate.of(2026, 11, 29).toEpochDay()

    // A fixed pattern, so the image does not change between runs.
    private val activity = (0L until 60L)
        .filter { it % 7 != 3L && it % 11 != 5L }
        .associate { today - it to ((it * 7) % 15 + 1).toInt() }

    private val state = StatsUiState(
        summary = LearningStreak.summarize(LearningProgress(dailyGoal = 10, activity = activity), emptyList(), today),
        quizScores = listOf(40, 55, 50, 70, 65, 80, 90),
        languages = listOf("ja-JP" to 42, "fr-FR" to 25, "ko-KR" to 12, "de-DE" to 5),
    )

    @Test
    fun statsLight() = capture("stats_light", darkTheme = false) { Stats(state) }

    @Test
    fun statsDark() = capture("stats_dark", darkTheme = true) { Stats(state) }

    @Test
    fun statsNoQuizLight() = capture("stats_empty_light", darkTheme = false) {
        Stats(
            StatsUiState(
                summary = LearningStreak.summarize(LearningProgress(activity = mapOf(today to 2)), emptyList(), today),
            ),
        )
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Stats(state: StatsUiState) {
        StatsContent(
            state = state,
            t = { BaseUiTexts[it.ordinal] },
            nameFor = { code -> mapOf("ja-JP" to "Japanese", "fr-FR" to "French", "ko-KR" to "Korean", "de-DE" to "German")[code] ?: code },
            onSelectGoal = {},
            today = today,
        )
    }
}
