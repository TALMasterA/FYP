package com.translator.TalknLearn.screens.login

import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.translator.TalknLearn.core.AppLanguageDropdown
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState

internal fun resolveGoogleWebClientId(context: Context): String? {
    val resourceId = context.resources.getIdentifier(
        "default_web_client_id",
        "string",
        context.packageName,
    )
    if (resourceId == 0) return null
    return context.getString(resourceId).trim().takeIf { it.isNotEmpty() }
}

/**
 * Login / Register. The form itself is [LoginContent]; this wrapper holds the
 * view model, the Google sign-in launcher and the form state.
 *
 * Errors stay until the user edits the field they are about or submits again
 * (see [errorClearedByEdit]), so TalkBack users have time to hear them.
 */
@Composable
fun LoginScreen(
    uiLanguages: List<Pair<String, String>>,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = hiltViewModel(),
    onLoginSuccess: () -> Unit = {},
    onOpenResetPassword: () -> Unit = {},
) {
    val authState by viewModel.authState.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, _) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    if (authState is AuthState.LoggedIn) {
        LaunchedEffect(Unit) { onLoginSuccess() }
        return
    }

    var form by rememberSaveable(stateSaver = LoginFormSaver) { mutableStateOf(LoginFormState()) }
    // A problem found before calling the view model (Register: passwords differ or too short).
    var localError by remember { mutableStateOf<UiTextKey?>(null) }
    val focusManager = LocalFocusManager.current
    val notice = rememberUpdateLogoutNotice(t)
    val startGoogleSignIn = rememberGoogleSignIn(viewModel)

    val submit = {
        focusManager.clearFocus()
        viewModel.clearError()
        localError = if (form.isLogin) null else registerFormError(form.password, form.confirmPassword)
        when {
            localError != null -> Unit
            form.isLogin -> viewModel.login(form.email.trim(), form.password.trim())
            else -> viewModel.register(form.email.trim(), form.password.trim())
        }
    }

    StandardScreenScaffold(
        title = if (form.isLogin) t(UiTextKey.AuthLoginTitle) else t(UiTextKey.AuthRegisterTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
    ) { innerPadding ->
        LoginContent(
            form = form,
            status = LoginStatus(
                error = localError?.let { StatusText(it) } ?: uiState.error,
                isLoading = uiState.isLoading,
                notice = notice,
            ),
            t = t,
            callbacks = LoginCallbacks(
                onFormChange = { next ->
                    localError?.let { if (errorClearedByEdit(form, next, it)) localError = null }
                    uiState.error?.let { if (errorClearedByEdit(form, next, it.key)) viewModel.clearError() }
                    form = next
                },
                onSubmit = submit,
                onGoogleSignIn = {
                    localError = null
                    startGoogleSignIn()
                },
                onForgotPassword = onOpenResetPassword,
            ),
            modifier = modifier.padding(innerPadding),
            header = {
                AppLanguageDropdown(
                    uiLanguages = uiLanguages,
                    appLanguageState = appLanguageState,
                    onUpdateAppLanguage = onUpdateAppLanguage,
                    uiText = uiText,
                    isLoggedIn = false,
                )
            },
        )
    }
}

/** "The app was updated, please sign in again", shown once after an update logged the user out. */
@Composable
private fun rememberUpdateLogoutNotice(t: (UiTextKey) -> String): String? {
    val context = LocalContext.current
    var notice by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        val prefs = context.getSharedPreferences("app_update_prefs", Context.MODE_PRIVATE)
        if (prefs.getString("logout_reason", null) == "updated") {
            notice = t(UiTextKey.AuthUpdatedLoginAgain)
            prefs.edit().remove("logout_reason").apply()
        }
    }
    return notice
}

/** Returns a function that opens the Google account chooser and signs in with the picked account. */
@Composable
private fun rememberGoogleSignIn(viewModel: AuthViewModel): () -> Unit {
    val context = LocalContext.current
    // Resolve this dynamically because some CI/test Firebase configs omit the
    // generated default_web_client_id resource even though the rest of the app can compile.
    val googleSignInClient: GoogleSignInClient? = remember(context) {
        resolveGoogleWebClientId(context)?.let { webClientId ->
            val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(webClientId)
                .requestEmail()
                .build()
            GoogleSignIn.getClient(context, gso)
        }
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        try {
            val account = GoogleSignIn.getSignedInAccountFromIntent(result.data).getResult(ApiException::class.java)
            val idToken = account?.idToken
            if (idToken.isNullOrBlank()) {
                viewModel.reportGoogleSignInError(StatusText(UiTextKey.AuthMsgGoogleNoToken))
            } else {
                viewModel.signInWithGoogle(idToken)
            }
        } catch (e: ApiException) {
            viewModel.reportGoogleSignInError(
                StatusText(UiTextKey.AuthMsgGoogleFailedCode, mapOf("code" to e.statusCode.toString())),
            )
        }
    }
    return {
        val client = googleSignInClient
        if (client == null) {
            viewModel.reportGoogleSignInError(StatusText(UiTextKey.AuthMsgGoogleNotConfigured))
        } else {
            // Sign out of any cached Google account so the chooser is shown each
            // time, allowing the user to switch accounts.
            client.signOut()
            launcher.launch(client.signInIntent)
        }
    }
}
