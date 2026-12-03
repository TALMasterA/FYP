package com.translator.TalknLearn.data.review

import android.util.Log
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.translator.TalknLearn.domain.learning.ReviewCard
import com.translator.TalknLearn.domain.learning.ReviewRepository
import com.translator.TalknLearn.domain.learning.ReviewScheduler
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.UserId
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Stores review state in `users/{uid}/user_stats/reviews_{primary}__{target}`
 * as one map field, `cards`. The generic owner-write rule already allows
 * this path and account deletion already removes `user_stats`, so no
 * backend change is needed.
 */
class FirestoreReviewRepository @Inject constructor(
    private val db: FirebaseFirestore,
) : ReviewRepository {

    private fun docRef(uid: UserId, primary: LanguageCode, target: LanguageCode) =
        db.collection("users").document(uid.value)
            .collection("user_stats")
            .document(docId(primary.value, target.value))

    override suspend fun getCards(uid: UserId, primary: LanguageCode, target: LanguageCode): Map<String, ReviewCard> {
        val snap = docRef(uid, primary, target).get().await()
        return parseCards(snap.get(FIELD_CARDS))
    }

    override fun saveCard(uid: UserId, primary: LanguageCode, target: LanguageCode, key: String, card: ReviewCard) {
        val data = mapOf(
            FIELD_CARDS to mapOf(key to toFirestore(card)),
            FIELD_UPDATED_AT to FieldValue.serverTimestamp(),
        )
        docRef(uid, primary, target).set(data, SetOptions.merge())
            .addOnFailureListener { Log.w(TAG, "Saving a review card failed", it) }
    }

    override fun removeCards(uid: UserId, primary: LanguageCode, target: LanguageCode, keys: Collection<String>) {
        if (keys.isEmpty()) return
        // A merge-set with FieldValue.delete() removes only these map entries. Map keys are
        // not parsed as dotted paths, so any word id is safe.
        val data = mapOf(FIELD_CARDS to keys.associateWith { FieldValue.delete() })
        docRef(uid, primary, target).set(data, SetOptions.merge())
            .addOnFailureListener { Log.w(TAG, "Removing review cards failed", it) }
    }

    companion object {
        private const val TAG = "ReviewRepository"
        internal const val FIELD_CARDS = "cards"
        private const val FIELD_UPDATED_AT = "updatedAt"
        private const val KEY_INTERVAL = "i"
        private const val KEY_EASE = "e"
        private const val KEY_REPS = "r"
        private const val KEY_DUE = "d"

        internal fun docId(primary: String, target: String) = "reviews_${primary.trim()}__${target.trim()}"

        /** Short field names keep the document small (up to [ReviewScheduler.MAX_TRACKED_CARDS] cards). */
        internal fun toFirestore(card: ReviewCard): Map<String, Any> = mapOf(
            KEY_INTERVAL to card.intervalDays,
            KEY_EASE to card.ease,
            KEY_REPS to card.repetitions,
            KEY_DUE to card.dueEpochDay,
        )

        /** Reads the `cards` map; skips entries that are not maps and fills missing numbers with defaults. */
        internal fun parseCards(raw: Any?): Map<String, ReviewCard> {
            val map = raw as? Map<*, *> ?: return emptyMap()
            return map.entries.mapNotNull { (key, value) ->
                val fields = value as? Map<*, *> ?: return@mapNotNull null
                val name = key as? String ?: return@mapNotNull null
                name to ReviewCard(
                    intervalDays = (fields[KEY_INTERVAL] as? Number)?.toInt() ?: 0,
                    ease = (fields[KEY_EASE] as? Number)?.toDouble() ?: ReviewScheduler.DEFAULT_EASE,
                    repetitions = (fields[KEY_REPS] as? Number)?.toInt() ?: 0,
                    dueEpochDay = (fields[KEY_DUE] as? Number)?.toLong() ?: 0L,
                )
            }.toMap()
        }
    }
}
