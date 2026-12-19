package com.translator.TalknLearn.data.offline

import openccjava.OpenCC
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Converts between Simplified and Traditional Chinese with OpenccJava
 * (OpenCC dictionaries, phrase by phrase; ADR 0009).
 *
 * ML Kit has one Chinese model (`zh`). Its output is turned into the script
 * of the app's target language, and Traditional input is turned into
 * Simplified first (plan §2.3). Both directions are safe whatever script the
 * model really uses: converting text that is already in the target script
 * leaves it as it is.
 *
 * The dictionaries (about 2.5 MB) load on first use, so call this off the
 * main thread. OpenCC instances are not documented as thread-safe, so every
 * call is synchronised; offline translations are short and rare.
 */
@Singleton
class ChineseScriptConverter @Inject constructor() {

    private val simplifiedToHongKong by lazy { OpenCC("s2hk") }
    private val simplifiedToTaiwan by lazy { OpenCC("s2twp") }
    private val traditionalToSimplified by lazy { OpenCC("t2s") }
    private val hongKongToSimplified by lazy { OpenCC("hk2s") }
    private val taiwanToSimplified by lazy { OpenCC("tw2sp") }

    /** The model's Chinese output in the script of [targetAppCode] (zh-HK, zh-TW or zh-CN). */
    @Synchronized
    fun toTargetScript(text: String, targetAppCode: String): String = when (targetAppCode) {
        HONG_KONG -> simplifiedToHongKong.convert(text)
        TAIWAN -> simplifiedToTaiwan.convert(text)
        else -> traditionalToSimplified.convert(text)
    }

    /** Chinese input in Simplified characters, which is what the model is given. */
    @Synchronized
    fun toSimplifiedInput(text: String, sourceAppCode: String): String = when (sourceAppCode) {
        HONG_KONG -> hongKongToSimplified.convert(text)
        TAIWAN -> taiwanToSimplified.convert(text)
        else -> traditionalToSimplified.convert(text)
    }

    /** True when the text has Traditional characters, so detection can pick a Traditional language. */
    @Synchronized
    fun looksTraditional(text: String): Boolean = traditionalToSimplified.convert(text) != text

    private companion object {
        const val HONG_KONG = "zh-HK"
        const val TAIWAN = "zh-TW"
    }
}
