package com.translator.TalknLearn.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier

/**
 * The one snackbar host for the whole app.
 *
 * `AppNavigation` creates the [SnackbarHostState], shows [AppSnackbarHost] in
 * its outer Scaffold and provides the state through [LocalAppSnackbarHostState].
 * Screens never place their own `Snackbar`: a snackbar drawn inside a screen
 * can end up under other content (this hid the Word bank messages behind its
 * detail view). Use [showAppSnackbar] or [AppSnackbarEffect] instead.
 *
 * The default value is a fresh host that nobody shows, so a screen rendered
 * outside `AppNavigation` (a preview or screenshot test) still composes.
 */
val LocalAppSnackbarHostState = staticCompositionLocalOf { SnackbarHostState() }

/** Snackbar content plus a tone, so errors use the error colours. */
private data class AppSnackbarVisuals(
    override val message: String,
    override val actionLabel: String?,
    override val duration: SnackbarDuration,
    val isError: Boolean,
) : SnackbarVisuals {
    override val withDismissAction: Boolean = false
}

/** Shows a snackbar and waits until it closes. Errors use the error colours. */
suspend fun SnackbarHostState.showAppSnackbar(
    message: String,
    isError: Boolean = false,
    actionLabel: String? = null,
    duration: SnackbarDuration = if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Long,
): SnackbarResult = showSnackbar(AppSnackbarVisuals(message, actionLabel, duration, isError))

/**
 * Shows [message] once each time it changes to a non-null value, then calls
 * [onShown] (usually the ViewModel's "clear message"). [onShown] runs after
 * the snackbar closes: clearing first would restart this effect and close
 * the snackbar at once.
 */
@Composable
fun AppSnackbarEffect(message: String?, isError: Boolean = false, onShown: () -> Unit) {
    val hostState = LocalAppSnackbarHostState.current
    LaunchedEffect(message) {
        if (message != null) {
            hostState.showAppSnackbar(message, isError)
            onShown()
        }
    }
}

/** The host itself; only `AppNavigation` uses it. */
@Composable
fun AppSnackbarHost(hostState: SnackbarHostState, modifier: Modifier = Modifier) {
    SnackbarHost(hostState = hostState, modifier = modifier) { data ->
        val isError = (data.visuals as? AppSnackbarVisuals)?.isError == true
        if (isError) {
            Snackbar(
                snackbarData = data,
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                actionColor = MaterialTheme.colorScheme.onErrorContainer,
            )
        } else {
            Snackbar(snackbarData = data)
        }
    }
}
