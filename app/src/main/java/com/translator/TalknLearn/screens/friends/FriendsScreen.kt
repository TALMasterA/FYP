package com.translator.TalknLearn.screens.friends

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.performance.ThrottledLaunchedEffect
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.friends.components.SearchUsersDialog
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.LocalAppSnackbarHostState
import com.translator.TalknLearn.ui.components.showAppSnackbar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    onOpenChat: (friendId: String, friendUsername: String) -> Unit = { _, _ -> },
    onOpenSharedInbox: () -> Unit = {},
    onOpenBlockedUsers: () -> Unit = {},
    onOpenNotifSettings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    // NOTE: hasUnseenSharedItems / unseenSharedItemsCount / unseenFriendRequestCount are
    // intentionally NOT parameters here. They are read directly from the ViewModel so
    // the screen always reflects live StateFlow values and recomposes correctly.
    // Passing them as plain Boolean/Int from the NavGraph lambda causes stale values
    // because non-@Composable graph functions do not participate in Compose snapshot reads.
    @Suppress("UNUSED_PARAMETER") hasUnseenSharedItems: Boolean = false,
    @Suppress("UNUSED_PARAMETER") unseenSharedItemsCount: Int = 0,
    @Suppress("UNUSED_PARAMETER") hasUnreadMessages: Boolean = false,
    @Suppress("UNUSED_PARAMETER") unseenFriendRequestCount: Int = 0,
    viewModel: FriendsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    // Read notification state reactively from the ViewModel (live StateFlows)
    val liveHasUnseenSharedItems by viewModel.hasUnseenSharedItems.collectAsStateWithLifecycle()
    val liveUnseenSharedItemsCount by viewModel.unseenSharedItemsCount.collectAsStateWithLifecycle()
    val liveUnseenFriendRequestCount by viewModel.unseenFriendRequestCount.collectAsStateWithLifecycle()
    val (uiText) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    // Mark friend requests as seen when screen loads (persists across app restarts)
    // Uses ThrottledLaunchedEffect to prevent redundant calls on rapid recompositions
    ThrottledLaunchedEffect(key = Unit, intervalMillis = 5000L) {
        viewModel.markFriendRequestsSeen()
    }

    var showSearchDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }
    // Block confirmation dialog state
    var blockTargetId by remember { mutableStateOf<String?>(null) }
    var blockTargetUsername by remember { mutableStateOf("") }

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            viewModel.refreshFriendsList()
            kotlinx.coroutines.delay(600)
            isRefreshing = false
        }
    }

    // The app-wide host (ui/components/AppSnackbar.kt), not a local one.
    val snackbarHostState = LocalAppSnackbarHostState.current

    // Show notification when new friend requests arrive
    LaunchedEffect(uiState.newRequestCount) {
        if (uiState.newRequestCount > 0) {
            snackbarHostState.showAppSnackbar(
                message = t(UiTextKey.FriendsNewRequestsTemplate).replace("{count}", "${uiState.newRequestCount}")
            )
            viewModel.clearNewRequestCount()
        }
    }

    // Messages after an action go to the app-wide snackbar host. The
    // "username needed" error stays in the list as a card with a Profile button.
    AppSnackbarEffect(uiState.successMessage?.resolve(t)) { viewModel.clearMessages() }
    AppSnackbarEffect(
        uiState.error?.takeIf { it.key != UiTextKey.FriendsMsgNeedUsername }?.resolve(t),
        isError = true,
    ) { viewModel.clearMessages() }

    // Info dialog
    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = { Text(t(UiTextKey.FriendsInfoTitle)) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(t(UiTextKey.FriendsInfoMessage))
                }
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text(t(UiTextKey.FriendsInfoGotItButton))
                }
            }
        )
    }

    // Search dialog
    if (showSearchDialog) {
        SearchUsersDialog(
            searchQuery = uiState.searchQuery,
            searchResults = uiState.searchResults,
            isSearching = uiState.isSearching,
            onQueryChange = { viewModel.onSearchQueryChange(it) },
            onSendRequest = { userId, note -> viewModel.sendFriendRequest(userId, note) },
            requestStatusFor = { userId -> viewModel.getRequestStatusFor(userId) },
            onDismiss = {
                showSearchDialog = false
                viewModel.onSearchQueryChange("")
            },
            t = t
        )
    }

    // Multi-delete confirmation dialog
    if (showDeleteConfirmDialog) {
        val count = uiState.selectedFriendIds.size
        AlertDialog(
            onDismissRequest = { showDeleteConfirmDialog = false },
            title = { Text(t(UiTextKey.FriendsDeleteMultipleTitle)) },
            text = {
                Text(t(UiTextKey.FriendsDeleteMultipleMessage).replace("{count}", "$count"))
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removeSelectedFriends()
                        showDeleteConfirmDialog = false
                    }
                ) {
                    Text(t(UiTextKey.FriendsRemoveConfirm), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                // Closes the dialog only; the user stays in delete mode with the same selection.
                TextButton(onClick = { showDeleteConfirmDialog = false }) {
                    Text(t(UiTextKey.FriendsCancelButton))
                }
            }
        )
    }

    // Block user confirmation dialog
    if (blockTargetId != null) {
        AlertDialog(
            onDismissRequest = { blockTargetId = null },
            title = { Text(t(UiTextKey.BlockUserTitle)) },
            text = {
                Text(
                    t(UiTextKey.BlockUserMessage).replace("{username}", blockTargetUsername)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        blockTargetId?.let { viewModel.blockAndRemoveFriend(it, blockTargetUsername) }
                        blockTargetId = null
                    }
                ) {
                    Text(t(UiTextKey.BlockUserConfirm), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { blockTargetId = null }) {
                    Text(t(UiTextKey.FriendsCancelButton))
                }
            }
        )
    }

    StandardScreenScaffold(
        title = t(UiTextKey.FriendsTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        hasBottomNav = true,
        actions = {
            // Manage blocked users
            IconButton(onClick = onOpenBlockedUsers) {
                Icon(
                    imageVector = Icons.Default.Block,
                    contentDescription = t(UiTextKey.BlockedUsersManageButton),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            // Notification settings (bell icon)
            IconButton(onClick = onOpenNotifSettings) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = t(UiTextKey.FriendsNotifSettingsButton),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            // Info / help
            IconButton(onClick = { showInfoDialog = true }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = t(UiTextKey.FriendsInfoTitle),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = { isRefreshing = true },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            FriendsContent(
                state = uiState,
                badges = FriendsBadges(
                    newSharedItems = if (liveHasUnseenSharedItems) liveUnseenSharedItemsCount else 0,
                    newRequests = liveUnseenFriendRequestCount,
                ),
                actions = FriendsActions(
                    onSearch = { if (viewModel.requireUsernameForAddFriends()) showSearchDialog = true },
                    onOpenInbox = onOpenSharedInbox,
                    onOpenProfile = {
                        viewModel.clearMessages()
                        onNavigateToProfile()
                    },
                    onOpenChat = { onOpenChat(it.friendId, it.friendUsername) },
                    onAccept = viewModel::acceptFriendRequest,
                    onReject = viewModel::rejectFriendRequest,
                    onAcceptAll = viewModel::acceptAllRequests,
                    onRejectAll = viewModel::rejectAllRequests,
                    onCancelBatch = viewModel::cancelBatchOperation,
                    onCancelRequest = viewModel::cancelFriendRequest,
                    onEnterDeleteMode = viewModel::toggleDeleteMode,
                    onExitDeleteMode = viewModel::exitDeleteMode,
                    onToggleSelect = viewModel::toggleFriendSelection,
                    onRemoveSelected = { showDeleteConfirmDialog = true },
                    onBlock = {
                        blockTargetId = it.friendId
                        blockTargetUsername = it.friendUsername
                    },
                ),
                t = t,
            )
        }
    }
}
