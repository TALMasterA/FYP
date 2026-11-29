package com.translator.TalknLearn.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_BADGE_FRIEND_REQUESTS
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_BADGE_MESSAGES
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_BADGE_SHARED_INBOX
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_NOTIFY_FRIEND_REQUESTS
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_NOTIFY_NEW_MESSAGES
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_NOTIFY_REQUEST_ACCEPTED
import com.translator.TalknLearn.screens.settings.SettingsViewModel.Companion.PREF_NOTIFY_SHARED_INBOX
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.components.SettingsRow
import com.translator.TalknLearn.ui.theme.AppSpacing

@Composable
fun NotificationSettingsScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val settings = uiState.settings
    val (uiText) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    StandardScreenScaffold(
        title = t(UiTextKey.FriendsNotifSettingsTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = AppSpacing.screenGutter, vertical = AppSpacing.small),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
        ) {
            // Field names mirror SettingsViewModel + FcmNotificationService cache keys
            // so toggles directly control push/badge delivery.
            SectionHeader(title = t(UiTextKey.FriendsNotifSettingsTitle))
            ListGroup {
                SettingsRow(
                    headline = t(UiTextKey.FriendsNotifNewMessages),
                    checked = settings.notifyNewMessages,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_NOTIFY_NEW_MESSAGES, it) }
                )
                SettingsRow(
                    headline = t(UiTextKey.FriendsNotifFriendRequests),
                    checked = settings.notifyFriendRequests,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_NOTIFY_FRIEND_REQUESTS, it) }
                )
                SettingsRow(
                    headline = t(UiTextKey.FriendsNotifRequestAccepted),
                    checked = settings.notifyRequestAccepted,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_NOTIFY_REQUEST_ACCEPTED, it) }
                )
                SettingsRow(
                    headline = t(UiTextKey.FriendsNotifSharedInbox),
                    checked = settings.notifySharedInbox,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_NOTIFY_SHARED_INBOX, it) }
                )
            }

            SectionHeader(
                title = t(UiTextKey.InAppBadgeSectionTitle),
                modifier = Modifier.padding(top = AppSpacing.medium)
            )
            ListGroup {
                SettingsRow(
                    headline = t(UiTextKey.InAppBadgeMessages),
                    checked = settings.inAppBadgeMessages,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_BADGE_MESSAGES, it) }
                )
                SettingsRow(
                    headline = t(UiTextKey.InAppBadgeFriendRequests),
                    checked = settings.inAppBadgeFriendRequests,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_BADGE_FRIEND_REQUESTS, it) }
                )
                SettingsRow(
                    headline = t(UiTextKey.InAppBadgeSharedInbox),
                    checked = settings.inAppBadgeSharedInbox,
                    onCheckedChange = { viewModel.updateNotificationPref(PREF_BADGE_SHARED_INBOX, it) }
                )
            }
        }
    }
}
