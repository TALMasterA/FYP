package com.translator.TalknLearn.ui.components

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.translator.TalknLearn.screenshots.ScreenshotTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Behaviour of the Phase 2c shared components (screenshots are in `screenshots/`). */
@RunWith(RobolectricTestRunner::class)
class ComponentKitTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun choiceCard_isRadioButtonWithSelectedState() {
        var selected by mutableStateOf(0)
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                androidx.compose.foundation.layout.Column {
                    listOf("Thank you", "Goodbye").forEachIndexed { index, option ->
                        ChoiceCard(text = option, selected = selected == index, onClick = { selected = index })
                    }
                }
            }
        }

        composeRule.onNodeWithText("Thank you")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.RadioButton))
            .assertIsSelected()
        composeRule.onNodeWithText("Goodbye").assertIsNotSelected().performClick()

        assertEquals(1, selected)
        composeRule.onNodeWithText("Goodbye").assertIsSelected()
        composeRule.onNodeWithText("Thank you").assertIsNotSelected()
    }

    @Test
    fun appSnackbarEffect_showsMessage_thenClearsAfterItCloses() {
        val hostState = SnackbarHostState()
        var message: String? by mutableStateOf("Shared!")
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                CompositionLocalProvider(LocalAppSnackbarHostState provides hostState) {
                    AppSnackbarEffect(message) { message = null }
                    AppSnackbarHost(hostState)
                }
            }
        }

        composeRule.onNodeWithText("Shared!").assertExists()
        // Still set while the snackbar is open: clearing early would close it.
        assertEquals("Shared!", message)

        composeRule.runOnIdle { hostState.currentSnackbarData?.dismiss() }
        composeRule.waitForIdle()

        assertNull(message)
        composeRule.onNodeWithText("Shared!").assertDoesNotExist()
    }

    @Test
    fun settingsRow_wholeRowIsOneSwitch() {
        var checked by mutableStateOf(false)
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                SettingsRow(headline = "Messages", checked = checked, onCheckedChange = { checked = it })
            }
        }

        // One merged node with the switch role, so TalkBack reads "Messages, switch, off".
        composeRule.onNodeWithText("Messages")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Switch))
            .assertIsOff()
            .performClick()

        assertTrue(checked)
        composeRule.onNodeWithText("Messages").assertIsOn()
    }

    @Test
    fun listRow_clickRunsAction_andSectionHeaderIsHeading() {
        var clicks = 0
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                androidx.compose.foundation.layout.Column {
                    SectionHeader(title = "Account")
                    ListGroup { ListRow(headline = "Shop", onClick = { clicks++ }) }
                }
            }
        }

        composeRule.onNodeWithText("Account").assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))
        composeRule.onNodeWithText("Shop")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
            .performClick()

        assertEquals(1, clicks)
    }
}
