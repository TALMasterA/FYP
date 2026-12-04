package com.translator.TalknLearn.model

import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey

/**
 * A failure whose message has a UI text [key], so a screen can show it in the
 * user's UI language. The exception message is the English text, for logs.
 */
class LocalizedException(val key: UiTextKey) : Exception(BaseUiTexts[key.ordinal])
