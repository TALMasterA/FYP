package com.translator.TalknLearn.domain.learning

import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.flow.Flow

/**
 * The saved [LearningProgress] of a user. Writes do not wait for the
 * server, so they work offline; Firestore sends them later.
 */
interface LearningProgressRepository {
    /** The progress, updated live. Emits the defaults when nothing is saved yet. */
    fun observe(uid: UserId): Flow<LearningProgress>

    /** Adds [count] actions to [epochDay]. Returns at once; the write is queued. */
    fun recordActivity(uid: UserId, epochDay: Long, count: Int)

    /** Saves a new daily goal. Returns at once; the write is queued. */
    fun setDailyGoal(uid: UserId, goal: Int)
}
