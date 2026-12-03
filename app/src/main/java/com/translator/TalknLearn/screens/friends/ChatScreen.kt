package com.translator.TalknLearn.screens.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.friends.PublicUserProfile
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.theme.AppSpacing
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale

@Composable
fun ChatScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    viewModel: ChatViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    ChatVisibilityEffect(viewModel)

    var showTranslateDialog by remember { mutableStateOf(false) }
    var showProfileDialog by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }
    // Messages whose original text is open under the translation.
    var expandedOriginals by rememberSaveable { mutableStateOf(listOf<String>()) }

    // Messages after an action go to the app-wide snackbar host.
    AppSnackbarEffect(if (uiState.clearSuccess) t(UiTextKey.ChatClearConversationSuccess) else null) {
        viewModel.dismissClearSuccess()
    }
    AppSnackbarEffect(uiState.error?.resolve(t), isError = true) { viewModel.clearError() }
    AppSnackbarEffect(uiState.translationError?.resolve(t), isError = true) { viewModel.clearTranslationError() }

    if (showTranslateDialog) {
        ChatConfirmDialog(
            title = t(UiTextKey.ChatTranslateDialogTitle),
            message = t(UiTextKey.ChatTranslateDialogMessage),
            confirmText = t(UiTextKey.ChatTranslateConfirm),
            cancelText = t(UiTextKey.FriendsCancelButton),
            onConfirm = {
                viewModel.translateAllMessages()
                showTranslateDialog = false
            },
            onDismiss = { showTranslateDialog = false },
        )
    }
    if (showClearDialog) {
        ChatConfirmDialog(
            title = t(UiTextKey.ChatClearConversationTitle),
            message = t(UiTextKey.ChatClearConversationMessage),
            confirmText = t(UiTextKey.ChatClearConversationConfirm),
            cancelText = t(UiTextKey.FriendsCancelButton),
            onConfirm = {
                viewModel.clearConversation()
                showClearDialog = false
            },
            onDismiss = { showClearDialog = false },
            isDestructive = true,
        )
    }
    if (showProfileDialog) {
        FriendProfileDialog(uiState.friendProfile, uiState.friendUsername, t) { showProfileDialog = false }
    }

    StandardScreenScaffold(
        title = t(UiTextKey.ChatTitle).replace("{username}", uiState.friendUsername),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
        actions = {
            ChatTopActions(
                state = uiState,
                t = t,
                onProfile = { showProfileDialog = true },
                onClear = { showClearDialog = true },
                onTranslate = { showTranslateDialog = true },
                onToggleTranslation = viewModel::toggleTranslation,
            )
        }
    ) { padding ->
        val zone = ZoneId.systemDefault()
        ChatContent(
            state = uiState,
            clock = ChatClock(
                today = LocalDate.now(zone),
                zone = zone,
                locale = Locale.forLanguageTag(appLanguageState.selectedUiLanguage),
            ),
            expandedOriginals = expandedOriginals.toSet(),
            actions = ChatActions(
                onMessageTextChange = viewModel::onMessageTextChange,
                onSend = viewModel::sendMessage,
                onLoadOlder = viewModel::loadOlderMessages,
                onToggleOriginal = { id ->
                    expandedOriginals = if (id in expandedOriginals) expandedOriginals - id else expandedOriginals + id
                },
            ),
            t = t,
            modifier = Modifier.padding(padding),
        )
    }
}

/** Tells the ViewModel when the chat is on screen, so messages are marked read only then. */
@Composable
private fun ChatVisibilityEffect(viewModel: ChatViewModel) {
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, viewModel) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.onScreenVisibilityChanged(true)
                Lifecycle.Event.ON_PAUSE,
                Lifecycle.Event.ON_STOP -> viewModel.onScreenVisibilityChanged(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            viewModel.onScreenVisibilityChanged(false)
        }
    }
}

@Composable
private fun RowScope.ChatTopActions(
    state: ChatUiState,
    t: (UiTextKey) -> String,
    onProfile: () -> Unit,
    onClear: () -> Unit,
    onTranslate: () -> Unit,
    onToggleTranslation: () -> Unit,
) {
    // Translate is offered once the friend has sent at least one message.
    if (state.messages.any { it.senderId != state.currentUserId }) {
        when {
            state.isTranslating -> CircularProgressIndicator(
                modifier = Modifier.padding(horizontal = AppSpacing.medium).size(20.dp),
                strokeWidth = 2.dp,
            )
            state.translatedMessages.isNotEmpty() -> TextButton(onClick = onToggleTranslation) {
                Text(t(if (state.showTranslation) UiTextKey.ChatShowOriginal else UiTextKey.ChatShowTranslation))
            }
            else -> TextButton(onClick = onTranslate) { Text(t(UiTextKey.ChatTranslateButton)) }
        }
    }
    IconButton(onClick = onProfile) {
        Icon(Icons.Outlined.Info, contentDescription = t(UiTextKey.A11yViewFriendProfile))
    }
    // Clearing only hides the messages for this user.
    if (state.messages.isNotEmpty()) {
        IconButton(onClick = onClear) {
            Icon(Icons.Outlined.DeleteOutline, contentDescription = t(UiTextKey.ChatClearConversationTitle))
        }
    }
}

@Composable
private fun FriendProfileDialog(
    profile: PublicUserProfile?,
    friendUsername: String,
    t: (UiTextKey) -> String,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (friendUsername.isNotEmpty()) "@$friendUsername" else t(UiTextKey.ChatTitle)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
                if (profile == null) {
                    // The profile could not load: fall back to the name from the route.
                    ProfileLine(t(UiTextKey.ChatUsernameLabel), friendUsername)
                } else {
                    if (profile.username.isNotEmpty()) ProfileLine(t(UiTextKey.ChatUsernameLabel), profile.username)
                    ProfileLine(t(UiTextKey.ChatUserIdLabel), profile.uid)
                    val learning = profile.learningLanguages.orEmpty()
                    if (learning.isNotEmpty()) {
                        HorizontalDivider()
                        ProfileLine(t(UiTextKey.ChatLearningLabel), learning.joinToString(", "))
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(t(UiTextKey.FriendsCloseButton)) } },
    )
}

@Composable
private fun ProfileLine(label: String, value: String) {
    Column {
        // The labels end in ": " for the old one-line layout; here the value is on its own line.
        Text(
            text = label.trimEnd().trimEnd(':', '：'),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ChatConfirmDialog(
    title: String,
    message: String,
    confirmText: String,
    cancelText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    isDestructive: Boolean = false,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) { Text(message) }
        },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                colors = if (isDestructive) {
                    ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                } else {
                    ButtonDefaults.textButtonColors()
                },
            ) { Text(confirmText) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(cancelText) } },
    )
}
