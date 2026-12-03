package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.wordbank.WordBank
import com.translator.TalknLearn.screens.wordbank.WordBankDetailActions
import com.translator.TalknLearn.screens.wordbank.WordBankDetailView
import com.translator.TalknLearn.screens.wordbank.WordBankFilter
import com.translator.TalknLearn.screens.wordbank.WordBankItem
import com.translator.TalknLearn.screens.wordbank.WordBankSpeaking
import com.translator.TalknLearn.screens.wordbank.wordBankGenerateState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The word bank detail (Phase 4 part 5): one list, pinned search and chips, one Generate button. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class WordBankScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val words = listOf(
        WordBankItem("w1", "hello", "こんにちは", "konnichiwa", "こんにちは、田中さん。", "phrase", "beginner"),
        WordBankItem("w2", "train station", "駅", "eki", "駅はどこですか。", "noun", "beginner"),
        WordBankItem("w3", "to reserve", "予約する", "yoyaku suru", "レストランを予約しました。", "verb", "intermediate"),
        WordBankItem("w4", "nevertheless", "それにもかかわらず", "sore ni mo kakawarazu", "", "adverb", "advanced"),
    )
    private val bank = WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja-JP", words = words)

    @Test
    fun wordBankLight() = capture("word_bank_light", darkTheme = false) { Detail(WordBankFilter()) }

    @Test
    fun wordBankDark() = capture("word_bank_dark", darkTheme = true) { Detail(WordBankFilter()) }

    @Test
    fun wordBankFilteredLight() = capture("word_bank_filtered_light", darkTheme = false) {
        Detail(WordBankFilter(difficulty = "beginner"), newRecords = 8)
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Detail(filter: WordBankFilter, newRecords: Int = 25) {
        WordBankDetailView(
            languageName = "Japanese",
            wordBank = bank,
            generate = wordBankGenerateState(
                hasWordBank = true,
                isGenerating = false,
                canRegenerate = newRecords >= 20,
                newRecordCount = newRecords,
                currentHistoryCount = 60,
                minRecords = 20,
            ),
            speaking = WordBankSpeaking(),
            filter = filter,
            actions = WordBankDetailActions(onShareWord = {}),
            t = { BaseUiTexts[it.ordinal] },
        )
    }
}
