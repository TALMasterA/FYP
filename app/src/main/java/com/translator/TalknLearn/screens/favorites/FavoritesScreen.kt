package com.translator.TalknLearn.screens.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.HapticFeedback
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberHapticFeedback
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.EmptyStateView
import com.translator.TalknLearn.ui.components.EmptyStates
import com.translator.TalknLearn.ui.components.TranslationCardSkeleton
import com.translator.TalknLearn.ui.theme.AppSpacing
import kotlinx.coroutines.delay
import java.io.Serializable

/** How long the pull-to-refresh spinner stays, so a fast refresh is still visible. */
private const val REFRESH_SPINNER_MS = 600L

private const val TAB_RECORDS = 0

/** Screen-only choices that are not in the ViewModel: the tab, the pair filter, and refreshing. */
data class FavoritesViewState(
    val selectedTab: Int = TAB_RECORDS,
    val chosenPairKey: String? = null,
    val isRefreshing: Boolean = false,
)

/**
 * The phrasebook: saved translations with notes, filtered by language pair,
 * and saved conversations on a second tab.
 */
@Composable
fun FavoritesScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, languageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    val haptic = rememberHapticFeedback()

    var isRefreshing by remember { mutableStateOf(false) }
    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            viewModel.refresh()
            delay(REFRESH_SPINNER_MS)
            isRefreshing = false
        }
    }
    var selectedTab by rememberSaveable { mutableIntStateOf(TAB_RECORDS) }
    var chosenPairKey by rememberSaveable { mutableStateOf<String?>(null) }
    var dialog by rememberSaveable { mutableStateOf<FavoritesDialog>(FavoritesDialog.None) }

    AppSnackbarEffect(message = uiState.message?.resolve(t), onShown = viewModel::clearMessage)
    AppSnackbarEffect(message = uiState.error?.resolve(t), isError = true, onShown = viewModel::clearError)

    val totalSelected = uiState.selectedRecordIds.size + uiState.selectedSessionIds.size
    FavoritesDialogs(
        dialog = dialog,
        favorites = uiState.favorites,
        totalSelected = totalSelected,
        t = t,
        viewModel = viewModel,
        onClose = { dialog = FavoritesDialog.None },
    )

    val actions = favoritesListActions(
        viewModel = viewModel,
        haptic = haptic,
        onEditNote = { favorite -> dialog = FavoritesDialog.EditNote(favorite.id) },
        onSelectPair = { key -> chosenPairKey = key },
        onSelectTab = { tab -> selectedTab = tab },
        onRefresh = { isRefreshing = true },
    )

    StandardScreenScaffold(
        title = t(UiTextKey.FavoritesTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            FavoritesTopActions(
                isDeleting = uiState.isDeleting,
                isDeleteMode = uiState.isDeleteMode,
                t = t,
                onInfo = { dialog = FavoritesDialog.Info },
                onDelete = {
                    haptic.click()
                    when {
                        !uiState.isDeleteMode -> viewModel.toggleDeleteMode()
                        totalSelected > 0 -> dialog = FavoritesDialog.DeleteConfirm
                        else -> viewModel.exitDeleteMode()
                    }
                },
            )
        },
    ) { padding ->
        FavoritesContent(
            state = uiState,
            view = FavoritesViewState(selectedTab, chosenPairKey, isRefreshing),
            languageNameFor = languageNameFor,
            t = t,
            actions = actions,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        )
    }
}

/** The tabs and the list below them. Stateless, so screenshot tests can draw it. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FavoritesContent(
    state: FavoritesUiState,
    view: FavoritesViewState,
    languageNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    actions: FavoritesListActions,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        TabRow(selectedTabIndex = view.selectedTab, containerColor = MaterialTheme.colorScheme.background) {
            listOf(UiTextKey.FavoritesTabRecords, UiTextKey.FavoritesTabSessions).forEachIndexed { index, key ->
                Tab(
                    selected = view.selectedTab == index,
                    onClick = { actions.onSelectTab(index) },
                    text = { Text(t(key)) },
                )
            }
        }
        PullToRefreshBox(
            isRefreshing = view.isRefreshing,
            onRefresh = actions.onRefresh,
            modifier = Modifier.weight(1f),
        ) {
            val showRecords = view.selectedTab == TAB_RECORDS
            when {
                state.isLoading -> FavoritesLoading()
                showRecords && state.favorites.isEmpty() -> EmptyStates.NoFavorites(
                    t = t,
                    message = t(UiTextKey.FavoritesEmpty),
                    modifier = Modifier.fillMaxSize(),
                )
                showRecords -> FavoriteRecordsList(state, view.chosenPairKey, languageNameFor, t, actions)
                state.sessions.isEmpty() -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    EmptyStateView(
                        icon = Icons.Filled.Forum,
                        title = t(UiTextKey.FavoritesSessionsEmpty),
                        message = t(UiTextKey.FavoritesSessionsEmpty),
                    )
                }
                else -> FavoriteSessionsList(state, t, actions)
            }
        }
    }
}

private val ListPadding = PaddingValues(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small)

@Composable
private fun FavoritesLoading() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(ListPadding),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        repeat(3) { TranslationCardSkeleton() }
    }
}

/**
 * All loaded favorites in one scrolling list. The pair filter shows only when
 * there is more than one pair; "Load more" is the last item while more exist.
 */
@Composable
private fun FavoriteRecordsList(
    state: FavoritesUiState,
    chosenPairKey: String?,
    languageNameFor: (String) -> String,
    t: (UiTextKey) -> String,
    actions: FavoritesListActions,
) {
    val pairs = favoriteLanguagePairs(state.favorites)
    val activeKey = activeFavoritePair(pairs, chosenPairKey)
    val shown = filterFavoritesByPair(state.favorites, activeKey)
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = ListPadding,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        if (pairs.size > 1) {
            item(key = "pair_filter") {
                FavoritePairFilter(
                    pairs = pairs,
                    activeKey = activeKey,
                    languageNameFor = languageNameFor,
                    t = t,
                    onSelect = actions.onSelectPair,
                )
            }
        }
        items(shown, key = { it.id }) { favorite ->
            FavoriteCard(
                favorite = favorite,
                languageNameFor = languageNameFor,
                t = t,
                speakingId = state.speakingId,
                selection = deleteSelection(state.isDeleteMode, favorite.id in state.selectedRecordIds),
                actions = actions,
            )
        }
        if (state.hasMore) {
            item(key = "load_more") {
                OutlinedButton(onClick = actions.onLoadMore, modifier = Modifier.fillMaxWidth()) {
                    Text(t(UiTextKey.FavoritesLoadMore))
                }
            }
        }
    }
}

@Composable
private fun FavoriteSessionsList(state: FavoritesUiState, t: (UiTextKey) -> String, actions: FavoritesListActions) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = ListPadding,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        items(state.sessions, key = { it.id }) { session ->
            FavoriteSessionCard(
                session = session,
                t = t,
                speakingId = state.speakingId,
                selection = deleteSelection(state.isDeleteMode, session.id in state.selectedSessionIds),
                actions = actions,
            )
        }
    }
}

@Composable
private fun FavoritesTopActions(
    isDeleting: Boolean,
    isDeleteMode: Boolean,
    t: (UiTextKey) -> String,
    onInfo: () -> Unit,
    onDelete: () -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onInfo) {
            Icon(imageVector = Icons.Filled.Info, contentDescription = t(UiTextKey.FavoritesInfoTitle))
        }
        if (isDeleting) {
            CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
        } else {
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = if (isDeleteMode) Icons.Filled.DeleteForever else Icons.Filled.Delete,
                    contentDescription = t(if (isDeleteMode) UiTextKey.A11yConfirmDelete else UiTextKey.A11yDeleteMode),
                    tint = if (isDeleteMode) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

/** Which dialog is open. Saveable, so an open dialog survives rotation. */
sealed interface FavoritesDialog : Serializable {
    data object None : FavoritesDialog
    data object Info : FavoritesDialog
    data object DeleteConfirm : FavoritesDialog
    data class EditNote(val favoriteId: String) : FavoritesDialog
}

/** Taps from the lists, wired to the ViewModel. Speak and select also give a haptic click. */
private fun favoritesListActions(
    viewModel: FavoritesViewModel,
    haptic: HapticFeedback,
    onEditNote: (FavoriteRecord) -> Unit,
    onSelectPair: (String?) -> Unit,
    onSelectTab: (Int) -> Unit,
    onRefresh: () -> Unit,
) = FavoritesListActions(
    onSpeak = { text, languageCode, speakingId ->
        haptic.click()
        viewModel.speak(text, languageCode, speakingId)
    },
    onToggleRecord = { id ->
        haptic.click()
        viewModel.toggleRecordSelection(id)
    },
    onToggleSession = { id ->
        haptic.click()
        viewModel.toggleSessionSelection(id)
    },
    onEditNote = onEditNote,
    onSelectPair = onSelectPair,
    onLoadMore = viewModel::loadMoreFavorites,
    onSelectTab = { tab ->
        onSelectTab(tab)
        viewModel.exitDeleteMode()
    },
    onRefresh = onRefresh,
)

@Composable
private fun FavoritesDialogs(
    dialog: FavoritesDialog,
    favorites: List<FavoriteRecord>,
    totalSelected: Int,
    t: (UiTextKey) -> String,
    viewModel: FavoritesViewModel,
    onClose: () -> Unit,
) {
    when (dialog) {
        FavoritesDialog.None -> Unit
        FavoritesDialog.Info -> InfoDialog(t = t, onDismiss = onClose)
        FavoritesDialog.DeleteConfirm -> DeleteConfirmDialog(
            count = totalSelected,
            t = t,
            onConfirm = {
                viewModel.deleteSelected()
                onClose()
            },
            onDismiss = onClose,
        )
        is FavoritesDialog.EditNote -> favorites.find { it.id == dialog.favoriteId }?.let { favorite ->
            FavoriteNoteDialog(
                initialNote = favorite.note,
                t = t,
                onSave = { note ->
                    viewModel.saveNote(favorite.id, note)
                    onClose()
                },
                onDismiss = onClose,
            )
        }
    }
}

@Composable
private fun DeleteConfirmDialog(count: Int, t: (UiTextKey) -> String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t(UiTextKey.ActionDelete)) },
        text = { Text(t(UiTextKey.FavoritesDeleteConfirm).replace("{count}", "$count")) },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
            ) { Text(t(UiTextKey.ActionDelete)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(t(UiTextKey.ActionCancel)) }
        },
    )
}

@Composable
private fun InfoDialog(t: (UiTextKey) -> String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Filled.Info, contentDescription = null) },
        title = { Text(t(UiTextKey.FavoritesInfoTitle)) },
        text = { Text(t(UiTextKey.FavoritesInfoMessage)) },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(t(UiTextKey.FavoritesInfoGotIt)) }
        },
    )
}
