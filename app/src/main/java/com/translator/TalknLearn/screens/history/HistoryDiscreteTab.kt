package com.translator.TalknLearn.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.LocalAppLanguageState
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.ui.components.EmptyStates

@Composable
fun HistoryDiscreteTab(
    records: List<TranslationRecord>,
    languageNameFor: (String) -> String,
    state: HistoryRecordState,
    actions: HistoryRecordActions,
    noRecordsText: String,
    modifier: Modifier = Modifier,
) {
    if (records.isEmpty()) {
        EmptyStates.NoHistory(
            t = rememberTranslator(LocalAppLanguageState.current),
            message = noRecordsText,
            modifier = Modifier.fillMaxSize()
        )
        return
    }

    HistoryList(
        records = records,
        languageNameFor = languageNameFor,
        state = state,
        actions = actions,
        modifier = modifier
    )
}

/** Single translations, newest first. History shows only the configured recent-record limit, so no "Load more". */
@Composable
fun HistoryList(
    records: List<TranslationRecord>,
    languageNameFor: (String) -> String,
    state: HistoryRecordState,
    actions: HistoryRecordActions,
    modifier: Modifier = Modifier,
) {
    val t = rememberTranslator(LocalAppLanguageState.current)
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(records, key = { it.id }) { rec ->
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.background)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    HistoryRecordHeader(rec = rec, state = state, actions = actions, t = t) {
                        Text(
                            text = "${languageNameFor(rec.sourceLang)} → ${languageNameFor(rec.targetLang)}",
                            modifier = Modifier.weight(1f),
                        )
                    }
                    HistoryRecordBody(rec = rec, state = state, actions = actions, t = t, textGap = 4.dp)
                }
            }
        }
    }
}
