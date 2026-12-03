package com.translator.TalknLearn.screens.learning

import com.translator.TalknLearn.model.QuizAnswer
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.ui.components.ChoiceFeedback
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizFeedbackTest {

    private val q1 = QuizQuestion(id = "q1", options = listOf("A", "B", "C"), correctOptionIndex = 0)
    private val q2 = QuizQuestion(id = "q2", options = listOf("A", "B", "C"), correctOptionIndex = 2)
    private val q3 = QuizQuestion(id = "q3", options = listOf("A", "B", "C"), correctOptionIndex = 1)

    private val right = QuizAnswer(questionId = "q1", selectedOptionIndex = 0, isCorrect = true)
    private val wrong = QuizAnswer(questionId = "q2", selectedOptionIndex = 1, isCorrect = false)

    private val attempt = QuizAttempt(
        id = "saved-id",
        questions = listOf(q1, q2, q3),
        answers = listOf(right, wrong),
        totalScore = 1,
        maxScore = 3,
        percentage = 33.3f,
    )

    @Test
    fun `nothing is marked before an answer`() {
        assertEquals(
            listOf(ChoiceFeedback.None, ChoiceFeedback.None, ChoiceFeedback.None),
            q3.options.indices.map { optionFeedback(q3, null, it) },
        )
    }

    @Test
    fun `a right answer marks only that option correct`() {
        assertEquals(
            listOf(ChoiceFeedback.Correct, ChoiceFeedback.None, ChoiceFeedback.None),
            q1.options.indices.map { optionFeedback(q1, right, it) },
        )
    }

    @Test
    fun `a wrong answer marks the pick wrong and the right option correct`() {
        assertEquals(
            listOf(ChoiceFeedback.None, ChoiceFeedback.Wrong, ChoiceFeedback.Correct),
            q2.options.indices.map { optionFeedback(q2, wrong, it) },
        )
    }

    @Test
    fun `answered and unanswered questions are counted`() {
        assertTrue(attempt.isAnswered("q1"))
        assertFalse(attempt.isAnswered("q3"))
        assertEquals(1, attempt.unansweredCount())
        assertEquals(2, attempt.firstUnansweredIndex())
        assertNull(attempt.copy(questions = listOf(q1, q2)).firstUnansweredIndex())
        assertEquals(wrong, attempt.answerFor(q2))
    }

    @Test
    fun `practice round has the wrong and skipped questions with no answers`() {
        val practice = practiceAttemptFrom(attempt)!!

        assertEquals(listOf(q2, q3), practice.questions)
        assertTrue(practice.answers.isEmpty())
        assertEquals(2, practice.maxScore)
        assertEquals(0, practice.totalScore)
        assertEquals("", practice.id)
        assertNull(practice.completedAt)
    }

    @Test
    fun `no practice round when every answer was right`() {
        val perfect = attempt.copy(questions = listOf(q1), answers = listOf(right))

        assertNull(practiceAttemptFrom(perfect))
    }

    @Test
    fun `score bands split at 80 and 50 percent`() {
        assertEquals(QuizScoreBand.Excellent, quizScoreBand(100f))
        assertEquals(QuizScoreBand.Excellent, quizScoreBand(80f))
        assertEquals(QuizScoreBand.Good, quizScoreBand(79.9f))
        assertEquals(QuizScoreBand.Good, quizScoreBand(50f))
        assertEquals(QuizScoreBand.KeepPractising, quizScoreBand(49.9f))
        assertEquals(QuizScoreBand.KeepPractising, quizScoreBand(0f))
    }
}
