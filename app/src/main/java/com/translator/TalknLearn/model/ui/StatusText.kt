package com.translator.TalknLearn.model.ui

/**
 * A short status line that a ViewModel emits and a screen shows in the
 * user's UI language.
 *
 * [key] points to a template in the UiText tables. Each `{name}` in the
 * template is replaced by `args[name]`. Args carry data only (an error
 * detail from a service, a language name, a number), never English UI text,
 * so the whole line follows the selected UI language.
 *
 * Example: `StatusText(UiTextKey.SpeechStatusDetected, mapOf("language" to "Japanese"))`
 * with the template "Detected: {language}" shows "Detected: Japanese".
 *
 * [keyArgs] fill a `{name}` with another UI text, also in the user's UI
 * language (for example a known error message inside "Recognition error: {detail}").
 */
data class StatusText(
    val key: UiTextKey,
    val args: Map<String, String> = emptyMap(),
    val keyArgs: Map<String, UiTextKey> = emptyMap(),
) {
    /** Builds the final text with the screen's translator [t]. */
    fun resolve(t: (UiTextKey) -> String): String {
        val values = args + keyArgs.mapValues { (_, value) -> t(value) }
        return values.entries.fold(t(key)) { text, (name, value) -> text.replace("{$name}", value) }
    }

    companion object {
        /**
         * Wraps text that is already final, such as an error detail from a
         * service or a validation message. Use it only for data, never for
         * English UI text that should have its own key.
         */
        fun raw(text: String): StatusText = StatusText(UiTextKey.StatusRaw, mapOf("detail" to text))

        /**
         * [template] with its `{detail}` filled by [detailKey] in the UI
         * language, or by the raw [detail] when the error has no key.
         */
        fun withDetail(template: UiTextKey, detail: String, detailKey: UiTextKey?): StatusText =
            if (detailKey != null) {
                StatusText(template, keyArgs = mapOf("detail" to detailKey))
            } else {
                StatusText(template, mapOf("detail" to detail))
            }
    }
}
