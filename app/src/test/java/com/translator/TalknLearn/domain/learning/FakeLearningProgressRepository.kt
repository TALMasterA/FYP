package com.translator.TalknLearn.domain.learning

import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** In-memory [LearningProgressRepository] for tests; avoids Mockito matchers on value-class arguments. */
class FakeLearningProgressRepository(initial: LearningProgress = LearningProgress()) : LearningProgressRepository {
    val progress = MutableStateFlow(initial)

    /** Every recordActivity call as (uid, day, count). */
    val recorded = mutableListOf<Triple<String, Long, Int>>()
    val observedUids = mutableListOf<String>()

    override fun observe(uid: UserId): Flow<LearningProgress> {
        observedUids += uid.value
        return progress
    }

    override fun recordActivity(uid: UserId, epochDay: Long, count: Int) {
        recorded += Triple(uid.value, epochDay, count)
        val current = progress.value
        progress.value = current.copy(activity = current.activity + (epochDay to (current.activity[epochDay] ?: 0) + count))
    }

    override fun setDailyGoal(uid: UserId, goal: Int) {
        progress.value = progress.value.copy(dailyGoal = goal)
    }
}
