package com.translator.TalknLearn.screens.wordbank

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.domain.learning.GenerationEligibility
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.ErrorStateView
import com.translator.TalknLearn.ui.components.FriendSelectorDialog
import com.translator.TalknLearn.ui.components.WordBankItemSkeleton

// Word Bank Screen - Main entry point for word bank feature
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordBankScreen(
    viewModel: WordBankViewModel,
    customWordsViewModel: CustomWordsViewModel,
    appLanguageState: AppLanguageState,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val customWordsState by customWordsViewModel.uiState.collectAsStateWithLifecycle()

    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    // Use cached languages from ViewModel instead of loading on composition
    val supportedLanguages = viewModel.supportedLanguages


    // Info dialog state
    var showInfoDialog by remember { mutableStateOf(false) }


    // Feedback goes to the app-wide snackbar host, so the detail view can no
    // longer cover it. Custom word errors: validation, duplicates, translation.
    AppSnackbarEffect(uiState.error?.resolve(t), isError = true, onShown = viewModel::clearError)
    AppSnackbarEffect(customWordsState.error?.resolve(t), isError = true) { customWordsViewModel.clearError() }
    AppSnackbarEffect(uiState.shareSuccessKey?.let(t)) { viewModel.clearShareMessages() }
    AppSnackbarEffect(uiState.shareError?.resolve(t), isError = true) { viewModel.clearShareMessages() }

    val selectedLanguage = uiState.selectedLanguageCode
    val currentWordBank = uiState.currentWordBank
    val isSignedOut = uiState.loadError?.key == UiTextKey.ErrorNotLoggedIn

    // Info dialog
    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text(t(UiTextKey.WordBankInfoTitle)) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(t(UiTextKey.WordBankInfoMessage))
                }
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text(t(UiTextKey.WordBankInfoGotItButton))
                }
            }
        )
    }

    val isInSubView = selectedLanguage != null || uiState.isCustomWordBankSelected
    val closeSubView = {
        viewModel.clearSelection()
        customWordsViewModel.clearSelection()
    }

    // System back closes the open word bank first, like the top-bar arrow.
    BackHandler(enabled = isInSubView, onBack = closeSubView)

    StandardScreenScaffold(
        title = t(UiTextKey.WordBankTitle),
        onBack = {
            if (isInSubView) closeSubView() else onBack()
        },
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            if (!isSignedOut) {
                IconButton(onClick = { viewModel.refreshLanguageCounts() }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = t(UiTextKey.ErrorRetryButton),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            IconButton(onClick = { showInfoDialog = true }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.WordBankInfoTitle),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading && !uiState.isGenerating -> {
                    // Show loading skeletons
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        repeat(5) {
                            WordBankItemSkeleton()
                        }
                    }
                }
                uiState.loadError != null -> {
                    ErrorStateView(
                        message = uiState.loadError?.resolve(t).orEmpty(),
                        retryLabel = t(UiTextKey.ErrorRetryButton),
                        onRetry = when {
                            isSignedOut -> null
                            selectedLanguage != null -> { { viewModel.selectLanguage(selectedLanguage) } }
                            else -> viewModel::refreshLanguageCounts
                        },
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
                uiState.isCustomWordBankSelected -> {
                    // Show custom word bank view (data from CustomWordsViewModel)
                    CustomWordBankView(
                        customWords = customWordsState.customWords,
                        isSpeaking = uiState.isSpeaking,
                        speakingItemId = uiState.speakingItemId,
                        speakingType = uiState.speakingType,
                        isTranslating = customWordsState.isTranslatingCustomWord,
                        onSpeakWord = { word, type -> viewModel.speakWord(word, type) },
                        onDeleteWord = { word ->
                            val realId = word.id.removePrefix("custom_")
                            customWordsViewModel.deleteCustomWord(realId)
                            viewModel.invalidateCustomWordsCount()
                        },
                        onUpdateWordLanguage = { word, targetLang ->
                            customWordsViewModel.updateCustomWordTargetLanguage(word, targetLang)
                            viewModel.invalidateCustomWordsCount()
                        },
                        onAddWord = { original, translated, pronunciation, example, sourceLang, targetLang ->
                            customWordsViewModel.addCustomWord(
                                originalWord = original,
                                translatedWord = translated,
                                pronunciation = pronunciation,
                                example = example,
                                sourceLang = sourceLang,
                                targetLang = targetLang
                            )
                            viewModel.invalidateCustomWordsCount()
                        },
                        onTranslate = { text, sourceLang, targetLang, onResult ->
                            customWordsViewModel.translateForCustomWord(text, sourceLang, targetLang, onResult)
                        },
                        supportedLanguages = supportedLanguages,
                        uiLanguageNameFor = uiLanguageNameFor,
                        t = t
                    )
                }
                selectedLanguage != null -> {
                    // One filter per language; it survives rotation and resets when the language changes.
                    var filter by rememberSaveable(selectedLanguage, stateSaver = WordBankFilter.Saver) {
                        mutableStateOf(WordBankFilter())
                    }

                    // Share: show friend selector when a word is pending share
                    uiState.pendingShareWord?.let { pendingWord ->
                        FriendSelectorDialog(
                            friends = uiState.friends,
                            isLoading = uiState.isSharing,
                            t = t,
                            onFriendSelected = { friendId -> viewModel.shareWord(pendingWord, friendId) },
                            onDismiss = { viewModel.setPendingShareWord(null) }
                        )
                    }

                    WordBankDetailView(
                        languageName = uiLanguageNameFor(selectedLanguage),
                        wordBank = currentWordBank,
                        generate = wordBankGenerateState(
                            hasWordBank = currentWordBank != null,
                            isGenerating = uiState.isGenerating,
                            canRegenerate = viewModel.canRegenerate(selectedLanguage),
                            newRecordCount = viewModel.getNewRecordCount(selectedLanguage),
                            currentHistoryCount = viewModel.getCurrentHistoryCount(selectedLanguage),
                            minRecords = GenerationEligibility.MIN_RECORDS_FOR_REGEN,
                        ),
                        speaking = WordBankSpeaking(
                            isSpeaking = uiState.isSpeaking,
                            itemId = uiState.speakingItemId,
                            type = uiState.speakingType,
                        ),
                        filter = filter,
                        actions = WordBankDetailActions(
                            onGenerate = { viewModel.generateWordBank(selectedLanguage) },
                            onCancel = { viewModel.cancelGeneration() },
                            onFilterChange = { filter = it },
                            onSpeakWord = { word, type -> viewModel.speakWord(word, type) },
                            onSpeakExample = { word -> viewModel.speakExample(word) },
                            onDeleteWord = { word -> viewModel.deleteWordFromBank(word.id, selectedLanguage) },
                            onShareWord = { word -> viewModel.setPendingShareWord(word) },
                        ),
                        t = t,
                    )
                }
                else -> {
                    LanguageSelectionView(
                        clusters = uiState.languageClusters,
                        uiLanguageNameFor = uiLanguageNameFor,
                        onSelectLanguage = { viewModel.selectLanguage(it) },
                        customWordsCount = uiState.customWordsCount,
                        onSelectCustomWordBank = {
                            viewModel.setCustomWordBankSelected(true)
                            customWordsViewModel.selectCustomWordBank()
                        },
                        onRefresh = { viewModel.refreshLanguageCounts() },
                        t = t
                    )
                }
            }
        }
    }
}
