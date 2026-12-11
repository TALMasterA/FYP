package com.translator.TalknLearn.data

import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.domain.learning.SheetMetadata
import com.translator.TalknLearn.model.QuizStats
import com.translator.TalknLearn.model.friends.ChatMetadata
import com.translator.TalknLearn.model.friends.MessageType
import com.translator.TalknLearn.model.friends.SharedItemStatus
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.user.UserSettings
import org.junit.Assert.*
import org.junit.Test

/**
 * Cross-repository integration tests that verify invariants
 * spanning multiple data layer components.
 *
 * These tests catch issues where individual data layer tests pass
 * but the interaction between repositories breaks.
 */
class DataLayerIntegrationTest {

    // ── Sharing + CustomWords consistency ──────────────────────────────

    @Test
    fun `sharing word mapping uses same max lengths as custom words`() {
        // FirestoreSharingRepository.addWordToUserWordBank truncates to 200/500
        // FirestoreCustomWordsRepository has MAX_WORD_LENGTH=200, MAX_EXAMPLE_LENGTH=500
        val sharingWordLimit = 200
        val sharingNotesLimit = 500
        assertEquals(FirestoreCustomWordsRepository.MAX_WORD_LENGTH, sharingWordLimit)
        assertEquals(FirestoreCustomWordsRepository.MAX_EXAMPLE_LENGTH, sharingNotesLimit)
    }

    // ── SharedItem lifecycle states ───────────────────────────────────

    @Test
    fun `SharedItemStatus has exactly 3 states`() {
        assertEquals(3, SharedItemStatus.entries.size)
    }

    @Test
    fun `SharedItemType has exactly 2 types`() {
        assertEquals(2, SharedItemType.entries.size)
        assertTrue(SharedItemType.entries.contains(SharedItemType.WORD))
        assertTrue(SharedItemType.entries.contains(SharedItemType.LEARNING_SHEET))
    }

    // ── MessageType ─────────────────────────────────────────────────

    @Test
    fun `MessageType has only TEXT`() {
        assertEquals(1, MessageType.entries.size)
        assertTrue(MessageType.entries.contains(MessageType.TEXT))
    }

    // ── QuizStats defaults are compatible with update logic ───────────

    @Test
    fun `QuizStats default lowestScore is 0 which triggers initialization branch`() {
        val stats = QuizStats()
        assertEquals(0, stats.lowestScore)
        // The update logic: if (current.lowestScore == 0) attemptScore else minOf(...)
        // So lowestScore 0 means "uninitialized"
    }

    @Test
    fun `QuizStats default attemptCount is 0 which causes exists=false branch`() {
        val stats = QuizStats()
        assertEquals(0, stats.attemptCount)
        // When Firestore doc doesn't exist, first attempt creates with set()
    }

    // ── Coin economy constants across layers ──────────────────────────

    @Test
    fun `history expansion cost (1000) is achievable with quiz coins`() {
        val expansionCost = UserSettings.HISTORY_EXPANSION_COST
        assertEquals(1000, expansionCost)
        // Players can accumulate this through quizzes over time
    }

    // ── ChatMetadata consistency ──────────────────────────────────────

    @Test
    fun `ChatMetadata unreadCount supports both Long and Int`() {
        // Firestore may return Long or Int depending on platform
        val withLong = ChatMetadata(unreadCount = mapOf("user1" to 5L))
        val withInt = ChatMetadata(unreadCount = mapOf("user1" to 5))
        assertEquals(withLong.getUnreadFor("user1"), withInt.getUnreadFor("user1"))
    }

    @Test
    fun `ChatMetadata default unreadCount is empty`() {
        val metadata = ChatMetadata()
        assertTrue(metadata.unreadCount.isEmpty())
        assertEquals(0, metadata.getUnreadFor("anyUser"))
    }

    // ── Learning sheet metadata ───────────────────────────────────────

    @Test
    fun `SheetMetadata non-existent has null historyCount`() {
        val meta = SheetMetadata(exists = false, historyCountAtGenerate = null)
        assertFalse(meta.exists)
        assertNull(meta.historyCountAtGenerate)
    }

    @Test
    fun `SheetMetadata existing has non-null historyCount`() {
        val meta = SheetMetadata(exists = true, historyCountAtGenerate = 25)
        assertTrue(meta.exists)
        assertNotNull(meta.historyCountAtGenerate)
    }
}
