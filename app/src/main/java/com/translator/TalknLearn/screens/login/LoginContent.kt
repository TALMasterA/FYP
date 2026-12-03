// The autofill API is experimental in Compose 1.7 (see Modifier.autofill below).
@file:OptIn(ExperimentalComposeUiApi::class)

package com.translator.TalknLearn.screens.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.AutofillNode
import androidx.compose.ui.autofill.AutofillType
import androidx.compose.ui.composed
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalAutofill
import androidx.compose.ui.platform.LocalAutofillTree
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.R
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.LoadingButton
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/** Messages and progress the Login form shows. */
internal data class LoginStatus(
    /** The error to show: under its field (see [loginFieldFor]) or in a card above the form. */
    val error: StatusText? = null,
    val isLoading: Boolean = false,
    /** A notice above the form, for example "the app was updated, please sign in again". */
    val notice: String? = null,
)

/** What the Login form does. [onFormChange] gets the whole form after each edit. */
internal data class LoginCallbacks(
    val onFormChange: (LoginFormState) -> Unit = {},
    val onSubmit: () -> Unit = {},
    val onGoogleSignIn: () -> Unit = {},
    val onForgotPassword: () -> Unit = {},
)

/**
 * The Login / Register form, without the view model, so screenshot tests can
 * show it. [header] is the app-language picker.
 */
@Composable
internal fun LoginContent(
    form: LoginFormState,
    status: LoginStatus,
    t: (UiTextKey) -> String,
    callbacks: LoginCallbacks,
    modifier: Modifier = Modifier,
    header: @Composable () -> Unit = {},
) {
    val error = status.error
    val errorField = error?.let { loginFieldFor(it.key) }
    val errorText = error?.resolve(t)
    val change = callbacks.onFormChange

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        header()
        status.notice?.let { MessageCard(text = it, isError = false) }
        Text(
            text = if (form.isLogin) t(UiTextKey.AuthLoginHint) else t(UiTextKey.AuthRegisterRules),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        // A general error sits above the fields, so it stays visible with the keyboard open.
        if (errorText != null && errorField == null) MessageCard(text = errorText, isError = true)

        LoginFields(
            form = form,
            errorField = errorField,
            errorText = errorText,
            t = t,
            onFormChange = change,
            onSubmit = callbacks.onSubmit,
        )
        LoadingButton(
            text = if (form.isLogin) t(UiTextKey.AuthLoginButton) else t(UiTextKey.AuthRegisterButton),
            loading = status.isLoading,
            onClick = callbacks.onSubmit,
            loadingDescription = t(UiTextKey.A11yLoading),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("loginButton"),
        )
        // Google sign-in covers both Login and Register.
        GoogleSignInButton(
            text = t(UiTextKey.AuthGoogleSignInButton),
            onClick = callbacks.onGoogleSignIn,
            enabled = !status.isLoading,
            modifier = Modifier.testTag("googleSignInButton"),
        )
        // The two links sit together; each is still a full 48 dp touch target.
        Column {
            TextButton(
                onClick = { change(form.toggleMode()) },
                modifier = Modifier
                    .heightIn(min = AppSizes.minTouchTarget)
                    .testTag("toggleAuthMode"),
            ) {
                Text(if (form.isLogin) t(UiTextKey.AuthToggleToRegister) else t(UiTextKey.AuthToggleToLogin))
            }
            TextButton(
                onClick = callbacks.onForgotPassword,
                modifier = Modifier.heightIn(min = AppSizes.minTouchTarget),
            ) {
                Text(t(UiTextKey.ForgotPwText))
            }
        }
    }
}

/** Email, password and (Register only) confirm password, each with its own error line. */
@Composable
private fun LoginFields(
    form: LoginFormState,
    errorField: LoginField?,
    errorText: String?,
    t: (UiTextKey) -> String,
    onFormChange: (LoginFormState) -> Unit,
    onSubmit: () -> Unit,
) {
    fun fieldError(field: LoginField): String? = errorText.takeIf { errorField == field }
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.large)) {
        OutlinedTextField(
            value = form.email,
            onValueChange = { onFormChange(form.copy(email = it)) },
            label = { Text(t(UiTextKey.AuthEmailLabel)) },
            singleLine = true,
            isError = errorField == LoginField.Email,
            supportingText = fieldError(LoginField.Email)?.let { { FieldErrorText(it) } },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                autoCorrectEnabled = false,
                imeAction = ImeAction.Next,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .autofill(listOf(AutofillType.EmailAddress, AutofillType.Username)) {
                    onFormChange(form.copy(email = it))
                }
                .testTag("emailField"),
        )
        PasswordField(
            value = form.password,
            onValueChange = { onFormChange(form.copy(password = it)) },
            spec = PasswordFieldSpec(
                label = t(UiTextKey.AuthPasswordLabel),
                visible = form.passwordVisible,
                error = fieldError(LoginField.Password),
                // Login submits from the password field; Register moves on to the confirm field.
                isLast = form.isLogin,
                autofillType = if (form.isLogin) AutofillType.Password else AutofillType.NewPassword,
            ),
            onToggleVisible = { onFormChange(form.copy(passwordVisible = !form.passwordVisible)) },
            onDone = onSubmit,
            t = t,
            modifier = Modifier.testTag("passwordField"),
        )
        if (!form.isLogin) {
            PasswordField(
                value = form.confirmPassword,
                onValueChange = { onFormChange(form.copy(confirmPassword = it)) },
                spec = PasswordFieldSpec(
                    label = t(UiTextKey.AuthConfirmPasswordLabel),
                    visible = form.confirmVisible,
                    error = fieldError(LoginField.Confirm),
                    isLast = true,
                    autofillType = AutofillType.NewPassword,
                ),
                onToggleVisible = { onFormChange(form.copy(confirmVisible = !form.confirmVisible)) },
                onDone = onSubmit,
                t = t,
            )
        }
    }
}

/** How one password field looks and behaves. [isLast] makes the keyboard key "Done" (submit). */
private data class PasswordFieldSpec(
    val label: String,
    val visible: Boolean,
    val error: String?,
    val isLast: Boolean,
    val autofillType: AutofillType,
)

/** A password field with a show / hide button. */
@Composable
private fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    spec: PasswordFieldSpec,
    onToggleVisible: () -> Unit,
    onDone: () -> Unit,
    t: (UiTextKey) -> String,
    modifier: Modifier = Modifier,
) {
    val visible = spec.visible
    val error = spec.error
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(spec.label) },
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { { FieldErrorText(it) } },
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            autoCorrectEnabled = false,
            imeAction = if (spec.isLast) ImeAction.Done else ImeAction.Next,
        ),
        keyboardActions = KeyboardActions(onDone = { if (spec.isLast) onDone() }),
        trailingIcon = {
            IconButton(onClick = onToggleVisible) {
                Icon(
                    imageVector = if (visible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                    contentDescription = if (visible) t(UiTextKey.A11yHidePassword) else t(UiTextKey.A11yShowPassword),
                )
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .autofill(listOf(spec.autofillType)) { onValueChange(it) },
    )
}

/** The error under a field. TalkBack reads it as soon as it appears. */
@Composable
private fun FieldErrorText(text: String) {
    Text(text = text, modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite })
}

/** A notice or a general error above the form. TalkBack reads it as soon as it appears. */
@Composable
private fun MessageCard(text: String, isError: Boolean) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .semantics { liveRegion = LiveRegionMode.Polite },
        shape = MaterialTheme.shapes.medium,
        color = if (isError) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
        contentColor = if (isError) {
            MaterialTheme.colorScheme.onErrorContainer
        } else {
            MaterialTheme.colorScheme.onSecondaryContainer
        },
    ) {
        Text(text = text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(AppSpacing.large))
    }
}

/**
 * The "Sign in with Google" button in Google's neutral style: the colour "G"
 * mark, the label, a thin outline, and theme surface colours so it fits light
 * and dark mode.
 */
@Composable
private fun GoogleSignInButton(text: String, onClick: () -> Unit, enabled: Boolean, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppSizes.minTouchTarget),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_google_logo),
            // Decorative: the label already says "Google".
            contentDescription = null,
            modifier = Modifier
                .size(AppSizes.iconSmall)
                .alpha(if (enabled) 1f else DISABLED_ALPHA),
        )
        Spacer(Modifier.width(AppSpacing.medium))
        Text(text)
    }
}

/** Material's opacity for disabled content. */
private const val DISABLED_ALPHA = 0.38f

/**
 * Lets the system autofill service (a password manager) fill this field.
 * Uses the Compose 1.7 autofill API; the field must be focused to ask for it.
 */
private fun Modifier.autofill(types: List<AutofillType>, onFill: (String) -> Unit): Modifier = composed {
    val autofill = LocalAutofill.current
    val currentOnFill by rememberUpdatedState(onFill)
    val node = remember(types) { AutofillNode(autofillTypes = types, onFill = { currentOnFill(it) }) }
    LocalAutofillTree.current += node
    onGloballyPositioned { node.boundingBox = it.boundsInWindow() }
        .onFocusChanged { focus ->
            autofill?.run { if (focus.isFocused) requestAutofillForNode(node) else cancelAutofillForNode(node) }
        }
}
