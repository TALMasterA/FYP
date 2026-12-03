package com.translator.TalknLearn.screens.login

import androidx.compose.runtime.saveable.Saver
import com.translator.TalknLearn.core.security.ValidationResult
import com.translator.TalknLearn.core.security.validatePassword
import com.translator.TalknLearn.model.ui.UiTextKey

/** What the user typed on the Login screen, and which mode it is in. */
internal data class LoginFormState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLogin: Boolean = true,
    val passwordVisible: Boolean = false,
    val confirmVisible: Boolean = false,
) {
    /** Switches between Login and Register. The confirm field starts empty again. */
    fun toggleMode(): LoginFormState = copy(isLogin = !isLogin, confirmPassword = "", confirmVisible = false)
}

/**
 * Keeps only the email and the mode across rotation and process death.
 * Passwords are never written to the saved-state bundle.
 */
internal val LoginFormSaver: Saver<LoginFormState, Any> = Saver(
    save = { listOf(it.email, it.isLogin) },
    restore = { saved ->
        val values = saved as List<*>
        LoginFormState(email = values[0] as String, isLogin = values[1] as Boolean)
    },
)

/** The text field an error belongs to. */
internal enum class LoginField { Email, Password, Confirm }

/**
 * The field that [key] is about, so the error shows under that field.
 * Null means a general error (wrong sign-in, too many tries, Google), shown
 * in a card above the form.
 */
internal fun loginFieldFor(key: UiTextKey): LoginField? = when (key) {
    UiTextKey.AuthMsgEmailEmpty,
    UiTextKey.AuthMsgEmailInvalid,
    UiTextKey.ErrAuthInvalidEmail,
    UiTextKey.ErrAuthUserNotFound,
    -> LoginField.Email
    UiTextKey.ErrAuthWrongPassword,
    UiTextKey.AuthErrorPasswordTooShort,
    -> LoginField.Password
    UiTextKey.AuthErrorPasswordsMismatch -> LoginField.Confirm
    else -> null
}

/** The first problem with a new password, or null. A mismatch is checked before the length. */
internal fun registerFormError(password: String, confirmPassword: String): UiTextKey? = when {
    password.trim() != confirmPassword.trim() -> UiTextKey.AuthErrorPasswordsMismatch
    validatePassword(password) is ValidationResult.Invalid -> UiTextKey.AuthErrorPasswordTooShort
    else -> null
}

/**
 * True when the edit from [before] to [after] should clear the error [key].
 * A field error goes when its own field changes; a general error goes when
 * any field changes. Switching mode always clears it.
 */
internal fun errorClearedByEdit(before: LoginFormState, after: LoginFormState, key: UiTextKey): Boolean {
    if (before.isLogin != after.isLogin) return true
    val emailChanged = before.email != after.email
    val passwordChanged = before.password != after.password
    val confirmChanged = before.confirmPassword != after.confirmPassword
    return when (loginFieldFor(key)) {
        LoginField.Email -> emailChanged
        LoginField.Password -> passwordChanged
        LoginField.Confirm -> confirmChanged || passwordChanged
        null -> emailChanged || passwordChanged || confirmChanged
    }
}
