package com.translator.TalknLearn.screens.onboarding

import android.content.Context
import android.content.SharedPreferences
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

/**
 * Unit tests for onboarding persistence logic.
 *
 * Tests:
 * 1. First launch shows onboarding (no prefs stored)
 * 2. After completing onboarding, it reports complete for the same version
 * 3. After a major update (different major version), onboarding shows again
 * 4. A minor update (same major version) does not show it again
 */
class OnboardingLogicTest {

    private lateinit var context: Context
    private lateinit var prefs: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor

    @Before
    fun setup() {
        editor = mock {
            on { putBoolean(any(), any()) } doReturn it
            on { putString(any(), any()) } doReturn it
        }
        prefs = mock {
            on { edit() } doReturn editor
        }
        context = mock {
            on { getSharedPreferences(eq("onboarding_prefs"), eq(Context.MODE_PRIVATE)) } doReturn prefs
        }
    }

    @Test
    fun `first launch returns false when no prefs stored`() {
        whenever(prefs.getBoolean("onboarding_complete", false)).thenReturn(false)

        val result = isOnboardingComplete(context)

        assertFalse(result)
    }

    @Test
    fun `returns true when complete flag is true and version matches`() {
        whenever(prefs.getBoolean("onboarding_complete", false)).thenReturn(true)
        whenever(prefs.getString("onboarding_version", null))
            .thenReturn(com.translator.TalknLearn.BuildConfig.VERSION_NAME)

        val result = isOnboardingComplete(context)

        assertTrue(result)
    }

    @Test
    fun `returns false when major version differs (simulates major update)`() {
        whenever(prefs.getBoolean("onboarding_complete", false)).thenReturn(true)
        whenever(prefs.getString("onboarding_version", null)).thenReturn("0.0.0")

        val result = isOnboardingComplete(context)

        assertFalse(result)
    }

    @Test
    fun `returns false when version is null (legacy onboarding completed without version tracking)`() {
        whenever(prefs.getBoolean("onboarding_complete", false)).thenReturn(true)
        whenever(prefs.getString("onboarding_version", null)).thenReturn(null)

        val result = isOnboardingComplete(context)

        assertFalse(result)
    }

    @Test
    fun `minor update keeps onboarding complete`() {
        assertTrue(isOnboardingCurrent(completed = true, savedVersion = "2.0.0", currentVersion = "2.3.0"))
    }

    @Test
    fun `major update shows onboarding again`() {
        assertFalse(isOnboardingCurrent(completed = true, savedVersion = "1.9.4", currentVersion = "2.0.0"))
    }

    @Test
    fun `debug suffix does not change the major version`() {
        assertTrue(isOnboardingCurrent(completed = true, savedVersion = "2.3.0", currentVersion = "2.3.1-dev"))
        assertTrue(isOnboardingCurrent(completed = true, savedVersion = "2-dev", currentVersion = "2.0.0"))
    }

    @Test
    fun `not completed is never current`() {
        assertFalse(isOnboardingCurrent(completed = false, savedVersion = "2.3.0", currentVersion = "2.3.0"))
    }
}
