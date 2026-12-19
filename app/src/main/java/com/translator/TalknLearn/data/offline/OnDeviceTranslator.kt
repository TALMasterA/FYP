package com.translator.TalknLearn.data.offline

import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.tasks.await

/** Translates on the phone with downloaded packs. Faked in tests. */
interface OnDeviceTranslator {
    /** Translates [text]; throws if a pack is missing or ML Kit fails. */
    suspend fun translate(text: String, from: OfflineLanguage, to: OfflineLanguage): String

    /** Frees the models held in memory, for example after a pack was deleted. */
    fun closeAll()
}

/**
 * [OnDeviceTranslator] on ML Kit Translation. It keeps one [Translator] per
 * language pair, because creating one loads its models, and closes them all
 * in [closeAll] (ML Kit asks apps to close translators they no longer use).
 */
class MlKitOnDeviceTranslator : OnDeviceTranslator {

    private val translators = mutableMapOf<Pair<OfflineLanguage, OfflineLanguage>, Translator>()

    override suspend fun translate(text: String, from: OfflineLanguage, to: OfflineLanguage): String {
        return translatorFor(from, to).translate(text).await()
    }

    @Synchronized
    private fun translatorFor(from: OfflineLanguage, to: OfflineLanguage): Translator =
        translators.getOrPut(from to to) {
            val options = TranslatorOptions.Builder()
                .setSourceLanguage(from.mlKitCode)
                .setTargetLanguage(to.mlKitCode)
                .build()
            Translation.getClient(options)
        }

    @Synchronized
    override fun closeAll() {
        translators.values.forEach { it.close() }
        translators.clear()
    }
}
