package com.translator.TalknLearn.data.friends

import android.content.Context
import android.util.Log
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.FriendRequest
import com.translator.TalknLearn.model.friends.SharedItem
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Shared data source for friend system data.
 *
 * Mirrors the SharedHistoryDataSource pattern: a single @Singleton that holds
 * one Firestore real-time listener per collection.  Multiple ViewModels
 * (FriendsViewModel, SharedInboxViewModel) AND AppViewModel (notification
 * badges) all read from the same in-memory StateFlows instead of each
 * creating their own listeners — reducing Firestore reads significantly.
 *
 * Collections observed (one listener each):
 *  - friends list
 *  - incoming friend requests
 *  - shared inbox (pending items only)
 *
 * Unread message count is NOT observed here; it is maintained via the
 * users/{userId}.totalUnreadMessages field updated atomically by
 * FirestoreChatRepository, and observed as a single-document listener
 * in that repository.
 */
@Singleton
class SharedFriendsDataSource @Inject constructor(
    @ApplicationContext private val context: Context,
    private val friendsRepository: FriendsRepository,
    private val sharingRepository: SharingRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var currentUserId: String? = null
    private var friendsJob: Job? = null
    private var requestsJob: Job? = null
    private var inboxJob: Job? = null
    private var startupJob: Job? = null
    private var observeGeneration: Long = 0

    // ── Shared state ─────────────────────────────────────────────────────────

    private val _friends = MutableStateFlow<List<FriendRelation>>(emptyList())
    val friends: StateFlow<List<FriendRelation>> = _friends.asStateFlow()

    private val _incomingRequests = MutableStateFlow<List<FriendRequest>>(emptyList())
    val incomingRequests: StateFlow<List<FriendRequest>> = _incomingRequests.asStateFlow()

    private val _pendingSharedItems = MutableStateFlow<List<SharedItem>>(emptyList())
    val pendingSharedItems: StateFlow<List<SharedItem>> = _pendingSharedItems.asStateFlow()

    // ── Seen/unread tracking for notification badge ───────────────────────────

    /** IDs of shared inbox items the user has already seen (opened the inbox). */
    private val _seenSharedItemIds = MutableStateFlow<Set<String>>(emptySet())

    /** IDs of friend requests the user has already seen (opened Friends screen). */
    private val _seenFriendRequestIds = MutableStateFlow<Set<String>>(emptySet())

    /**
     * IDs of friends whose messages the user has already seen (opened their chat).
     * Persisted across app restarts so red dots don't reappear for already-read chats.
     */
    private val _seenMessageFriendIds = MutableStateFlow<Set<String>>(emptySet())

    /**
     * Raw per-friend unread counts fed from the Firestore listener in AppViewModel/FriendsViewModel.
     * Stored here so the seen-message filter can be applied centrally.
     */
    private val _rawUnreadPerFriend = MutableStateFlow<Map<String, Int>>(emptyMap())

    /**
     * Per-friend unread counts filtered by [_seenMessageFriendIds].
     * A friend's unread count is zeroed out if the user has already opened that chat
     * (i.e. their ID is in the seen set). This ensures red dots don't reappear on
     * app restart for chats the user has already read.
     */
    val unseenUnreadPerFriend: kotlinx.coroutines.flow.Flow<Map<String, Int>> =
        kotlinx.coroutines.flow.combine(_rawUnreadPerFriend, _seenMessageFriendIds) { raw, seen ->
            raw.mapValues { (friendId, count) -> if (friendId in seen) 0 else count }
                .filter { it.value > 0 }
        }

    /**
     * Whether there are unseen shared inbox items.
     * Uses persisted seen IDs, so items already viewed by the same user/device remain
     * hidden after app restart or logout/login.
     */
    val hasUnseenSharedItems: kotlinx.coroutines.flow.Flow<Boolean> =
        kotlinx.coroutines.flow.combine(_pendingSharedItems, _seenSharedItemIds) { items, seen ->
            items.any { it.itemId !in seen }
        }

    /** Count of unseen shared inbox items (for accurate badge display). */
    val unseenSharedItemsCount: kotlinx.coroutines.flow.Flow<Int> =
        kotlinx.coroutines.flow.combine(_pendingSharedItems, _seenSharedItemIds) { items, seen ->
            items.count { it.itemId !in seen }
        }

    /** Count of unseen friend requests (persisted across app restarts). */
    val unseenFriendRequestCount: kotlinx.coroutines.flow.Flow<Int> =
        kotlinx.coroutines.flow.combine(_incomingRequests, _seenFriendRequestIds) { requests, seen ->
            requests.count { it.requestId !in seen }
        }

    /**
     * Call this when the user opens the Shared Inbox screen so all currently
     * pending items are considered "seen" and the notification badge clears.
     *
     * **Persistence:** Seen item IDs are saved to SharedPreferences so the red dot
     * does not reappear on app restart for items the user has already viewed.
     */
    fun markSharedItemsSeen() {
        val userId = currentUserId ?: return
        val currentIds = _pendingSharedItems.value.map { it.itemId }.toSet()
        _seenSharedItemIds.value = _seenSharedItemIds.value + currentIds

        // Persist to storage so red dots don't reappear on app restart
        scope.launch(Dispatchers.IO) {
            try {
                SeenItemsStorage.saveSeenItemIds(context, userId, _seenSharedItemIds.value)
            } catch (e: Exception) {
                Log.e("SharedFriendsDS", "Failed to persist seen shared items", e)
            }
        }
    }

    /**
     * Call this when the user opens the Friends screen so all currently
     * visible friend requests are considered "seen" and the badge count reflects only new ones.
     *
     * **Persistence:** Seen request IDs are saved to SharedPreferences so the badge
     * shows only truly NEW requests after app restart.
     */
    fun markFriendRequestsSeen() {
        val userId = currentUserId ?: return
        val currentIds = _incomingRequests.value.map { it.requestId }.toSet()
        _seenFriendRequestIds.value = _seenFriendRequestIds.value + currentIds

        // Persist to storage so badges don't reappear on app restart
        scope.launch(Dispatchers.IO) {
            try {
                SeenItemsStorage.saveSeenFriendRequestIds(context, userId, _seenFriendRequestIds.value)
            } catch (e: Exception) {
                Log.e("SharedFriendsDS", "Failed to persist seen friend requests", e)
            }
        }
    }

    /**
     * Call when the user opens a chat with [friendId].
     * That friend's messages are no longer counted as unseen; their red dot clears.
     * Persisted so the red dot does not reappear on app restart.
     */
    fun markMessageFriendSeen(friendId: String) {
        val userId = currentUserId ?: return
        _seenMessageFriendIds.value = _seenMessageFriendIds.value + friendId
        scope.launch(Dispatchers.IO) {
            try {
                SeenItemsStorage.addSeenMessageFriendId(context, userId, friendId)
            } catch (e: Exception) {
                Log.e("SharedFriendsDS", "Failed to persist seen message friend: $friendId", e)
            }
        }
    }

    /**
     * Update the raw per-friend unread map from the Firestore listener.
     * Called by AppViewModel whenever the Firestore unreadPerFriend field changes.
     * [unseenUnreadPerFriend] will automatically filter using [_seenMessageFriendIds].
     *
     * If a friend now has NEW unread messages (Firestore count > 0), they are removed
     * from the seen set so their red dot reappears correctly.
     */
    fun updateRawUnreadPerFriend(unreadMap: Map<String, Int>) {
        val previousMap = _rawUnreadPerFriend.value
        _rawUnreadPerFriend.value = unreadMap

        // Re-show a friend's red dot only when unread count increases.
        val friendsWithNewMessages = unreadMap
            .filter { (friendId, newCount) ->
                newCount > 0 && newCount > (previousMap[friendId] ?: 0)
            }
            .keys
        if (friendsWithNewMessages.isNotEmpty()) {
            val currentSeen = _seenMessageFriendIds.value
            val stillSeen = currentSeen - friendsWithNewMessages
            if (stillSeen != currentSeen) {
                _seenMessageFriendIds.value = stillSeen
                val userId = currentUserId ?: return
                scope.launch(Dispatchers.IO) {
                    try {
                        SeenItemsStorage.saveSeenMessageFriendIds(context, userId, stillSeen)
                    } catch (e: Exception) {
                        Log.e("SharedFriendsDS", "Failed to persist seen message friend set", e)
                    }
                }
            }
        }
    }

    // ── In-memory username cache (avoid re-fetching sender profile on share) ──

    /** Cache: userId → username. Populated when friends list loads. */
    private val usernameCache = mutableMapOf<String, String>()

    /**
     * Cache the authenticated user's own username so shareWord can resolve it without
     * a Firestore read.  Called from MyProfileViewModel when profile loads.
     */
    fun cacheOwnUsername(userId: String, username: String) {
        if (username.isNotBlank()) usernameCache[userId] = username
    }

    /**
     * Look up a cached username by userId.  Returns null if not yet cached.
     */
    fun getCachedUsername(userId: String): String? = usernameCache[userId]

    // ── Lifecycle ────────────────────────────────────────────────────────────

    /**
     * Start observing all collections for [userId].
     * Idempotent: does nothing if already observing the same user.
     */
    fun startObserving(userId: String) {
        if (userId == currentUserId &&
            friendsJob?.isActive == true &&
            requestsJob?.isActive == true &&
            inboxJob?.isActive == true
        ) return

        stopObserving()
        observeGeneration += 1
        val generation = observeGeneration
        currentUserId = userId
        val uid = UserId(userId)

        startupJob = scope.launch {
            // Restore all persisted seen-state from SharedPreferences on IO before listeners start.
            try {
                val restored = withContext(Dispatchers.IO) {
                    Triple(
                        SeenItemsStorage.loadSeenItemIds(context, userId),
                        SeenItemsStorage.loadSeenFriendRequestIds(context, userId),
                        SeenItemsStorage.loadSeenMessageFriendIds(context, userId)
                    )
                }
                _seenSharedItemIds.value = restored.first
                _seenFriendRequestIds.value = restored.second
                _seenMessageFriendIds.value = restored.third
            } catch (_: CancellationException) {
                // Expected during rapid stop/start or account switch; keep logs clean.
            } catch (e: Exception) {
                Log.e("SharedFriendsDS", "Failed to restore seen-state for user=$userId", e)
            }
            if (currentUserId != userId || observeGeneration != generation) {
                return@launch
            }
            startListeners(uid)
        }
    }

    private fun startListeners(uid: UserId) {
        friendsJob = scope.launch {
            listenWithBackoff("Friends") { markHealthy ->
                friendsRepository.observeFriends(uid).collect { list ->
                    markHealthy()
                    _friends.value = list
                    list.forEach { rel ->
                        if (rel.friendUsername.isNotBlank()) {
                            usernameCache[rel.friendId] = rel.friendUsername
                        }
                    }
                }
            }
        }
    
        requestsJob = scope.launch {
            listenWithBackoff("Requests") { markHealthy ->
                friendsRepository.observeIncomingRequests(uid).collect { list ->
                    markHealthy()
                    _incomingRequests.value = list
                    val currentRequestIds = list.map { it.requestId }.toSet()
                    // Remove IDs from seenSet that are no longer pending (accepted/rejected)
                    _seenFriendRequestIds.value = _seenFriendRequestIds.value.intersect(currentRequestIds)
                }
            }
        }

        inboxJob = scope.launch {
            listenWithBackoff("Shared inbox") { markHealthy ->
                sharingRepository.observeSharedInbox(uid).collect { list ->
                    markHealthy()
                    // Resolve missing usernames from the in-memory cache (populated from friends list).
                    // This ensures items shared by friends display the correct sender name,
                    // even if the item document didn't store fromUsername (older format).
                    val resolvedList = list.map { item ->
                        if (item.fromUsername.isBlank() && item.fromUserId.isNotBlank()) {
                            val cachedName = usernameCache[item.fromUserId]
                            if (cachedName != null) item.copy(fromUsername = cachedName) else item
                        } else {
                            item
                        }
                    }
                    _pendingSharedItems.value = resolvedList
                    val currentIds = resolvedList.map { it.itemId }.toSet()
                    // Remove IDs from seenSet that are no longer pending (accepted/dismissed)
                    _seenSharedItemIds.value = _seenSharedItemIds.value.intersect(currentIds)
                }
            }
        }
    }

    /**
     * Runs one listener and, if it fails, restarts only that listener after
     * [retryDelayMs]: 5 s, 10 s, 20 s ... up to 5 minutes. The wait resets once the
     * listener delivers data again. A listener that keeps failing (for example a
     * rules error) therefore costs a few reads an hour, not one every 5 seconds.
     * [stopObserving] cancels the job, which ends the loop.
     */
    private suspend fun listenWithBackoff(name: String, listen: suspend (markHealthy: () -> Unit) -> Unit) {
        var failures = 0
        while (true) {
            try {
                listen { failures = 0 }
                return
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                failures += 1
                val wait = retryDelayMs(failures)
                Log.w("SharedFriendsDS", "$name listener error, retrying in ${wait / 1000}s", e)
                delay(wait)
            }
        }
    }

    /**
     * Stop observing and clear in-memory state only.
     *
     * IMPORTANT: Persisted seen-item IDs are intentionally NOT cleared here.
     * They must survive app restarts so badges don't reappear for already-viewed items.
     */
    fun stopObserving() {
        observeGeneration += 1
        startupJob?.cancel()
        friendsJob?.cancel()
        requestsJob?.cancel()
        inboxJob?.cancel()
        startupJob = null
        friendsJob = null
        requestsJob = null
        inboxJob = null

        // Clear only in-memory state — do NOT touch SharedPreferences here
        currentUserId = null
        _friends.value = emptyList()
        _incomingRequests.value = emptyList()
        _pendingSharedItems.value = emptyList()
        _seenSharedItemIds.value = emptySet()
        _seenFriendRequestIds.value = emptySet()
        _seenMessageFriendIds.value = emptySet()
        _rawUnreadPerFriend.value = emptyMap()
        usernameCache.clear()
    }

    /**
     * Update in-memory friend display names from a freshly-fetched username map.
     * Called after syncFriendUsernames() returns so the UI shows the latest names
     * without waiting for the real-time listener to pick up the Firestore write.
     */
    fun applyUsernameUpdates(updates: Map<String, String>) {
        if (updates.isEmpty()) return
        val current = _friends.value
        val updated = current.map { rel ->
            val newName = updates[rel.friendId]
            if (newName != null && newName != rel.friendUsername) rel.copy(friendUsername = newName)
            else rel
        }
        if (updated != current) {
            _friends.value = updated
            // Also update the username cache
            updates.forEach { (uid, name) -> if (name.isNotBlank()) usernameCache[uid] = name }
        }
    }

    internal companion object {
        private const val FIRST_RETRY_MS = 5_000L
        private const val MAX_RETRY_MS = 5 * 60 * 1000L

        /** The wait before restart number [failures] (1-based): doubles from 5 s, capped at 5 minutes. */
        fun retryDelayMs(failures: Int): Long {
            val doublings = (failures - 1).coerceIn(0, 10)
            return (FIRST_RETRY_MS shl doublings).coerceAtMost(MAX_RETRY_MS)
        }
    }
}
