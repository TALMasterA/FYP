package com.translator.TalknLearn.core.security

import org.junit.Assert.assertEquals
import org.junit.Test

class PersistentRateLimiterTest {
    @Test
    fun `persisted scope names stay stable`() {
        assertEquals("login", PersistentRateLimiter.SCOPE_LOGIN)
        assertEquals("pwreset", PersistentRateLimiter.SCOPE_PASSWORD_RESET)
        assertEquals("chatmsg", PersistentRateLimiter.SCOPE_CHAT_MESSAGE)
        assertEquals("feedback", PersistentRateLimiter.SCOPE_FEEDBACK)
    }
}
