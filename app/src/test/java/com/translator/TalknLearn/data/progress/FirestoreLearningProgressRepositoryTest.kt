package com.translator.TalknLearn.data.progress

import com.translator.TalknLearn.domain.learning.LearningProgress
import org.junit.Assert.assertEquals
import org.junit.Test

/** Reading the learning progress document (Phase 4 part 4). */
class FirestoreLearningProgressRepositoryTest {

    @Test
    fun `missing document gives the defaults`() {
        assertEquals(LearningProgress(), FirestoreLearningProgressRepository.parse(null))
        assertEquals(LearningProgress(), FirestoreLearningProgressRepository.parse(emptyMap()))
    }

    @Test
    fun `reads the goal and the days`() {
        val data = mapOf(
            FirestoreLearningProgressRepository.FIELD_GOAL to 20L,
            FirestoreLearningProgressRepository.FIELD_DAYS to mapOf("20000" to 3L, "20001" to 1L),
        )
        val progress = FirestoreLearningProgressRepository.parse(data)
        assertEquals(20, progress.dailyGoal)
        assertEquals(mapOf(20000L to 3, 20001L to 1), progress.activity)
    }

    @Test
    fun `skips bad day keys and counts`() {
        val data = mapOf(
            FirestoreLearningProgressRepository.FIELD_DAYS to mapOf("x" to 3L, "20000" to 0L, "20001" to "2", "20002" to 2L),
        )
        assertEquals(mapOf(20002L to 2), FirestoreLearningProgressRepository.parse(data).activity)
    }

    @Test
    fun `goal that is missing or not positive falls back to the default`() {
        val zero = mapOf(FirestoreLearningProgressRepository.FIELD_GOAL to 0L)
        val text = mapOf(FirestoreLearningProgressRepository.FIELD_GOAL to "10")
        assertEquals(LearningProgress.DEFAULT_DAILY_GOAL, FirestoreLearningProgressRepository.parse(zero).dailyGoal)
        assertEquals(LearningProgress.DEFAULT_DAILY_GOAL, FirestoreLearningProgressRepository.parse(text).dailyGoal)
    }
}
