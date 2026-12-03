package com.translator.TalknLearn.screens.wordbank

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.R
import com.translator.TalknLearn.core.performance.rememberDebouncedValue
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AiModelAttribution
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Which word is being read aloud, if any. */
internal data class WordBankSpeaking(
    val isSpeaking: Boolean = false,
    val itemId: String? = null,
    val type: SpeakingType? = null,
)

/** Everything the word bank detail view can ask its screen to do. */
internal data class WordBankDetailActions(
    val onGenerate: () -> Unit = {},
    val onCancel: () -> Unit = {},
    val onFilterChange: (WordBankFilter) -> Unit = {},
    val onSpeakWord: (WordBankItem, SpeakingType) -> Unit = { _, _ -> },
    val onSpeakExample: (WordBankItem) -> Unit = {},
    val onDeleteWord: (WordBankItem) -> Unit = {},
    val onShareWord: ((WordBankItem) -> Unit)? = null,
)

private const val SEARCH_DEBOUNCE_MS = 300L

/**
 * One word bank as one scrolling list: the header with the single Generate
 * button scrolls away, the search and filter chips stay pinned at the top,
 * and every matching word follows (no pages).
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun WordBankDetailView(
    languageName: String,
    wordBank: WordBank?,
    generate: WordBankGenerateState,
    speaking: WordBankSpeaking,
    filter: WordBankFilter,
    actions: WordBankDetailActions,
    t: (UiTextKey) -> String,
) {
    var showRegenInfo by remember { mutableStateOf(false) }
    if (showRegenInfo) {
        AlertDialog(
            onDismissRequest = { showRegenInfo = false },
            title = { Text(t(UiTextKey.WordBankRegenInfoTitle)) },
            text = { Text(t(UiTextKey.WordBankRegenInfoMessage)) },
            confirmButton = {
                Button(onClick = { showRegenInfo = false }) { Text(t(UiTextKey.ActionConfirm)) }
            },
        )
    }

    val words = wordBank?.words.orEmpty()
    val keyword = rememberDebouncedValue(filter.keyword, SEARCH_DEBOUNCE_MS)
    val applied = filter.copy(keyword = keyword)
    val shownWords = remember(words, applied) { filterWords(words, applied) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        item(key = "header") {
            WordBankHeader(
                languageName = languageName,
                wordCount = words.size,
                model = wordBank?.lastGenerationModel,
                generate = generate,
                actions = actions,
                onShowRegenInfo = { showRegenInfo = true },
                t = t,
            )
        }
        if (words.isEmpty()) {
            item(key = "empty") { WordBankEmptyState(t) }
            return@LazyColumn
        }
        stickyHeader(key = "filters") {
            WordBankFilterBar(words = words, filter = filter, onFilterChange = actions.onFilterChange, t = t)
        }
        item(key = "count") {
            WordBankResultLine(
                shown = shownWords.size,
                total = words.size,
                filter = filter,
                onClear = { actions.onFilterChange(WordBankFilter()) },
                t = t,
            )
        }
        items(shownWords, key = { it.id }) { word ->
            Box(
                modifier = Modifier
                    .padding(horizontal = AppSpacing.large)
                    .animateItem(),
            ) {
                WordBankItemCard(
                    word = word,
                    isSpeaking = speaking.isSpeaking && speaking.itemId == word.id,
                    speakingType = if (speaking.itemId == word.id) speaking.type else null,
                    onSpeakOriginal = { actions.onSpeakWord(word, SpeakingType.ORIGINAL) },
                    onSpeakTranslated = { actions.onSpeakWord(word, SpeakingType.TRANSLATED) },
                    onSpeakExample = { actions.onSpeakExample(word) },
                    onDelete = { actions.onDeleteWord(word) },
                    onShare = actions.onShareWord?.let { callback -> { callback(word) } },
                    t = t,
                )
            }
        }
    }
}

@Composable
private fun WordBankHeader(
    languageName: String,
    wordCount: Int,
    model: String?,
    generate: WordBankGenerateState,
    actions: WordBankDetailActions,
    onShowRegenInfo: () -> Unit,
    t: (UiTextKey) -> String,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppSpacing.large)
            .padding(top = AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = languageName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                if (!generate.isFirstGeneration) {
                    Text(
                        text = "$wordCount ${t(UiTextKey.WordBankWordsCount)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            IconButton(onClick = onShowRegenInfo) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.WordBankRegenInfoTitle),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
        AiModelAttribution(model = model, labelRes = R.string.ai_latest_generation_model)
        GenerateControls(generate = generate, actions = actions, t = t)
    }
}

/** The one Generate / Refresh control, with the reason when it is off. */
@Composable
private fun GenerateControls(
    generate: WordBankGenerateState,
    actions: WordBankDetailActions,
    t: (UiTextKey) -> String,
) {
    if (generate.isGenerating) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            Button(onClick = {}, enabled = false, modifier = Modifier.weight(1f)) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(AppSpacing.small))
                Text(t(UiTextKey.WordBankGenerating))
            }
            OutlinedButton(
                onClick = actions.onCancel,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
            ) {
                Icon(imageVector = Icons.Default.Close, contentDescription = t(UiTextKey.ActionCancel))
            }
        }
    } else {
        val label = t(if (generate.isFirstGeneration) UiTextKey.WordBankGenerate else UiTextKey.WordBankRefresh)
        val icon = if (generate.isFirstGeneration) Icons.Default.AutoAwesome else Icons.Default.Refresh
        Button(onClick = actions.onGenerate, enabled = generate.enabled, modifier = Modifier.fillMaxWidth()) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(AppSpacing.small))
            Text(label)
        }
    }
    if (generate.recordsNeeded > 0 && !generate.isGenerating) {
        LinearProgressIndicator(progress = { generate.progress }, modifier = Modifier.fillMaxWidth())
        Text(
            text = t(UiTextKey.LearningProgressNeededTemplate).replace("{needed}", generate.recordsNeeded.toString()),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        )
    }
    generate.error?.let { error ->
        Text(text = error, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
    }
}

/** Search plus one row of chips: "All", the levels from easy to hard, then the categories. */
@Composable
private fun WordBankFilterBar(
    words: List<WordBankItem>,
    filter: WordBankFilter,
    onFilterChange: (WordBankFilter) -> Unit,
    t: (UiTextKey) -> String,
) {
    val difficulties = remember(words) { wordDifficulties(words) }
    val categories = remember(words) { wordCategories(words) }
    val keyboard = LocalSoftwareKeyboardController.current
    Surface(modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier.padding(vertical = AppSpacing.small),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
        ) {
            OutlinedTextField(
                value = filter.keyword,
                onValueChange = { onFilterChange(filter.copy(keyword = it)) },
                placeholder = { Text(t(UiTextKey.WordBankSearchHint)) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (filter.keyword.isNotEmpty()) {
                        IconButton(onClick = { onFilterChange(filter.copy(keyword = "")) }) {
                            Icon(Icons.Default.Clear, contentDescription = t(UiTextKey.WordBankClearSearch))
                        }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { keyboard?.hide() }),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppSpacing.large),
            )
            if (difficulties.isNotEmpty() || categories.isNotEmpty()) {
                FilterChipRow(
                    difficulties = difficulties,
                    categories = categories,
                    filter = filter,
                    onFilterChange = onFilterChange,
                    t = t,
                )
            }
        }
    }
}

@Composable
private fun FilterChipRow(
    difficulties: List<String>,
    categories: List<String>,
    filter: WordBankFilter,
    onFilterChange: (WordBankFilter) -> Unit,
    t: (UiTextKey) -> String,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = AppSpacing.large),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        item(key = "all") {
            FilterChip(
                selected = filter.category.isBlank() && filter.difficulty.isBlank(),
                onClick = { onFilterChange(filter.copy(category = "", difficulty = "")) },
                label = { Text(t(UiTextKey.WordBankFilterAll)) },
            )
        }
        items(difficulties, key = { "level_$it" }) { level ->
            val selected = filter.difficulty.equals(level, ignoreCase = true)
            FilterChip(
                selected = selected,
                onClick = { onFilterChange(filter.copy(difficulty = if (selected) "" else level)) },
                label = { Text(difficultyLabel(level, t)) },
            )
        }
        if (difficulties.isNotEmpty() && categories.isNotEmpty()) {
            item(key = "divider") {
                VerticalDivider(modifier = Modifier.height(24.dp))
            }
        }
        items(categories, key = { "category_$it" }) { category ->
            val selected = filter.category.equals(category, ignoreCase = true)
            FilterChip(
                selected = selected,
                onClick = { onFilterChange(filter.copy(category = if (selected) "" else category)) },
                label = { Text(category) },
            )
        }
    }
}

/** "N of M words" while a filter is on, with a way to clear it; a hint when nothing matches. */
@Composable
private fun WordBankResultLine(
    shown: Int,
    total: Int,
    filter: WordBankFilter,
    onClear: () -> Unit,
    t: (UiTextKey) -> String,
) {
    if (!filter.isActive) return
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppSpacing.large),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = t(UiTextKey.WordBankShowingTemplate)
                    .replace("{shown}", shown.toString())
                    .replace("{total}", total.toString()),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .weight(1f)
                    .semantics { liveRegion = LiveRegionMode.Polite },
            )
            TextButton(onClick = onClear) { Text(t(UiTextKey.WordBankClearFilters)) }
        }
        if (shown == 0) {
            Text(
                text = t(UiTextKey.WordBankFilterNoResults),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = AppSpacing.xxLarge),
            )
        }
    }
}

@Composable
private fun WordBankEmptyState(t: (UiTextKey) -> String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppSpacing.xxLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.LibraryBooks,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = t(UiTextKey.WordBankEmpty),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = t(UiTextKey.WordBankEmptyHint),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
