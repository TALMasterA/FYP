package com.translator.TalknLearn.core

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.data.azure.LanguageDisplayNames
import com.translator.TalknLearn.data.ui.UiLanguageCacheStore
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.CantoneseUiTexts
import com.translator.TalknLearn.model.ui.DeDeUiTexts
import com.translator.TalknLearn.model.ui.EsEsUiTexts
import com.translator.TalknLearn.model.ui.FilPhUiTexts
import com.translator.TalknLearn.model.ui.FrFrUiTexts
import com.translator.TalknLearn.model.ui.IdIdUiTexts
import com.translator.TalknLearn.model.ui.ItItUiTexts
import com.translator.TalknLearn.model.ui.JaJpUiTexts
import com.translator.TalknLearn.model.ui.KoKrUiTexts
import com.translator.TalknLearn.model.ui.MsMyUiTexts
import com.translator.TalknLearn.model.ui.PtBrUiTexts
import com.translator.TalknLearn.model.ui.RuRuUiTexts
import com.translator.TalknLearn.model.ui.ThThUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.ui.ViVnUiTexts
import com.translator.TalknLearn.model.ui.ZhCnUiTexts
import com.translator.TalknLearn.model.ui.ZhTwUiTexts
import kotlinx.coroutines.launch

@Immutable
data class UiLanguageList(val items: List<Pair<String, String>>)

/** Maps a BCP-47 language code to its hardcoded UI-text map (empty for English). */
private val hardcodedUiTexts: Map<String, Map<UiTextKey, String>> = mapOf(
    "zh-HK" to CantoneseUiTexts,
    "zh-TW" to ZhTwUiTexts,
    "zh-CN" to ZhCnUiTexts,
    "ja-JP" to JaJpUiTexts,
    "ko-KR" to KoKrUiTexts,
    "fr-FR" to FrFrUiTexts,
    "de-DE" to DeDeUiTexts,
    "es-ES" to EsEsUiTexts,
    "id-ID" to IdIdUiTexts,
    "vi-VN" to ViVnUiTexts,
    "th-TH" to ThThUiTexts,
    "fil-PH" to FilPhUiTexts,
    "ms-MY" to MsMyUiTexts,
    "pt-BR" to PtBrUiTexts,
    "it-IT" to ItItUiTexts,
    "ru-RU" to RuRuUiTexts,
)

/** Maps BCP-47 language codes to their [UiTextKey] for translated display names.
 *  Adding support for a new language requires only one entry here. */
private val languageCodeToUiTextKey: Map<String, UiTextKey> = mapOf(
    "en-US" to UiTextKey.LangEnUs,
    "zh-TW" to UiTextKey.LangZhTw,
    "zh-HK" to UiTextKey.LangZhHk,
    "ja-JP" to UiTextKey.LangJaJp,
    "zh-CN" to UiTextKey.LangZhCn,
    "fr-FR" to UiTextKey.LangFrFr,
    "de-DE" to UiTextKey.LangDeDe,
    "ko-KR" to UiTextKey.LangKoKr,
    "es-ES" to UiTextKey.LangEsEs,
    "id-ID" to UiTextKey.LangIdId,
    "vi-VN" to UiTextKey.LangViVn,
    "th-TH" to UiTextKey.LangThTh,
    "fil-PH" to UiTextKey.LangFilPh,
    "ms-MY" to UiTextKey.LangMsMy,
    "pt-BR" to UiTextKey.LangPtBr,
    "it-IT" to UiTextKey.LangItIt,
    "ru-RU" to UiTextKey.LangRuRu,
)

@Composable
fun rememberUiTextFunctions(
    appLanguageState: AppLanguageState
): Pair<(UiTextKey, String) -> String, (String) -> String> {

    val uiTexts = appLanguageState.uiTexts

    val uiText: (UiTextKey, String) -> String = { key, default ->
        uiTexts[key] ?: default
    }

    val uiLanguageNameFor: (String) -> String = { code ->
        val key = languageCodeToUiTextKey[code]
        val fallback = LanguageDisplayNames.displayName(code)
        key?.let { uiTexts[it] } ?: fallback
    }

    return uiText to uiLanguageNameFor
}

/**
 * Simplified helper that returns just the translation function.
 * Useful for dialogs and components that only need text translation.
 */
@Composable
fun rememberTranslator(appLanguageState: AppLanguageState): (UiTextKey) -> String {
    val (uiText, _) = rememberUiTextFunctions(appLanguageState)
    return { key -> uiText(key, BaseUiTexts[key.ordinal]) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppLanguageDropdown(
    uiLanguages: List<Pair<String, String>>,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    uiText: (UiTextKey, String) -> String,
    enabled: Boolean = true,
    @Suppress("UNUSED_PARAMETER") isLoggedIn: Boolean = false
) {
    AppLanguageDropdown(
        uiLanguages = UiLanguageList(uiLanguages),
        appLanguageState = appLanguageState,
        onUpdateAppLanguage = onUpdateAppLanguage,
        uiText = uiText,
        enabled = enabled
    )
}

@Composable
fun AppLanguageDropdown(
    uiLanguages: UiLanguageList,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    uiText: (UiTextKey, String) -> String,
    enabled: Boolean = true,
    @Suppress("UNUSED_PARAMETER") isLoggedIn: Boolean = false
) {
    val (_, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val switchLanguage = rememberAppLanguageSwitcher(appLanguageState, onUpdateAppLanguage)

    LanguageDropdownField(
        label = uiText(UiTextKey.AppUiLanguageLabel, "App UI language"),
        selectedCode = appLanguageState.selectedUiLanguage,
        options = uiLanguages.items.map { it.first },
        nameFor = uiLanguageNameFor,
        enabled = enabled,
        onSelected = { code -> if (enabled) switchLanguage(code) }
    )
}

/**
 * Returns a function that switches the app UI language and remembers the
 * choice for the next launch. Every language is bundled in the app, so the
 * switch is instant and needs no network call. Picking the current language
 * does nothing.
 */
@Composable
fun rememberAppLanguageSwitcher(
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
): (String) -> Unit {
    val uiScope = rememberCoroutineScope()
    val context = LocalContext.current
    val cache = remember(context) { UiLanguageCacheStore(context.applicationContext) }
    return { code ->
        if (code != appLanguageState.selectedUiLanguage) {
            val textsMap = if (code.startsWith("en")) emptyMap() else hardcodedUiTexts[code] ?: emptyMap()
            uiScope.launch {
                onUpdateAppLanguage(code, textsMap)
                cache.setSelectedLanguage(code)
            }
        }
    }
}

/**
 * The name of a UI language written in that language ("日本語" for ja-JP), so
 * people can find their own language whatever the app shows now.
 */
fun nativeLanguageName(code: String): String {
    val key = languageCodeToUiTextKey[code] ?: return LanguageDisplayNames.displayName(code)
    return hardcodedUiTexts[code]?.get(key) ?: BaseUiTexts[key.ordinal]
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageDropdownField(
    label: String,
    selectedCode: String,
    options: List<String>,
    nameFor: (String) -> String,
    onSelected: (String) -> Unit,
    enabled: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        TextField(
            value = nameFor(selectedCode),
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            singleLine = true, // keep height consistent when dropdowns share a row
            maxLines = 1,
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { code ->
                DropdownMenuItem(
                    text = { Text(nameFor(code)) },
                    onClick = {
                        onSelected(code)
                        expanded = false
                    }
                )
            }
        }
    }
}

/**
 * The app's top bar.
 *
 * - **Tab roots** ([isTabRoot], the five bottom-nav screens) get a large title
 *   that shrinks into a normal bar as the content scrolls, and no back arrow:
 *   the bottom nav is how you leave a tab.
 * - **Other screens** get a normal bar with a back arrow when [onBack] is set.
 *   With a [scrollBehavior] the bar takes a tinted colour once content
 *   scrolls under it.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StandardTopAppBar(
    title: String,
    onBack: (() -> Unit)?,
    backContentDescription: String = "Back",
    actions: @Composable RowScope.() -> Unit = {},
    isTabRoot: Boolean = false,
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    if (isTabRoot) {
        LargeTopAppBar(
            title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            actions = actions,
            scrollBehavior = scrollBehavior,
        )
    } else {
        TopAppBar(
            title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
            navigationIcon = {
                if (onBack != null) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = backContentDescription
                        )
                    }
                }
            },
            actions = actions,
            scrollBehavior = scrollBehavior,
        )
    }
}

/**
 * The shared screen frame: top bar, insets and background.
 *
 * Set [hasBottomNav] on the five tab roots (Home, Translate, Learn, Friends,
 * Settings). They get the large, collapsing title and no back arrow, so
 * [onBack] is ignored there. Messages go to the app-wide snackbar host
 * (`ui/components/AppSnackbar.kt`), not a host per screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StandardScreenScaffold(
    title: String,
    onBack: (() -> Unit)? = null,
    backContentDescription: String = "Back",
    actions: @Composable RowScope.() -> Unit = {},
    hasBottomNav: Boolean = false,
    content: @Composable (PaddingValues) -> Unit
) {
    val scrollBehavior = if (hasBottomNav) {
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    } else {
        TopAppBarDefaults.pinnedScrollBehavior()
    }
    Scaffold(
        // The bar reacts to scrolling anywhere in the content.
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.background,
        // IMPORTANT: Screens WITH bottom nav should NOT add navigation bar insets here
        // (to avoid black gap between content and bottom nav). The outer AppNavigation Scaffold
        // already handles insets via its bottomBar windowInsets parameter.
        // Screens WITHOUT bottom nav (detail screens) need to add navigation bar insets
        // to prevent content from being blocked by system bars (gesture nav, 3-button nav, etc.).
        // The keyboard (IME) inset is included too, so text fields and bottom input
        // rows are pushed above the keyboard instead of being covered by it. On tab
        // screens the system navigation bar is already below the bottom nav, so it is
        // taken out of the keyboard inset there. (The keyboard also covers the bottom
        // nav, so tab screens get a little extra space above the keyboard. Phase 2's
        // navigation shell can hide the bottom nav while typing.)
        contentWindowInsets = if (hasBottomNav) {
            WindowInsets.ime.exclude(WindowInsets.navigationBars)
        } else {
            WindowInsets.navigationBars.union(WindowInsets.ime)
        },
        topBar = {
            StandardTopAppBar(
                title = title,
                onBack = onBack.takeUnless { hasBottomNav },
                backContentDescription = backContentDescription,
                actions = actions,
                isTabRoot = hasBottomNav,
                scrollBehavior = scrollBehavior,
            )
        },
        content = content
    )
}

@Composable
fun StandardScreenBody(
    innerPadding: PaddingValues,
    scrollable: Boolean = true,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(12.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val base = Modifier
        .padding(innerPadding)
        .padding(16.dp)
        .fillMaxSize()

    val finalModifier = if (scrollable) base.verticalScroll(rememberScrollState()) else base

    Column(
        modifier = finalModifier,
        verticalArrangement = verticalArrangement,
        content = content
    )
}

/**
 * Reusable confirmation dialog for common confirm/cancel patterns.
 * Reduces boilerplate across screens.
 * Content is scrollable to handle long translated messages.
 */
@Composable
fun ConfirmationDialog(
    title: String,
    message: String,
    confirmText: String,
    cancelText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary,
    messageContent: (@Composable () -> Unit)? = null
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 300.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (messageContent != null) {
                    messageContent()
                } else {
                    Text(message)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(confirmText, color = confirmColor)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(cancelText)
            }
        }
    )
}

/**
 * JSON decode helper with fallback to default value.
 * Reduces try-catch boilerplate in repositories.
 */
inline fun <reified T> kotlinx.serialization.json.Json.decodeOrDefault(
    jsonString: String,
    default: T
): T = try {
    decodeFromString<T>(jsonString)
} catch (_: Exception) {
    default
}
