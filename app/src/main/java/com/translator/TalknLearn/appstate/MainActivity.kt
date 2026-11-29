package com.translator.TalknLearn

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.google.firebase.auth.FirebaseAuth
import com.translator.TalknLearn.ui.theme.FYPTheme
import dagger.hilt.android.AndroidEntryPoint

private const val PREFS_NAME = "app_update_prefs"
private const val KEY_LAST_VERSION_CODE = "last_version_code"
private const val KEY_LOGOUT_REASON = "logout_reason"
private const val LOGOUT_REASON_UPDATED = "updated"

/**
 * Single-Activity entry point for the FYP language-learning app.
 *
 * On each launch the Activity checks whether the app version has changed
 * since the last run. If an update is detected the current Firebase user
 * is signed out to force re-authentication (ensuring token freshness and
 * Firestore rule compatibility). The Compose navigation graph is set as
 * the content root via [AppNavigation].
 *
 * The OS splash (Theme.FYP.Splash) is the only splash: it stays on screen
 * until [AppNavigation] knows whether to start on Home or Onboarding.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Volatile
    private var isStartDestinationReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        // Must run before super.onCreate so the splash theme hands over cleanly.
        installSplashScreen().setKeepOnScreenCondition { !isStartDestinationReady }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val lastVersion = prefs.getInt(KEY_LAST_VERSION_CODE, -1)
        val currentVersion = BuildConfig.VERSION_CODE
        val isUpdate = (lastVersion != -1 && lastVersion != currentVersion)

        if (isUpdate) {
            val auth = FirebaseAuth.getInstance()
            if (auth.currentUser != null) {
                auth.signOut()
                prefs.edit().putString(KEY_LOGOUT_REASON, LOGOUT_REASON_UPDATED).apply()
            } else {
                prefs.edit().remove(KEY_LOGOUT_REASON).apply()
            }
        }

        prefs.edit().putInt(KEY_LAST_VERSION_CODE, currentVersion).apply()

        setContent {
            FYPTheme { AppNavigation(onStartDestinationReady = { isStartDestinationReady = true }) }
        }
    }
}