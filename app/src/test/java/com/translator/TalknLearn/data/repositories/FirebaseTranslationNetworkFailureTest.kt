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
import org.mockito.kotlin.onBlocking
import java.io.IOException

/**
 * Which Azure failures let the phone translate instead (plan §2.5):
 * network and busy errors do, real errors (invalid input) do not.
 */
class FirebaseTranslationNetworkFailureTest {

    private val translationCache: TranslationCache =
        mock { onBlocking { getCached(any(), any(), any()) } doReturn null }

    private fun repository(error: Exception): FirebaseTranslationRepository {
        val client: CloudTranslatorClient = mock {
            onBlocking { translateText(any(), anyOrNull(), any()) } doThrow error
        }
        return FirebaseTranslationRepository(client, translationCache, mock<LanguageDetectionCache>())
    }

    @Test
    fun `an IO error under the wrapper is a network failure`() = runTest {
        val result = repository(Exception("Translation request failed.", IOException("Unable to resolve host")))
            .translate("Hello", "en-US", "ja-JP")

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `a timeout message is a network failure`() = runTest {
        val result = repository(Exception("Request timeout")).translate("Hello", "en-US", "ja-JP")

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `a rate limit is a busy failure`() = runTest {
        val result = repository(Exception("resource-exhausted: rate limit")).translate("Hello", "en-US", "ja-JP")

        assertTrue((result as SpeechResult.Error).isNetworkFailure)
    }

    @Test
    fun `invalid input is not a network failure`() = runTest {
        val result = repository(Exception("invalid-argument: text too long")).translate("Hello", "en-US", "ja-JP")

        result as SpeechResult.Error
        assertFalse(result.isNetworkFailure)
        assertTrue(result.key == UiTextKey.ErrTranslationInvalidInput)
    }
}
