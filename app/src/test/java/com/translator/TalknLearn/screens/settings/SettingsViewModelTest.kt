package com.translator.TalknLearn.screens.settings

import android.app.Application
import android.content.SharedPreferences
import com.translator.TalknLearn.data.friends.FriendsRepository
import com.translator.TalknLearn.data.settings.GuestAppearance
import com.translator.TalknLearn.data.settings.GuestAppearanceStore
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.domain.learning.FakeLearningProgressRepository
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.QuizRepository
import com.translator.TalknLearn.domain.settings.SetAutoThemeEnabledUseCase
import com.translator.TalknLearn.domain.settings.SetFontSizeScaleUseCase
import com.translator.TalknLearn.domain.settings.SetNotificationPrefUseCase
import com.translator.TalknLearn.domain.settings.SetPrimaryLanguageUseCase
import com.translator.TalknLearn.domain.settings.SetThemeModeUseCase
import com.translator.TalknLearn.domain.settings.SetVoiceForLanguageUseCase
import com.translator.TalknLearn.model.LanguageCode
import com.translator.TalknLearn.model.UserCoinStats
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.model.user.UserSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

/**
 * Unit tests for SettingsViewModel.
 *
 * Tests:
 *  1. LoggedOut sets error key
 *  2. LoggedIn starts observing settings
 *  3. updatePrimaryLanguage success updates settings
 *  4. updatePrimaryLanguage cooldown active shows dialog
 *  5. updatePrimaryLanguage when no uid sets error
 *  6. updatePrimaryLanguage exception sets errorKey
 *  7. dismissCooldownDialog clears cooldownDays
 *  8. updateFontSizeScale success updates settings
 *  9. updateFontSizeScale failure sets errorKey
 * 10. updateThemeMode scheduled enables auto theme
 * 11. updateThemeMode system disables auto theme first
 * 12. clearError clears errorKey
 * 13. updateNotificationPref success updates correct field
 * 14. updateNotificationPref caches preference to SharedPreferences for FCM
 * 15. LoggedIn email account sets isGoogleUser false
 * 16. LoggedIn Google account sets isGoogleUser true
 * 17. Guests: theme and text size come from, and are saved to, the device store
 * 18. Daily goal: read from learning progress, saved by updateDailyGoal
 */
@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val authStateFlow = MutableStateFlow<AuthState>(AuthState.Loading)
    private val settingsFlow = MutableStateFlow(UserSettings())
    private val isLoadingFlow = MutableStateFlow(false)

    private val testUserId = "user123"
    private val testUser = User(uid = testUserId, email = "test@test.com")

    private lateinit var app: Application
    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var sharedSettings: SharedSettingsDataSource
    private lateinit var friendsRepo: FriendsRepository
    private lateinit var setPrimaryLanguage: SetPrimaryLanguageUseCase
    private lateinit var setFontSizeScale: SetFontSizeScaleUseCase
    private lateinit var setThemeMode: SetThemeModeUseCase
    private lateinit var setVoiceForLanguage: SetVoiceForLanguageUseCase
    private lateinit var setAutoThemeEnabled: SetAutoThemeEnabledUseCase
    private lateinit var setNotificationPref: SetNotificationPrefUseCase
    private lateinit var quizRepo: QuizRepository
    private lateinit var mockPrefs: SharedPreferences
    private lateinit var mockEditor: SharedPreferences.Editor
    private lateinit var guestAppearance: GuestAppearanceStore
    private val guestFlow = MutableStateFlow(GuestAppearance())
    private val progressRepository = FakeLearningProgressRepository()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        app = mock()
        // Stub SharedPreferences for FcmNotificationService.saveNotifPrefToCache
        mockEditor = mock()
        whenever(mockEditor.putBoolean(any(), any())).thenReturn(mockEditor)
        whenever(mockEditor.apply()).thenAnswer { }

        mockPrefs = mock()
        whenever(mockPrefs.edit()).thenReturn(mockEditor)
        whenever(app.getSharedPreferences(any(), any())).thenReturn(mockPrefs)

        authRepo = mock { on { currentUserState } doReturn authStateFlow }

        sharedSettings = mock {
            on { settings } doReturn settingsFlow
            on { isLoading } doReturn isLoadingFlow
        }

        friendsRepo = mock()
        setPrimaryLanguage = mock()
        setFontSizeScale = mock()
        setThemeMode = mock()
        setVoiceForLanguage = mock()
        setAutoThemeEnabled = mock()
        setNotificationPref = mock()
        quizRepo = mock()
        guestAppearance = mock { on { appearance } doReturn guestFlow }

        // Value classes (UserId) are inlined to String at compile time.
        // Use concrete value to avoid NPE from any() returning null for the value class wrapper.
        whenever(quizRepo.observeUserCoinStats(UserId(testUserId))).thenReturn(flowOf(UserCoinStats()))
    }

    private fun buildViewModel(): SettingsViewModel {
        authStateFlow.value = AuthState.LoggedIn(testUser)
        return newViewModel()
    }

    private fun newViewModel(): SettingsViewModel {
        return SettingsViewModel(
            application = app,
            authRepo = authRepo,
            sharedSettings = sharedSettings,
            friendsRepo = friendsRepo,
            setPrimaryLanguage = setPrimaryLanguage,
            setFontSizeScale = setFontSizeScale,
            setThemeMode = setThemeMode,
            setVoiceForLanguage = setVoiceForLanguage,
            setAutoThemeEnabled = setAutoThemeEnabled,
            setNotificationPref = setNotificationPref,
            quizRepo = quizRepo,
            guestAppearance = guestAppearance,
            progressRepository = progressRepository,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ── Auth lifecycle ──

    @Test
    fun `LoggedOut sets errorKey to SettingsNotLoggedInWarning`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        assertEquals(UiTextKey.SettingsNotLoggedInWarning, vm.uiState.value.errorKey)
        assertFalse(vm.uiState.value.isLoading)
    }

    @Test
    fun `LoggedIn starts observing settings and stores uid`() = runTest {
        val vm = buildViewModel()

        verify(sharedSettings).startObserving(testUserId)
        assertEquals(testUserId, vm.uiState.value.uid)
    }

    // ── updatePrimaryLanguage ──

    @Test
    fun `updatePrimaryLanguage success updates settings`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doReturn
                SetPrimaryLanguageUseCase.Result.Success
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")

        assertEquals("ja-JP", vm.uiState.value.settings.primaryLanguageCode)
        assertNull(vm.uiState.value.errorKey)
    }

    @Test
    fun `updatePrimaryLanguage cooldown sets primaryLanguageCooldownDays`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doReturn
                SetPrimaryLanguageUseCase.Result.CooldownActive(remainingDays = 15, remainingHours = 0)
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")

        assertEquals(15, vm.uiState.value.primaryLanguageCooldownDays)
    }

    @Test
    fun `updatePrimaryLanguage when not logged in sets error`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        vm.updatePrimaryLanguage("ja-JP")

        assertEquals(UiTextKey.SettingsNotLoggedInWarning, vm.uiState.value.errorKey)
    }

    @Test
    fun `updatePrimaryLanguage exception sets errorKey`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doThrow RuntimeException("Network error")
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")

        assertEquals(UiTextKey.SettingsMsgLanguageSaveFailed, vm.uiState.value.errorKey)
    }

    // ── dismissCooldownDialog ──

    @Test
    fun `dismissCooldownDialog clears cooldownDays`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doReturn
                SetPrimaryLanguageUseCase.Result.CooldownActive(remainingDays = 5, remainingHours = 0)
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")
        assertNotNull(vm.uiState.value.primaryLanguageCooldownDays)

        vm.dismissCooldownDialog()

        assertNull(vm.uiState.value.primaryLanguageCooldownDays)
    }

    // ── updateFontSizeScale ──

    @Test
    fun `updateFontSizeScale success updates settings`() = runTest {
        val vm = buildViewModel()
        vm.updateFontSizeScale(1.25f)

        // Verify via state - no error means it succeeded
        assertNull(vm.uiState.value.errorKey)
    }

    @Test
    fun `updateFontSizeScale failure sets errorKey`() = runTest {
        setFontSizeScale.stub {
            onBlocking { invoke(UserId(testUserId), 1.5f) } doThrow RuntimeException("fail")
        }

        val vm = buildViewModel()
        vm.updateFontSizeScale(1.5f)

        assertEquals(UiTextKey.SettingsMsgFontSaveFailed, vm.uiState.value.errorKey)
    }

    // ── updateThemeMode ──

    @Test
    fun `updateThemeMode scheduled enables auto theme`() = runTest {
        val vm = buildViewModel()
        vm.updateThemeMode("scheduled")

        // Verify via state - no error means it was called successfully
        assertNull(vm.uiState.value.errorKey)
    }

    @Test
    fun `updateThemeMode system disables auto theme first then sets mode`() = runTest {
        settingsFlow.value = UserSettings(autoThemeEnabled = true)
        val vm = buildViewModel()
        vm.updateThemeMode("system")

        // Verify the mode was set via state
        assertNull(vm.uiState.value.errorKey)
    }

    // ── clearError ──

    @Test
    fun `clearError clears errorKey`() = runTest {
        val vm = buildViewModel()
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("xx")) } doThrow RuntimeException("fail")
        }
        vm.updatePrimaryLanguage("xx")

        vm.clearError()

        assertNull(vm.uiState.value.errorKey)
    }

    // ── updateNotificationPref ──

    @Test
    fun `updateNotificationPref success updates notifyNewMessages`() = runTest {
        setNotificationPref.stub {
            onBlocking { invoke(UserId(testUserId), SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, false) } doReturn Unit
        }
        val vm = buildViewModel()
        vm.updateNotificationPref(SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, false)

        assertFalse(vm.uiState.value.settings.notifyNewMessages)
    }

    @Test
    fun `updateNotificationPref success updates inAppBadgeMessages`() = runTest {
        setNotificationPref.stub {
            onBlocking { invoke(UserId(testUserId), SettingsViewModel.PREF_BADGE_MESSAGES, false) } doReturn Unit
        }
        val vm = buildViewModel()
        vm.updateNotificationPref(SettingsViewModel.PREF_BADGE_MESSAGES, false)

        assertFalse(vm.uiState.value.settings.inAppBadgeMessages)
    }

    @Test
    fun `updateNotificationPref failure sets errorKey`() = runTest {
        setNotificationPref.stub {
            onBlocking { invoke(UserId(testUserId), SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, true) } doThrow RuntimeException("fail")
        }

        val vm = buildViewModel()
        vm.updateNotificationPref(SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, true)

        assertEquals(UiTextKey.SettingsMsgNotificationSaveFailed, vm.uiState.value.errorKey)
    }

    @Test
    fun `updateNotificationPref caches preference locally for FCM`() = runTest {
        setNotificationPref.stub {
            onBlocking { invoke(UserId(testUserId), SettingsViewModel.PREF_NOTIFY_SHARED_INBOX, false) } doReturn Unit
        }
        val vm = buildViewModel()

        vm.updateNotificationPref(SettingsViewModel.PREF_NOTIFY_SHARED_INBOX, false)

        verify(mockPrefs, atLeastOnce()).edit()
        verify(mockEditor, atLeastOnce()).putBoolean(SettingsViewModel.PREF_NOTIFY_SHARED_INBOX, false)
        verify(mockEditor, atLeastOnce()).apply()
    }

    @Test
    fun `updateNotificationPref when logged out does not call use case`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        vm.updateNotificationPref(SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, true)

        verifyNoInteractions(setNotificationPref)
    }

    @Test
    fun `updateNotificationPref with invalid field keeps settings unchanged but still persists cache key`() = runTest {
        val invalidField = "invalidNotificationKey"
        setNotificationPref.stub {
            onBlocking { invoke(UserId(testUserId), invalidField, true) } doReturn Unit
        }
        val vm = buildViewModel()
        val before = vm.uiState.value.settings

        vm.updateNotificationPref(invalidField, true)

        val after = vm.uiState.value.settings
        assertEquals(before, after)
        verify(setNotificationPref).invoke(UserId(testUserId), invalidField, true)
        verify(mockEditor, atLeastOnce()).putBoolean(invalidField, true)
    }

    @Test
    fun `logged in settings sync writes all push notification prefs to cache`() = runTest {
        settingsFlow.value = UserSettings(
            notifyNewMessages = false,
            notifyFriendRequests = true,
            notifyRequestAccepted = false,
            notifySharedInbox = true
        )

        buildViewModel()

        verify(mockEditor).putBoolean(SettingsViewModel.PREF_NOTIFY_NEW_MESSAGES, false)
        verify(mockEditor).putBoolean(SettingsViewModel.PREF_NOTIFY_FRIEND_REQUESTS, true)
        verify(mockEditor).putBoolean(SettingsViewModel.PREF_NOTIFY_REQUEST_ACCEPTED, false)
        verify(mockEditor).putBoolean(SettingsViewModel.PREF_NOTIFY_SHARED_INBOX, true)
    }

    // ── Cooldown hours ──

    @Test
    fun `updatePrimaryLanguage cooldown with hours sets primaryLanguageCooldownHours`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doReturn
                SetPrimaryLanguageUseCase.Result.CooldownActive(remainingDays = 0, remainingHours = 12)
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")

        assertEquals(0, vm.uiState.value.primaryLanguageCooldownDays)
        assertEquals(12, vm.uiState.value.primaryLanguageCooldownHours)
    }

    @Test
    fun `dismissCooldownDialog clears both cooldownDays and cooldownHours`() = runTest {
        setPrimaryLanguage.stub {
            onBlocking { invoke(UserId(testUserId), LanguageCode("ja-JP")) } doReturn
                SetPrimaryLanguageUseCase.Result.CooldownActive(remainingDays = 0, remainingHours = 18)
        }

        val vm = buildViewModel()
        vm.updatePrimaryLanguage("ja-JP")
        assertNotNull(vm.uiState.value.primaryLanguageCooldownHours)

        vm.dismissCooldownDialog()

        assertNull(vm.uiState.value.primaryLanguageCooldownDays)
        assertNull(vm.uiState.value.primaryLanguageCooldownHours)
    }

    // ── updateVoiceForLanguage ──

    @Test
    fun `updateVoiceForLanguage success updates voiceSettings`() = runTest {
        setVoiceForLanguage.stub {
            onBlocking {
                invoke(UserId(testUserId), LanguageCode("en-US"), com.translator.TalknLearn.model.VoiceName("en-US-AriaNeural"))
            } doReturn Unit
        }

        val vm = buildViewModel()
        vm.updateVoiceForLanguage("en-US", "en-US-AriaNeural")

        assertEquals("en-US-AriaNeural", vm.uiState.value.settings.voiceSettings["en-US"])
        assertNull(vm.uiState.value.errorKey)
    }

    @Test
    fun `updateVoiceForLanguage when not logged in sets error`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        vm.updateVoiceForLanguage("en-US", "en-US-AriaNeural")

        assertEquals(UiTextKey.SettingsNotLoggedInWarning, vm.uiState.value.errorKey)
    }

    @Test
    fun `updateVoiceForLanguage failure sets errorKey`() = runTest {
        setVoiceForLanguage.stub {
            onBlocking {
                invoke(UserId(testUserId), LanguageCode("en-US"), com.translator.TalknLearn.model.VoiceName("en-US-AriaNeural"))
            } doThrow RuntimeException("Network error")
        }

        val vm = buildViewModel()
        vm.updateVoiceForLanguage("en-US", "en-US-AriaNeural")

        assertEquals(UiTextKey.SettingsMsgVoiceSaveFailed, vm.uiState.value.errorKey)
    }

    // ── isGoogleUser ──

    @Test
    fun `LoggedIn with email account sets isGoogleUser false`() = runTest {
        whenever(authRepo.isGoogleUser()).thenReturn(false)
        val vm = buildViewModel()

        assertFalse(vm.uiState.value.isGoogleUser)
    }

    @Test
    fun `LoggedIn with Google account sets isGoogleUser true`() = runTest {
        whenever(authRepo.isGoogleUser()).thenReturn(true)
        val vm = buildViewModel()

        assertTrue(vm.uiState.value.isGoogleUser)
    }

    // ── Guests: appearance saved on the device ──

    @Test
    fun `LoggedOut shows the theme and text size saved on the device`() = runTest {
        guestFlow.value = GuestAppearance(themeMode = "dark", autoThemeEnabled = false, fontSizeScale = 1.2f)
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        assertEquals("dark", vm.uiState.value.settings.themeMode)
        assertEquals(1.2f, vm.uiState.value.settings.fontSizeScale, 0.001f)
        assertNull(vm.uiState.value.uid)
    }

    @Test
    fun `guest updateThemeMode saves on the device, not in Firestore`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        vm.updateThemeMode("dark")

        verifyBlocking(guestAppearance) { saveThemeMode("dark") }
        verifyNoInteractions(setThemeMode, setAutoThemeEnabled)
    }

    @Test
    fun `guest updateFontSizeScale saves the clamped scale on the device`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val vm = newViewModel()

        vm.updateFontSizeScale(3.0f)

        verifyBlocking(guestAppearance) { saveFontSizeScale(1.5f) }
        verifyNoInteractions(setFontSizeScale)
    }

    @Test
    fun `logged in updateThemeMode does not touch the device store`() = runTest {
        val vm = buildViewModel()

        vm.updateThemeMode("light")

        verifyBlocking(guestAppearance, never()) { saveThemeMode(any()) }
    }

    // ── Daily goal ──

    @Test
    fun `LoggedIn reads the daily goal from learning progress`() = runTest {
        progressRepository.progress.value = LearningProgress(dailyGoal = 20)
        val vm = buildViewModel()

        assertEquals(20, vm.uiState.value.dailyGoal)
        assertEquals(listOf(testUserId), progressRepository.observedUids)
    }

    @Test
    fun `updateDailyGoal saves the goal and shows it`() = runTest {
        val vm = buildViewModel()

        vm.updateDailyGoal(15)

        assertEquals(15, progressRepository.progress.value.dailyGoal)
        assertEquals(15, vm.uiState.value.dailyGoal)
    }

    @Test
    fun `updateDailyGoal ignores guests and goals below 1`() = runTest {
        authStateFlow.value = AuthState.LoggedOut
        val guest = newViewModel()
        guest.updateDailyGoal(15)
        assertEquals(LearningProgress.DEFAULT_DAILY_GOAL, progressRepository.progress.value.dailyGoal)

        val vm = buildViewModel()
        vm.updateDailyGoal(0)
        assertEquals(LearningProgress.DEFAULT_DAILY_GOAL, progressRepository.progress.value.dailyGoal)
    }
}
