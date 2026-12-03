package com.translator.TalknLearn.screens.friends

import com.google.firebase.Timestamp
import com.translator.TalknLearn.data.friends.SharedFriendsDataSource
import com.translator.TalknLearn.data.friends.SharingRepository
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.friends.ShareWordUseCase
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.screens.speech.TranslationToSave
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

/** Records each shared word. Mockito cannot match the `UserId` value class, so this is a plain fake. */
private class FakeSharingRepository : SharingRepository {
    data class Call(val from: UserId, val fromUsername: String, val to: UserId, val wordData: Map<String, Any>)

    val calls = mutableListOf<Call>()
    var gate: CompletableDeferred<Unit>? = null
    var result: Result<SharedItem> = Result.success(SharedItem())

    override suspend fun shareWord(
        fromUserId: UserId,
        fromUsername: String,
        toUserId: UserId,
        wordData: Map<String, Any>,
    ): Result<SharedItem> {
        calls += Call(fromUserId, fromUsername, toUserId, wordData)
        gate?.await()
        return result
    }

    override suspend fun canShareToUser(fromUserId: UserId, toUserId: UserId) = true
    override suspend fun shareLearningMaterial(
        fromUserId: UserId,
        fromUsername: String,
        toUserId: UserId,
        type: SharedItemType,
        materialData: Map<String, Any>,
    ) = Result.success(SharedItem())
    override suspend fun acceptSharedItem(itemId: String, userId: UserId) = Result.success(Unit)
    override suspend fun dismissSharedItem(itemId: String, userId: UserId) = Result.success(Unit)
    override fun observeSharedInbox(userId: UserId): Flow<List<SharedItem>> = emptyFlow()
    override suspend fun getPendingItemsCount(userId: UserId) = 0
    override suspend fun fetchSharedItemFullContent(userId: UserId, itemId: String): String? = null
    override suspend fun fetchSharedItemById(userId: UserId, itemId: String): SharedItem? = null
}

@OptIn(ExperimentalCoroutinesApi::class)
class SendToFriendViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val user = User(uid = "u1", email = "a@example.com")
    private val friends = MutableStateFlow(
        listOf(FriendRelation(friendId = "f1", friendUsername = "mia", addedAt = Timestamp(0, 0))),
    )

    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var friendsSource: SharedFriendsDataSource
    private lateinit var sharing: FakeSharingRepository

    private val item = TranslationToSave(
        sourceText = "  Thank you ",
        targetText = "ありがとう",
        sourceLang = "en-US",
        targetLang = "ja-JP",
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        authRepo = mock { on { currentUser } doReturn user }
        friendsSource = mock {
            on { friends } doReturn friends
            on { getCachedUsername("u1") } doReturn "me"
        }
        sharing = FakeSharingRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModel() = SendToFriendViewModel(authRepo, friendsSource, ShareWordUseCase(sharing))

    @Test
    fun `start opens the picker and cancel closes it`() {
        val vm = viewModel()

        vm.start(item)
        assertEquals(item, vm.pending.value)

        vm.cancel()
        assertNull(vm.pending.value)
    }

    @Test
    fun `start is ignored for guests and incomplete items`() {
        val vm = viewModel()

        vm.start(item.copy(targetText = " "))
        assertNull(vm.pending.value)
        vm.start(item.copy(sourceLang = ""))
        assertNull(vm.pending.value)

        whenever(authRepo.currentUser).thenReturn(null)
        vm.start(item)
        assertNull(vm.pending.value)
    }

    @Test
    fun `send shares the trimmed word and names the friend`() = runTest {
        val vm = viewModel()

        vm.start(item)
        vm.send(UserId("f1"))

        val call = sharing.calls.single()
        assertEquals(UserId("u1"), call.from)
        assertEquals("me", call.fromUsername)
        assertEquals(UserId("f1"), call.to)
        assertEquals("Thank you", call.wordData["sourceText"])
        assertEquals("ありがとう", call.wordData["targetText"])
        assertEquals("en-US", call.wordData["sourceLang"])
        assertEquals("ja-JP", call.wordData["targetLang"])
        assertNull(vm.pending.value)
        assertFalse(vm.isSending.value)
        val message = vm.message.value!!
        assertFalse(message.isError)
        assertEquals(StatusText(UiTextKey.ShareSentTemplate, mapOf("username" to "mia")), message.text)

        vm.clearMessage()
        assertNull(vm.message.value)
    }

    @Test
    fun `a failed send shows an error`() = runTest {
        sharing.result = Result.failure(RuntimeException())
        val vm = viewModel()

        vm.start(item)
        vm.send(UserId("f1"))

        val message = vm.message.value!!
        assertTrue(message.isError)
        assertEquals(UiTextKey.ShareMsgFailed, message.text.key)
        assertFalse(vm.isSending.value)
    }

    @Test
    fun `send without a pending item does nothing`() = runTest {
        val vm = viewModel()

        vm.send(UserId("f1"))

        assertTrue(sharing.calls.isEmpty())
        assertNull(vm.message.value)
    }

    @Test
    fun `a second send while one runs is ignored`() = runTest {
        val gate = CompletableDeferred<Unit>()
        sharing.gate = gate
        val vm = viewModel()

        vm.start(item)
        vm.send(UserId("f1"))
        assertTrue(vm.isSending.value)
        vm.start(item)
        vm.send(UserId("f1"))

        gate.complete(Unit)
        assertEquals(1, sharing.calls.size)
        assertFalse(vm.isSending.value)
    }
}
