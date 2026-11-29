package com.translator.TalknLearn.screens.speech

import com.google.firebase.Timestamp
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.settings.TranslateLanguages
import com.translator.TalknLearn.data.settings.TranslatePreferencesStore
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.user.FirestoreFavoritesRepository
import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.model.CustomWord
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.model.user.UserSettings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class TranslateToolsViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val user = User(uid = "u1", email = "a@example.com")
    private val authState = MutableStateFlow<AuthState>(AuthState.LoggedIn(user))
    private val history = MutableStateFlow<List<TranslationRecord>>(emptyList())

    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var historySource: SharedHistoryDataSource
    private lateinit var favoritesRepo: FirestoreFavoritesRepository
    private lateinit var customWordsRepo: FirestoreCustomWordsRepository
    private lateinit var preferencesStore: TranslatePreferencesStore

    private val item = TranslationToSave(
        sourceText = "  Thank   you ",
        targetText = "ありがとう",
        sourceLang = "en-US",
        targetLang = "ja-JP",
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        authRepo = mock {
            on { currentUserState } doReturn authState
            on { currentUser } doReturn user
        }
        historySource = mock { on { historyRecords } doReturn history }
        favoritesRepo = mock()
        customWordsRepo = mock()
        preferencesStore = mock()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun viewModel() =
        TranslateToolsViewModel(authRepo, historySource, favoritesRepo, customWordsRepo, preferencesStore)

    private fun record(id: String, seconds: Long) = TranslationRecord(
        id = id,
        sourceText = "source $id",
        targetText = "target $id",
        timestamp = Timestamp(seconds, 0),
    )

    private fun collectRecent(vm: TranslateToolsViewModel) = CoroutineScope(testDispatcher)
        .launch { vm.recentTranslations.collect {} }

    // --- Recent translations ---

    @Test
    fun `signed-in user sees the newest five`() = runTest {
        history.value = (1..7).map { record("$it", seconds = it.toLong()) }
        val vm = viewModel()
        val job = collectRecent(vm)

        assertEquals(listOf("7", "6", "5", "4", "3"), vm.recentTranslations.value.map { it.id })
        job.cancel()
    }

    @Test
    fun `guest sees no recent translations`() = runTest {
        authState.value = AuthState.LoggedOut
        history.value = listOf(record("1", 1))
        val vm = viewModel()
        val job = collectRecent(vm)

        assertTrue(vm.recentTranslations.value.isEmpty())
        job.cancel()
    }

    // --- Saved languages ---

    @Test
    fun `saved languages are loaded on start`() = runTest {
        val saved = TranslateLanguages("ja-JP", "en-US")
        whenever(preferencesStore.load()).thenReturn(saved)

        val vm = viewModel()

        assertEquals(saved, vm.savedLanguages.value)
        assertTrue(vm.isLanguagesLoaded.value)
    }

    @Test
    fun `saveLanguages writes a new pair and skips the same pair`() = runTest {
        val pair = TranslateLanguages("ja-JP", "en-US")
        val vm = viewModel()

        vm.saveLanguages(pair)
        vm.saveLanguages(pair)

        verify(preferencesStore, times(1)).save(pair)
        assertEquals(pair, vm.savedLanguages.value)
    }

    @Test
    fun `auto-translate is on when nothing was saved`() = runTest {
        assertTrue(viewModel().autoTranslate.value)
    }

    @Test
    fun `a saved auto-translate choice is loaded on start`() = runTest {
        whenever(preferencesStore.loadAutoTranslate()).thenReturn(false)

        assertFalse(viewModel().autoTranslate.value)
    }

    @Test
    fun `setAutoTranslate saves only a change`() = runTest {
        val vm = viewModel()

        vm.setAutoTranslate(true)
        vm.setAutoTranslate(false)

        verify(preferencesStore, never()).saveAutoTranslate(true)
        verify(preferencesStore, times(1)).saveAutoTranslate(false)
        assertFalse(vm.autoTranslate.value)
    }

    // --- Save to favorites ---

    @Test
    fun `saveFavorite adds a new favorite`() = runTest {
        whenever(favoritesRepo.findFavorite(any(), any(), any())).thenReturn(null)
        whenever(favoritesRepo.getTotalFavoriteRecordCount("u1")).thenReturn(3)
        whenever(favoritesRepo.addFavorite(any(), any(), any(), any(), any(), any()))
            .thenReturn(Result.success(FavoriteRecord(id = "f1")))
        val vm = viewModel()

        vm.saveFavorite(item)

        verify(favoritesRepo).addFavorite(
            eq("u1"),
            eq(item.sourceText),
            eq(item.targetText),
            eq("en-US"),
            eq("ja-JP"),
            any(),
        )
        assertEquals(StatusText(UiTextKey.TranslateSavedFavorite), vm.message.value)
        assertFalse(vm.isSaving.value)
    }

    @Test
    fun `saveFavorite does not add a duplicate`() = runTest {
        whenever(favoritesRepo.findFavorite(any(), any(), any())).thenReturn(FavoriteRecord(id = "f1"))
        val vm = viewModel()

        vm.saveFavorite(item)

        verify(favoritesRepo, never()).addFavorite(any(), any(), any(), any(), any(), any())
        assertEquals(StatusText(UiTextKey.TranslateAlreadyFavorite), vm.message.value)
    }

    @Test
    fun `saveFavorite stops when favorites are full`() = runTest {
        whenever(favoritesRepo.findFavorite(any(), any(), any())).thenReturn(null)
        whenever(favoritesRepo.getTotalFavoriteRecordCount("u1")).thenReturn(UserSettings.MAX_FAVORITE_RECORDS)
        val vm = viewModel()

        vm.saveFavorite(item)

        verify(favoritesRepo, never()).addFavorite(any(), any(), any(), any(), any(), any())
        assertEquals(StatusText(UiTextKey.TranslateFavoritesFull), vm.message.value)
    }

    @Test
    fun `saveFavorite shows an error when the write fails`() = runTest {
        whenever(favoritesRepo.findFavorite(any(), any(), any())).thenReturn(null)
        whenever(favoritesRepo.getTotalFavoriteRecordCount("u1")).thenReturn(0)
        whenever(favoritesRepo.addFavorite(any(), any(), any(), any(), any(), any()))
            .thenReturn(Result.failure(IllegalStateException("offline")))
        val vm = viewModel()

        vm.saveFavorite(item)

        assertEquals(StatusText(UiTextKey.HistoryErrorAddFavoriteFailed), vm.message.value)
        assertFalse(vm.isSaving.value)
    }

    @Test
    fun `a guest cannot save`() = runTest {
        whenever(authRepo.currentUser).thenReturn(null)
        val vm = viewModel()

        vm.saveFavorite(item)
        vm.addToMyWords(item)

        verify(favoritesRepo, never()).findFavorite(any(), any(), any())
        verify(customWordsRepo, never()).wordExists(any(), any(), any(), any())
        assertNull(vm.message.value)
    }

    // --- Add to my words ---

    @Test
    fun `addToMyWords saves the cleaned-up text`() = runTest {
        whenever(customWordsRepo.wordExists(any(), any(), any(), any())).thenReturn(false)
        whenever(customWordsRepo.addCustomWord(any(), any(), any(), any(), any(), any(), any()))
            .thenReturn(Result.success(CustomWord(id = "w1")))
        val vm = viewModel()

        vm.addToMyWords(item)

        verify(customWordsRepo).addCustomWord(
            eq("u1"),
            eq("Thank you"),
            eq("ありがとう"),
            any(),
            any(),
            eq("en-US"),
            eq("ja-JP"),
        )
        assertEquals(StatusText(UiTextKey.TranslateAddedToWords), vm.message.value)
    }

    @Test
    fun `addToMyWords does not add a duplicate`() = runTest {
        whenever(customWordsRepo.wordExists(any(), any(), any(), any())).thenReturn(true)
        val vm = viewModel()

        vm.addToMyWords(item)

        verify(customWordsRepo, never()).addCustomWord(any(), any(), any(), any(), any(), any(), any())
        assertEquals(StatusText(UiTextKey.CustomWordsMsgDuplicate), vm.message.value)
    }

    @Test
    fun `addToMyWords rejects text that is too long`() = runTest {
        val vm = viewModel()

        vm.addToMyWords(item.copy(sourceText = "a".repeat(CUSTOM_WORD_TOO_LONG)))

        verify(customWordsRepo, never()).wordExists(any(), any(), any(), any())
        assertEquals(UiTextKey.CustomWordsMsgOriginalTooLong, vm.message.value?.key)
    }

    @Test
    fun `addToMyWords shows an error when the write fails`() = runTest {
        whenever(customWordsRepo.wordExists(any(), any(), any(), any())).thenReturn(false)
        whenever(customWordsRepo.addCustomWord(any(), any(), any(), any(), any(), any(), any()))
            .thenReturn(Result.failure(IllegalStateException("offline")))
        val vm = viewModel()

        vm.addToMyWords(item)

        assertEquals(StatusText(UiTextKey.CustomWordsMsgAddFailed), vm.message.value)
    }

    @Test
    fun `showMessage and clearMessage drive the snackbar`() {
        val vm = viewModel()

        vm.showMessage(UiTextKey.TranslateCopied)
        assertEquals(StatusText(UiTextKey.TranslateCopied), vm.message.value)

        vm.clearMessage()
        assertNull(vm.message.value)
    }

    private companion object {
        const val CUSTOM_WORD_TOO_LONG = 101
    }
}
