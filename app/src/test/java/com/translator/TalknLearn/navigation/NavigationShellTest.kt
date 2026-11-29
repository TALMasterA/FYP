package com.translator.TalknLearn.navigation

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.translator.TalknLearn.AppScreen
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
        assertFalse(isTabLocked(AppScreen.Home.route, isLoggedIn = false))
        assertFalse(isTabLocked(AppScreen.Settings.route, isLoggedIn = false))
        assertTrue(isTabLocked(AppScreen.Speech.route, isLoggedIn = false))
        assertTrue(isTabLocked(AppScreen.Learning.route, isLoggedIn = false))
        assertTrue(isTabLocked(AppScreen.Friends.route, isLoggedIn = false))
        tabRootRoutes.forEach { assertFalse(isTabLocked(it, isLoggedIn = true)) }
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
        setBar(isLoggedIn = false, opened = opened, locked = locked)

        composeRule.onNodeWithText("Learn").performClick()
        composeRule.onNodeWithText("Settings").performClick()

        assertEquals(listOf(AppScreen.Learning.route), locked)
        assertEquals(listOf(AppScreen.Settings.route), opened)
        composeRule.onNodeWithContentDescription("Locked: Learn", useUnmergedTree = true).assertExists()
    }

    @Test
    fun signedIn_tappingTab_navigates_andSelectedTabDoesNothing() {
        val opened = mutableListOf<String>()
        val locked = mutableListOf<String>()
        setBar(isLoggedIn = true, opened = opened, locked = locked)

        composeRule.onNodeWithText("Home").performClick()
        composeRule.onNodeWithText("Friends").performClick()

        assertEquals(listOf(AppScreen.Friends.route), opened)
        assertTrue(locked.isEmpty())
        composeRule.onNodeWithText("3", useUnmergedTree = true).assertExists()
    }

    private fun setBar(isLoggedIn: Boolean, opened: MutableList<String>, locked: MutableList<String>) {
        composeRule.setContent {
            ScreenshotTheme(darkTheme = false) {
                AppBottomBar(
                    currentRoute = AppScreen.Home.route,
                    isLoggedIn = isLoggedIn,
                    friendsBadgeCount = 3,
                    label = BottomNavItem::defaultLabel,
                    lockedDescription = { "Locked: ${it.defaultLabel}" },
                    onTabClick = { item, isLocked -> if (isLocked) locked += item.route else opened += item.route },
                )
            }
        }
    }
}
