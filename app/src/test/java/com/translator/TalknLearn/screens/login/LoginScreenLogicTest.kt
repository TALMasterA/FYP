package com.translator.TalknLearn.screens.login

import android.content.Context
import android.content.res.Resources
import androidx.compose.runtime.saveable.SaverScope
import com.translator.TalknLearn.model.ui.UiTextKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

/** The pure Login rules in LoginForm.kt, plus the Google client id lookup. */
class LoginScreenLogicTest {

    private val filled = LoginFormState(email = "a@b.com", password = "secret12", confirmPassword = "secret12")

    // ── Which field an error belongs to ────────────────────────────

    @Test
    fun `email errors go under the email field`() {
        listOf(
            UiTextKey.AuthMsgEmailEmpty,
            UiTextKey.AuthMsgEmailInvalid,
            UiTextKey.ErrAuthInvalidEmail,
            UiTextKey.ErrAuthUserNotFound,
        ).forEach { assertEquals(it.name, LoginField.Email, loginFieldFor(it)) }
    }

    @Test
    fun `password errors go under the password field`() {
        assertEquals(LoginField.Password, loginFieldFor(UiTextKey.ErrAuthWrongPassword))
        assertEquals(LoginField.Password, loginFieldFor(UiTextKey.AuthErrorPasswordTooShort))
    }

    @Test
    fun `a mismatch goes under the confirm field`() {
        assertEquals(LoginField.Confirm, loginFieldFor(UiTextKey.AuthErrorPasswordsMismatch))
    }

    @Test
    fun `other errors are general and go in the card`() {
        listOf(
            UiTextKey.ErrAuthTooManyRequests,
            UiTextKey.AuthMsgTooManyLogins,
            UiTextKey.AuthMsgGoogleNotConfigured,
            UiTextKey.AuthRegistrationDisabled,
            UiTextKey.ErrAuthFailed,
        ).forEach { assertNull(it.name, loginFieldFor(it)) }
    }

    // ── Register checks ────────────────────────────────────────────

    @Test
    fun `register passes with matching valid passwords`() {
        assertNull(registerFormError("secret12", "secret12"))
    }

    @Test
    fun `register finds a mismatch`() {
        assertEquals(UiTextKey.AuthErrorPasswordsMismatch, registerFormError("secret12", "secret13"))
    }

    @Test
    fun `register finds a short password`() {
        assertEquals(UiTextKey.AuthErrorPasswordTooShort, registerFormError("short", "short"))
    }

    @Test
    fun `register checks the mismatch before the length`() {
        assertEquals(UiTextKey.AuthErrorPasswordsMismatch, registerFormError("short", "other"))
    }

    @Test
    fun `register ignores spaces around the confirm password`() {
        assertNull(registerFormError("secret12", " secret12 "))
    }

    // ── When an edit clears an error ───────────────────────────────

    @Test
    fun `a field error clears only when its own field changes`() {
        val key = UiTextKey.ErrAuthWrongPassword
        assertFalse(errorClearedByEdit(filled, filled.copy(email = "x@b.com"), key))
        assertFalse(errorClearedByEdit(filled, filled.copy(passwordVisible = true), key))
        assertTrue(errorClearedByEdit(filled, filled.copy(password = "secret1"), key))
    }

    @Test
    fun `a confirm error also clears when the password changes`() {
        val key = UiTextKey.AuthErrorPasswordsMismatch
        assertTrue(errorClearedByEdit(filled, filled.copy(password = "x"), key))
        assertTrue(errorClearedByEdit(filled, filled.copy(confirmPassword = "x"), key))
        assertFalse(errorClearedByEdit(filled, filled.copy(email = "x"), key))
    }

    @Test
    fun `a general error clears on any text change but not on show password`() {
        val key = UiTextKey.ErrAuthTooManyRequests
        assertTrue(errorClearedByEdit(filled, filled.copy(email = "x"), key))
        assertTrue(errorClearedByEdit(filled, filled.copy(password = "x"), key))
        assertFalse(errorClearedByEdit(filled, filled.copy(passwordVisible = true), key))
    }

    @Test
    fun `switching mode clears any error`() {
        assertTrue(errorClearedByEdit(filled, filled.toggleMode(), UiTextKey.AuthMsgEmailEmpty))
    }

    // ── Form state ─────────────────────────────────────────────────

    @Test
    fun `toggleMode switches mode and empties the confirm field`() {
        val register = filled.copy(isLogin = false, confirmVisible = true).toggleMode()
        assertTrue(register.isLogin)
        assertEquals("", register.confirmPassword)
        assertFalse(register.confirmVisible)
        assertEquals(filled.email, register.email)
        assertEquals(filled.password, register.password)
    }

    @Test
    fun `the saver keeps the email and mode but never the passwords`() {
        val scope = SaverScope { true }
        val saved = with(LoginFormSaver) { scope.save(filled.copy(isLogin = false, passwordVisible = true)) }!!
        assertFalse(saved.toString().contains("secret12"))
        val restored = LoginFormSaver.restore(saved)!!
        assertEquals(LoginFormState(email = "a@b.com", isLogin = false), restored)
    }

    // ── Google client id ───────────────────────────────────────────

    @Test
    fun `resolveGoogleWebClientId returns null when generated resource is missing`() {
        val resources = mock(Resources::class.java)
        val context = mock(Context::class.java)

        `when`(context.resources).thenReturn(resources)
        `when`(context.packageName).thenReturn("com.translator.TalknLearn")
        `when`(
            resources.getIdentifier("default_web_client_id", "string", "com.translator.TalknLearn"),
        ).thenReturn(0)

        assertNull(resolveGoogleWebClientId(context))
    }

    @Test
    fun `resolveGoogleWebClientId trims configured client id`() {
        val resources = mock(Resources::class.java)
        val context = mock(Context::class.java)

        `when`(context.resources).thenReturn(resources)
        `when`(context.packageName).thenReturn("com.translator.TalknLearn")
        `when`(
            resources.getIdentifier("default_web_client_id", "string", "com.translator.TalknLearn"),
        ).thenReturn(123)
        `when`(context.getString(123)).thenReturn("  test-client-id  ")

        assertEquals("test-client-id", resolveGoogleWebClientId(context))
    }
}
