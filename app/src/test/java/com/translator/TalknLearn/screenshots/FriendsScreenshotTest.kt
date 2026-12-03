package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.FriendRequest
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.friends.FriendsActions
import com.translator.TalknLearn.screens.friends.FriendsBadges
import com.translator.TalknLearn.screens.friends.FriendsContent
import com.translator.TalknLearn.screens.friends.FriendsUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

/** The Friends list (Phase 5 part 2): search entry, inbox row, requests and friends. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class FriendsScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val state = FriendsUiState(
        isLoading = false,
        incomingRequests = listOf(
            FriendRequest(requestId = "r1", fromUsername = "minjun", note = "Hi! We met in the Korean class."),
            FriendRequest(requestId = "r2", fromUsername = "lucia"),
        ),
        outgoingRequests = listOf(FriendRequest(requestId = "o1", toUsername = "tomas")),
        friends = listOf(
            FriendRelation(friendId = "f1", friendUsername = "yuki"),
            FriendRelation(friendId = "f2", friendUsername = "amelie"),
            FriendRelation(friendId = "f3", friendUsername = "chen"),
        ),
        unreadCountPerFriend = mapOf("f1" to 3),
        currentUserHasUsername = true,
    )

    @Test
    fun friendsLight() = capture("friends_light", darkTheme = false) {
        Friends(state, FriendsBadges(newSharedItems = 2, newRequests = 2))
    }

    @Test
    fun friendsDeleteModeDark() = capture("friends_delete_dark", darkTheme = true) {
        Friends(
            state.copy(incomingRequests = emptyList(), isDeleteMode = true, selectedFriendIds = setOf("f2")),
            FriendsBadges(),
        )
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Friends(state: FriendsUiState, badges: FriendsBadges) {
        FriendsContent(
            state = state,
            badges = badges,
            actions = FriendsActions(),
            t = { BaseUiTexts[it.ordinal] },
        )
    }
}
