package com.translator.TalknLearn.screens.friends

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.translator.TalknLearn.core.ErrorMessages
import com.translator.TalknLearn.data.friends.SharedFriendsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.friends.ShareWordUseCase
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.speech.TranslationToSave
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/** The result of one send, for the app snackbar. */
data class SendToFriendMessage(val text: StatusText, val isError: Boolean)

/**
 * "Send to friend" for one translation, used by Translate and History.
 *
 * The translation goes to the friend's shared inbox as a word, the same
 * item the word bank sends ([ShareWordUseCase]), so the friend can add it
 * to their own words. The friend list comes from the app-wide listener in
 * [SharedFriendsDataSource] (started on login), so this adds no Firestore
 * listener; a send is one write.
 */
@HiltViewModel
class SendToFriendViewModel @Inject constructor(
    private val authRepository: FirebaseAuthRepository,
    private val sharedFriendsDataSource: SharedFriendsDataSource,
    private val shareWordUseCase: ShareWordUseCase,
) : ViewModel() {

    /** The user's friends, for the picker. */
    val friends: StateFlow<List<FriendRelation>> = sharedFriendsDataSource.friends

    private val _pending = MutableStateFlow<TranslationToSave?>(null)

    /** The translation waiting for a friend to be picked; the picker shows while this is set. */
    val pending: StateFlow<TranslationToSave?> = _pending.asStateFlow()

    private val _isSending = MutableStateFlow(false)

    /** True while a send runs, so a second send does nothing. */
    val isSending: StateFlow<Boolean> = _isSending.asStateFlow()

    private val _message = MutableStateFlow<SendToFriendMessage?>(null)
    val message: StateFlow<SendToFriendMessage?> = _message.asStateFlow()

    /** Opens the friend picker for [item]. Guests and empty texts are ignored. */
    fun start(item: TranslationToSave) {
        if (authRepository.currentUser == null) return
        if (item.sourceText.isBlank() || item.targetText.isBlank()) return
        if (item.sourceLang.isBlank() || item.targetLang.isBlank()) return
        _pending.value = item
    }

    /** Closes the picker without sending. */
    fun cancel() {
        _pending.value = null
    }

    /** Sends the pending translation to [toUserId] and closes the picker. */
    fun send(toUserId: UserId) {
        val item = _pending.value ?: return
        val uid = authRepository.currentUser?.uid ?: return
        if (_isSending.value) return
        _pending.value = null
        _isSending.value = true
        val friendName = friends.value.firstOrNull { it.friendId == toUserId.value }?.friendUsername.orEmpty()
        viewModelScope.launch {
            try {
                shareWordUseCase(
                    fromUserId = UserId(uid),
                    fromUsername = sharedFriendsDataSource.getCachedUsername(uid).orEmpty(),
                    toUserId = toUserId,
                    sourceText = item.sourceText.trim(),
                    targetText = item.targetText.trim(),
                    sourceLang = item.sourceLang,
                    targetLang = item.targetLang,
                ).onSuccess {
                    val text = StatusText(UiTextKey.ShareSentTemplate, mapOf("username" to friendName))
                    _message.value = SendToFriendMessage(text, isError = false)
                }.onFailure { e ->
                    val text = ErrorMessages.statusFromException(e, UiTextKey.ShareMsgFailed)
                    _message.value = SendToFriendMessage(text, isError = true)
                }
            } finally {
                _isSending.value = false
            }
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}
