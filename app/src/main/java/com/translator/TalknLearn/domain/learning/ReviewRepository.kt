package com.translator.TalknLearn.domain.learning

import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.UserId

/**
 * Saved review state for one language pair: a map from a word key (see
 * `ReviewItem.key`) to its [ReviewCard].
 *
 * Writes do not wait for the server, so grading works offline; Firestore
 * sends them when the device is back online.
 */
interface ReviewRepository {
    /** All saved cards for the pair. Falls back to the local cache when offline. */
    suspend fun getCards(uid: UserId, primary: LanguageCode, target: LanguageCode): Map<String, ReviewCard>

    /** Saves one card. Returns at once; the write is queued. */
    fun saveCard(uid: UserId, primary: LanguageCode, target: LanguageCode, key: String, card: ReviewCard)

    /** Removes cards for words that were deleted. Returns at once; the write is queued. */
    fun removeCards(uid: UserId, primary: LanguageCode, target: LanguageCode, keys: Collection<String>)
}
