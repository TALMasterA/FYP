package com.translator.TalknLearn.screens.learning

import com.translator.TalknLearn.model.QuizAnswer
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.ui.components.ChoiceFeedback

/** The answer given to [question] in this attempt, or null if none yet. */
fun QuizAttempt.answerFor(question: QuizQuestion): QuizAnswer? = answers.find { it.questionId == question.id }

/**
 * A question is locked once it has an answer: the right answer is shown at
 * once, so changing the choice afterwards would make every score perfect.
 */
fun QuizAttempt.isAnswered(questionId: String): Boolean = answers.any { it.questionId == questionId }

/** How many questions still have no answer. */
fun QuizAttempt.unansweredCount(): Int = questions.count { !isAnswered(it.id) }

/** The index of the first question with no answer, or null when all are answered. */
fun QuizAttempt.firstUnansweredIndex(): Int? =
    questions.indexOfFirst { !isAnswered(it.id) }.takeIf { it >= 0 }

/**
 * How option [optionIndex] of [question] looks. Before an answer, nothing is
 * marked. After it, the right option is marked correct and a wrong pick is
 * marked wrong; the other options stay plain.
 */
fun optionFeedback(question: QuizQuestion, answer: QuizAnswer?, optionIndex: Int): ChoiceFeedback = when {
    answer == null -> ChoiceFeedback.None
    optionIndex == question.correctOptionIndex -> ChoiceFeedback.Correct
    optionIndex == answer.selectedOptionIndex -> ChoiceFeedback.Wrong
    else -> ChoiceFeedback.None
}

/**
 * A practice round with only the questions that were wrong or skipped in
 * [attempt], with no answers yet. Null when every answer was right. A
 * practice round is never saved and never earns coins (see `submitQuiz`).
 */
fun practiceAttemptFrom(attempt: QuizAttempt): QuizAttempt? {
    val missed = attempt.questions.filter { question -> attempt.answerFor(question)?.isCorrect != true }
    if (missed.isEmpty()) return null
    return attempt.copy(
        id = "",
        questions = missed,
        answers = emptyList(),
        completedAt = null,
        totalScore = 0,
        maxScore = missed.size,
        percentage = 0f,
    )
}

/** The message band shown above the score. */
enum class QuizScoreBand { Excellent, Good, KeepPractising }

private const val EXCELLENT_PERCENT = 80f
private const val GOOD_PERCENT = 50f

fun quizScoreBand(percentage: Float): QuizScoreBand = when {
    percentage >= EXCELLENT_PERCENT -> QuizScoreBand.Excellent
    percentage >= GOOD_PERCENT -> QuizScoreBand.Good
    else -> QuizScoreBand.KeepPractising
}
