package com.translator.TalknLearn.screenshots

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.speech.photo.OverlayBox
import com.translator.TalknLearn.screens.speech.photo.PhotoBlock
import com.translator.TalknLearn.screens.speech.photo.PhotoPhase
import com.translator.TalknLearn.screens.speech.photo.PhotoResult
import com.translator.TalknLearn.screens.speech.photo.PhotoStep
import com.translator.TalknLearn.screens.speech.photo.PhotoTranslateActions
import com.translator.TalknLearn.screens.speech.photo.PhotoTranslateContent
import com.translator.TalknLearn.screens.speech.photo.PhotoTranslateUiState
import com.translator.TalknLearn.screens.speech.photo.TranslationOverlayRenderer
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * The Photo translation screen (Round 2): a sign with the translation drawn
 * on it by the real [TranslationOverlayRenderer], the text list with the
 * offline label, reading, and a missing offline pack.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h891dp-xxhdpi")
class PhotoTranslateScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val signColor = 0xFF1B5E20.toInt()

    /** A green sign with two lines of white text, drawn here so the test needs no image file. */
    private fun signPhoto(): Bitmap {
        val bitmap = Bitmap.createBitmap(800, 600, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(0xFFD7CCC8.toInt())
        val board = Paint().apply { color = signColor }
        canvas.drawRect(60f, 120f, 740f, 480f, board)
        val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFFFFFF.toInt()
            textSize = 64f
        }
        canvas.drawText("Exit to Platform 2", 100f, 230f, text)
        canvas.drawText("Lifts on the left", 100f, 380f, text)
        return bitmap
    }

    private val blocks = listOf(
        PhotoBlock(0, "Exit to Platform 2", OverlayBox(96f, 180f, 650f, 246f), 66f, 0f, translated = "往2號月台出口"),
        PhotoBlock(1, "Lifts on the left", OverlayBox(96f, 330f, 610f, 396f), 66f, 0f, translated = "升降機喺左邊"),
    )

    private fun ready(onDevice: Boolean): PhotoPhase.Ready {
        val original = signPhoto()
        return PhotoPhase.Ready(
            PhotoResult(
                original = original,
                translated = TranslationOverlayRenderer().render(original, blocks),
                blocks = blocks,
                allText = "Exit to Platform 2\nLifts on the left",
                sourceLanguage = "en-US",
                targetLanguage = "zh-HK",
                onDevice = onDevice,
            ),
        )
    }

    @Test
    fun photoTranslateReadyLight() {
        val state = PhotoTranslateUiState(ready(onDevice = false))
        capture("photo_translate_ready_light", darkTheme = false) { Content(state) }
    }

    @Test
    fun photoTranslateTextListDark() {
        val state = PhotoTranslateUiState(ready(onDevice = true), showTextList = true)
        capture("photo_translate_text_list_dark", darkTheme = true) { Content(state) }
    }

    @Test
    fun photoTranslateReadingLight() = capture("photo_translate_reading_light", darkTheme = false) {
        Content(PhotoTranslateUiState(PhotoPhase.Working(PhotoStep.Reading)))
    }

    @Test
    fun photoTranslatePackMissingDark() = capture("photo_translate_pack_missing_dark", darkTheme = true) {
        Content(PhotoTranslateUiState(PhotoPhase.Failed(UiTextKey.OfflinePackMissing, "Exit to Platform 2")))
    }

    @Composable
    private fun Content(state: PhotoTranslateUiState) {
        PhotoTranslateContent(state = state, t = { BaseUiTexts[it.ordinal] }, actions = PhotoTranslateActions())
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }
}
