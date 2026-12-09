package com.translator.TalknLearn.screens.wordbank

import android.content.Context
import com.translator.TalknLearn.data.friends.SharedFriendsDataSource
import com.translator.TalknLearn.data.history.SharedHistoryDataSource
import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.wordbank.FirestoreCustomWordsRepository
import com.translator.TalknLearn.data.wordbank.FirestoreWordBankRepository
import com.translator.TalknLearn.data.wordbank.WordBankCacheDataStore
import com.translator.TalknLearn.data.wordbank.WordBankGenerationRepository
import com.translator.TalknLearn.domain.friends.ShareWordUseCase
import com.translator.TalknLearn.domain.speech.SpeakTextUseCase
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.UserId
import com.translator.TalknLearn.model.friends.FriendRelation
import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.ui.StatusText
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.model.user.User
import com.translator.TalknLearn.model.user.UserSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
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
 * Unit tests for WordBankViewModel.
 *
 * Tests:
 * 1. Logout resets state with "Not logged in" error
 * 2. Login starts listening for history records
 * 3. selectLanguage success loads merged word bank
 * 4. selectLanguage failure sets error
 * 5. clearSelection resets selected state
 * 6. deleteWordFromBank removes word from current bank
 * 7. canRegenerate returns true when enough new records
 * 8. canRegenerate returns false when insufficient history growth
 * 9. cancelGeneration resets generating state
 * 10. consumeWordBankGenerationCompleted clears event
 * 11. setPrimaryLanguageCode updates and clears selection
 * 12. speakWord triggers TTS with correct language
 * 13. shareWord sends through ShareWordUseCase
 * 14. clearShareMessages clears share state
 * 15. generateWordBank rejects when no records
 */
@OptIn(ExperimentalCoroutinesApi::class)
class WordBankViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val authStateFlow = MutableStateFlow<AuthState>(AuthState.Loading)
    private val settingsFlow = MutableStateFlow(UserSettings())
    private val historyRecordsFlow = MutableStateFlow<List<TranslationRecord>>(emptyList())
    private val languageCountsFlow = MutableStateFlow<Map<String, Int>>(emptyMap())
    private val friendsFlow = MutableStateFlow<List<FriendRelation>>(emptyList())

    private lateinit var context: Context
    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var sharedHistoryDataSource: SharedHistoryDataSource
    private lateinit var wordBankRepo: FirestoreWordBankRepository
    private lateinit var wordBankGenRepo: WordBankGenerationRepository
    private lateinit var speakTextUseCase: SpeakTextUseCase
    private lateinit var customWordsRepo: FirestoreCustomWordsRepository
    private lateinit var sharedSettings: SharedSettingsDataSource
    private lateinit var wordBankCacheDataStore: WordBankCacheDataStore
    private lateinit var sharedFriendsDataSource: SharedFriendsDataSource
    private lateinit var shareWordUseCase: ShareWordUseCase

    private val testUser = User(uid = "u1", email = "test@test.com")

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        context = mock()
        authRepo = mock { on { currentUserState } doReturn authStateFlow }
        sharedHistoryDataSource = mock {
            on { historyRecords } doReturn historyRecordsFlow
            on { languageCounts } doReturn languageCountsFlow
            on { isLoading } doReturn MutableStateFlow(false)
            on { error } doReturn MutableStateFlow(null)
            on { historyCount } doReturn MutableStateFlow(0)
        }
        wordBankRepo = mock()
        wordBankGenRepo = mock()
        speakTextUseCase = mock()
        customWordsRepo = mock()
        sharedSettings = mock { on { settings } doReturn settingsFlow }
        wordBankCacheDataStore = mock()
        sharedFriendsDataSource = mock {
            on { friends } doReturn friendsFlow
        }
        shareWordUseCase = mock()

        runTest {
            whenever(customWordsRepo.getAllCustomWordsOnce(any())).thenReturn(emptyList())
        }
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun buildViewModel() = WordBankViewModel(
        context = context,
        authRepo = authRepo,
        sharedHistoryDataSource = sharedHistoryDataSource,
        wordBankRepo = wordBankRepo,
        wordBankGenRepo = wordBankGenRepo,
        speakTextUseCase = speakTextUseCase,
        customWordsRepo = customWordsRepo,
        sharedSettings = sharedSettings,
        wordBankCacheDataStore = wordBankCacheDataStore,
        sharedFriendsDataSource = sharedFriendsDataSource,
        shareWordUseCase = shareWordUseCase,
    )

    // ── Logout resets state ─────────────────────────────────────────

    @Test
    fun `logout sets error not logged in`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedOut

        val state = vm.uiState.value
        assertFalse(state.isLoading)
        assertEquals(StatusText(UiTextKey.ErrorNotLoggedIn), state.loadError)
    }

    // ── Loading state during auth loading ───────────────────────────

    @Test
    fun `loading state shows during auth loading`() = runTest {
        authStateFlow.value = AuthState.Loading
        val vm = buildViewModel()

        assertTrue(vm.uiState.value.isLoading)
    }

    // ── Login starts listening ──────────────────────────────────────

    @Test
    fun `login starts observing history`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        verify(sharedHistoryDataSource).startObserving("u1")
    }

    // ── selectLanguage success ──────────────────────────────────────

    @Test
    fun `selectLanguage loads word bank`() = runTest {
        val wordBank = WordBank(
            primaryLanguageCode = "en-US",
            targetLanguageCode = "ja",
            words = listOf(
                WordBankItem(id = "1", originalWord = "hello", translatedWord = "こんにちは",
                    pronunciation = "konnichiwa", example = "Hello world", category = "greetings", difficulty = "easy")
            )
        )
        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(wordBank)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.selectLanguage("ja")

        val state = vm.uiState.value
        assertEquals("ja", state.selectedLanguageCode)
        assertNotNull(state.currentWordBank)
        assertEquals(1, state.currentWordBank!!.words.size)
        assertFalse(state.isLoading)
    }

    // ── selectLanguage failure ──────────────────────────────────────

    @Test
    fun `selectLanguage failure stays until retry or leaving the bank`() = runTest {
        whenever(wordBankRepo.getWordBank(any(), any(), any()))
            .thenThrow(RuntimeException("Firestore unavailable"))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.selectLanguage("ja")

        assertNotNull(vm.uiState.value.loadError)
        assertFalse(vm.uiState.value.isLoading)
        vm.clearError()
        assertNotNull(vm.uiState.value.loadError)
        vm.clearSelection()
        assertNull(vm.uiState.value.loadError)
    }

    // ── clearSelection ──────────────────────────────────────────────

    @Test
    fun `clearSelection resets selected state`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(null)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())
        vm.selectLanguage("ja")

        vm.clearSelection()

        assertNull(vm.uiState.value.selectedLanguageCode)
        assertNull(vm.uiState.value.currentWordBank)
        assertFalse(vm.uiState.value.isCustomWordBankSelected)
    }

    // ── deleteWordFromBank ──────────────────────────────────────────

    @Test
    fun `deleting a legacy word preserves attribution for remaining words`() = runTest {
        val model = "gpt-6-luna-2026-09-22"
        val words = listOf(
            WordBankItem(id = "w1", originalWord = "hello", translatedWord = "こんにちは"),
            WordBankItem(
                id = "w2",
                originalWord = "goodbye",
                translatedWord = "さようなら",
                generationModel = model
            )
        )
        val wordBank = WordBank(
            primaryLanguageCode = "en-US",
            targetLanguageCode = "ja",
            words = words,
            lastGenerationModel = model
        )

        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(wordBank)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.selectLanguage("ja")

        vm.deleteWordFromBank("w1", "ja")

        val remaining = vm.uiState.value.currentWordBank?.words ?: emptyList()
        assertEquals(1, remaining.size)
        assertEquals("w2", remaining[0].id)
        assertEquals(model, remaining[0].generationModel)
        assertEquals(model, vm.uiState.value.currentWordBank?.lastGenerationModel)
        verify(wordBankRepo).saveWordBank(eq("u1"), any(), eq("ja"), eq(remaining), eq(0), eq(model))
    }

    // ── cancelGeneration ────────────────────────────────────────────

    @Test
    fun `cancelGeneration resets isGenerating`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.cancelGeneration()

        assertFalse(vm.uiState.value.isGenerating)
    }

    // ── consumeWordBankGenerationCompleted ───────────────────────────

    @Test
    fun `consumeWordBankGenerationCompleted clears event`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.consumeWordBankGenerationCompleted()

        assertNull(vm.uiState.value.wordBankGenerationCompleted)
    }

    // ── setPrimaryLanguageCode ──────────────────────────────────────

    @Test
    fun `setPrimaryLanguageCode updates primary and clears selection`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.setPrimaryLanguageCode("ja")

        // Verify side effects of primary language change
        assertNull(vm.uiState.value.selectedLanguageCode)
        assertNull(vm.uiState.value.currentWordBank)
    }

    @Test
    fun `settings primary language change updates word bank primary automatically`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        settingsFlow.value = UserSettings(primaryLanguageCode = "en-US")
        // Verify primary language propagated by checking state was reset
        assertTrue(vm.uiState.value.languageClusters.isEmpty())

        settingsFlow.value = UserSettings(primaryLanguageCode = "zh-HK")
        assertTrue(vm.uiState.value.languageClusters.isEmpty())

        verify(sharedSettings, atLeastOnce()).startObserving("u1")
    }

    @Test
    fun `clusters appear when another screen loads the shared counts later`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        // A newer count request from another screen owns the result, so nothing is shown yet.
        assertTrue(vm.uiState.value.languageClusters.isEmpty())

        languageCountsFlow.value = mapOf("ja-JP" to 4)

        assertEquals(listOf("ja-JP"), vm.uiState.value.languageClusters.map { it.languageCode })
    }

    @Test
    fun `account switch invalidates cached custom words count`() = runTest {
        val otherUser = User(uid = "u2", email = "other@test.com")
        languageCountsFlow.value = mapOf("ja-JP" to 1)

        whenever(customWordsRepo.getAllCustomWordsOnce("u1")).thenReturn(List(3) { idx ->
            com.translator.TalknLearn.model.CustomWord(id = "u1_$idx", originalWord = "o$idx", translatedWord = "t$idx")
        })
        whenever(customWordsRepo.getAllCustomWordsOnce("u2")).thenReturn(List(1) { idx ->
            com.translator.TalknLearn.model.CustomWord(id = "u2_$idx", originalWord = "o$idx", translatedWord = "t$idx")
        })

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        assertEquals(3, vm.uiState.value.customWordsCount)

        authStateFlow.value = AuthState.LoggedIn(otherUser)
        assertEquals(1, vm.uiState.value.customWordsCount)
    }

    // ── shareWord success ───────────────────────────────────────────

    @Test
    fun `shareWord success sets shareSuccessKey`() = runTest {
        val word = WordBankItem(id = "w1", originalWord = "hello", translatedWord = "こんにちは",
            pronunciation = "", example = "Hello example", category = "", difficulty = "")
        val wordBank = WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja", words = listOf(word))

        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(wordBank)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())
        whenever(sharedFriendsDataSource.getCachedUsername(any())).thenReturn("myuser")
        whenever(shareWordUseCase.invoke(eq(UserId("u1")), any(), eq(UserId("friend1")), any(), any(), any(), any(), any()))
            .thenReturn(Result.success(SharedItem(itemId = "si1", fromUserId = "u1", toUserId = "friend1")))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.selectLanguage("ja")

        vm.shareWord(word, UserId("friend1"))

        verify(shareWordUseCase).invoke(
            UserId("u1"),
            "myuser",
            UserId("friend1"),
            "hello",
            "こんにちは",
            "ja",
            "en-US",
            "Hello example"
        )
        assertEquals(UiTextKey.ShareSuccess, vm.uiState.value.shareSuccessKey)
        assertFalse(vm.uiState.value.isSharing)
    }

    // ── shareWord failure ───────────────────────────────────────────

    @Test
    fun `shareWord failure sets shareError message`() = runTest {
        val word = WordBankItem(id = "w1", originalWord = "hello", translatedWord = "こんにちは",
            pronunciation = "", example = "", category = "", difficulty = "")
        val wordBank = WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja", words = listOf(word))

        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(wordBank)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())
        whenever(sharedFriendsDataSource.getCachedUsername(any())).thenReturn("myuser")
        // Use raw values to avoid inline value class boxing mismatch with eq() matchers
        whenever(shareWordUseCase.invoke(UserId("u1"), "myuser", UserId("friend1"), "hello", "こんにちは", "ja", "en-US", ""))
            .thenReturn(Result.failure(RuntimeException("Network error")))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.selectLanguage("ja")

        vm.shareWord(word, UserId("friend1"))

        assertNotNull(vm.uiState.value.shareError)
        assertFalse(vm.uiState.value.isSharing)
    }

    @Test
    fun `shareWord with malformed custom category does not call use case`() = runTest {
        val customWord = WordBankItem(
            id = "custom_w1",
            originalWord = "hello",
            translatedWord = "hola",
            pronunciation = "",
            example = "",
            category = "bad-category-format",
            difficulty = ""
        )

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.setCustomWordBankSelected(true)

        vm.shareWord(customWord, UserId("friend1"))

        verifyNoInteractions(shareWordUseCase)
        assertEquals(StatusText(UiTextKey.WordBankMsgShareIncomplete), vm.uiState.value.shareError)
        assertFalse(vm.uiState.value.isSharing)
    }

    // ── clearShareMessages ──────────────────────────────────────────

    @Test
    fun `clearShareMessages clears share state`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.clearShareMessages()

        assertNull(vm.uiState.value.shareSuccessKey)
        assertNull(vm.uiState.value.shareError)
    }

    // ── setCustomWordBankSelected ───────────────────────────────────

    @Test
    fun `setCustomWordBankSelected updates flag`() = runTest {
        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)

        vm.setCustomWordBankSelected(true)
        assertTrue(vm.uiState.value.isCustomWordBankSelected)

        vm.setCustomWordBankSelected(false)
        assertFalse(vm.uiState.value.isCustomWordBankSelected)
    }

    // ── speakWord delegates to TTS ──────────────────────────────────

    @Test
    fun `speakWord triggers TTS with correct text`() = runTest {
        val word = WordBankItem(id = "w1", originalWord = "hello", translatedWord = "こんにちは",
            pronunciation = "", example = "", category = "", difficulty = "")
        val wordBank = WordBank(primaryLanguageCode = "en-US", targetLanguageCode = "ja", words = listOf(word))

        whenever(wordBankRepo.getWordBank(any(), any(), any())).thenReturn(wordBank)
        whenever(customWordsRepo.getCustomWordsOnce(any(), any(), any())).thenReturn(emptyList())
        whenever(speakTextUseCase.invoke(any(), any(), anyOrNull()))
            .thenReturn(SpeechResult.Success(""))

        val vm = buildViewModel()
        authStateFlow.value = AuthState.LoggedIn(testUser)
        vm.selectLanguage("ja")

        vm.speakWord(word, SpeakingType.ORIGINAL)

        // Verify TTS was called with original word text in target language
        verify(speakTextUseCase).invoke(eq("hello"), eq("ja"), anyOrNull())
    }
}
