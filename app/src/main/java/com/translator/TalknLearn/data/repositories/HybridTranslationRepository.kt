package com.translator.TalknLearn.data.repositories

import com.translator.TalknLearn.core.AppLogger
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.azure.LanguageDisplayNames
import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.offline.ChineseScriptConverter
import com.translator.TalknLearn.data.offline.LanguagePackRepository
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.data.offline.OfflineScriptDetector
import com.translator.TalknLearn.data.offline.OnDeviceTranslator
import com.translator.TalknLearn.model.LocalizedException
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Finds an Azure translation saved earlier in [com.translator.TalknLearn.data.cloud.TranslationCache]. */
fun interface SavedTranslationLookup {
    suspend fun find(text: String, fromLanguage: String, toLanguage: String): String?
}

/**
 * The app's [TranslationRepository]: Azure ([cloud]) when online, the phone
 * (ML Kit) when offline (plan §2.5, ADR 0009).
 *
 * For one text:
 * 1. Online: Azure, as before. Its own cache is checked first. If Azure
 *    cannot be reached or is busy ([SpeechResult.Error.networkFailure]), the
 *    phone translates instead, when the packs are there. Other Azure errors
 *    (invalid input, not signed in, unsupported language) are shown as they are.
 * 2. Offline: an Azure result saved earlier is used first (best quality), then
 *    the phone. Azure is not called, so there is no long wait for its retries.
 *
 * Phone results are never written to the translation cache, so a weaker
 * offline result is not returned later when the phone is online.
 * Batch translation (photo blocks, chat messages): online it is one Azure
 * call, as before. Offline (Round 2) each text uses a saved Azure result or
 * the phone, and the first keyed error (for example a missing pack) stops
 * the batch as a [LocalizedException].
 */
class HybridTranslationRepository(
    private val cloud: TranslationRepository,
    private val savedTranslations: SavedTranslationLookup,
    private val network: NetworkStatus,
    private val languagePacks: LanguagePackRepository,
    private val onDeviceTranslator: OnDeviceTranslator,
    private val chineseConverter: ChineseScriptConverter,
    private val workDispatcher: CoroutineDispatcher = Dispatchers.Default,
) : TranslationRepository {

    override suspend fun translate(text: String, fromLanguage: String, toLanguage: String): SpeechResult {
        if (network.isOnline.value) {
            val online = cloud.translate(text, fromLanguage, toLanguage)
            if (online is SpeechResult.Error && online.networkFailure) {
                val onPhone = translateOnPhone(text, fromLanguage, toLanguage)
                // Only a phone translation replaces Azure's error; if the phone
                // cannot do it either, Azure's own error explains more.
                return if (onPhone is SpeechResult.Success) onPhone else online
            }
            return online
        }

        val sourceText = text.trim()
        if (sourceText.isEmpty()) return SpeechResult.Success("")
        val saved = findSaved(sourceText, fromLanguage, toLanguage)
        if (saved != null) return SpeechResult.Success(saved)
        return translateOnPhone(sourceText, fromLanguage, toLanguage)
    }

    @Suppress("TooGenericExceptionCaught") // a broken cache must not stop an offline translation
    private suspend fun findSaved(sourceText: String, fromLanguage: String, toLanguage: String): String? {
        return try {
            savedTranslations.find(sourceText, cacheLanguage(fromLanguage), cacheLanguage(toLanguage))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AppLogger.w(TAG, "Saved translation lookup failed", e)
            null
        }
    }

    override suspend fun translateBatch(
        texts: List<String>,
        fromLanguage: String,
        toLanguage: String,
    ): Result<Map<String, String>> {
        if (network.isOnline.value) return cloud.translateBatch(texts, fromLanguage, toLanguage)
        val result = LinkedHashMap<String, String>()
        for (text in texts.map { it.trim() }.filter { it.isNotEmpty() }.distinct()) {
            // One jump only (detekt LoopWithTooManyJumpStatements): the first keyed error stops the batch.
            result[text] = findSaved(text, fromLanguage, toLanguage)
                ?: when (val onPhone = translateOnPhone(text, fromLanguage, toLanguage)) {
                    is SpeechResult.Success -> onPhone.text
                    is SpeechResult.Error -> return Result.failure(
                        LocalizedException(onPhone.key ?: UiTextKey.OfflineTranslationFailed),
                    )
                }
        }
        return Result.success(result)
    }

    /** Online: Azure. Offline: a guess from the script, for the offline languages only. */
    override suspend fun detectLanguage(text: String): DetectedLanguage? {
        if (network.isOnline.value) return cloud.detectLanguage(text)
        val code = withContext(workDispatcher) { detectOffline(text.trim()) } ?: return null
        return DetectedLanguage(language = code, score = 0.0, isTranslationSupported = true)
    }

    /**
     * Translates on the phone. Returns a keyed error when the pair cannot be
     * done offline or a pack is missing, so the screen can say what to do.
     */
    private suspend fun translateOnPhone(text: String, fromLanguage: String, toLanguage: String): SpeechResult {
        val sourceText = text.trim()
        if (sourceText.isEmpty()) return SpeechResult.Success("")
        return withContext(workDispatcher) {
            val isAutoDetect = fromLanguage.isBlank() || fromLanguage.equals(AUTO, ignoreCase = true)
            val sourceCode = (if (isAutoDetect) detectOffline(sourceText) else fromLanguage)
                ?: return@withContext SpeechResult.Error(UiTextKey.OfflineNeedSourceLanguage)
            val detected = sourceCode.takeIf { isAutoDetect }
            if (sourceCode == toLanguage) {
                return@withContext SpeechResult.Success(sourceText, detectedLanguage = detected)
            }
            val from = OfflineLanguage.forAppCode(sourceCode)
            val to = OfflineLanguage.forAppCode(toLanguage)
            when {
                from == null || to == null -> SpeechResult.Error(UiTextKey.OfflineLanguageNotAvailable)
                // zh-HK, zh-TW and zh-CN: only the script changes, so no pack is needed.
                from == to -> runOnPhone(PhonePair(sourceCode, toLanguage, from, to), sourceText, detected)
                !languagePacks.hasPacksFor(from, to) -> SpeechResult.Error(UiTextKey.OfflinePackMissing)
                else -> runOnPhone(PhonePair(sourceCode, toLanguage, from, to), sourceText, detected)
            }
        }
    }

    /** One offline pair: the app's language codes and their packs. */
    private data class PhonePair(
        val sourceCode: String,
        val targetCode: String,
        val from: OfflineLanguage,
        val to: OfflineLanguage,
    )

    @Suppress("TooGenericExceptionCaught") // ML Kit and OpenCC fail with several exception types
    private suspend fun runOnPhone(pair: PhonePair, sourceText: String, detected: String?): SpeechResult {
        return try {
            val input = if (pair.from == OfflineLanguage.CHINESE) {
                chineseConverter.toSimplifiedInput(sourceText, pair.sourceCode)
            } else {
                sourceText
            }
            val output = if (pair.from == pair.to) input else onDeviceTranslator.translate(input, pair.from, pair.to)
            val translated = if (pair.to == OfflineLanguage.CHINESE) {
                chineseConverter.toTargetScript(output, pair.targetCode)
            } else {
                output
            }
            SpeechResult.Success(text = translated, detectedLanguage = detected, onDevice = true)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AppLogger.w(TAG, "On-device translation failed", e)
            SpeechResult.Error(UiTextKey.OfflineTranslationFailed)
        }
    }

    /** The app language code the script points to, or null when the script is not an offline language. */
    private fun detectOffline(text: String): String? = when (OfflineScriptDetector.detect(text)) {
        OfflineLanguage.JAPANESE -> JAPANESE_CODE
        OfflineLanguage.ENGLISH -> ENGLISH_CODE
        OfflineLanguage.CHINESE -> if (chineseConverter.looksTraditional(text)) HONG_KONG_CODE else SIMPLIFIED_CODE
        null -> null
    }

    /** The language code [FirebaseTranslationRepository] uses as a cache key ("" for auto-detect). */
    private fun cacheLanguage(code: String): String {
        val normalized = code.trim().replace('_', '-')
        if (normalized.isEmpty() || normalized.equals(AUTO, ignoreCase = true)) return ""
        return LanguageDisplayNames.mapDetectedToSupportedCode(normalized)
    }

    private companion object {
        const val TAG = "HybridTranslate"
        const val AUTO = "auto"
        const val ENGLISH_CODE = "en-US"
        const val JAPANESE_CODE = "ja-JP"
        const val HONG_KONG_CODE = "zh-HK"
        const val SIMPLIFIED_CODE = "zh-CN"
    }
}
