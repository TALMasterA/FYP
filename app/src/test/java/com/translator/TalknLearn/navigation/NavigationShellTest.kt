package com.translator.TalknLearn.navigation

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.translator.TalknLearn.AppScreen
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.screenshots.ScreenshotTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The Phase 2d navigation shell: tab rules, transitions and the bottom bar. */
@RunWith(RobolectricTestRunner::class)
class NavigationShellTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun tabRoots_areTheFiveTabs() {
        assertEquals(
            setOf(
                AppScreen.Home.route,
                AppScreen.Speech.route,
                AppScreen.Learning.route,
                AppScreen.Friends.route,
                AppScreen.Settings.route,
            ),
            tabRootRoutes,
        )
    }

    @Test
    fun guest_canOpenOnlyHomeAndSettings() {
        assertFalse(isTabLocked(AppScreen.Home.route, authState = AuthState.LoggedOut))
        assertFalse(isTabLocked(AppScreen.Settings.route, authState = AuthState.LoggedOut))
        assertTrue(isTabLocked(AppScreen.Speech.route, authState = AuthState.LoggedOut))
        assertTrue(isTabLocked(AppScreen.Learning.route, authState = AuthState.LoggedOut))
        assertTrue(isTabLocked(AppScreen.Friends.route, authState = AuthState.LoggedOut))
        tabRootRoutes.forEach { assertFalse(isTabLocked(it, authState = AuthState.LoggedIn(User(uid = "user")))) }
    }

    @Test
    fun tabSwitch_onlyBetweenTwoTabRoots() {
        assertTrue(isTabSwitch(AppScreen.Home.route, AppScreen.Learning.route))
        assertFalse(isTabSwitch(AppScreen.Home.route, AppScreen.Login.route))
        assertFalse(isTabSwitch(AppScreen.Shop.route, AppScreen.Settings.route))
        assertFalse(isTabSwitch(null, AppScreen.Home.route))
    }

    @Test
    fun badgeText_capsAt99() {
        assertEquals("7", badgeText(7))
        assertEquals("99", badgeText(99))
        assertEquals("99+", badgeText(100))
    }

    @Test
    fun guest_tappingLockedTab_explainsInsteadOfNavigating() {
        val opened = mutableListOf<String>()
        val locked = mutableListOf<String>()
        setBar(authState = AuthState.LoggedOut, opened = opened, locked = locked)

        composeRule.onNodeWithText("Learn").performClick()
        composeRule.onNodeWithText("Settings").performClick()

        assertEquals(listOf(AppScreen.Learning.route), locked)
        assertEquals(listOf(AppScreen.Settings.route), opened)
        composeRule.onAllNodes(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Locked"))
            .fetchSemanticsNodes().also { assertEquals(3, it.size) }
    }

    @Test
    fun signedIn_tappingTab_navigates_andSelectedTabDoesNothing() {
        val opened = mutableListOf<String>()
        val locked = mutableListOf<String>()
        setBar(authState = AuthState.LoggedIn(User(uid = "user")), opened = opened, locked = locked)

        composeRule.onNodeWithText("Home").performClick()
        composeRule.onNodeWithText("Friends").performClick()

        assertEquals(listOf(AppScreen.Friends.route), opened)
        assertTrue(locked.isEmpty())
        composeRule.onNodeWithText("3", useUnmergedTree = true).assertExists()
    }

    @Test
    fun restoringAuth_disablesAccountTabsWithoutShowingGuestLocks() {
        setBar(AuthState.Loading, opened = mutableListOf(), locked = mutableListOf())

        listOf("Translate", "Learn", "Friends").forEach { label ->
            composeRule.onNodeWithText(label).assertIsNotEnabled()
        }
        assertTrue(
            composeRule.onAllNodes(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Locked"))
                .fetchSemanticsNodes().isEmpty(),
        )
    }

    private fun setBar(authState: AuthState, opened: MutableList<String>, locked: MutableList<String>) {
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                AppBottomBar(
                    currentRoute = AppScreen.Home.route,
                    authState = authState,
                    friendsBadgeCount = 3,
                    label = BottomNavItem::defaultLabel,
                    lockedDescription = "Locked",
                    onTabClick = { item, isLocked -> if (isLocked) locked += item.route else opened += item.route },
                )
            }
        }
    }
}
