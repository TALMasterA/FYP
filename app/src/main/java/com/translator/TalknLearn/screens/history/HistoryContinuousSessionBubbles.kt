package com.translator.TalknLearn.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.LocalAppLanguageState
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.TranslationRecord

/** One conversation session as chat bubbles: speaker A on the right, speaker B on the left. */
@Composable
fun HistoryContinuousSessionBubbles(
    records: List<TranslationRecord>,
    speakerAName: String,
    speakerBName: String,
    state: HistoryRecordState,
    actions: HistoryRecordActions,
    modifier: Modifier = Modifier,
) {
    val t = rememberTranslator(LocalAppLanguageState.current)
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(records, key = { it.id }) { rec ->
            val speaker = rec.speaker ?: if (rec.direction?.startsWith("A") == true) "A" else "B"
            val isFromA = speaker == "A"

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = if (isFromA) Arrangement.End else Arrangement.Start,
            ) {
                OutlinedCard(modifier = Modifier.fillMaxWidth(0.92f)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        HistoryRecordHeader(rec = rec, state = state, actions = actions, t = t, compact = true) {
                            Text(
                                text = if (isFromA) speakerAName else speakerBName,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        HistoryRecordBody(rec = rec, state = state, actions = actions, t = t, textGap = 6.dp)
                    }
                }
            }
        }
    }
}
