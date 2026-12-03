package com.translator.TalknLearn.screenshots

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.onboarding.OnboardingContent
import com.translator.TalknLearn.screens.onboarding.OnboardingLanguages
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Onboarding (Phase 6 part 3): the language page with another language picked,
 * and the first info page. The default language page is in [BaselineScreenshotTest].
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h914dp-xxhdpi")
class OnboardingScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val t: (UiTextKey) -> String = { BaseUiTexts[it.ordinal] }

    @Test
    fun languagePickedDark() = capture("onboarding_language_dark", darkTheme = true, page = 0, selected = "ja-JP")

    @Test
    fun infoPageLight() = capture("onboarding_info_light", darkTheme = false, page = 1, selected = "en-US")

    private fun capture(name: String, darkTheme: Boolean, page: Int, selected: String) {
        composeRule.setContent {
            ScreenshotTheme(darkTheme = darkTheme) {
                OnboardingContent(
                    languages = OnboardingLanguages(
                        codes = sampleUiLanguages.map { it.first },
                        selected = selected,
                        localNameFor = { code -> englishNames[code] ?: code },
                        onPick = {},
                    ),
                    t = t,
                    onFinish = {},
                    initialPage = page,
                )
            }
        }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    private val englishNames = mapOf(
        "en-US" to "English", "zh-HK" to "Cantonese", "zh-TW" to "Traditional Chinese",
        "zh-CN" to "Simplified Chinese", "ja-JP" to "Japanese", "ko-KR" to "Korean",
        "fr-FR" to "French", "de-DE" to "German", "es-ES" to "Spanish", "id-ID" to "Indonesian",
        "vi-VN" to "Vietnamese", "th-TH" to "Thai", "fil-PH" to "Filipino", "ms-MY" to "Malay",
        "pt-BR" to "Portuguese", "it-IT" to "Italian", "ru-RU" to "Russian",
    )
}
