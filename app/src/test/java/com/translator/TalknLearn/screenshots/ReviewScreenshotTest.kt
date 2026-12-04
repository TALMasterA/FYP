package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.domain.learning.ReviewGrade
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.review.ReviewActions
import com.translator.TalknLearn.screens.review.ReviewContent
import com.translator.TalknLearn.screens.review.ReviewItem
import com.translator.TalknLearn.screens.review.ReviewPhase
import com.translator.TalknLearn.screens.review.ReviewUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Phase 4 Review screen: a new card, its back with the grade buttons, and the summary. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class ReviewScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val front = ReviewUiState(
        phase = ReviewPhase.Reviewing,
        current = ReviewItem(
            key = "w_1",
            front = "ありがとう",
            back = "Thank you",
            pronunciation = "arigatou",
            example = "手伝ってくれてありがとう。",
        ),
        isNew = true,
        nextIntervals = mapOf(
            ReviewGrade.Again to 1,
            ReviewGrade.Hard to 1,
            ReviewGrade.Good to 1,
            ReviewGrade.Easy to 2,
        ),
        done = 3,
        total = 12,
    )

    @Test
    fun reviewFrontLight() = capture("review_front_light", front, darkTheme = false)

    @Test
    fun reviewBackLight() = capture("review_back_light", front.copy(isFlipped = true), darkTheme = false)

    @Test
    fun reviewBackDark() = capture("review_back_dark", front.copy(isFlipped = true), darkTheme = true)

    @Test
    fun reviewSummaryLight() = capture(
        "review_summary_light",
        ReviewUiState(
            phase = ReviewPhase.Finished,
            done = 12,
            total = 12,
            gradeCounts = mapOf(ReviewGrade.Again to 2, ReviewGrade.Good to 8, ReviewGrade.Easy to 4),
        ),
        darkTheme = false,
    )

    @Test
    fun reviewBackLargeFont() =
        capture("font200_review_back", front.copy(isFlipped = true), darkTheme = false, largeFont = true)

    private fun capture(name: String, state: ReviewUiState, darkTheme: Boolean, largeFont: Boolean = false) {
        val t: (UiTextKey) -> String = { BaseUiTexts[it.ordinal] }
        composeRule.setContent {
            val content = @Composable {
                ScreenshotTheme(darkTheme = darkTheme) {
                    ReviewContent(state = state, t = t, actions = ReviewActions())
                }
            }
            if (largeFont) LargeFont(content) else content()
        }
        // Let the flip animation settle so the back is shown.
        composeRule.mainClock.advanceTimeBy(1_000)
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }
}
