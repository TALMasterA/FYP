package com.translator.TalknLearn.screens.favorites

import com.translator.TalknLearn.data.settings.SharedSettingsDataSource
import com.translator.TalknLearn.data.user.FirebaseAuthRepository
import com.translator.TalknLearn.data.user.FirestoreFavoritesRepository
import com.translator.TalknLearn.domain.speech.SpeakTextUseCase
import com.translator.TalknLearn.model.FavoriteRecord
import com.translator.TalknLearn.model.FavoriteSession
import com.translator.TalknLearn.model.FavoriteSessionRecord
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
 * Unit tests for FavoritesViewModel.
 *
 * Tests:
 * 1. Initial state and loading favorites on auth
 * 2. Refresh functionality with isRefreshing state
 * 3. Load more favorites (lazy loading)
 * 4. Remove favorite updates state correctly
 * 5. Error handling with auto-clear
 * 6. Session loading on auth
 * 7. Sessions empty by default
 * 8. Refresh also reloads sessions
 * 9. Logout clears sessions
 */
@OptIn(ExperimentalCoroutinesApi::class)
class FavoritesViewModelTest {

    private lateinit var authRepo: FirebaseAuthRepository
    private lateinit var favoritesRepo: FirestoreFavoritesRepository
    private lateinit var speakTextUseCase: SpeakTextUseCase
    private lateinit var sharedSettings: SharedSettingsDataSource
    private lateinit var viewModel: FavoritesViewModel

    private val testDispatcher = UnconfinedTestDispatcher()
    private val authStateFlow = MutableStateFlow<AuthState>(AuthState.Loading)
    private val settingsFlow = MutableStateFlow(UserSettings())

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        authRepo = mock {
            on { currentUserState } doReturn authStateFlow
        }

        favoritesRepo = mock {
            onBlocking { getAllFavoriteSessionsOnce(any()) } doReturn emptyList()
        }
        speakTextUseCase = mock()

        sharedSettings = mock {
            on { settings } doReturn settingsFlow
        }

        viewModel = FavoritesViewModel(
            authRepo = authRepo,
            favoritesRepo = favoritesRepo,
            speakTextUseCase = speakTextUseCase,
            sharedSettings = sharedSettings
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is loading`() {
        assertEquals(true, viewModel.uiState.value.isLoading)
        assertEquals(emptyList<FavoriteRecord>(), viewModel.uiState.value.favorites)
    }

    @Test
    fun `loading favorites on user login`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(
                id = "fav1",
                userId = userId,
                sourceText = "Hello",
                targetText = "Hola",
                sourceLang = "en-US",
                targetLang = "es-ES"
            ),
            FavoriteRecord(
                id = "fav2",
                userId = userId,
                sourceText = "Goodbye",
                targetText = "Adiós",
                sourceLang = "en-US",
                targetLang = "es-ES"
            )
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
        }

        // Simulate user login
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // Verify favorites are loaded
        assertEquals(false, viewModel.uiState.value.isLoading)
        assertEquals(2, viewModel.uiState.value.favorites.size)
        assertEquals("fav1", viewModel.uiState.value.favorites[0].id)
    }

    @Test
    fun `refresh sets isRefreshing state correctly`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(id = "fav1", userId = userId, sourceText = "Test", targetText = "Prueba")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // Call refresh
        viewModel.refresh()

        // Verify isRefreshing is eventually false (after async work completes)
        assertEquals(false, viewModel.uiState.value.isRefreshing)
        verify(favoritesRepo, times(2)).getAllFavoritesOnce(userId) // Once on login, once on refresh
    }

    @Test
    fun `loadMoreFavorites increases visible count`() = runTest {
        val userId = "user123"
        val allFavorites = (1..50).map { i ->
            FavoriteRecord(
                id = "fav$i",
                userId = userId,
                sourceText = "Source $i",
                targetText = "Target $i"
            )
        }

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn allFavorites
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // Initial state shows 20 items
        assertEquals(20, viewModel.uiState.value.favorites.size)
        assertEquals(true, viewModel.uiState.value.hasMore)

        // Load more
        viewModel.loadMoreFavorites()

        // Now shows 40 items
        assertEquals(40, viewModel.uiState.value.favorites.size)
        assertEquals(true, viewModel.uiState.value.hasMore)
    }

    @Test
    fun `removeFavorite updates state immediately`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(id = "fav1", userId = userId, sourceText = "Keep", targetText = "Mantener"),
            FavoriteRecord(id = "fav2", userId = userId, sourceText = "Delete", targetText = "Eliminar")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
            onBlocking { removeFavorite(userId, "fav2") } doReturn Result.success(Unit)
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        assertEquals(2, viewModel.uiState.value.favorites.size)

        // Remove favorite
        viewModel.removeFavorite("fav2")

        // Verify state updated immediately
        assertEquals(1, viewModel.uiState.value.favorites.size)
        assertEquals("fav1", viewModel.uiState.value.favorites[0].id)
        verify(favoritesRepo).removeFavorite(userId, "fav2")
    }

    @Test
    fun `error handling displays error message`() = runTest {
        val userId = "user123"
        val errorMessage = "Network error"

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doThrow RuntimeException(errorMessage)
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // "Network error" is classified as a network problem by ErrorMessages.statusFromException.
        assertEquals(false, viewModel.uiState.value.isLoading)
        assertEquals(StatusText(UiTextKey.ErrNoInternet), viewModel.uiState.value.error)
    }

    @Test
    fun `clearError removes error from state`() = runTest {
        val userId = "user123"

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doThrow RuntimeException("Test error")
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        assertNotNull(viewModel.uiState.value.error)

        // Clear error
        viewModel.clearError()

        // Verify error is cleared
        assertNull(viewModel.uiState.value.error)
    }

    @Test
    fun `logout clears favorites and resets state`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(id = "fav1", userId = userId, sourceText = "Test", targetText = "Prueba")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
        }

        // Login
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))
        assertEquals(1, viewModel.uiState.value.favorites.size)

        // Logout
        authStateFlow.value = AuthState.LoggedOut

        // Verify state reset
        assertEquals(false, viewModel.uiState.value.isLoading)
        assertEquals(emptyList<FavoriteRecord>(), viewModel.uiState.value.favorites)
    }

    // ── Session loading ──

    @Test
    fun `sessions are empty by default`() {
        assertEquals(emptyList<FavoriteSession>(), viewModel.uiState.value.sessions)
    }

    @Test
    fun `login loads sessions alongside records`() = runTest {
        val userId = "user123"
        val testSessions = listOf(
            FavoriteSession(
                id = "fs1",
                userId = userId,
                sessionId = "sess1",
                sessionName = "Travel Chat",
                records = listOf(
                    FavoriteSessionRecord(
                        sourceText = "Hello",
                        targetText = "Hola",
                        sourceLang = "en-US",
                        targetLang = "es-ES",
                        speaker = "A",
                        direction = "A_to_B",
                        sequence = 1
                    )
                )
            )
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn testSessions
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        assertEquals(1, viewModel.uiState.value.sessions.size)
        assertEquals("Travel Chat", viewModel.uiState.value.sessions[0].sessionName)
        assertEquals(1, viewModel.uiState.value.sessions[0].records.size)
    }

    @Test
    fun `refresh reloads sessions`() = runTest {
        val userId = "user123"
        val testSessions = listOf(
            FavoriteSession(id = "fs1", sessionId = "s1", sessionName = "Chat 1")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn testSessions
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))
        assertEquals(1, viewModel.uiState.value.sessions.size)

        viewModel.refresh()

        // Sessions reloaded (called twice: login + refresh)
        verify(favoritesRepo, times(2)).getAllFavoriteSessionsOnce(userId)
    }

    @Test
    fun `logout clears sessions`() = runTest {
        val userId = "user123"
        val testSessions = listOf(
            FavoriteSession(id = "fs1", sessionId = "s1", sessionName = "Chat 1")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn testSessions
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))
        assertEquals(1, viewModel.uiState.value.sessions.size)

        authStateFlow.value = AuthState.LoggedOut

        assertEquals(emptyList<FavoriteSession>(), viewModel.uiState.value.sessions)
    }

    @Test
    fun `sessions with multiple records load correctly`() = runTest {
        val userId = "user123"
        val testSessions = listOf(
            FavoriteSession(
                id = "fs1",
                userId = userId,
                sessionId = "sess1",
                sessionName = "Restaurant",
                records = listOf(
                    FavoriteSessionRecord(sourceText = "Table for two", targetText = "Mesa para dos", speaker = "A", sequence = 1),
                    FavoriteSessionRecord(sourceText = "The menu please", targetText = "El menú por favor", speaker = "A", sequence = 2),
                    FavoriteSessionRecord(sourceText = "Of course", targetText = "Por supuesto", speaker = "B", sequence = 3)
                )
            )
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn testSessions
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        val session = viewModel.uiState.value.sessions[0]
        assertEquals(3, session.records.size)
        assertEquals("Table for two", session.records[0].sourceText)
        assertEquals("B", session.records[2].speaker)
    }

    // ── Delete mode tests ──

    @Test
    fun `toggleDeleteMode enables delete mode`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        assertFalse(viewModel.uiState.value.isDeleteMode)
        assertEquals(emptySet<String>(), viewModel.uiState.value.selectedRecordIds)

        viewModel.toggleDeleteMode()

        assertTrue(viewModel.uiState.value.isDeleteMode)
        assertEquals(emptySet<String>(), viewModel.uiState.value.selectedRecordIds)
    }

    @Test
    fun `toggleDeleteMode exits delete mode and clears selection`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // Enter delete mode and select some items
        viewModel.toggleDeleteMode()
        viewModel.toggleRecordSelection("rec1")
        viewModel.toggleSessionSelection("sess1")
        assertTrue(viewModel.uiState.value.isDeleteMode)
        assertTrue(viewModel.uiState.value.selectedRecordIds.contains("rec1"))
        assertTrue(viewModel.uiState.value.selectedSessionIds.contains("sess1"))

        // Exit delete mode
        viewModel.toggleDeleteMode()

        assertFalse(viewModel.uiState.value.isDeleteMode)
        assertTrue(viewModel.uiState.value.selectedRecordIds.isEmpty())
        assertTrue(viewModel.uiState.value.selectedSessionIds.isEmpty())
    }

    @Test
    fun `exitDeleteMode clears selections`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        viewModel.toggleDeleteMode()
        viewModel.toggleRecordSelection("rec1")
        viewModel.toggleRecordSelection("rec2")
        viewModel.toggleSessionSelection("sess1")

        viewModel.exitDeleteMode()

        assertFalse(viewModel.uiState.value.isDeleteMode)
        assertTrue(viewModel.uiState.value.selectedRecordIds.isEmpty())
        assertTrue(viewModel.uiState.value.selectedSessionIds.isEmpty())
    }

    @Test
    fun `toggleRecordSelection toggles record selection state`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        viewModel.toggleDeleteMode()

        // Select a record
        viewModel.toggleRecordSelection("rec1")
        assertTrue(viewModel.uiState.value.selectedRecordIds.contains("rec1"))

        // Select another record
        viewModel.toggleRecordSelection("rec2")
        assertTrue(viewModel.uiState.value.selectedRecordIds.contains("rec1"))
        assertTrue(viewModel.uiState.value.selectedRecordIds.contains("rec2"))

        // Deselect first record
        viewModel.toggleRecordSelection("rec1")
        assertFalse(viewModel.uiState.value.selectedRecordIds.contains("rec1"))
        assertTrue(viewModel.uiState.value.selectedRecordIds.contains("rec2"))
    }

    @Test
    fun `toggleSessionSelection toggles session selection state`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        viewModel.toggleDeleteMode()

        // Select a session
        viewModel.toggleSessionSelection("sess1")
        assertTrue(viewModel.uiState.value.selectedSessionIds.contains("sess1"))

        // Deselect the session
        viewModel.toggleSessionSelection("sess1")
        assertFalse(viewModel.uiState.value.selectedSessionIds.contains("sess1"))
    }

    @Test
    fun `deleteSelected removes selected records and sessions`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(id = "fav1", userId = userId, sourceText = "Keep", targetText = "Keep"),
            FavoriteRecord(id = "fav2", userId = userId, sourceText = "Delete", targetText = "Delete")
        )
        val testSessions = listOf(
            FavoriteSession(id = "sess1", sessionId = "s1", sessionName = "Keep"),
            FavoriteSession(id = "sess2", sessionId = "s2", sessionName = "Delete")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn testSessions
            onBlocking { removeFavorite(userId, "fav2") } doReturn Result.success(Unit)
            onBlocking { removeFavoriteSession(userId, "sess2") } doReturn Result.success(Unit)
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        // Enter delete mode and select items to delete
        viewModel.toggleDeleteMode()
        viewModel.toggleRecordSelection("fav2")
        viewModel.toggleSessionSelection("sess2")

        viewModel.deleteSelected()

        // Verify deletion calls
        verify(favoritesRepo).removeFavorite(userId, "fav2")
        verify(favoritesRepo).removeFavoriteSession(userId, "sess2")

        // Verify state updates
        assertFalse(viewModel.uiState.value.isDeleteMode)
        assertEquals(1, viewModel.uiState.value.favorites.size)
        assertEquals("fav1", viewModel.uiState.value.favorites[0].id)
        assertEquals(1, viewModel.uiState.value.sessions.size)
        assertEquals("sess1", viewModel.uiState.value.sessions[0].id)
    }

    @Test
    fun `deleteSelected with nothing selected is no-op`() = runTest {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn emptyList()
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        viewModel.toggleDeleteMode()
        viewModel.deleteSelected()

        verify(favoritesRepo, never()).removeFavorite(any(), any())
        verify(favoritesRepo, never()).removeFavoriteSession(any(), any())
    }

    @Test
    fun `deleteSelected handles delete failure`() = runTest {
        val userId = "user123"
        val testFavorites = listOf(
            FavoriteRecord(id = "fav1", userId = userId, sourceText = "Test", targetText = "Test")
        )

        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn testFavorites
            onBlocking { getAllFavoriteSessionsOnce(userId) } doReturn emptyList()
            onBlocking { removeFavorite(userId, "fav1") } doThrow RuntimeException("Network error")
        }

        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))

        viewModel.toggleDeleteMode()
        viewModel.toggleRecordSelection("fav1")
        viewModel.deleteSelected()

        assertEquals(StatusText(UiTextKey.FavoritesMsgDeleteSelectedFailed), viewModel.uiState.value.error)
        assertFalse(viewModel.uiState.value.isDeleting)
    }

    // ── Notes ──

    private fun signInWithOneFavorite(note: String = "") {
        val userId = "user123"
        favoritesRepo.stub {
            onBlocking { getAllFavoritesOnce(userId) } doReturn listOf(
                FavoriteRecord(id = "fav1", userId = userId, sourceText = "Hi", targetText = "Hola", note = note)
            )
        }
        authStateFlow.value = AuthState.LoggedIn(User(uid = userId, email = "test@test.com"))
    }

    @Test
    fun `saveNote writes the cleaned note and shows a message`() = runTest {
        signInWithOneFavorite()
        favoritesRepo.stub {
            onBlocking { updateFavoriteNote(any(), any(), any()) } doReturn Result.success(Unit)
        }

        viewModel.saveNote("fav1", "  Say   this at the hotel  ")

        verify(favoritesRepo).updateFavoriteNote("user123", "fav1", "Say this at the hotel")
        assertEquals("Say this at the hotel", viewModel.uiState.value.favorites.single().note)
        assertEquals(StatusText(UiTextKey.FavoritesNoteSaved), viewModel.uiState.value.message)

        viewModel.clearMessage()
        assertNull(viewModel.uiState.value.message)
    }

    @Test
    fun `saveNote clears the failure message after a successful retry`() = runTest {
        signInWithOneFavorite(note = "Old")
        favoritesRepo.stub {
            onBlocking { updateFavoriteNote(any(), any(), any()) } doReturn Result.failure(RuntimeException("offline"))
        }
        viewModel.saveNote("fav1", "New")
        assertEquals(StatusText(UiTextKey.FavoritesNoteSaveFailed), viewModel.uiState.value.error)

        favoritesRepo.stub {
            onBlocking { updateFavoriteNote(any(), any(), any()) } doReturn Result.success(Unit)
        }
        viewModel.saveNote("fav1", "New")

        assertNull(viewModel.uiState.value.error)
        assertEquals(StatusText(UiTextKey.FavoritesNoteSaved), viewModel.uiState.value.message)
    }

    @Test
    fun `saveNote skips an unchanged note or an unknown favorite`() = runTest {
        signInWithOneFavorite(note = "Polite")

        viewModel.saveNote("fav1", " Polite ")
        viewModel.saveNote("missing", "Anything")

        verify(favoritesRepo, never()).updateFavoriteNote(any(), any(), any())
    }

    @Test
    fun `saveNote keeps the old note and sets an error on failure`() = runTest {
        signInWithOneFavorite(note = "Old")
        favoritesRepo.stub {
            onBlocking { updateFavoriteNote(any(), any(), any()) } doReturn Result.failure(RuntimeException("offline"))
        }

        viewModel.saveNote("fav1", "New")

        assertEquals("Old", viewModel.uiState.value.favorites.single().note)
        assertEquals(StatusText(UiTextKey.FavoritesNoteSaveFailed), viewModel.uiState.value.error)
        assertNull(viewModel.uiState.value.message)
    }
}
