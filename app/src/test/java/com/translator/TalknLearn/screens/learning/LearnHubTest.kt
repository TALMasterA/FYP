package com.translator.TalknLearn.screens.learning

import com.translator.TalknLearn.domain.learning.GenerationEligibility
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tests for the Learn hub card rules in LearnHub.kt. */
class LearnHubTest {

    private val min = GenerationEligibility.MIN_RECORDS_FOR_LEARNING_SHEET

    private fun state(
        savedCount: Int? = null,
        hasSheet: Boolean = savedCount != null,
        metaLoading: Boolean = false,
        generating: String? = null,
        code: String = "ja",
    ) = LearningUiState(
        isLoading = false,
        isSheetMetaLoading = metaLoading,
        sheetExistsByLanguage = mapOf(code to hasSheet),
        sheetCountByLanguage = savedCount?.let { mapOf(code to it) } ?: emptyMap(),
        generatingLanguageCode = generating,
    )

    private fun card(count: Int, uiState: LearningUiState, code: String = "ja") =
        learnCardState(LanguageClusterUi(code, count), uiState)

    // ── Status ───────────────────────────────────────────────────────

    @Test
    fun `loading while sheet meta is loading`() {
        val c = card(10, state(metaLoading = true))
        assertEquals(LearnCardStatus.Loading, c.status)
        assertFalse(c.canGenerate)
    }

    @Test
    fun `loading while this language has no sheet meta yet`() {
        val uiState = state().copy(sheetExistsByLanguage = emptyMap())
        assertEquals(LearnCardStatus.Loading, card(10, uiState).status)
    }

    @Test
    fun `first sheet is ready when there are records`() {
        val c = card(3, state())
        assertEquals(LearnCardStatus.Ready, c.status)
        assertTrue(c.canGenerate)
        assertFalse(c.hasSheet)
        assertFalse(c.canOpenSheet)
    }

    @Test
    fun `zero records needs more records`() {
        val c = card(0, state())
        assertEquals(LearnCardStatus.NeedMoreRecords, c.status)
        assertEquals(min, c.recordsNeeded)
        assertEquals(0f, c.progress)
    }

    @Test
    fun `generating this language`() {
        val c = card(10, state(generating = "ja"))
        assertEquals(LearnCardStatus.Generating, c.status)
        assertFalse(c.canGenerate)
    }

    @Test
    fun `waiting while another language generates`() {
        val c = card(10, state(generating = "ko"))
        assertEquals(LearnCardStatus.WaitingForOther, c.status)
        assertFalse(c.canGenerate)
    }

    @Test
    fun `count unchanged since last sheet needs more records`() {
        val c = card(25, state(savedCount = 25))
        assertEquals(LearnCardStatus.NeedMoreRecords, c.status)
        assertEquals(min, c.recordsNeeded)
        assertTrue(c.canOpenSheet)
    }

    @Test
    fun `fewer than the minimum new records needs more records`() {
        val c = card(25 + min - 1, state(savedCount = 25))
        assertEquals(LearnCardStatus.NeedMoreRecords, c.status)
        assertEquals(1, c.recordsNeeded)
        assertEquals((min - 1).toFloat() / min, c.progress, 0.0001f)
    }

    @Test
    fun `enough new records is ready to regenerate`() {
        val c = card(25 + min, state(savedCount = 25))
        assertEquals(LearnCardStatus.Ready, c.status)
        assertTrue(c.canGenerate)
        assertTrue(c.hasSheet)
        assertEquals(0, c.recordsNeeded)
        assertEquals(1f, c.progress)
    }

    @Test
    fun `count below saved count after history deletion shows the true number needed`() {
        val c = card(20, state(savedCount = 25))
        assertEquals(LearnCardStatus.NeedMoreRecords, c.status)
        assertEquals(25 + min - 20, c.recordsNeeded)
        assertEquals(0f, c.progress)
    }

    @Test
    fun `open sheet stays available while generating`() {
        val c = card(30, state(savedCount = 25, generating = "ja"))
        assertTrue(c.canOpenSheet)
        assertFalse(c.canGenerate)
    }

    // ── Shared helpers ───────────────────────────────────────────────

    @Test
    fun `hasEnoughNewRecords is true for the first sheet`() {
        assertTrue(hasEnoughNewRecords(countNow = 1, savedCount = null))
    }

    @Test
    fun `hasEnoughNewRecords needs the minimum new records`() {
        assertFalse(hasEnoughNewRecords(countNow = 10, savedCount = 10))
        assertFalse(hasEnoughNewRecords(countNow = 10 + min - 1, savedCount = 10))
        assertTrue(hasEnoughNewRecords(countNow = 10 + min, savedCount = 10))
        assertFalse(hasEnoughNewRecords(countNow = 5, savedCount = 10))
    }

    @Test
    fun `recordsNeededFor never goes below zero`() {
        assertEquals(0, recordsNeededFor(countNow = 100, savedCount = 10))
        assertEquals(0, recordsNeededFor(countNow = 3, savedCount = null))
        assertEquals(min, recordsNeededFor(countNow = 10, savedCount = 10))
    }
}
