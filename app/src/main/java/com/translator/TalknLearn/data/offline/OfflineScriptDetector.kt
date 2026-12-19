package com.translator.TalknLearn.data.offline

/**
 * Guesses the language of a text from its script, for "Detect language"
 * without internet (Azure detection is online only). Only the offline
 * languages are told apart, so this is enough (plan §2.5):
 *
 * - any kana (hiragana or katakana) → Japanese
 * - Han characters → Chinese
 * - Latin letters → English
 * - anything else → null, so the user picks the From language.
 */
object OfflineScriptDetector {

    fun detect(text: String): OfflineLanguage? {
        var han = 0
        var latin = 0
        var index = 0
        while (index < text.length) {
            val codePoint = text.codePointAt(index)
            when (Character.UnicodeScript.of(codePoint)) {
                Character.UnicodeScript.HIRAGANA,
                Character.UnicodeScript.KATAKANA -> return OfflineLanguage.JAPANESE
                Character.UnicodeScript.HAN -> han++
                Character.UnicodeScript.LATIN -> latin++
                else -> Unit
            }
            index += Character.charCount(codePoint)
        }
        return when {
            han > 0 -> OfflineLanguage.CHINESE
            latin > 0 -> OfflineLanguage.ENGLISH
            else -> null
        }
    }
}
