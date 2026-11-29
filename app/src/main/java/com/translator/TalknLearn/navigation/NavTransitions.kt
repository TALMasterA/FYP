package com.translator.TalknLearn.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.navigation.NavBackStackEntry
import com.translator.TalknLearn.ui.theme.AppMotion

/*
 * Screen transitions for the app's NavHost (Material motion):
 * - Between two tabs: "fade through". The old tab fades out quickly, the new
 *   one fades in and grows slightly. Tabs are peers, so nothing slides.
 * - Into a screen and back: "shared axis X". Both screens slide a short way
 *   and fade, forwards towards the start edge and back towards the end edge.
 *   slideIntoContainer/slideOutOfContainer follow the layout direction, so
 *   right-to-left languages slide the other way.
 */

private typealias NavScope = AnimatedContentTransitionScope<NavBackStackEntry>

/** True when both routes are tab roots, so the move is a tab switch. */
internal fun isTabSwitch(fromRoute: String?, toRoute: String?): Boolean =
    fromRoute in tabRootRoutes && toRoute in tabRootRoutes

private fun NavScope.isTabSwitch(): Boolean =
    isTabSwitch(initialState.destination.route, targetState.destination.route)

/** Slide only a fraction of the width: a full-width slide feels heavy. */
private const val SLIDE_FRACTION = 10
private const val FADE_THROUGH_OUT_MILLIS = 90
private const val FADE_THROUGH_IN_SCALE = 0.92f

private fun <T> screenSpec() = tween<T>(AppMotion.mediumMillis)

private fun fadeThroughIn(): EnterTransition {
    val spec = tween<Float>(
        durationMillis = AppMotion.mediumMillis - FADE_THROUGH_OUT_MILLIS,
        delayMillis = FADE_THROUGH_OUT_MILLIS,
    )
    return fadeIn(spec) + scaleIn(spec, initialScale = FADE_THROUGH_IN_SCALE)
}

private fun fadeThroughOut(): ExitTransition = fadeOut(tween(FADE_THROUGH_OUT_MILLIS))

internal fun NavScope.appEnterTransition(): EnterTransition =
    if (isTabSwitch()) {
        fadeThroughIn()
    } else {
        slideIntoContainer(SlideDirection.Start, screenSpec()) { it / SLIDE_FRACTION } + fadeIn(screenSpec())
    }

internal fun NavScope.appExitTransition(): ExitTransition =
    if (isTabSwitch()) {
        fadeThroughOut()
    } else {
        slideOutOfContainer(SlideDirection.Start, screenSpec()) { it / SLIDE_FRACTION } + fadeOut(screenSpec())
    }

internal fun NavScope.appPopEnterTransition(): EnterTransition =
    if (isTabSwitch()) {
        fadeThroughIn()
    } else {
        slideIntoContainer(SlideDirection.End, screenSpec()) { it / SLIDE_FRACTION } + fadeIn(screenSpec())
    }

internal fun NavScope.appPopExitTransition(): ExitTransition =
    if (isTabSwitch()) {
        fadeThroughOut()
    } else {
        slideOutOfContainer(SlideDirection.End, screenSpec()) { it / SLIDE_FRACTION } + fadeOut(screenSpec())
    }
