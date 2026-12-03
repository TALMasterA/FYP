package com.translator.TalknLearn.core.permissions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The "explain first, then ask" rule ([permissionStep]) and when to offer notifications. */
class PermissionFlowLogicTest {

    @Test
    fun `granted permission skips the explanation`() {
        assertEquals(PermissionStep.Granted, step(granted = true, rationale = false, asked = true))
    }

    @Test
    fun `first visit explains before Android asks`() {
        assertEquals(PermissionStep.Explain, step(granted = false, rationale = false, asked = false))
    }

    @Test
    fun `denied once still explains and can ask again`() {
        assertEquals(PermissionStep.Explain, step(granted = false, rationale = true, asked = true))
        assertEquals(PermissionStep.Explain, step(granted = false, rationale = true, asked = false))
    }

    @Test
    fun `asked and blocked by Android sends the user to Settings`() {
        assertEquals(PermissionStep.OpenSettings, step(granted = false, rationale = false, asked = true))
    }

    @Test
    fun `notification offer needs Android 13 and a signed-in user`() {
        assertTrue(offer())
        assertFalse(offer(sdkInt = 32))
        assertFalse(offer(loggedIn = false))
    }

    @Test
    fun `notification offer is made only once and only when it can still ask`() {
        assertFalse(offer(answeredBefore = true))
        assertFalse(offer(step = PermissionStep.Granted))
        assertFalse(offer(step = PermissionStep.OpenSettings))
    }

    private fun step(granted: Boolean, rationale: Boolean, asked: Boolean) =
        permissionStep(granted = granted, shouldShowRationale = rationale, askedBefore = asked)

    private fun offer(
        sdkInt: Int = 33,
        loggedIn: Boolean = true,
        step: PermissionStep = PermissionStep.Explain,
        answeredBefore: Boolean = false,
    ) = shouldOfferNotificationPermission(sdkInt, loggedIn, step, answeredBefore)
}
