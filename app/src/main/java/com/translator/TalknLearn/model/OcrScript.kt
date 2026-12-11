package com.translator.TalknLearn.model

/**
 * The ML Kit text recognizer (OCR script) used for a language.
 * `MLKitOcrRepository` picks its recognizer with [forLanguage], so this is
 * the one place that maps a language to a script.
 */
enum class OcrScript {
    LATIN,
    CHINESE,
    JAPANESE,
    KOREAN;

    companion object {
        /** Number of leading characters of a language code that decide the script ("zh-HK" -> "zh"). */
        private const val LANGUAGE_PREFIX_LENGTH = 2

        /** The script for [languageCode] (for example "zh-HK" or "ja-JP"). Unknown or missing codes use Latin. */
        fun forLanguage(languageCode: String?): OcrScript =
            when (languageCode?.lowercase()?.take(LANGUAGE_PREFIX_LENGTH)) {
                "zh" -> CHINESE
                "ja" -> JAPANESE
                "ko" -> KOREAN
                else -> LATIN
            }
    }
}
