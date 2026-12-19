package com.translator.TalknLearn.data.offline

/**
 * The languages that can be translated on the phone, without internet
 * (docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md §2). Each one is one ML Kit
 * language pack. [mlKitCode] is the `TranslateLanguage` code.
 *
 * One Chinese pack serves the app's three Chinese languages (zh-HK, zh-TW,
 * zh-CN); [ChineseScriptConverter] turns its output into the right script.
 */
enum class OfflineLanguage(val mlKitCode: String) {
    ENGLISH("en"),
    CHINESE("zh"),
    JAPANESE("ja"),
    ;

    /**
     * True when ML Kit needs this pack for every offline pair: it translates
     * through English, so English is never offered for deletion.
     */
    val isPivot: Boolean get() = this == ENGLISH

    companion object {
        /** The offline language for one of the app's language codes ("ja-JP"), or null if there is none. */
        fun forAppCode(code: String): OfflineLanguage? {
            val base = code.trim().substringBefore('-').substringBefore('_').lowercase()
            return when (base) {
                "en" -> ENGLISH
                "zh", "yue" -> CHINESE
                "ja" -> JAPANESE
                else -> null
            }
        }

        /** The offline language for an ML Kit code ("ja"), or null for languages the app does not offer offline. */
        fun forMlKitCode(code: String): OfflineLanguage? = entries.firstOrNull { it.mlKitCode == code }

        /**
         * The packs needed to translate [from] → [to] on the phone: both
         * languages plus English, which ML Kit uses in the middle.
         */
        fun packsFor(from: OfflineLanguage, to: OfflineLanguage): Set<OfflineLanguage> = setOf(from, to, ENGLISH)
    }
}
