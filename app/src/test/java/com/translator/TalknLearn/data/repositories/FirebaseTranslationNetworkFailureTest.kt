package com.translator.TalknLearn.data.repositories

import com.translator.TalknLearn.data.clients.CloudTranslatorClient
import com.translator.TalknLearn.data.cloud.LanguageDetectionCache
import com.translator.TalknLearn.data.cloud.TranslationCache
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.anyOrNull
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.doThrow
import org.mockito.kotlin.mock
import java.io.IOException

/**
 * Which Azure failures let the phone translate instead (plan §2.5):
 * network and busy errors do, real errors (invalid input) do not.
 */
class FirebaseTranslationNetworkFailureTest {

    // Mockito rejects checked exceptions for Kotlin functions, so the failures are RuntimeExceptions.
    private val translationCache: TranslationCache =
        mock { onBlocking { getCached(any(), any(), any()) } doReturn null }

    private fun repository(error: RuntimeException): FirebaseTranslationRepository {
        val client: CloudTranslatorClient = mock {
            onBlocking { translateText(any(), anyOrNull(), any()) } doThrow error
        }
        return FirebaseTranslationRepository(client, translationCache, mock<LanguageDetectionCache>())
    }

    @Test
    fun `an IO error under the wrapper is a network failure`() = runTest {
        val error = RuntimeException("Translation request failed.", IOException("Unable to resolve host"))
        val result = repository(error).translate(TEXT, FROM, TO)

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `a timeout message is a network failure`() = runTest {
        val result = repository(RuntimeException("Request timeout")).translate(TEXT, FROM, TO)

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `a rate limit is a busy failure`() = runTest {
        val result = repository(RuntimeException("resource-exhausted: rate limit")).translate(TEXT, FROM, TO)

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `invalid input is not a network failure`() = runTest {
        val result = repository(RuntimeException("invalid-argument: text too long")).translate(TEXT, FROM, TO)

        result as SpeechResult.Error
        assertFalse(result.isNetworkFailure)
        assertTrue(result.key == UiTextKey.ErrTranslationInvalidInput)
    }

    private companion object {
        const val TEXT = "Hello"
        const val FROM = "en-US"
        const val TO = "ja-JP"
    }
}
