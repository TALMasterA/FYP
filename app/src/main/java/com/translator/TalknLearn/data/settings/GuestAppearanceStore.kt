package com.translator.TalknLearn.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.translator.TalknLearn.core.validateScale
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.guestAppearanceDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "guest_appearance"
)

/** The look a guest picked: theme mode, the "scheduled" flag and the text size. */
data class GuestAppearance(
    val themeMode: String = "system",
    val autoThemeEnabled: Boolean = false,
    val fontSizeScale: Float = 1.0f,
)

/**
 * Remembers the theme and text size of a guest on this device, so guests can
 * change them without an account. Signed-in users keep these in Firestore;
 * after sign-in the account's values win.
 *
 * Local, non-authoritative state, so DataStore is the right place (ADR 0003).
 */
@Singleton
class GuestAppearanceStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val keyThemeMode = stringPreferencesKey("theme_mode")
    private val keyAutoTheme = booleanPreferencesKey("auto_theme")
    private val keyFontScale = floatPreferencesKey("font_scale")

    /** The saved look, or the defaults when nothing was saved or the file cannot be read. */
    val appearance: Flow<GuestAppearance> = context.guestAppearanceDataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .map { prefs ->
            GuestAppearance(
                themeMode = prefs[keyThemeMode] ?: "system",
                autoThemeEnabled = prefs[keyAutoTheme] ?: false,
                fontSizeScale = validateScale(prefs[keyFontScale] ?: 1.0f),
            )
        }

    /** "scheduled" turns the flag on and keeps the mode; any other mode turns it off. */
    suspend fun saveThemeMode(mode: String) {
        context.guestAppearanceDataStore.edit {
            if (mode == "scheduled") {
                it[keyAutoTheme] = true
            } else {
                it[keyAutoTheme] = false
                it[keyThemeMode] = mode
            }
        }
    }

    suspend fun saveFontSizeScale(scale: Float) {
        context.guestAppearanceDataStore.edit { it[keyFontScale] = validateScale(scale) }
    }
}
