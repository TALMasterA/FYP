package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.favorites.FavoritesContent
import com.translator.TalknLearn.screens.favorites.FavoritesListActions
import com.translator.TalknLearn.screens.favorites.FavoritesUiState
import com.translator.TalknLearn.screens.favorites.FavoritesViewState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Phase 3 phrasebook: pair filter, notes and "Add note", in light and dark. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class FavoritesScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val names = mapOf("en-US" to "English", "ja-JP" to "Japanese", "fr-FR" to "French")

    private val state = FavoritesUiState(
        isLoading = false,
        favorites = listOf(
            FavoriteRecord(
                id = "1",
                sourceText = "Where is the station?",
                targetText = "駅はどこですか",
                sourceLang = "en-US",
                targetLang = "ja-JP",
                note = "Ask at the hotel desk",
            ),
            FavoriteRecord(
                id = "2",
                sourceText = "The bill, please",
                targetText = "L'addition, s'il vous plaît",
                sourceLang = "en-US",
                targetLang = "fr-FR",
            ),
        ),
    )

    @Test
    fun favoritesLight() = capture("favorites_light", darkTheme = false) { Content() }

    @Test
    fun favoritesDark() = capture("favorites_dark", darkTheme = true) { Content() }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Content() {
        FavoritesContent(
            state = state,
            view = FavoritesViewState(),
            languageNameFor = { names[it] ?: it },
            t = { BaseUiTexts[it.ordinal] },
            actions = FavoritesListActions(),
        )
    }
}
