package com.translator.TalknLearn.screenshots

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import com.google.firebase.Timestamp
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.screens.friends.ChatClock
import com.translator.TalknLearn.screens.friends.SharedInboxActions
import com.translator.TalknLearn.screens.friends.SharedInboxList
import com.translator.TalknLearn.screens.friends.SharedInboxUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.Locale

/** Shared Inbox cards with content previews (Phase 5 part 2). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SharedInboxScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val clock = ChatClock(today = LocalDate.of(2026, 12, 3), zone = ZoneOffset.UTC, locale = Locale.US)
    private val names = mapOf("en-US" to "English", "ja-JP" to "Japanese", "ko-KR" to "Korean")

    private fun at(day: Int, hour: Int, minute: Int) =
        Timestamp(LocalDateTime.of(2026, 12, day, hour, minute).toEpochSecond(ZoneOffset.UTC), 0)

    private val items = listOf(
        SharedItem(
            itemId = "w1",
            fromUsername = "yuki",
            type = SharedItemType.WORD,
            content = mapOf(
                "sourceText" to "See you tomorrow",
                "targetText" to "また明日",
                "notes" to "Casual. Use with friends, not at work.",
                "sourceLang" to "en-US",
                "targetLang" to "ja-JP",
            ),
            createdAt = at(3, 9, 41),
        ),
        SharedItem(
            itemId = "s1",
            fromUsername = "minjun",
            type = SharedItemType.LEARNING_SHEET,
            content = mapOf(
                "title" to "Learning Sheet: en-US → ko-KR",
                "description" to "# Café phrases\n\n- **아메리카노 주세요** — An americano, please\n- **얼마예요?** — How much is it?",
            ),
            createdAt = at(2, 18, 5),
        ),
        SharedItem(
            itemId = "w2",
            fromUsername = "yuki",
            type = SharedItemType.WORD,
            content = mapOf(
                "sourceText" to "station",
                "targetText" to "駅",
                "sourceLang" to "en-US",
                "targetLang" to "ja-JP",
            ),
            createdAt = at(1, 12, 0),
        ),
    )

    private val state = SharedInboxUiState(
        isLoading = false,
        sharedItems = items,
        newItemCount = 2,
        newItemIds = setOf("w1", "s1"),
    )

    @Test
    fun sharedInboxLight() = capture("shared_inbox_light", darkTheme = false) { Inbox() }

    @Test
    fun sharedInboxDark() = capture("shared_inbox_dark", darkTheme = true) { Inbox() }

    private fun capture(name: String, darkTheme: Boolean, content: @Composable () -> Unit) {
        composeRule.setContent { ScreenshotTheme(darkTheme = darkTheme) { content() } }
        composeRule.onRoot().captureRoboImage("$SCREENSHOT_DIR/$name.png")
    }

    @Composable
    private fun Inbox() {
        SharedInboxList(
            state = state,
            clock = clock,
            languageName = { names[it] ?: it },
            actions = SharedInboxActions(),
            t = { BaseUiTexts[it.ordinal] },
        )
    }
}
