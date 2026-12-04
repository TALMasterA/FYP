package com.translator.TalknLearn.model

import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey

sealed class SpeechResult {
    data class Success(
        val text: String,
        val detectedLanguage: String? = null,
        val detectedScore: Double? = null
    ) : SpeechResult()

    /**
     * [message] is English, for logs and checks. [key] is the same message in
     * the UI text tables; it is null for raw detail from a service.
     */
    data class Error(val message: String, val key: UiTextKey? = null) : SpeechResult() {
        constructor(key: UiTextKey) : this(BaseUiTexts[key.ordinal], key)

        /** This error as the `{detail}` of [template], in the user's UI language when it has a [key]. */
        fun status(template: UiTextKey): StatusText = StatusText.withDetail(template, message, key)
    }
}