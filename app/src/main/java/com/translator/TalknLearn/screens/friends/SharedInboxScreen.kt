package com.translator.TalknLearn.screens.friends

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.EmptyStates
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SharedInboxScreen(
    viewModel: SharedInboxViewModel = hiltViewModel(),
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    onViewMaterial: (itemId: String) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    // Mark all items as seen when the inbox finishes loading.
    // Collects the ViewModel's StateFlow directly (not snapshotFlow) to reliably
    // catch the transition from isLoading=true → false on every visit.
    LaunchedEffect(Unit) {
        viewModel.uiState
            .first { !it.isLoading }
        viewModel.markItemsAsSeen()
    }

    // Messages after an action go to the app-wide snackbar host.
    AppSnackbarEffect(uiState.successMessage?.resolve(t)) { viewModel.clearMessages() }
    AppSnackbarEffect(uiState.error?.resolve(t), isError = true) { viewModel.clearMessages() }

    var showInfoDialog by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            kotlinx.coroutines.delay(600)
            isRefreshing = false
        }
    }

    // Info dialog
    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text(t(UiTextKey.ShareInboxInfoTitle)) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(t(UiTextKey.ShareInboxInfoMessage))
                }
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text(t(UiTextKey.ShareInboxInfoGotItButton))
                }
            }
        )
    }

    StandardScreenScaffold(
        title = t(UiTextKey.ShareInboxTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            IconButton(onClick = { showInfoDialog = true }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.ShareInboxInfoTitle),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = {
                isRefreshing = true
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                uiState.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.sharedItems.isEmpty() -> {
                    EmptyStates.NoSharedItems(t)
                }

                else -> {
                    val zone = ZoneId.systemDefault()
                    SharedInboxList(
                        state = uiState,
                        clock = ChatClock(
                            today = LocalDate.now(zone),
                            zone = zone,
                            locale = Locale.forLanguageTag(appLanguageState.selectedUiLanguage),
                        ),
                        languageName = uiLanguageNameFor,
                        actions = SharedInboxActions(
                            onAccept = viewModel::acceptItem,
                            onDismiss = viewModel::dismissItem,
                            onDelete = viewModel::deleteItem,
                            onView = onViewMaterial,
                        ),
                        t = t,
                    )
                }
            }
        }
    }
}
