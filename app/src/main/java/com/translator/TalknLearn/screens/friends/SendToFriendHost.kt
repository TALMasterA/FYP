package com.translator.TalknLearn.screens.friends

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AppSnackbarEffect
import com.translator.TalknLearn.ui.components.FriendSelectorDialog

/**
 * The friend picker and the result snackbar for [SendToFriendViewModel].
 * Put it once on a screen; the screen's buttons call `viewModel.start(...)`.
 */
@Composable
fun SendToFriendHost(viewModel: SendToFriendViewModel, t: (UiTextKey) -> String) {
    val pending by viewModel.pending.collectAsStateWithLifecycle()
    val friends by viewModel.friends.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()

    AppSnackbarEffect(
        message = message?.text?.resolve(t),
        isError = message?.isError == true,
        onShown = viewModel::clearMessage,
    )

    if (pending != null) {
        FriendSelectorDialog(
            friends = friends,
            isLoading = false,
            t = t,
            onFriendSelected = viewModel::send,
            onDismiss = viewModel::cancel,
        )
    }
}
