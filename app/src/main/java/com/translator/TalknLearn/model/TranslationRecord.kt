package com.translator.TalknLearn.model

import androidx.compose.runtime.Immutable
import com.google.firebase.Timestamp

@Immutable
data class TranslationRecord(
    val id: String = "",
    val userId: String = "",
    val sourceText: String = "",
    val targetText: String = "",
    val sourceLang: String = "",
    val targetLang: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val mode: String = "",
    val sessionId: String = "",      // same for all items in one continuous session
    val speaker: String? = null,        // "A" or "B" for continuous
    val direction: String? = null,      // e.g. "A_to_B", "B_to_A"
    val sequence: Long? = null,         // index inside one session if needed
    val engine: String? = null,         // "on_device" for an offline (ML Kit) translation; null for Azure
) {
    companion object {
        /** [engine] of a translation done on the phone without internet (ADR 0009). */
        const val ENGINE_ON_DEVICE = "on_device"
    }
}