package com.translator.TalknLearn.screens.friends

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.performance.generateStableKeys
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.FriendRequest
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.EmptyStateView
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/** What the Friends list can do. IDs are request or friend IDs. */
data class FriendsActions(
    val onSearch: () -> Unit = {},
    val onOpenInbox: () -> Unit = {},
    val onOpenProfile: () -> Unit = {},
    val onOpenChat: (FriendRelation) -> Unit = {},
    val onAccept: (String) -> Unit = {},
    val onReject: (String) -> Unit = {},
    val onAcceptAll: () -> Unit = {},
    val onRejectAll: () -> Unit = {},
    val onCancelBatch: () -> Unit = {},
    val onCancelRequest: (String) -> Unit = {},
    val onEnterDeleteMode: () -> Unit = {},
    val onExitDeleteMode: () -> Unit = {},
    val onToggleSelect: (String) -> Unit = {},
    val onRemoveSelected: () -> Unit = {},
    val onBlock: (FriendRelation) -> Unit = {},
)

/** Live counts that come from their own flows, not from [FriendsUiState]. */
data class FriendsBadges(val newSharedItems: Int = 0, val newRequests: Int = 0)

/**
 * The Friends list: a search bar, the shared inbox, then requests, sent
 * requests and friends. It has no ViewModel, so screenshot tests can draw it.
 */
@Composable
fun FriendsContent(
    state: FriendsUiState,
    badges: FriendsBadges,
    actions: FriendsActions,
    t: (UiTextKey) -> String,
    modifier: Modifier = Modifier,
) {
    val isEmpty = state.friends.isEmpty() && state.incomingRequests.isEmpty() && state.outgoingRequests.isEmpty()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(AppSpacing.screenGutter),
        verticalArrangement = Arrangement.spacedBy(GROUP_GAP),
    ) {
        item(key = "search") { SearchEntry(t(UiTextKey.FriendsSearchHint), actions.onSearch) }
        if (state.error?.key == UiTextKey.FriendsMsgNeedUsername) {
            item(key = "need_username") { UsernameNeededCard(actions.onOpenProfile, t) }
        }
        item(key = "inbox") {
            GroupedRow(index = 0, count = 1, modifier = Modifier.padding(top = AppSpacing.medium)) {
                InboxRow(badges.newSharedItems, actions.onOpenInbox, t)
            }
        }
        when {
            state.isLoading -> item(key = "loading") {
                Box(Modifier.fillMaxWidth().padding(AppSpacing.xxxLarge), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            isEmpty -> item(key = "empty") {
                EmptyStateView(
                    icon = Icons.Default.People,
                    title = t(UiTextKey.FriendsEmptyTitle),
                    message = t(UiTextKey.FriendsEmptyMessage),
                    modifier = Modifier.padding(top = AppSpacing.xxLarge),
                )
            }
            else -> {
                requestsSection(state, badges.newRequests, actions, t)
                sentSection(state.outgoingRequests, actions, t)
                friendsSection(state, actions, t)
            }
        }
    }
}

/** Looks like a search field and opens the search dialog, which does the real search. */
@Composable
private fun SearchEntry(hint: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(AppCorners.extraLarge),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.fillMaxWidth().heightIn(min = AppSizes.fab),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = AppSpacing.large),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            Icon(Icons.Default.Search, contentDescription = null)
            Text(hint, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun UsernameNeededCard(onOpenProfile: () -> Unit, t: (UiTextKey) -> String) {
    Card(
        modifier = Modifier.padding(top = AppSpacing.medium),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Text(t(UiTextKey.FriendsMsgNeedUsername), color = MaterialTheme.colorScheme.onErrorContainer)
            Button(onClick = onOpenProfile) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(AppSizes.iconSmall))
                Spacer(Modifier.width(AppSpacing.small))
                Text(t(UiTextKey.ProfileTitle))
            }
        }
    }
}

@Composable
private fun InboxRow(newItems: Int, onClick: () -> Unit, t: (UiTextKey) -> String) {
    ListRow(
        headline = t(UiTextKey.ShareInboxTitle),
        onClick = onClick,
        supporting = if (newItems > 0) t(UiTextKey.ShareNewItemsTemplate).replace("{count}", "$newItems") else null,
        leadingIcon = Icons.Default.Inbox,
    )
}

/**
 * One row of a group. The rows of a group sit [GROUP_GAP] apart; the first and
 * last rows get round outer corners, so the group reads as one block while
 * each row stays its own lazy item.
 */
@Composable
private fun GroupedRow(
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val outer = CornerSize(AppCorners.large)
    val inner = CornerSize(AppCorners.extraSmall)
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = if (index == 0) outer else inner,
            topEnd = if (index == 0) outer else inner,
            bottomStart = if (index == count - 1) outer else inner,
            bottomEnd = if (index == count - 1) outer else inner,
        ),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        content = content,
    )
}

/** A section title with space above it, and optional buttons on the right. */
@Composable
private fun SectionTitleRow(title: String, trailing: @Composable () -> Unit = {}) {
    Row(
        modifier = Modifier.padding(top = AppSpacing.xxLarge, bottom = AppSpacing.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SectionHeader(title = title, modifier = Modifier.weight(1f))
        trailing()
    }
}

private fun LazyListScope.requestsSection(
    state: FriendsUiState,
    newRequests: Int,
    actions: FriendsActions,
    t: (UiTextKey) -> String,
) {
    if (state.incomingRequests.isEmpty()) return
    item(key = "requests_header") {
        Column {
            SectionTitleRow(t(UiTextKey.FriendsRequestsSection).replace("{count}", "${state.incomingRequests.size}")) {
                if (newRequests > 0) NewPill(t(UiTextKey.ShareNewLabel))
            }
            BulkRequestActions(state, actions, t)
        }
    }
    val requests = state.incomingRequests
    itemsIndexed(requests, key = { _, request -> "in_${request.requestId}" }) { index, request ->
        GroupedRow(index, requests.size) { IncomingRequestRow(request, actions, t) }
    }
}

/** Accept all / Reject all for two or more requests, or the progress of a running batch. */
@Composable
private fun BulkRequestActions(state: FriendsUiState, actions: FriendsActions, t: (UiTextKey) -> String) {
    val progress = state.batchProgress
    when {
        progress != null -> Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            CircularProgressIndicator(modifier = Modifier.size(AppSizes.iconSmall))
            Text(progress, style = MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
            TextButton(onClick = actions.onCancelBatch) { Text(t(UiTextKey.ActionCancel)) }
        }
        state.incomingRequests.size > 1 -> Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            TextButton(onClick = actions.onAcceptAll) { Text(t(UiTextKey.FriendsAcceptAllButton)) }
            TextButton(onClick = actions.onRejectAll) { Text(t(UiTextKey.FriendsRejectAllButton)) }
        }
    }
}

@Composable
private fun IncomingRequestRow(request: FriendRequest, actions: FriendsActions, t: (UiTextKey) -> String) {
    Column(modifier = Modifier.padding(bottom = AppSpacing.medium)) {
        ListItem(
            headlineContent = { Text(request.fromUsername, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            supportingContent = request.note.takeIf { it.isNotBlank() }?.let { note ->
                {
                    Text(note, fontStyle = FontStyle.Italic, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            },
            leadingContent = { InitialAvatar(request.fromUsername) },
            colors = clearRowColors(),
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = AppSpacing.large),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small, Alignment.End),
        ) {
            OutlinedButton(onClick = { actions.onReject(request.requestId) }) {
                Text(t(UiTextKey.FriendsRejectButton))
            }
            FilledTonalButton(onClick = { actions.onAccept(request.requestId) }) {
                Text(t(UiTextKey.FriendsAcceptButton))
            }
        }
    }
}

private fun LazyListScope.sentSection(requests: List<FriendRequest>, actions: FriendsActions, t: (UiTextKey) -> String) {
    if (requests.isEmpty()) return
    item(key = "sent_header") {
        SectionTitleRow(t(UiTextKey.FriendsSentRequestsSection).replace("{count}", "${requests.size}"))
    }
    itemsIndexed(requests, key = { _, request -> "out_${request.requestId}" }) { index, request ->
        // An old request may have no cached name; show the start of the ID instead.
        val name = request.toUsername.ifEmpty { request.toUserId.take(SHORT_ID_LENGTH) + "…" }
        GroupedRow(index, requests.size) {
            ListItem(
                headlineContent = { Text(name, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                supportingContent = { Text(t(UiTextKey.FriendsPendingStatus)) },
                leadingContent = { InitialAvatar(name) },
                trailingContent = {
                    TextButton(onClick = { actions.onCancelRequest(request.requestId) }) {
                        Text(t(UiTextKey.FriendsCancelRequestButton))
                    }
                },
                colors = clearRowColors(),
            )
        }
    }
}

private fun LazyListScope.friendsSection(state: FriendsUiState, actions: FriendsActions, t: (UiTextKey) -> String) {
    if (state.friends.isEmpty()) return
    item(key = "friends_header") { FriendsHeader(state, actions, t) }
    val friends = state.friends
    val friendKeys = generateStableKeys(friends) { it.friendId }
    itemsIndexed(friends, key = { _, friend -> friendKeys[friend] ?: friend.friendId }) { index, friend ->
        GroupedRow(index, friends.size) {
            FriendRow(
                friend = friend,
                unread = state.unreadCountPerFriend[friend.friendId] ?: 0,
                isDeleteMode = state.isDeleteMode,
                isSelected = friend.friendId in state.selectedFriendIds,
                actions = actions,
                t = t,
            )
        }
    }
}

/** "Friends (n)" with the delete-mode buttons on the right. */
@Composable
private fun FriendsHeader(state: FriendsUiState, actions: FriendsActions, t: (UiTextKey) -> String) {
    SectionTitleRow(t(UiTextKey.FriendsSectionTitle).replace("{count}", "${state.friends.size}")) {
        if (state.isDeleteMode) {
            TextButton(onClick = actions.onExitDeleteMode) { Text(t(UiTextKey.FriendsCancelButton)) }
            TextButton(
                onClick = actions.onRemoveSelected,
                enabled = state.selectedFriendIds.isNotEmpty(),
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error,
                ),
            ) {
                Text(t(UiTextKey.FriendsRemoveSelectedTemplate).replace("{count}", "${state.selectedFriendIds.size}"))
            }
        } else {
            TextButton(onClick = actions.onEnterDeleteMode) { Text(t(UiTextKey.FriendsDeleteModeButton)) }
        }
    }
}

@Composable
private fun FriendRow(
    friend: FriendRelation,
    unread: Int,
    isDeleteMode: Boolean,
    isSelected: Boolean,
    actions: FriendsActions,
    t: (UiTextKey) -> String,
) {
    val rowModifier = if (isDeleteMode) {
        Modifier.toggleable(
            value = isSelected,
            role = Role.Checkbox,
            onValueChange = { actions.onToggleSelect(friend.friendId) },
        )
    } else {
        Modifier.clickable(role = Role.Button) { actions.onOpenChat(friend) }
    }
    ListItem(
        headlineContent = { Text(friend.friendUsername, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        modifier = rowModifier.heightIn(min = AppSizes.minTouchTarget),
        supportingContent = if (unread > 0 && !isDeleteMode) {
            {
                Text(
                    text = t(UiTextKey.ChatUnreadBadge).replace("{count}", unreadLabel(unread)),
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        } else {
            null
        },
        leadingContent = {
            if (isDeleteMode) {
                Checkbox(checked = isSelected, onCheckedChange = null)
            } else {
                InitialAvatar(friend.friendUsername)
            }
        },
        trailingContent = if (isDeleteMode) {
            null
        } else {
            { FriendRowTrailing(friend, unread, actions, t) }
        },
        colors = clearRowColors(),
    )
}

@Composable
private fun FriendRowTrailing(friend: FriendRelation, unread: Int, actions: FriendsActions, t: (UiTextKey) -> String) {
    var menuOpen by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (unread > 0) {
            Badge(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ) { Text(unreadLabel(unread)) }
        }
        Box {
            IconButton(onClick = { menuOpen = true }) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = t(UiTextKey.FriendsMoreOptions).replace("{username}", friend.friendUsername),
                )
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                DropdownMenuItem(
                    text = { Text(t(UiTextKey.BlockUserButton)) },
                    leadingIcon = { Icon(Icons.Default.Block, contentDescription = null) },
                    onClick = {
                        menuOpen = false
                        actions.onBlock(friend)
                    },
                )
            }
        }
    }
}

private fun unreadLabel(count: Int): String = if (count > MAX_BADGE_COUNT) "$MAX_BADGE_COUNT+" else "$count"

/** Transparent rows, so they take the colour of their [ListGroup]. */
@Composable
private fun clearRowColors() = ListItemDefaults.colors(containerColor = Color.Transparent)

private val GROUP_GAP = 2.dp
private const val SHORT_ID_LENGTH = 12
private const val MAX_BADGE_COUNT = 99
