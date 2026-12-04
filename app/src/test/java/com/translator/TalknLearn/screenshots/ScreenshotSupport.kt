package com.translator.TalknLearn.screenshots

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.QuizAnswer
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.ui.theme.FYPTheme

/** Reference images are committed here (relative to the `app/` module). */
internal const val SCREENSHOT_DIR = "src/test/screenshots"

/** English UI: an empty map makes every lookup fall back to `BaseUiTexts`. */
internal val englishLanguageState = AppLanguageState(selectedUiLanguage = "en-US", uiTexts = emptyMap())

/** The 17 UI languages, in the order the app lists them. */
internal val sampleUiLanguages: List<Pair<String, String>> = listOf(
    "en-US", "zh-HK", "zh-TW", "zh-CN", "ja-JP", "ko-KR", "fr-FR", "de-DE", "es-ES",
    "id-ID", "vi-VN", "th-TH", "fil-PH", "ms-MY", "pt-BR", "it-IT", "ru-RU",
).map { it to it }

/**
 * The app theme with fixed colours. Dynamic colour is off so the images do
 * not depend on the wallpaper of the machine that renders them.
 */
@Composable
internal fun ScreenshotTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    FYPTheme(darkTheme = darkTheme, dynamicColor = false) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            content()
        }
    }
}

/** The largest font check: 200%, like the biggest font size setting on a phone. */
internal const val LARGE_FONT_SCALE = 2f

/** Renders [content] with every `sp` size doubled (200% font). Text must wrap or scroll, never be cut off. */
@Composable
internal fun LargeFont(content: @Composable () -> Unit) {
    val density = LocalDensity.current
    CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale = LARGE_FONT_SCALE)) {
        content()
    }
}

/** Fixed sample data so screenshots never change between runs. */
internal object SampleData {
    private val fixedTime = Timestamp(1_764_300_000L, 0)

    private val questions = listOf(
        QuizQuestion(
            id = "q1",
            question = "What does \"ありがとう\" mean?",
            options = listOf("Thank you", "Good morning", "Excuse me", "Goodbye"),
            correctOptionIndex = 0,
            explanation = "\"ありがとう\" (arigatou) is the everyday way to say thank you.",
        ),
        QuizQuestion(
            id = "q2",
            question = "Which word means \"water\"?",
            options = listOf("火 (hi)", "水 (mizu)", "木 (ki)", "山 (yama)"),
            correctOptionIndex = 1,
            explanation = "水 (mizu) means water.",
        ),
        QuizQuestion(
            id = "q3",
            question = "How do you say \"Where is the station?\"",
            options = listOf("駅はどこですか", "これは何ですか", "いくらですか", "トイレはどこですか"),
            correctOptionIndex = 0,
            explanation = "駅 (eki) is station; どこですか asks where something is.",
        ),
    )

    val quizInProgress = QuizAttempt(
        id = "attempt-sample",
        primaryLanguageCode = "en-US",
        targetLanguageCode = "ja-JP",
        questions = questions,
        answers = listOf(QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true)),
        startedAt = fixedTime,
        maxScore = questions.size,
    )

    val quizCompleted = quizInProgress.copy(
        answers = listOf(
            QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true),
            QuizAnswer(questionId = "q2", selectedOptionIndex = 2, isCorrect = false),
            QuizAnswer(questionId = "q3", selectedOptionIndex = 0, isCorrect = true),
        ),
        completedAt = fixedTime,
        totalScore = 2,
        percentage = 66.7f,
    )

    /** The first question answered wrong, so the feedback card shows the right answer. */
    val quizWrongFirst = quizInProgress.copy(
        answers = listOf(QuizAnswer(questionId = "q1", selectedOptionIndex = 1, isCorrect = false)),
    )

    /** A short sheet in the Markdown shape the AI writes. */
    val learningSheetMarkdown = """
        # Japanese study sheet
        ## Key words
        - **水** (*mizu*): water
        - **ありがとう** (*arigatou*): thank you
          - Polite form: `ありがとうございます`
        ## Grammar tip
        1. Put the verb at the end.
        2. Use **は** to mark the topic.
        > Practise each word out loud three times.
        | Word | Meaning |
        |------|---------|
        | 水 | water |
        | 本 | book |
    """.trimIndent()
}
