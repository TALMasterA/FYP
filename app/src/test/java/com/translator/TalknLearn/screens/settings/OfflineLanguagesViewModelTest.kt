package com.translator.TalknLearn.screens.settings

import com.translator.TalknLearn.core.connectivity.NetworkStatus
import com.translator.TalknLearn.data.offline.FakeOnDeviceTranslator
import com.translator.TalknLearn.data.offline.FakeTranslateModelManager
import com.translator.TalknLearn.data.offline.LanguagePackRepository
import com.translator.TalknLearn.data.offline.OfflineLanguage
import com.translator.TalknLearn.data.offline.PackStatus
import com.translator.TalknLearn.data.settings.TranslatePreferencesStore
import com.translator.TalknLearn.model.ui.UiTextKey
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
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
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.verifyBlocking

@OptIn(ExperimentalCoroutinesApi::class)
class OfflineLanguagesViewModelTest {

    private val dispatcher = UnconfinedTestDispatcher()
    private val onWifi = MutableStateFlow(true)
    private val network = object : NetworkStatus {
        override val isOnline = MutableStateFlow(true)
        override val isOnWifi = onWifi
    }
    private lateinit var manager: FakeTranslateModelManager
    private lateinit var preferences: TranslatePreferencesStore

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        manager = FakeTranslateModelManager(setOf(OfflineLanguage.ENGLISH))
        preferences = mock { onBlocking { loadOfflineWifiOnly() } doReturn true }
    }

    @After
    fun tearDown() = Dispatchers.resetMain()

    private fun viewModel(): OfflineLanguagesViewModel {
        val packs = LanguagePackRepository(manager, FakeOnDeviceTranslator(), TestScope(dispatcher), network)
        return OfflineLanguagesViewModel(packs, preferences, network)
    }

    private fun OfflineLanguagesViewModel.collect() = CoroutineScope(dispatcher).launch { uiState.collect {} }

    private fun OfflineLanguagesUiState.row(language: OfflineLanguage) = packs.first { it.language == language }

    @Test
    fun `loads the packs from ML Kit and the saved Wi-Fi switch`() = runTest(dispatcher) {
        val vm = viewModel()
        val job = vm.collect()
        val state = vm.uiState.value

        assertFalse(state.isLoading)
        assertTrue(state.wifiOnly)
        assertEquals(PackStatus.Downloaded, state.row(OfflineLanguage.ENGLISH).status)
        assertEquals(PackStatus.NotDownloaded, state.row(OfflineLanguage.JAPANESE).status)
        assertFalse(state.row(OfflineLanguage.ENGLISH).canDelete)
        assertTrue(state.row(OfflineLanguage.JAPANESE).canDelete)
        job.cancel()
    }

    @Test
    fun `download uses the Wi-Fi switch`() = runTest(dispatcher) {
        val vm = viewModel()
        val job = vm.collect()
        vm.setWifiOnly(false)
        vm.download(OfflineLanguage.JAPANESE)

        assertEquals(listOf(OfflineLanguage.JAPANESE to false), manager.downloadCalls)
        assertEquals(PackStatus.Downloaded, vm.uiState.value.row(OfflineLanguage.JAPANESE).status)
        verifyBlocking(preferences) { saveOfflineWifiOnly(false) }
        job.cancel()
    }

    @Test
    fun `a Wi-Fi-only download off Wi-Fi reads as waiting for Wi-Fi`() = runTest(dispatcher) {
        manager.holdDownloads = CompletableDeferred()
        onWifi.value = false
        val vm = viewModel()
        val job = vm.collect()
        vm.download(OfflineLanguage.JAPANESE)
        val state = vm.uiState.value

        assertTrue(state.isWaitingForWifi(state.row(OfflineLanguage.JAPANESE)))
        assertTrue(manager.downloadCalls.isEmpty())
        job.cancel()
    }

    @Test
    fun `disabling Wi-Fi only releases a queued download once and updates the status`() = runTest(dispatcher) {
        manager.holdDownloads = CompletableDeferred()
        onWifi.value = false
        val vm = viewModel()
        val job = vm.collect()
        vm.download(OfflineLanguage.CHINESE)

        assertTrue(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.CHINESE)))
        assertTrue(manager.downloadCalls.isEmpty())

        vm.setWifiOnly(false)
        assertEquals(listOf(OfflineLanguage.CHINESE to false), manager.downloadCalls)
        assertFalse(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.CHINESE)))
        assertTrue(vm.uiState.value.hasInFlightDownload)

        vm.setWifiOnly(true)
        vm.setWifiOnly(false)
        assertEquals(1, manager.downloadCalls.size)

        manager.holdDownloads?.complete(Unit)
        assertEquals(PackStatus.Downloaded, vm.uiState.value.row(OfflineLanguage.CHINESE).status)
        job.cancel()
    }

    @Test
    fun `enabling Wi-Fi only does not claim an active unrestricted download has paused`() = runTest(dispatcher) {
        manager.holdDownloads = CompletableDeferred()
        onWifi.value = false
        val vm = viewModel()
        val job = vm.collect()
        vm.setWifiOnly(false)
        vm.download(OfflineLanguage.JAPANESE)

        assertFalse(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.JAPANESE)))
        assertTrue(vm.uiState.value.hasInFlightDownload)

        vm.setWifiOnly(true)
        assertFalse(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.JAPANESE)))
        assertTrue(vm.uiState.value.hasInFlightDownload)

        manager.holdDownloads?.complete(Unit)
        job.cancel()
    }

    @Test
    fun `an active Wi-Fi download that loses Wi-Fi keeps waiting when the switch turns off`() = runTest(dispatcher) {
        manager.holdDownloads = CompletableDeferred()
        onWifi.value = true
        val vm = viewModel()
        val job = vm.collect()
        vm.download(OfflineLanguage.JAPANESE)
        assertEquals(listOf(OfflineLanguage.JAPANESE to true), manager.downloadCalls)

        onWifi.value = false
        assertTrue(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.JAPANESE)))

        vm.setWifiOnly(false)
        assertTrue(vm.uiState.value.isWaitingForWifi(vm.uiState.value.row(OfflineLanguage.JAPANESE)))
        assertTrue(vm.uiState.value.hasInFlightDownload)

        manager.holdDownloads?.complete(Unit)
        job.cancel()
    }

    @Test
    fun `a failed delete shows a message`() = runTest(dispatcher) {
        manager.downloaded += OfflineLanguage.JAPANESE
        manager.failDelete = true
        val vm = viewModel()
        val job = vm.collect()
        vm.delete(OfflineLanguage.JAPANESE)

        assertEquals(UiTextKey.OfflinePackDeleteFailed, vm.messageKey.value)
        vm.clearMessage()
        assertNull(vm.messageKey.value)
        job.cancel()
    }
}
