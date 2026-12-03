package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.friends.FriendMessage
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.friends.ChatActions
import com.translator.TalknLearn.screens.friends.ChatClock
import com.translator.TalknLearn.screens.friends.ChatContent
import com.translator.TalknLearn.screens.friends.ChatUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.Locale

/** The chat body (Phase 5 part 1): day headers, grouped bubbles and the translation toggle. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class ChatScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val me = "me"
    private val friend = "yuki"
    private val clock = ChatClock(today = LocalDate.of(2026, 12, 3), zone = ZoneOffset.UTC, locale = Locale.US)

    private fun msg(id: String, sender: String, text: String, day: Int, hour: Int, minute: Int) = FriendMessage(
        messageId = id,
        senderId = sender,
        content = text,
        createdAt = Timestamp(LocalDateTime.of(2026, 12, day, hour, minute).toEpochSecond(ZoneOffset.UTC), 0),
    )

    private val messages = listOf(
        msg("m1", friend, "こんにちは！元気ですか？", 1, 18, 2),
        msg("m2", me, "Hi Yuki! I'm good, thanks.", 1, 18, 5),
        msg("m3", me, "I'm learning Japanese on TalknLearn.", 1, 18, 6),
        msg("m4", friend, "すごい！", 2, 9, 30),
        msg("m5", friend, "明日、駅で会いましょう。", 2, 9, 31),
        msg("m6", me, "See you at the station at 10.", 3, 8, 15),
    )

    private val translations = mapOf(
        "こんにちは！元気ですか？" to "Hello! How are you?",
        "すごい！" to "Amazing!",
        "明日、駅で会いましょう。" to "Let's meet at the station tomorrow.",
    )

    private val baseState = ChatUiState(
        isLoading = false,
        messages = messages,
        friendUsername = friend,
        currentUserId = me,
        hasMoreMessages = false,
    )

    @Test
    fun chatLight() = capture("chat_light", darkTheme = false) { Chat(baseState) }

    @Test
    fun chatDark() = capture("chat_dark", darkTheme = true) { Chat(baseState.copy(messageText = "Sounds good")) }

    @Test
    fun chatTranslatedLight() = capture("chat_translated_light", darkTheme = false) {
        Chat(baseState.copy(translatedMessages = translations, showTranslation = true), expanded = setOf("m5"))
    }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Chat(state: ChatUiState, expanded: Set<String> = emptySet()) {
        ChatContent(
            state = state,
            clock = clock,
            expandedOriginals = expanded,
            actions = ChatActions(),
            t = { BaseUiTexts[it.ordinal] },
        )
    }
}
