package com.translator.TalknLearn.screens.onboarding

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Page rules of the onboarding pager: language page first, then three info pages. */
class OnboardingPagesTest {

    @Test
    fun `language page plus three info pages`() {
        assertEquals(4, ONBOARDING_PAGE_COUNT)
    }

    @Test
    fun `only the last page finishes onboarding`() {
        assertFalse(isLastOnboardingPage(0))
        assertFalse(isLastOnboardingPage(2))
        assertTrue(isLastOnboardingPage(3))
    }

    @Test
    fun `page label counts from one`() {
        assertEquals("Page 1 of 4", onboardingPageLabel("Page {current} of {total}", page = 0))
        assertEquals("第 4 頁，共 4 頁", onboardingPageLabel("第 {current} 頁，共 {total} 頁", page = 3))
    }
}
