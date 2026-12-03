package com.translator.TalknLearn.screens.speech

import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.model.TranslationRecord

/** The source "language" that asks Azure to detect what was said or typed. */
internal const val AUTO_DETECT_LANGUAGE = "auto"

/** How many recent translations the Translate screen lists when no result is shown. */
internal const val TRANSLATE_RECENT_LIMIT = 5

/**
 * The languages the Translate screen starts with.
 *
 * Each saved code is used only if it is still supported (a code can be
 * removed from the Azure list in a later version). Otherwise that side falls
 * back to [defaults]. A target equal to the source is not useful, so it
 * falls back too.
 */
internal fun resolveTranslateLanguages(
    saved: TranslateLanguages?,
    supported: List<String>,
    defaults: TranslateLanguages,
): TranslateLanguages {
    val source = saved?.source?.takeIf { it == AUTO_DETECT_LANGUAGE || it in supported } ?: defaults.source
    val target = saved?.target?.takeIf { it in supported && it != source } ?: defaults.target
    return TranslateLanguages(source, target)
}

/** The language to store with a saved translation, or null while it is still unknown ("auto"). */
internal fun knownSourceLanguage(selected: String, detected: String?): String? =
    (detected ?: selected).takeIf { it != AUTO_DETECT_LANGUAGE && it.isNotBlank() }

/** The text sent to the Android share sheet: the original, then the translation. */
internal fun translationShareText(source: String, target: String): String =
    listOf(source.trim(), target.trim()).filter { it.isNotEmpty() }.joinToString("\n")

/** A saved translation as the item that Save, Add to my words and Send to friend take. */
internal fun TranslationRecord.toTranslationToSave(): TranslationToSave =
    TranslationToSave(sourceText, targetText, sourceLang, targetLang)
