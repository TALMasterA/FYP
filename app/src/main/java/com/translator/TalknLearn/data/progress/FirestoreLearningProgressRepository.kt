package com.translator.TalknLearn.data.progress

import android.util.Log
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningProgressRepository
import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

/**
 * Stores progress in `users/{uid}/user_stats/learning_progress`:
 * `dailyGoal` and a `days` map from epoch day to a count. Like the review
 * state (ADR 0008), the generic owner-write rule already allows this path
 * and account deletion already removes `user_stats`, so no backend change
 * is needed.
 *
 * One entry per active day stays small: ten years is about 3,650 entries,
 * far below the 1 MiB document limit, so old days are not pruned.
 */
class FirestoreLearningProgressRepository @Inject constructor(
    private val db: FirebaseFirestore,
) : LearningProgressRepository {

    private fun docRef(uid: UserId) =
        db.collection("users").document(uid.value)
            .collection("user_stats")
            .document(DOC_ID)

    override fun observe(uid: UserId): Flow<LearningProgress> = callbackFlow {
        val registration = docRef(uid).addSnapshotListener { snap, error ->
            if (error != null) {
                Log.w(TAG, "Listening to learning progress failed", error)
                return@addSnapshotListener
            }
            trySend(parse(snap?.data))
        }
        awaitClose { registration.remove() }
    }

    override fun recordActivity(uid: UserId, epochDay: Long, count: Int) {
        if (count <= 0) return
        // A merge-set with an increment inside the map adds to that day only.
        val data = mapOf(
            FIELD_DAYS to mapOf(epochDay.toString() to FieldValue.increment(count.toLong())),
            FIELD_UPDATED_AT to FieldValue.serverTimestamp(),
        )
        docRef(uid).set(data, SetOptions.merge())
            .addOnFailureListener { Log.w(TAG, "Recording learning activity failed", it) }
    }

    override fun setDailyGoal(uid: UserId, goal: Int) {
        val data = mapOf(FIELD_GOAL to goal, FIELD_UPDATED_AT to FieldValue.serverTimestamp())
        docRef(uid).set(data, SetOptions.merge())
            .addOnFailureListener { Log.w(TAG, "Saving the daily goal failed", it) }
    }

    companion object {
        private const val TAG = "LearningProgressRepo"
        internal const val DOC_ID = "learning_progress"
        internal const val FIELD_GOAL = "dailyGoal"
        internal const val FIELD_DAYS = "days"
        private const val FIELD_UPDATED_AT = "updatedAt"

        /** Reads the document; skips bad day keys and counts, and uses the default goal when it is missing or not positive. */
        internal fun parse(data: Map<String, Any?>?): LearningProgress {
            if (data == null) return LearningProgress()
            val goal = (data[FIELD_GOAL] as? Number)?.toInt()?.takeIf { it > 0 }
                ?: LearningProgress.DEFAULT_DAILY_GOAL
            val days = (data[FIELD_DAYS] as? Map<*, *>).orEmpty().entries.mapNotNull { (key, value) ->
                val day = (key as? String)?.toLongOrNull() ?: return@mapNotNull null
                val count = (value as? Number)?.toInt()?.takeIf { it > 0 } ?: return@mapNotNull null
                day to count
            }.toMap()
            return LearningProgress(dailyGoal = goal, activity = days)
        }
    }
}
