package com.translator.TalknLearn.utils

import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.firestore.FirebaseFirestoreException
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import java.io.IOException
import java.net.SocketTimeoutException
import java.util.concurrent.CancellationException
import java.util.concurrent.TimeoutException

/**
 * Maps exceptions to user-friendly error messages.
 * Prevents exposing internal technical details to the end user.
 *
 * This utility sanitizes error messages to avoid information disclosure while
 * providing meaningful feedback to users.
 */
object ErrorMessageMapper {

    /**
     * Maps a throwable to a user-friendly error message in English.
     *
     * Screens should prefer [mapKey], which gives a key the screen shows in
     * the user's UI language. This English form is the same text.
     *
     * @param throwable The exception to map
     * @return A sanitized, user-friendly error message
     */
    fun map(throwable: Throwable?): String = BaseUiTexts[mapKey(throwable).ordinal]

    /**
     * Maps a throwable to the [UiTextKey] of a user-friendly error message.
     *
     * @param throwable The exception to map
     * @return The key of a sanitized, user-friendly error message
     */
    fun mapKey(throwable: Throwable?): UiTextKey {
        return when (throwable) {
            null -> UiTextKey.ErrUnknown

            // Network Errors
            is IOException, is SocketTimeoutException -> UiTextKey.ErrNetworkFailed

            is TimeoutException -> UiTextKey.ErrOperationTimedOut

            // Cancellation
            is CancellationException -> UiTextKey.ErrCancelled

            // Firebase Auth Errors
            is FirebaseAuthException -> mapAuthErrorKey(throwable)

            // Firebase Firestore Errors
            is FirebaseFirestoreException -> mapFirestoreErrorKey(throwable)

            // Generic
            else -> UiTextKey.ErrUnexpected
        }
    }

    /**
     * Maps raw Azure Speech error details to the key of a user-friendly message.
     *
     * @param errorDetails The raw error details from Azure Speech SDK
     */
    fun speechRecognitionErrorKey(errorDetails: String): UiTextKey {
        fun has(text: String) = errorDetails.contains(text, ignoreCase = true)
        return when {
            has("network") || has("connection") -> UiTextKey.ErrNetworkFailed
            has("timeout") -> UiTextKey.ErrSpeechTimedOut
            has("NoMatch") -> UiTextKey.ErrSpeechNoMatch
            has("BadRequest") -> UiTextKey.ErrSpeechBadRequest
            has("Forbidden") || has("Unauthorized") -> UiTextKey.ErrAuthFailed
            else -> UiTextKey.ErrSpeechFailed
        }
    }

    /**
     * Maps a raw translation service error to the key of a user-friendly message.
     *
     * @param errorMessage The raw error message from translation service
     */
    fun translationErrorKey(errorMessage: String): UiTextKey {
        fun has(text: String) = errorMessage.contains(text, ignoreCase = true)
        return when {
            has("network") || has("connection") -> UiTextKey.ErrNetworkFailed
            has("timeout") -> UiTextKey.ErrTranslationTimedOut
            has("rate limit") || has("quota") || has("resource-exhausted") || has("429") -> UiTextKey.ErrServiceBusy
            has("unauthenticated") || has("unauthorized") || has("permission") -> UiTextKey.ErrTranslationUnavailable
            has("invalid") -> UiTextKey.ErrTranslationInvalidInput
            else -> UiTextKey.ErrTranslationFailed
        }
    }

    /**
     * Maps a raw OCR error to the key of a user-friendly message.
     *
     * @param errorMessage The raw error message from OCR service
     */
    fun ocrErrorKey(errorMessage: String): UiTextKey = when {
        errorMessage.contains("no text", ignoreCase = true) -> UiTextKey.ErrOcrNoText
        errorMessage.contains("failed to load", ignoreCase = true) -> UiTextKey.ErrOcrLoadFailed
        else -> UiTextKey.ErrOcrFailed
    }

    private fun mapAuthErrorKey(e: FirebaseAuthException): UiTextKey {
        return when (e.errorCode) {
            "ERROR_INVALID_EMAIL" -> UiTextKey.ErrAuthInvalidEmail
            "ERROR_WRONG_PASSWORD" -> UiTextKey.ErrAuthWrongPassword
            "ERROR_USER_NOT_FOUND" -> UiTextKey.ErrAuthUserNotFound
            "ERROR_USER_DISABLED" -> UiTextKey.ErrAuthUserDisabled
            "ERROR_TOO_MANY_REQUESTS" -> UiTextKey.ErrAuthTooManyRequests
            "ERROR_EMAIL_ALREADY_IN_USE" -> UiTextKey.ErrAuthEmailInUse
            else -> UiTextKey.ErrAuthFailed
        }
    }

    private fun mapFirestoreErrorKey(e: FirebaseFirestoreException): UiTextKey {
        return when (e.code) {
            FirebaseFirestoreException.Code.PERMISSION_DENIED -> UiTextKey.ErrDbPermission
            FirebaseFirestoreException.Code.UNAVAILABLE -> UiTextKey.ErrDbUnavailable
            else -> UiTextKey.ErrDbGeneric
        }
    }
}
