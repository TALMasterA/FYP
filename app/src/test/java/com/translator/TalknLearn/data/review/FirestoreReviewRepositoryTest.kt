package com.translator.TalknLearn.data.review

import com.translator.TalknLearn.domain.learning.ReviewCard
import com.translator.TalknLearn.domain.learning.ReviewScheduler
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The Firestore map format for review cards. */
class FirestoreReviewRepositoryTest {

    @Test
    fun `doc id joins the pair`() {
        assertEquals("reviews_en-US__ja-JP", FirestoreReviewRepository.docId(" en-US", "ja-JP "))
    }

    @Test
    fun `a card survives a round trip`() {
        val card = ReviewCard(intervalDays = 6, ease = 2.36, repetitions = 2, dueEpochDay = 20_123L)
        val raw = mapOf("w_1" to FirestoreReviewRepository.toFirestore(card))
        assertEquals(mapOf("w_1" to card), FirestoreReviewRepository.parseCards(raw))
    }

    @Test
    fun `Firestore number types are read`() {
        // Firestore returns Long for whole numbers and Double for decimals.
        val raw = mapOf("c_9" to mapOf("i" to 3L, "e" to 2L, "r" to 1L, "d" to 19_000L))
        assertEquals(
            ReviewCard(intervalDays = 3, ease = 2.0, repetitions = 1, dueEpochDay = 19_000L),
            FirestoreReviewRepository.parseCards(raw)["c_9"],
        )
    }

    @Test
    fun `missing fields use defaults and bad entries are skipped`() {
        val raw = mapOf("w_1" to emptyMap<String, Any>(), "w_2" to "not a map", 5 to mapOf("i" to 1))
        val cards = FirestoreReviewRepository.parseCards(raw)
        assertEquals(setOf("w_1"), cards.keys)
        assertEquals(ReviewScheduler.DEFAULT_EASE, cards.getValue("w_1").ease, 1e-9)
    }

    @Test
    fun `no document gives no cards`() {
        assertTrue(FirestoreReviewRepository.parseCards(null).isEmpty())
        assertTrue(FirestoreReviewRepository.parseCards("x").isEmpty())
    }
}
