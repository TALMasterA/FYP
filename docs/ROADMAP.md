# Post-FYP roadmap — enhancements and full UI/UX redesign

This roadmap is the plan for the portfolio polish round, which happens after
the FYP was graded. Keep the status table up to date in every PR.

**Goals**
- A full UI/UX redesign.
- Better features in four areas: the learning loop, translation tools, the Home dashboard, and social.

**Cost rule**
- New features are **client-only**: no new paid AI or Azure calls.
- They reuse data the app already stores: history, word banks, quizzes, custom words and favorites.

## Status

| Phase | Scope | Status |
| --- | --- | --- |
| 0 | Agent docs (AGENTS.md), roadmap, screenshot tests, baseline screenshots | Done |
| 1 | Correctness fixes, no new look | Done |
| 2 | Design system: mockup approval, theme, component kit, navigation shell | Done |
| 3 | Home dashboard and translation tools | Done |
| 4 | Learning loop: review (SRS), streak, daily goal, stats, quiz feedback | Done |
| 5 | Social: chat, friends, sharing | Done |
| 6 | Settings, account, onboarding, accessibility pass, docs | Done |
| After the plan | Known-issue fixes (mic permission, palette label, 200% font, error text) | Done (#115) |
| Release | Version 3.0.0 (versionCode 57); Firestore rules and indexes deployed 2026-12-04 | Done (#116) |
| App icon | Redrawn launcher icon, themed icon, splash logo and notification icon | Done (#117) |
| Performance pass | Slow work off the main thread: translation caches write to disk in the background, speech token restore and history listeners off the main thread, memoized History lists ([ARCHITECTURE_NOTES §45](ARCHITECTURE_NOTES.md)) | Done (#121) |
| Cost pass | Background Firestore reads and server instances can no longer grow without limit: the streak calendar no longer re-reads all history on every change, friends listeners back off, the public health check runs on one instance ([ARCHITECTURE_NOTES §46](ARCHITECTURE_NOTES.md)) | Done (#125) |
| Open-issue fixes | Logout during the first cache load could restore the previous user's cache (#122); detection-cache tests (#123); doc fixes (#119, #120, #124) | Done (#127) |
| Learning screen fix | Learning and Word bank showed no languages on app open, and refresh reported an error ([ARCHITECTURE_NOTES §47](ARCHITECTURE_NOTES.md)) | Done (#137) |
| Release | Version 3.1.0 (versionCode 58); debug build sent to testers through Firebase App Distribution | Done (#138) |
| Cleanup pass | Remove tests that only checked copies of app logic, unused code, the unused OkHttp client and Remote Config dependency, 16 unused UI text keys and four old docs; CI checks screenshots; README reorganised for visitors | Done (#139) |
| Review card fix | After a grade, the next flashcard showed its answer for a moment while turning back to the question | Done (#150) |
| Dependabot triage | Safe part of #152 taken (@typescript-eslint 8.75); `dependabot.yml` ignores the versions the pinned stack cannot build; #152–#157 closed (issue #158) | Done (#159) |
| Hilt 2.57.2 | Hilt Gradle plugin taken from the version catalog so it matches the library (replaces Dependabot #160) | Done (#164) |
| Release | Version 3.1.1 (versionCode 59) | Done (#149) |
| Offline and photo translation plan | Plan for offline text translation (on-device ML Kit, downloadable packs) and Lens-style photo translation ([plan](OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md)); owner agreed all ten decisions | Done (#168) |
| Offline translation (Round 1) | Typed text translated on the phone (ML Kit) when offline or when Azure cannot be reached; Settings > Offline languages to download and delete packs, Wi-Fi only by default; OpenCC for Hong Kong and Taiwan characters; speech buttons off offline; results marked in history ([ADR 0009](adr/0009-on-device-translation-offline-fallback.md)) | Done (#169) |
| Photo translation overlay (Round 2) | The camera button opens a Photo translation screen that draws each translation over its text (online and offline); Translated / Original, zoom, text list, a sheet per block; history only on tap ([ARCHITECTURE_NOTES §49](ARCHITECTURE_NOTES.md)) | Done (#177) |
| Release | Version 3.2.0 (versionCode 60): offline text translation and photo translation overlay; debug build sent through Firebase App Distribution on 2026-12-26 | Done (#179) |
| Review fixes after 3.2.0 | Offline auto-detect keeps the translation (#180); a closed photo run cannot reopen the screen (#181); "Use in Translate" keeps the offline label (#182); stale release status (#183) | Done (#184) |
| Dependency batch (January 2027) | Dependabot #185, #186, #188, #189 and #190 taken together; Roborazzi 1.60.0 instead of 1.84.0 (#187); more ignore rules in `dependabot.yml` | Done (#191) |
| Second dependency batch (January 2027) | Dependabot #192, #193, #194 and #196 taken together; ignore rules for Hilt (#195) and MaterialKolor (#197); Dependabot monthly and grouped | Done (#198) |

Each phase is one draft PR. Its parts (2c part 2, 2d, …) are separate commits pushed to the same PR, without waiting for a merge between parts. The next phase starts after the phase PR is merged. (Decision, 2026-11-29, at the owner's request: less waiting between parts.)

## Decisions

These are the decisions for this roadmap. Each one gets its own ADR in the
phase that carries it out.

1. **Client-only data goes in `users/{uid}/user_stats/*`**, for example `user_stats/learning_progress` and `user_stats/reviews_{primary}__{target}`.
   - The generic owner-write rule in `fyp-backend/firestore.rules` already covers these documents.
   - The account-deletion list in `fyp-backend/functions/src/accountDeletion.ts` already deletes them.
   - So there are no rules changes and no backend deploy.
2. **Keep the stack and the conventions.** This means the same layering and the same `UiTextKey` system with 17 languages. There is no Compose BOM upgrade; version 2024.09 already has what the redesign needs.
3. **Build the theme from each palette's seed color** with MaterialKolor, a port of Google's material-color-utilities ([ADR 0007](adr/0007-materialkolor-seed-color-scheme.md)).
   - This fixes WCAG contrast for all 11 palettes and adds the missing color roles (`surfaceContainer*`).
4. **Roborazzi screenshot tests** run on the JVM, so every UI change can be seen without an emulator ([ADR 0006](adr/0006-roborazzi-screenshot-tests.md)).
5. **A small in-house Markdown renderer** for learning sheets (headings, bullets, bold), unit-tested. The sheet format does not need a library.

## Phase 1 — correctness fixes

Phase 1 is split into five PRs so each one stays small enough to review.

**Part 1 (fixed):**
- **Learning-sheet and word-bank prompts sent the oldest history records**, in all languages.
  - Cause: `takeLast(N)` on a list sorted newest first.
  - Fix: `domain/learning/PromptRecordSelector.kt` keeps only records in the target language and sorts by timestamp itself, so the input order does not matter. Tested in `PromptRecordSelectorTest`.
- **Quiz history returned the oldest attempts.** `FirestoreQuizRepository` now sorts `completedAt` descending. The composite index already exists in `fyp-backend/firestore.indexes.json`, so no deploy is needed.
- **System back** now closes the WordBank sub-views and the History session view, and asks "Leave quiz?" when a quiz has answers.
- **`popBackStack()` ran during composition** in `LearningWordBankGraph.kt` when an argument was blank. It now runs in a `LaunchedEffect`.
- **The "regeneration blocked" dialog** in the learning sheet now shows when new records are needed.
- **Settings:** Tester Feedback shows only in debug builds. Reset Password shows only for email accounts; Google accounts see "Password managed by Google".
- **Keyboard:** `adjustResize` plus the IME inset in `StandardScreenScaffold`, so the keyboard no longer covers Chat, Login or word inputs.
- **First launch** uses the device language when the app has texts for it (`data/ui/DeviceLocaleMatcher.kt`). The choice is not saved, so it follows the device until the user picks a language.

**Decision — the mic has no real Stop.** Azure's `recognizeOnceAsync()` stops by itself at the end of speech and has no safe cancel call. Closing the native recognizer mid-call cannot be tested without a device. So instead of a disabled Stop icon, the button now shows a clear "Listening… speak now" state. A real start/stop toggle was planned for Phase 3; it was dropped there (see the Phase 3 part 2 decision).

**Decision — Detekt allows PascalCase `@Composable` names** (`FunctionNaming.ignoreAnnotated: ['Composable']` in `config/detekt/detekt.yml`). This is the Compose naming rule. Without it, every new composable is a Detekt issue.

**Part 2 (fixed) — localization sweep, first half:**
- **Icon labels:** 29 English `contentDescription`s (History, Favorites, Chat, Speech, Word bank, Quiz) now use `UiTextKey`, so TalkBack reads them in the UI language.
- **History:** error messages use `errorKey`, and the text-to-speech status ("Speaking…", "✓ Spoken") is localized.
- **Speech / Translate / Continuous:** every status line (detecting, translating, errors, image scan) is localized.
- 46 new keys, in English and all 16 locale maps.

**Decision — `StatusText` for ViewModel messages** (`model/ui/StatusText.kt`). A ViewModel has no translator, and some messages contain data ("Detected: Japanese"). So a ViewModel emits `StatusText(key, args)` and the screen calls `.resolve(t)`. Args hold data only (a service error, a language name), never English UI text. Fixed messages without data can use a plain `errorKey: UiTextKey?` field, like `SettingsViewModel`. Logic that used to compare English strings (the auto-clear of "Detected: …") now compares keys.

**Part 3 (fixed) — localization sweep, social area:**
- **Friends:** every message from `FriendsViewModel` and its delegates (send, accept, decline, cancel, batch, remove, block, unblock) is a `StatusText`. Numbers (limits, counts, minutes) are args.
- **Chat, My profile, Shared inbox, Shared material detail:** the `error`, `successMessage` and `translationError` fields are `StatusText?`, and the screens call `.resolve(t)`.
- **`ErrorMessages.kt`:** the new `statusFromException(e, fallbackKey)` returns a `StatusText`. The old `fromException(e, fallback): String` kept working for callers that were not migrated yet, and built its text from the same English keys. (It was removed in part 5, once it had no callers.)
- 73 new keys, in English and all 16 locale maps.

**Decision — `StatusText.raw(text)` for data-layer text.** Some exceptions carry a message from our own checks (`SecurityException("Cannot share with this user")`). We have no key for every such message, so `ErrorMessages` passes it through with the `StatusRaw` key (template `{detail}`). This is the same behavior as before; it is only for data, never for UI text written in a ViewModel.

**Decision — Shared inbox and Chat send errors go through `ErrorMessages`.** Before, they showed the raw `error.message` (for example a Firestore message). Now known errors (no network, permission, not found …) show a localized message, and unknown ones show the localized fallback.

**Decision — the shared `validateTextLength` stays English.** It has 7 callers. The Chat message and friend-request note now check its result and emit their own key ("Message must not exceed {max} characters"). The other callers move in parts 4 and 5.

**Part 4 (fixed) — localization sweep, Settings, Shop, Profile, Login and Feedback:**
- **Feedback:** `errorMessage` is a `StatusText?`. Empty, too short ({min}), too long ({max}), rate limit and send failure each have a key. `setError` takes a `UiTextKey`.
- **Shop:** `purchaseError`, `purchaseSuccess` and `unlockError` are `StatusText?`. "Not enough coins" and "Maximum limit reached" reuse the existing `ShopInsufficientCoins` and `ShopMaxLimitReached` keys.
- **Profile:** `error`, `successMessage` and `deleteError` are `StatusText?`. Username rules, "taken", the update results and the delete and Google re-auth errors each have a key. The Google re-auth hint and the "Continue with Google" button on the delete dialog are localized too.
- **Settings:** the save-failure messages (language, font size, theme, auto theme, voice, notifications) each have a key.
- **Login and Reset password:** see the `AuthUiState` decision below.
- 58 new keys, in English and all 16 locale maps.

**Decision — `ErrorMessageMapper.mapKey(throwable): UiTextKey`.** The mapper turns Firebase Auth, Firestore and network exceptions into safe messages. `mapKey` returns a key; the old `map` now returns `BaseUiTexts[mapKey(t).ordinal]`, so its English text is the same as before (tested in `ErrorMessageMapperKeyTest`). Login uses `mapKey`. `mapSpeechRecognitionError`, `mapTranslationError` and `mapOcrError` stay English for now; they are data-layer text and move in a later part.

**Decision — `SettingsUiState` drops `errorRaw`.** Every Settings message now has a key, so the screen reads only `errorKey`.

**Decision — `AuthUiState` has one `error: StatusText?`.** It replaces `errorKey` + `errorRaw`. `messageRaw` was never set, so it is removed; `messageKey` stays. `reportGoogleSignInError` takes a `StatusText`, and the Google error code is an arg ("Google sign-in failed (code {code}).").

**Decision — Shop no longer shows raw server reasons or exception messages.** An unknown `reason` from the coin Cloud Function shows "Purchase failed" or "Failed to unlock palette". Exceptions go through `ErrorMessages.statusFromException` with the same fallback keys.

**Part 5 (fixed) — Learning, Word bank, custom words, Favorites, empty states and Startup:**
- **Learning and learning sheets:** `LearningUiState.error` and `LearningSheetUiState.error`, `quizError` and `shareError` are `StatusText?`. Load, generate, cancel, quiz parse ("{parsed} of {total}"), quiz load, submit and share each have a key. `QuizScreen` now checks `quizError?.key == QuizMsgNotGenerated` instead of matching English text.
- **Word bank:** `error` and `shareError` are `StatusText?`; the delegates use keys for "need {count} more records", "no history", generate, load, delete and "word data incomplete".
- **Custom words:** `error` is a `StatusText?`. The errors were set but never shown, so the Word bank screen now shows them in a snackbar that closes by itself.
- **Favorites:** load, load more, refresh, remove and delete-selected each have a key; "Load More", the delete-mode icon labels and "Person A/B" in saved sessions are localized.
- **Empty states:** `EmptyStates.NoHistory`, `NoFavorites` and `NoLearningSheets` take `t` and use title keys; `NoSharedItems` has a localized default message.
- **Other:** the friend picker's "No friends yet", the shared material "Loading content...", Help's "Version: …", the expand/collapse icon labels and the Continuous conversation back label.
- 48 new keys, in English and all 16 locale maps. The zh-TW and Cantonese strings use 最愛 for "favorites", as the rest of those files do (checked by `TranslationConsistencyTest`).
- "Session {id}" in `HistoryViewModel` and the "Learning Sheet: X → Y" share title stay as they are, because they are saved data, not UI text.

**Decision — `LearningSheetUiState.coinsAwarded: Boolean` replaces `coinRewardMessage: String?`.** The message text was never shown; the quiz screen only checked whether it was set.

**Decision — `ErrorMessages.fromException` and `GENERIC_RETRY` are removed.** Every caller now uses `statusFromException`. Its tests were converted to `statusFromException(e).english()` with the same expected English text.

**Decision — AI errors show the server's message as raw text.** `CloudGenAiClient` wraps every AI error in an `IllegalStateException` with the server's message, and `statusFromException` passes that message through as `StatusText.raw`. This matches the `StatusText` rule that error detail from a service is data. Localizing it would need the server to send codes instead of text.

**Decision — the Word bank uses `shareSuccessKey: UiTextKey?`,** like `LearningSheetUiState`, instead of an English success string.

**Decision — `StartupScreen` takes `appLanguageState`,** like the other screens. It shows `HomeTitle` and the new `StartupTagline`, so its English screenshot baseline is unchanged. The logo and text block moved into a private `StartupBranding` composable to keep the function under the Detekt length limit.

**Decision — custom word validation has one key per field** (`validateCustomWordInput` in `CustomWordsViewModel.kt`, tested in `CustomWordValidationTest`). The shared `validateTextLength` in `SecurityUtils` builds English text from a field name, so it cannot be localized; it stays for its other callers.

## Phase 2 — design system

Phase 2 is split into four parts.

**2a (done):** a clickable HTML mockup of the key screens (Home, Translate, Learn, Review, Quiz, Chat, Settings). The user approved it before any Compose work.

**2b (done, PR 87) — theme:**
- **Seed colour scheme** (`ui/theme/SeedColorScheme.kt`): every Material 3 colour role, for all 11 palettes in light and dark mode, is built from the palette seed with MaterialKolor ([ADR 0007](adr/0007-materialkolor-seed-color-scheme.md)). This fixes the palettes that failed WCAG contrast and adds the missing `surfaceContainer*` roles.
- **Extra roles** (`ui/theme/ExtendedColors.kt`): `brandContainer` (the exact seed colour, for one hero card) and `success` (a calm green for right answers). Quiz results now use them: the score card is the brand card, and right and wrong answers are green and red cards.
- **Tokens:** `Shape.kt` (Material `Shapes`), and `Dimens.kt` gains `AppSizes`, `AppMotion` and the 16 dp screen gutter. Theme changes cross-fade over `AppMotion.themeChangeMillis`.
- **Startup** uses theme colours instead of its own hardcoded navy and gold.
- `Color.kt` is removed; its colours were only used by the old `Theme.kt`.
- Tested by `SeedColorSchemeTest` (8 tests).

**Decision — Tonal Spot tones, not Content.** With the Content variant, `primaryContainer` is the seed itself (a strong colour). Many existing screens put `primary` text or alpha tints on `primaryContainer`, and those became hard to read. Tonal Spot keeps containers soft, and the exact seed lives on as `brandContainer` for hero cards only.

**Decision — wallpaper colour keeps priority** for the default palette on Android 12+, as before. `brandContainer` then follows the wallpaper's `primary`.

**2c — component kit.** Split into parts so each piece arrives with the screen that uses it (AGENTS.md §7: no unused code).

**2c part 1 (done, PR 88):**
- **One snackbar host** (`ui/components/AppSnackbar.kt`). `AppNavigation` owns it and provides it as `LocalAppSnackbarHostState`. `showAppSnackbar(message, isError)` shows errors in the error colours, and `AppSnackbarEffect` shows a ViewModel message and clears it afterwards. Word bank and Learning sheet (share and custom-word messages) and Chat and Friends now use it. This fixes the Word bank messages that were drawn under the word list. `StandardScreenScaffold` loses its `snackbarHost` parameter.
- **Top bar** (`core/ui/CommonUi.kt`). Tab roots (`hasBottomNav = true`) get a large title that collapses on scroll and no back arrow. Other screens keep the back arrow, and the bar takes a tinted colour when content scrolls under it.
- **`ChoiceCard`** (`ui/components/ChoiceCard.kt`): quiz options are radio buttons for TalkBack ("selected, 1 of 4"), at least 48 dp high, with a radio dot and a border so the choice does not depend on colour alone.
- **`ErrorStateView`** (`ui/components/StateView.kt`): the shared "could not load" view with Retry. History uses it in place of its error card. Word bank uses it in place of its icon-and-text error, which now gains a Retry button.
- Tested by `ComponentKitTest` (2 tests) and `ComponentKitScreenshotTest` (4 screenshots).

**Decision — the ViewModel message is cleared after the snackbar closes, not before.** The effect is keyed on the message. Clearing it first would restart the effect and close the snackbar at once.

**Decision — no snackbar for errors that fill the screen.** A load failure keeps its place in the layout (`ErrorStateView`); the snackbar is for the result of an action.

**Decision — tab roots ignore `onBack`.** On the five tab screens the bottom nav is how you leave, as in the approved mockup. System back still works.

**Deferred so no component is unused:** `StatTile` and `ProgressRing` came with the streak, daily goal and stats (Phase 4 part 4, done). `LoadingButton` came with Login (Phase 6 part 2, done). Right and wrong states for `ChoiceCard` come with quiz feedback (Phase 4).

**2c part 2 (done):**
- **List rows** (`ui/components/ListRows.kt`): `SectionHeader` (title and optional description, a TalkBack heading), `ListGroup` (a rounded `surfaceContainerLow` block), `ListRow` (icon, headline, optional supporting text, chevron; the whole row is a button) and `SettingsRow` (the whole row toggles a switch; TalkBack reads one "switch, on/off" node).
- **Settings:** each section uses `SectionHeader`. The quick-link buttons are now one list of rows with icons: Profile, My profile, Shop, Reset password (or "managed by Google"), Feedback, and Tester feedback in debug builds. The theme modes are `ChoiceCard`s in a selectable group, so TalkBack reads them as radio buttons. Errors go to the app-wide snackbar instead of an inline card. The sections and what guests see are unchanged; the full regroup is Phase 6.
- **Notification settings:** two `ListGroup`s of `SettingsRow`s replace the hand-made label + switch rows.
- **Help:** each topic is a `SectionHeader` over a tonal card. Cautions and privacy use the error container with its matching text colour (they used a see-through tint before).
- Tested by 2 new `ComponentKitTest` tests (switch row role and toggle; row click and heading) and 2 new screenshots (`kit_settings_list_{light,dark}`).

**Decision — Reset password moved into the quick-links list.** It was a lone text button between sections. As a row it sits with the other account links and gets a 48 dp target. Phase 6 still does the full Account / Appearance / Learning regroup.

**Decision — Settings errors use the snackbar.** They are the result of an action (saving a setting), so they follow the AGENTS.md rule. The old inline card and its timer are gone.

**2d — navigation shell (done):**
- **One splash.** The in-app `StartupScreen` (a fixed 1.8 s wait after the OS splash) is gone, with its route, screenshot, test and the `StartupTagline` key. `MainActivity` now uses `Theme.FYP.Splash` with `installSplashScreen()` and keeps the OS splash on screen only until `AppNavigation` knows the start destination; the NavHost then starts straight on Home or Onboarding. The splash background has a dark-mode colour (`values-night/colors.xml`).
- **Onboarding once per major version.** `isOnboardingCurrent(completed, savedVersion, currentVersion)` is a pure, tested rule: onboarding shows again only when the major number changes (2.x to 3.0), not after every update.
- **Screen transitions** (`navigation/NavTransitions.kt`): moving between tabs is a "fade through"; opening a screen and going back is a short "shared axis X" slide plus fade. The slide follows the layout direction, so right-to-left languages mirror it. Durations come from `AppMotion`.
- **Bottom bar** (`navigation/AppBottomBar.kt`, tab rules in `BottomNavItem.kt`): tabs that need an account are no longer greyed out and dead. They show a small lock, and tapping one shows a snackbar ("Sign in to use Learn.") with a **Sign in** action. 2 new keys in all 17 languages.
- Tested by `NavigationShellTest` (6 tests: tab roots, guest locks, tab-switch rule, badge text, locked and normal taps), 4 new `OnboardingLogicTest` tests, and 2 new screenshots (`nav_bottom_bar_{light,dark}`).

**Decision — keep the OS splash until the start destination is known,** instead of a branded Compose splash. Android 12+ always shows the system splash, so a second one only added a wait. The onboarding check still runs off the main thread; if it fails, the app starts on Home.

**Decision — locked tabs stay tappable.** A disabled tab gave no reason and no way forward. The lock badge says "needs an account", and the tap explains and offers sign-in. Home and Settings stay open to guests, as before.

**Decision — the Detekt baseline keys for `AppNavigation` were renamed** to its new signature (`onStartDestinationReady`). These are the same old `LongMethod`, `CyclomaticComplexMethod` and `FunctionNaming` entries, not new issues; the function is shorter than before because the bottom bar moved out. Baseline entries for the deleted Startup files were removed.

## Phase 3 — Home dashboard and translation tools

One PR for the phase; each part is a commit.

**Part 1 — Home dashboard (done):**
- **`HomeViewModel`** (new) combines two flows the app already has: the auth state and the shared history listener that `AppViewModel` starts on login. Home adds **no Firestore reads or listeners**. The rules (newest 3 records, guests never see history, display-name fallback, one-line previews) are pure functions in `screens/home/HomeDashboard.kt`.
- **Layout:** a greeting (signed in) or a sign-in card (guest); "Start translating" with three tonal action tiles (Quick Translate, Live Conversation, Learning) of equal height; "Recent translations" with the 3 newest records and "See all" (opens History), or a short empty message.
- **The app-language dropdown left Home.** It is still in Settings, Login, Reset password and Help.
- **One `AppViewModel`.** `HomeScreen` used to call `hiltViewModel<AppViewModel>()` inside its nav destination, which made a second `AppViewModel` (and a second username read). The username now comes from the activity-wide `AppViewModel` through `mainFeatureGraph`.
- The help icon's TalkBack label is now "Help" (it said "Home").
- 5 new keys in all 17 languages. `HomeScreenLogicTest` was rewritten: its 8 old tests only checked local variables; the 10 new ones test the real rules. 3 new screenshots (`home_light`, `home_dark`, `home_guest_light`).

**Decision — no streak ring on Home yet.** The streak and daily goal are computed in Phase 4. A ring with no data behind it would be fake, so `StatTile` and `ProgressRing` come with Phase 4 and Home gets the ring then. (Done in Phase 4 part 4.)

**Decision — no word of the day yet.** The word bank cache on the device keeps only metadata, so a word of the day would need a new Firestore read. It comes with the Phase 4 review data, which already loads the words.

**Decision — action tiles stay tappable for guests,** like the locked bottom-bar tabs. The login-only routes send a guest to sign in.

**Decision — logout stays in Home's top bar until Phase 6,** which moves it into the Settings regroup. `AuthViewModel` is still used on Home only for that.

**Part 2 — translation tools (done):**
- **Language bar** (`LanguageBar`): "From" and "To" pickers with an icon-only swap button between them. Swap is off while the source is "Detect language", because a detected language has no fixed code to move.
- **The pair is remembered on this device** (`data/settings/TranslatePreferencesStore.kt`, DataStore; it was `TranslateLanguageStore` until part 3). On open, `resolveTranslateLanguages` keeps each saved side only if it is still supported and the target is not the same as the source.
- **Typed input is first-class** (`SourceTextEditor`): a clear button, and Copy and Speak icons. Translation runs only on the Translate button, never while typing, so the number of Azure calls does not grow.
- **Result card** (`TranslationResultCard`): selectable text; Copy (snackbar "Copied"), Speak and Share (the Android share sheet) as icons; "Save to favorites" and "Add to my words" as chips. The chips are off while the source language is still unknown or a save runs.
- **Recent translations** (`RecentTranslationsSection`): the 5 newest, shown while there is no result. A tap shows the pair again with its languages.
- **`TranslateToolsViewModel`** (new) holds the saved pair, the recent list and the two save actions. It reuses the shared history listener, so it adds no Firestore listener; saving reads Firestore only when a chip is tapped.
- **Screen code split:** `TranslateScreenState.kt` holds the language rules (`TranslateLanguageSelection`), the image-capture steps (`ImageCaptureHost`) and the button wiring (`translateBodyActions`), so `SpeechRecognitionScreen` is short and the rules are unit-tested.
- The unused `uiLanguages` and `onUpdateAppLanguage` parameters of `SpeechRecognitionScreen` and 7 old components (pickers, result box, button rows) were removed. `QuickTranslateLogicTest` was deleted: its 9 tests only checked local variables.
- 9 new keys in all 17 languages. Tests: `TranslateToolsTest` (9), `TranslateLanguageSelectionTest` (7), `TranslateToolsViewModelTest` (14), and 3 screenshots (`translate_result_light`, `translate_result_dark`, `translate_recent_light`).

**Decision — the language pair lives in DataStore, not Firestore.** It is a device preference, not account data; ADR 0003 names "last selected language pair" as allowed DataStore state. It costs no Firestore reads or writes.

**Decision — a recent item is shown again without a new call.** The pair is already in history, so a tap fills the input and result from the record: no Azure call and no new history record.

**Decision — "Add to my words" uses the Custom words rules.** The same `sanitizeInput`, `validateCustomWordInput` (100 characters) and `wordExists` check as the Custom words screen, so both paths store the same shape of word. "Save to favorites" checks for a duplicate and the 20-item limit (`UserSettings.MAX_FAVORITE_RECORDS`) before it writes.

**Decision — a separate `TranslateToolsViewModel`.** `SpeechViewModel` already has the speech, translate, OCR and continuous flows. The new tools only need auth, history, Favorites, custom words and DataStore, so they are a separate ViewModel and the tested speech flow stays as it was. `SpeechViewModel` gains only `showTranslation`.

**Decision — the mic stays one-shot.** Azure's `recognizeOnceAsync()` still has no safe cancel call (see the Phase 1 decision). Long speech already has a home in Live Conversation, which uses continuous recognition. The mic start/stop toggle is dropped from this phase.

**Deferred:**
- "Send to friend" moves to Phase 5, which already plans it with `ShareWordUseCase` and `FriendSelectorDialog`.
- Auto-translate after speech (a setting) and the Favorites phrasebook (note editing, a `LazyColumn`) are part 3 (done below).

**Decision — stale Detekt baseline entries were removed.** The baseline was regenerated; the diff only deletes entries (288 lines) for code that no longer exists, and adds none.

**Part 3 — auto-translate and the Favorites phrasebook (done):**
- **"Translate after speaking"** switch on the Translate screen (`AutoTranslateSwitch`), on by default. When on, a signed-in user's mic result is translated at once; guests still need the Translate button, as before. The switch is saved on the device in `TranslatePreferencesStore` (renamed from `TranslateLanguageStore`, DataStore file `translate_preferences`).
- `SpeechViewModel.recognize` and `recognizeWithAutoDetect` take an optional `onRecognized` callback. It runs only for a non-blank result, and for auto-detect only after the detected language is reported, so the translation uses the right source language.
- **Favorites is a phrasebook.** One scrolling list (the 10-per-page paging and `PaginationRow` are gone from this screen; "Load more" is the last list item). Chips filter by language pair ("All" plus each pair) when there is more than one pair. Each card shows the note as a tappable block, or an "Add note" button.
- **Note editing:** a dialog with a 200-character counter. `FavoritesViewModel.saveNote` cleans the text with `sanitizeInput`, skips an unchanged note, and writes only the `note` field (`FirestoreFavoritesRepository.updateFavoriteNote`). An empty note removes it. Success and failure show in the app snackbar; the old error card is gone.
- **Screen code split:** `FavoritesScreen.kt` (state, dialogs, lists), `FavoritesComponents.kt` (cards, filter, note dialog) and `FavoritesPhrasebook.kt` (pure rules). The 22 Detekt baseline entries for the old screen were removed and none were added.
- 7 new keys in all 17 languages. Tests: `FavoritesPhrasebookTest` (4), 3 `saveNote` tests, 3 `TranslateToolsViewModelTest` tests for the switch, 3 `SpeechViewModelTest` tests for `onRecognized`, and 2 screenshots (`favorites_light`, `favorites_dark`). The 3 Translate baselines were re-recorded for the switch.

**Decision — auto-translate costs no extra calls.** It runs the same `translate` call, with the same arguments and cache, that the user would start by tapping Translate. It never runs for blank text or an error, and never for guests.

**Decision — the switch lives in DataStore,** like the language pair: a device preference, not account data (ADR 0003). It defaults to on because translating is the reason to speak on this screen.

**Decision — no Firestore rules change for notes.** The generic owner-write rule already covers `users/{uid}/favorites`, so writing the `note` field needs no backend deploy.

**Decision — the pair filter works on the loaded favorites.** The ViewModel loads up to 20 at first and more with "Load more"; filtering locally adds no Firestore query or index.

## Phase 4 — Learning loop

One PR for the phase; each part is a commit.

**Part 1 — learning sheet and quiz feedback:**
- **The learning sheet is formatted Markdown.** `ui/components/MarkdownBlock.kt` splits the AI text into blocks (headings, bullets with nesting, numbered items, quotes, dividers, table rows, paragraphs) and styles inline `**bold**`, `*italic*`, `` `code` `` and `[links](url)` (shown as text). `MarkdownText` draws the blocks. Unclosed markers, `snake_case` and `\*` stay as typed.
- **A sticky "Start quiz" bar** stays at the bottom while the sheet scrolls. The regenerate rules moved into `sheetRegenState` (a pure function) and the body into a stateless `LearningSheetBody`, so screenshot tests can show it. The unused `uiLanguages` and `onUpdateAppLanguage` parameters were removed.
- **Quiz answers lock and show feedback.** The first tap on an option locks the question: the right option is marked correct, a wrong pick is marked wrong (icon and text, not colour alone), and a card shows "Correct!" or "Not quite", the right answer and the explanation. A screen-reader live region reads it out. Haptics: confirm for right, reject for wrong.
- **Submit warns about unanswered questions** ("Answer them" or "Submit anyway").
- **The question index survives rotation** (`rememberSaveable`), and `QuizScreen` loads the quiz only when the quiz version changes (`loadQuizIfNeeded`), which also removes a second Firestore read on open.
- **Results:** a score band message (80% and up, 50% and up, below) with a small spring animation, each answer marked with a tick or cross icon, and **"Practice wrong answers"** when something was missed.
- 14 new keys in all 17 languages. Tests: `MarkdownTest` (10), `QuizFeedbackTest` (7), 5 new `LearningSheetViewModelTest` tests (lock, practice round, practice reset, `loadQuizIfNeeded`), and 3 new screenshots (`learning_sheet_light`, `learning_sheet_dark`, `quiz_wrong_answer_light`). The 4 quiz baselines were re-recorded. 19 stale Detekt baseline entries were removed and none were added.

**Decision — an in-house Markdown renderer, no library.** The AI sheets use a small, known part of Markdown. About 200 lines of tested code avoid a new dependency and keep full control of the M3 styles.

**Decision — answers lock after the first choice.** The right answer is shown at once, so changing a choice afterwards would make every score perfect. Scoring, the first-attempt coin rule and the anti-cheat checks are unchanged.

**Decision — practice rounds are scored on the device only.** A practice round has only the missed questions. It is never saved to Firestore, earns no coins, and adds no stats or events, so it cannot be used to farm coins.

**Deferred:** `StatTile` and `ProgressRing` come with the streak and stats (part 4, done), so no component is unused.

**Part 2 — Learn hub cards:**
- **One card per language** (`screens/learning/LearnHubCard.kt`): the language name, its translation count, a status line and one main action. With a sheet, the main action is "Open sheet" and Regenerate is the second button; without one, it is Generate. While generating, the second button is Cancel.
- **The card says why Generate is off:** "Generating…", "Another sheet is being generated. Please wait.", or "N more translations needed" with a progress bar toward the next sheet. When it is on, it says "Ready to generate your first sheet" or "Enough new translations for a new sheet". The status line is a live region, so TalkBack reads changes.
- **The rules are a pure function**, `learnCardState()` in `LearnHub.kt`, with `LearnCardStatus` (Loading, Generating, WaitingForOther, NeedMoreRecords, Ready). The list is a stateless `LearnHubList`, so screenshot tests can show it.
- `LearningScreen` was rewritten around these (372 → about 250 lines). A dialog that could never open was removed, and the unused `uiLanguages` and `onUpdateAppLanguage` parameters were removed from the screen and from `learningWordBankGraph`.
- 5 new keys in all 17 languages. Tests: `LearnHubTest` (14) replaces 6 tests that checked a copy of the rule inside the test file. 3 new screenshots (`learn_hub_light`, `learn_hub_dark`, `learn_hub_idle_light`). 14 stale Detekt baseline entries were removed and none were added.

**Decision — the hub and the sheet screen share one rule.** `hasEnoughNewRecords` and `recordsNeededFor` live in `LearnHub.kt` and both screens call them, so the hub can never say "Ready" when the sheet screen would block Regenerate.

**Decision — "N more needed" counts from the saved count.** It is `saved + 5 − now`. If the user deleted history after the last sheet, the number is larger than 5 and tells the truth, instead of a message that never goes away.

**Part 3 — spaced-repetition review:**
- **"Review words"** on each Learn hub card opens `review/{primary}/{target}` (`screens/review/`).
- **The deck** is the pair's word bank plus the custom words for that pair, in either direction (`buildReviewDeck`). The front is always the target-language word; duplicates (same front) are shown once.
- **The card flips** with a 3D turn (tap the card or "Show answer"). The back shows the pronunciation, the meaning and the example. The speaker button reads the front with the user's chosen voice (`SpeakTextUseCase`). Each new card starts face down with no turn back, so its answer never shows for a moment (each shown card, also the same word after Again, gets a new `shownCount` in `ReviewUiState`, and `ReviewFlashcard` keys its turn on it).
- **Again / Hard / Good / Easy** each show the days until the card comes back. Again puts the card back at the end of the session. The summary shows how often each grade was used.
- **Empty states:** no words (with "Open word bank"), all caught up (with the days until the next card), and a load error with Retry.
- **Scheduler:** `domain/learning/ReviewScheduler.kt`, a pure SM-2 function, plus `pickSession` (due cards first, most overdue first, then up to 10 new; 20 cards at most).
- **Storage:** `FirestoreReviewRepository`, one document per pair in `user_stats` (ADR 0008).
- 24 new keys in all 17 languages. Tests: `ReviewSchedulerTest` (15), `ReviewDeckTest` (7), `ReviewViewModelTest` (13), `FirestoreReviewRepositoryTest` (5), 1 route test, and 4 new screenshots (`review_front_light`, `review_back_light`, `review_back_dark`, `review_summary_light`). The 3 Learn hub baselines were re-recorded. No Detekt baseline entries were added.

**Decision — SM-2, client-only, one document per pair (ADR 0008).** No backend deploy and no cost; the Firestore cache makes it work offline.

**Decision — Hard and Easy always differ from Good.** Classic SM-2 gives the same interval to every passing grade on the first two reviews. Here Hard is 60% of Good and Easy is at least one day more (×1.3), so the buttons mean something from the first card.

**Decision — grades are saved at once, without waiting.** Each grade is a merge-write of one map entry. Leaving mid-session keeps every card already graded.

**Decision — cleanup never runs on a failed read.** Saved cards for deleted words are removed only for a source that loaded words. An empty custom-words list (which is also what a failed read returns) never removes custom-word cards.

**Part 4 — streak, daily goal and stats:**
- **What counts:** each translation, each review card graded and each real quiz answer counts as 1. Practice rounds do not count. The goal is 10 by default; the user can pick 5, 10, 20 or 30 on the Stats screen.
- **The maths** is pure (`domain/learning/LearningProgress.kt`, `LearningStreak`): the current streak, the best streak, today's count, the last 7 days and the last 84 days.
- **Storage:** `FirestoreLearningProgressRepository` (`data/progress/`), one document `user_stats/learning_progress` with `dailyGoal` and a `days` map (ADR 0008 follow-up). Review and the quiz call `recordActivity`, a merge-write of `FieldValue.increment` that does not wait for the server.
- **Home** shows a Today card once progress has loaded: a `ProgressRing` with "6/10", "6 of 10 done" (or "Goal reached"), the day streak and "See your progress". Tapping it opens Stats.
- **Stats** (`screens/stats/`, route `stats`, login only): 3 `StatTile`s (current streak, best streak, today), the goal chips, a 7-day bar chart with a dashed goal line, a 12-week calendar with a legend, a quiz score line (last 10 attempts) and the top 5 languages by translation count (from the cached counts, 1 read; the primary language is left out, as on the Learn hub).
- **Charts** are drawn with Compose `Canvas`, no library. Each chart gives TalkBack a one-line text summary instead of its shapes.
- 23 new keys in all 17 languages. Tests: `LearningStreakTest` (10), `FirestoreLearningProgressRepositoryTest` (4), `StatsLogicTest` (7), 4 Home logic tests, 1 test each in the Review and quiz ViewModel tests, 1 route test, and 3 new screenshots (`stats_light`, `stats_dark`, `stats_empty_light`); the 2 signed-in Home baselines were re-recorded. No Detekt baseline entries were added.

**Decision — translations are counted from history, not written again.** The translate path stays unchanged and pays no extra write. Known limit: only loaded records count (the history view limit), so the best streak can miss old days that had only translations.

**Decision — a streak that ended yesterday is still current.** Otherwise the streak would show 0 every morning until the first action.

**Decision — the daily goal is picked on the Stats screen for now.** Settings is regrouped in Phase 6; the goal moves into its Learning group then.

**Decision — day labels are the day of the month.** Numbers need no translation, so the chart is right in all 17 languages without date-format code.

**Part 5 — word bank filters and one list:**
- **Search and filter chips on the screen**, not in a dialog. A search field (word, translation or example, ignoring case; 300 ms debounce) and one chip row: "All", the levels (Beginner, Intermediate, Advanced, then any other level the AI wrote) and the categories. Tapping a selected chip clears it.
- **The search and chips stay pinned** at the top while the words scroll (`stickyHeader`). With a filter on, a line says "2 of 4 words" (a live region) with "Clear filters"; with no match it says so.
- **One list, no pages.** The word bank and the custom words are each one `LazyColumn`; the 10-per-page `PaginationRow` was removed from both. Cards animate when the filter changes (`animateItem`).
- **One Generate button.** The header had a big button and a second small icon for the same action, inside an expand/collapse section. Now there is one button (Generate the first time, Refresh after), Cancel while generating, and "12 more translations needed" with a progress bar when Refresh is off.
- **The rules are pure** (`screens/wordbank/WordBankFilter.kt`): `WordBankFilter.matches`, `wordCategories`, `wordDifficulties`, `difficultyLabel` and `wordBankGenerateState`. `WordBankDetailView` is stateless (state in, actions out), so screenshot tests can show it.
- **The filter is kept per language** across rotation and process death (`rememberSaveable` with a `Saver`).
- 8 new keys in all 17 languages; the 3 keys only the old filter dialog used (`WordBankFilterCategory`, `WordBankFilterCategoryAll`, `WordBankFilterDifficultyLabel`) were removed from all 17. Tests: `WordBankFilterTest` (11) and 3 new screenshots (`word_bank_light`, `word_bank_dark`, `word_bank_filtered_light`). 29 stale Detekt baseline entries were removed and none were added.

**Decision — chips on the screen, not a filter dialog.** The user sees what is filtered and changes it with one tap. The dialog hid the active filter behind an icon.

**Decision — the first word bank shows no "needed" line.** The first generation is always allowed (`GenerationEligibility`), so a count would be wrong. The count shows only for Refresh.

**Decision — known levels are translated, categories are not.** The prompt asks for the three levels in English, so they map to keys. Categories are free text from the AI and are shown as written.

**Phase 4 is complete** once this PR is merged.

## Phase 5 — Social

Phase 5 is in the same PR as Phase 4: that PR was not merged yet, and work goes on one branch.

**Part 1 — chat redesign:**
- **Day headers.** A pill before the first message of each day: "Today", "Yesterday", or the date in the app language (`DateFormat.getBestDateTimePattern`, with the year only when it is not this year). The old English-only "Yesterday" text is gone.
- **Grouped bubbles.** Messages from the same sender on the same day, at most 5 minutes apart, form a group: small gaps, a 4 dp corner where bubbles join, and the time only on the last bubble. Mine use `primaryContainer`, the friend's `surfaceContainerHigh`.
- **Original next to the translation.** A translated message shows "Show original" / "Hide original" under it, and its footer says "Translated · 9:31 AM". The open originals are kept across rotation (`rememberSaveable`).
- **Input.** The field stays enabled while a message is sending, so the keyboard and focus stay. It is cleared at once; if sending fails, the text comes back. The keyboard Send key sends.
- **Scrolling.** A "Go to latest" button shows when the user scrolls up. A new message scrolls down only if the user is at the bottom or sent it.
- **Pure rules** in `screens/friends/ChatTimeline.kt` (`buildChatTimeline`, `chatDayLabel`, `mergeChatMessages`). The body is a stateless `ChatContent` in `ChatComponents.kt`, so screenshot tests can show it.
- 5 new keys in all 17 languages. Tests: `ChatTimelineTest` (7), 2 new `ChatViewModelTest` tests (the text comes back after a failed send; older pages stay after a new live message), and 3 screenshots (`chat_light`, `chat_dark`, `chat_translated_light`). 12 stale Detekt baseline entries were removed and none were added.

**Decision — the list uses `reverseLayout`.** Index 0 is the newest message at the bottom. Loading older messages adds items at the far end, so the visible messages do not move. The old code scrolled to the bottom on every size change, which threw the user down after "load older".

**Decision — older pages and the live window are merged by message ID.** The live listener shows only the newest 50 messages. Before, a new message replaced the whole list, so the pages loaded with "load older" disappeared, and the message pushed out of the 50 was lost. Now the ViewModel keeps the older pages, folds the previous live window into them, and merges (the live copy wins).

**Decision — the input stays enabled while sending.** Disabling it took focus away and closed the keyboard after each message. The Send button still blocks a second send.

**Part 2 — friends list and shared inbox redesign:**
- **Friends.** One scrolling list: a "Find people by username" pill opens search; the shared inbox row shows a count; then Requests (with a "New" pill, Accept All / Reject All, and per-row Reject / Accept), Sent (Pending, Cancel request) and Friends. Each friend row shows "{count} unread" and has a "More" menu with Block. Delete mode shows checkboxes and "Remove ({count})".
- **Shared inbox.** Each card has an initial avatar, "From: user", the type and time ("9:31 AM" today, else the day label from the chat), a "New" pill, and a preview: a word shows source → target with the languages; a sheet shows its languages and the first lines without Markdown. Words have Dismiss and "Add to my words"; sheets have Delete and View.
- The bodies are stateless `FriendsContent` (`FriendsComponents.kt`) and `SharedInboxList` (`SharedInboxComponents.kt`); preview rules are pure in `SharedItemPreview.kt`. The old `FriendCard.kt` and `FriendRequestCards.kt` were removed.
- 5 new keys in all 17 languages. Tests: `SharedItemPreviewTest` (6) and 4 screenshots (`shared_inbox_light`, `shared_inbox_dark`, `friends_light`, `friends_delete_dark`). 77 stale Detekt baseline entries were removed and none were added.

**Decision — "username needed" stays in the list.** It is found by its key (`FriendsMsgNeedUsername`) and shown as a card with a Profile button, because the user must act on it. Every other message is a snackbar on the app-wide host.

**Decision — Block moved into a "More" menu.** It is rare and cannot be undone from this screen, so it should not sit next to the row's main tap target (open chat).

**Decision — each row is its own lazy item.** Grouped look comes from per-row shapes (`GroupedRow`: big corners only on the first and last row), not from one card holding all rows, so long friend lists still load lazily.

**Decision — previews are built from saved data only.** Markdown is stripped from the sheet excerpt and the languages are read from the sheet title; no extra Firestore reads or AI calls.

**Decision — Cancel in the "remove friends" dialog keeps delete mode.** Before, it also left delete mode and lost the selection.

**Part 3 — "Send to friend" from Translate and History:**
- **Translate.** A "Send to friend" chip under the result, next to "Save to favorites" and "Add to my words". It is enabled when Save is (a known source language, not saving).
- **History.** Each record in the list and in a conversation session has a Send icon next to the favorite heart.
- Both open the existing `FriendSelectorDialog`. Picking a friend sends the translation as a word item (`ShareWordUseCase`); the snackbar says "Sent to {username}", or the error.
- The History record cards now share one header and one button row (`HistoryRecordParts.kt`), with their callbacks and state in `HistoryRecordActions` and `HistoryRecordState`. The unused paging parameters of the History list were removed.
- 2 new keys in all 17 languages. Tests: `SendToFriendViewModelTest` (6), 1 new `TranslateToolsTest` test, and 2 screenshots (`history_list_light`, `history_list_dark`); the Translate result screenshots were re-recorded with the new chip. 14 stale Detekt baseline entries were removed and none were added.

**Decision — one small shared `SendToFriendViewModel` plus `SendToFriendHost`.** Translate and History each get the same picker and snackbar. The large `SpeechViewModel`, `TranslateToolsViewModel` and `HistoryViewModel` (and their tests) stay unchanged.

**Decision — send as a word item, reusing `ShareWordUseCase`.** The friend gets it in the shared inbox with "Add to my words", and the Firestore rules (mutual friends, no block) already cover it. No backend change.

**Decision — the friend list comes from the app-wide listener** (`SharedFriendsDataSource`). Sending is one write; no new listener or read.

**Decision — guests and incomplete items are ignored.** The picker opens only for a signed-in user with both texts and both languages; a second tap while sending does nothing.

## Phase 6 — Settings, account, onboarding, accessibility, docs

**Part 1 — Settings regroup (merged in #107):**
- **Five sections:** Account (Profile, My profile, Shop, Reset password, Logout), Appearance (app language, theme, text size, colour palettes), Learning (primary language, daily goal, voices), Notifications (opens Notification settings) and About (Feedback, Tester feedback in debug builds, the app version).
- **Guests** see a sign-in card, then Appearance and About. They can change the app language, theme and text size; these are saved on the device.
- **Logout moved here** from Home's top bar. It is the last Account row, in the error colour, and still asks first. `HomeScreen` no longer uses `AuthViewModel`.
- **Daily goal moved here** from the Stats screen (chips 5 / 10 / 20 / 30, a selectable group).
- **Text size fix.** The preview was scaled twice (the app theme is already scaled, and the preview multiplied it again). It now scales the base type scale once. The slider has 7 stops (80% to 150%), says the percent to TalkBack, and the end labels show 80% and 150%.
- The body is a stateless `SettingsContent` in `SettingsSections.kt`, so screenshot tests can show it. Its callbacks are grouped in `SettingsActions` (navigation) and `SettingsChanges` (setting changes).
- 4 new keys in all 17 languages. Tests: 7 new `SettingsViewModelTest` tests, `FontScaleSliderTest` (2) and 3 screenshots (`settings_light`, `settings_dark`, `settings_guest_light`); the Stats screenshots were re-recorded without the goal picker. 4 stale Detekt baseline entries were removed and none were added.

**Decision — a guest's theme and text size are kept in DataStore** (`GuestAppearanceStore`). Guests have no Firestore settings document. This is local, non-authoritative state, which ADR 0003 allows in DataStore. After sign-in the account's values win; the guest values are not copied up.

**Decision — colour palettes need an account.** Palettes are unlocked with coins, which belong to an account, so guests do not get the palette row. Signed-in users get a row that opens the Shop.

**Decision — Settings links to Notification settings.** That screen was only reachable from Friends.

**Decision — the app version is passed in as data** (`SettingsOptions.appVersion`), so the screenshots do not change on every version bump.

**Part 2 — Login polish (merged in #107):**
- **Errors under their field.** An email error shows under the email field, a password error under the password field and a mismatch under the confirm field (`isError` + `supportingText`, read by TalkBack as soon as it appears). Other errors (too many tries, Google, sign-up disabled) stay in a card above the form. The mapping is the pure `loginFieldFor` in `LoginForm.kt`.
- **Errors no longer vanish after 3 seconds.** An error stays until the user edits the field it is about, switches mode or submits again (`errorClearedByEdit`). A general error goes on any text edit; showing the password does not clear it.
- **Keyboard:** every field is `singleLine`; email has an email keyboard with auto-correct off and **Next**; the last field has **Done**, which submits and hides the keyboard.
- **Autofill:** the fields tell the system autofill service (a password manager) what they hold: email, password, or a new password on Register. Uses the Compose 1.7 `AutofillNode` API.
- **`LoadingButton`** (`ui/components/LoadingButton.kt`): the Login button shows a spinner while signing in and keeps its size; TalkBack hears "Loading".
- **Google button:** the colour "G" mark, theme surface colours and an outline, at least 48 dp tall. The mark dims when the button is off.
- **Show / hide password** icons now say "Show password" / "Hide password" (they read the field label before), and the icon shows the action, not the current state.
- **Rotation:** the email and the mode survive rotation and process death; the passwords never go into saved state.
- **Code split:** `LoginForm.kt` (form state and pure rules), `LoginContent.kt` (stateless form for screenshots) and `LoginScreen.kt` (view model, Google launcher). Test tags are unchanged, so `LoginScreenSmokeTest` still applies.
- 3 new keys in all 17 languages (`A11yShowPassword`, `A11yHidePassword`, `A11yLoading`). Tests: `LoginScreenLogicTest` was rewritten (17 tests of the real rules; its old tests only checked local variables), `LoginScreenRulesTest` was deleted for the same reason, and 5 screenshots (`login_light`, `login_dark`, `login_field_error`, `login_general_error_loading`, `login_register_mismatch`). 23 stale Detekt baseline entries for the old Login files were removed and none were added.

**Decision — no auto-dismiss on Login errors.** A 3-second error is gone before a TalkBack user hears it or a slow reader finishes it. Clearing on edit is the Material pattern for form errors. Other screens keep `UiConstants.ERROR_AUTO_DISMISS_MS` for now.

**Decision — the Google mark is a vector asset with its own colours.** Google's branding rules ask for the four-colour "G"; it is the one place the app draws fixed colours instead of `MaterialTheme.colorScheme`.

**Part 3 — Onboarding, permission explanations and the Shop coin explainer (merged in #107):**
- **Onboarding starts with a language picker.** Page 1 lists the 17 UI languages, each in its own words (日本語, Français, ...) with the name in the current language under it. Picking one changes the app text at once, using the bundled texts (no network call), and saves it like the Settings dropdown. Then 3 short pages: translate, learn, connect. The dots are read by TalkBack as "Page 2 of 4", and the language rows are one radio group.
- **Each permission is explained before Android asks** (`core/permissions/PermissionFlow.kt`). The pure rule `permissionStep(granted, shouldShowRationale, askedBefore)` returns Granted, Explain or OpenSettings.
  - **Microphone** (Translate, Live Conversation): a centered card with an icon, a title, the reason and one button. The button opens the Android dialog, or the app's page in the phone Settings when the permission is blocked.
  - **Camera:** a dialog with the same reason-first pattern. Fixes an old bug: when the camera was blocked for good, nothing showed and the request was stuck.
  - **Notifications** (Android 13+): after sign-in, one dialog explains friend messages, requests and shared items, with "Allow" and "Not now". It is offered once (`shouldOfferNotificationPermission`); the answer is kept in SharedPreferences. It used to fire the Android dialog with no explanation.
- **Shop coin explainer** (`ShopCoinHeader.kt`): under the balance, "How to earn coins" lists the 3 quiz coin rules and what coins buy.
- `nativeLanguageName` and `rememberAppLanguageSwitcher` are in `CommonUi.kt`; the Settings dropdown and onboarding share the switcher.
- 11 new keys in all 17 languages. Tests: `PermissionFlowLogicTest` (6), `NativeLanguageNameTest` (3), `OnboardingPagesTest` (3), and 5 new screenshots (`onboarding_language_dark`, `onboarding_info_light`, `permission_mic_light`, `permission_mic_blocked_dark`, `shop_coin_header_light`); `onboarding_light` and `onboarding_dark` were re-recorded. 15 stale Detekt baseline entries were removed and none were added.

**Decision — explanations sit where the permission is used, not in onboarding.** Android advises asking in context: a user who sees the mic card on the Translate screen knows why the mic is needed. Onboarding only explains the features.

**Decision — native language names in the picker.** A user who cannot read the current language must still find their own. The name in the current language is shown under it as a second line.

**Decision — the notification offer is made once.** Asking again on every launch is nagging. After "Not now", notifications can still be turned on in the phone's settings.

**Decision — the coin explainer reuses the quiz rule texts** (`QuizCoinsRule1`–`3`), so the Shop and the quiz always say the same rules. Only the "spend" line is new.

**Decision — new permission files use the `core.permissions` package,** which matches their folder. The older files there keep `core`, as before (they are in the Detekt baseline).

**Known issues:**
- If the user closes the Android dialog without answering on the first try, Android reports it like a "don't ask again". The card then shows "Open settings", although asking again would work. Accepted: the Settings button still lets the user allow it.
- The whole Translate screen waits for the mic permission, so typing a translation is blocked without it. This is older than this phase; deferred. (Fixed after the plan, see below.)

**Part 4 — accessibility pass and final docs (merged in #107):**
- **Touch targets:** 10 icon buttons were smaller than 48 dp (word bank cards and custom words: 24–40 dp; History conversation bubbles: 32 dp). They now use the `IconButton` default of 48 dp; the icons keep their size.
- **TalkBack roles:** tappable cards say what they are.
  - Buttons: the friend picker rows and "Save to myself" (`Surface(onClick)` / `Card(onClick)`), and the word bank language cards.
  - Checkbox: a Favorites card in delete mode is one `toggleable` with `Role.Checkbox`; its `Checkbox` has `onCheckedChange = null`, so the card is one stop, not two.
  - Radio: the colour palette cards in the Shop are a `selectableGroup` of `selectable` cards, so TalkBack reads each one as a radio button and says which is selected.
  - The word bank card's expand tap says "Expand" or "Collapse" (`onClickLabel`).
- **Meaning not by colour alone:** checked the selected and right/wrong states. Favorites selection has a checkbox, quiz answers have icons (Phase 4), palettes say "selected" through their role and a label, locked tabs have a lock icon (Phase 2d). No change needed beyond the roles above.
- **200% font check:** `LargeFontScreenshotTest` renders onboarding (language page and an info page), Login and Home with the system font scale at 2.0. Two Home problems were fixed: the shortcut tiles cut words ("Learnin g"), so from a font scale of 1.3 they stack one per row with the icon beside the label; and the "6/10" count overflowed the goal ring, so the ring grows with the font scale (half as fast).
- **Docs:** README screenshots gallery, feature list and status; ARCHITECTURE_NOTES §41–44 (where client-only learning data lives, the SM-2 scheduler, streak counting, and what may live in DataStore, including `GuestAppearanceStore`); test counts; the tree.
- No new keys. Tests: 4 new screenshots (`font200_onboarding_language`, `font200_onboarding_info`, `font200_login`, `font200_home`); `word_bank_light`, `word_bank_dark` and `word_bank_filtered_light` were re-recorded with 48 dp buttons. The Detekt baseline did not change.

**Decision — 48 dp everywhere, even where cards get taller.** Word bank cards are a little taller because their three stacked buttons now need 48 dp each. A missed tap on "Delete" next to "Share" costs more than some space.

**Decision — stack the Home shortcuts at large font sizes instead of shrinking text.** Fixed-size text would ignore the user's setting. The 1.3 threshold is a judgement call: it is the Android font step after 115%. It was checked by screenshot at 100% and 200% only.

**Decision — the 200% check uses a `LocalDensity` with `fontScale = 2f`,** not a Robolectric qualifier. It is the value Compose reads for `sp`, so it matches what a phone at 200% does to Compose text.

**Known issues:**
- Only 4 screens have a 200% screenshot. The others were not checked at 200%; please spot-check on a device with the largest font and TalkBack on. (4 more added after the plan, see below.)
- The selected palette's label still says "Unlocked" (an old key). TalkBack says "selected" from the role, so the meaning is there, but the visible word could be clearer. (Fixed after the plan, see below.)

## After the plan — known-issue fixes

These fix the known issues listed in the phases above. They are client-only, like the rest of the plan.

- **Translate works without the mic permission.** The screen-wide permission wall is gone, so typing and the camera work without the microphone. Tapping the mic explains why it is needed (a dialog from `rememberMicrophonePermissionGate` in `core/permissions/PermissionUi.kt`), and recognition starts as soon as the user allows it. When the permission is blocked, the dialog opens the phone's settings.
- **The selected palette says "In use"** with a check icon. The old key `SettingsColorAlreadyUnlocked` was renamed to `SettingsColorInUse` in all 17 languages.
- **4 more screens at 200% font:** Translate, Learn hub, Settings and the Review card back (`font200_translate`, `font200_learn_hub`, `font200_settings`, `font200_review_back`). Fixes:
  - The Translate language bar stacks the two pickers with a vertical swap button, so language names are not cut.
  - The Learn hub card buttons and the Settings theme-mode cards stack one per row (`StackOnLargeFont` in `ui/components/LargeFontLayout.kt`).
  - The Settings text-size preview scales its line height with the font, so wrapped lines no longer overlap.
- **Speech, translation and OCR errors are in the user's language.** 15 new keys (`ErrSpeech*`, `ErrTranslation*`, `ErrServiceBusy`, `ErrLanguageNotSupported`, `ErrOcr*`, `ErrTts*`) in all 17 languages. The mappers now return keys: `speechRecognitionErrorKey`, `translationErrorKey` and `ocrErrorKey` replace the old English `map*Error` functions.
- **Bug fix — Live Conversation stops on rate limits again.** It looked for "rate limit" in the error text, but the mapped text never contained those words, so it kept retrying. It now checks the error key (`ErrServiceBusy`).
- **Camera errors** are logged and the user sees a localized message, not the camera library's English text.

**Decision — errors carry a `UiTextKey`, not English text.** `SpeechResult.Error` and `OcrResult.Error` have an optional `key`; the constructor that takes a key also fills `message` with the English text for logs and tests. Code that returns a `Result` uses `LocalizedException(key)`. Raw detail from a service (no key) is still shown as it is, because there is nothing to translate it to.

**Decision — `StatusText.keyArgs`.** A status line like "Translation error: {detail}" can now take another key as its detail. The detail is translated when the line is shown, so changing the app language also changes old status lines. `StatusText.withDetail(template, message, key)` picks the key when there is one and the raw text when there is not.

**Decision — rate limits are detected by key, not by text.** Text checks break when the wording or the language changes; the key does not.

**Decision — Translate asks for the mic on the mic tap.** Asking when the user wants the mic explains itself; a wall on the whole screen blocked typing and the camera, which do not need the mic.

**Decision — `StackOnLargeFont` for side-by-side controls.** At a font scale of 1.3 or more (the same threshold as Home), a `Row` of buttons or cards becomes a `Column`. New screens with side-by-side controls should use it.

**Known issues:**
- Raw error detail from a service with no key (for example the AI server's own message) is still shown in English.
- The mic still cannot be stopped mid-recognition (see the Phase 3 decision).
- The rest of the screens were not checked at 200% font.

## Release 3.0.0

- `versionName` 2.3.0 → **3.0.0**, `versionCode` 56 → **57**.
- The Firestore settings rules and history indexes were deployed to `isa-fyp` on 2026-12-04, so the "Deploy the updated settings rules" item below is done.

**Decision — a major version for the redesign.** Onboarding shows again only when the major number changes (Phase 2d). The redesign changed onboarding itself (language picker, permission explanations), so users who update from 2.x should see it once.

## App icon redraw

- The old icon put the bubbles and sparkles outside the adaptive-icon safe zone, so launchers cut them off. Its letters were rough hand-made paths, and its themed icon reused the colour foreground, so on Android 13+ it became one flat blob.
- New art: a white bubble with "A", a light-blue bubble with "文" and a gold sparkle, on a navy gradient. The letters are cut out of the bubbles, so the background shows through.
- New files: `ic_launcher_monochrome.xml` (themed icon) and `ic_stat_notification.xml` (notification small icon). The splash logo uses the same art.
- Removed: the `mipmap-*dpi` WebP icons. `minSdk` is 26, so every device uses the adaptive icon in `mipmap-anydpi-v26` and the WebPs were never shown.
- The 512 px Play Store icon is `design/icon/store-icon-512.png`.

**Decision — generate every icon from one script.** `design/icon/generate_icon.py` (Python, `skia-pathops` + `fonttools`) draws the shapes once and writes the launcher, themed, splash and notification drawables plus SVG previews. The letters are drawn as round-capped strokes, not taken from a font, so there is no font licence question. Change the script, not the XML.

**Decision — a separate notification icon.** Android draws a notification small icon as a white silhouette. The launcher icon is full colour, so it showed as a white square. `FcmNotificationService` now uses `ic_stat_notification`.

**Decision — splash letters are filled navy.** The dark-mode splash circle is a lighter blue (`#586BD4`), so letters cut out of the bubbles would be hard to read on the light-blue bubble. The splash draws them in navy instead.

## Performance pass

A scan for slow spots found work on the main thread or between a result and the screen. The fixes and their rules are in [ARCHITECTURE_NOTES §45](ARCHITECTURE_NOTES.md).

- **Translate:** a new translation used to wait for the whole translation cache (up to 1,000 entries) to be encoded to JSON and written to disk. Now the cache updates memory and returns; the disk write runs in the background, merged with other writes. The language-detection cache works the same way.
- **First open of Translate:** the saved speech token was read from encrypted storage (Android Keystore) in a constructor that Hilt calls on the main thread. It is now read on the first token request, on a background thread.
- **History:** the snapshot listeners for records and sessions (up to 1,000 documents) run on one background thread. The History screen keeps its filtered, sorted and grouped lists in `remember`, so typing in the filter or a TTS status change no longer rebuilds them.

**Decision — R8 stays off in this pass.** Turning on R8 (code shrinking and optimisation) for release builds is the biggest remaining speed-up for a Compose app, but `app/build.gradle.kts` keeps it off on purpose ("demo-safe release"). It needs keep rules for the Firestore model classes and the Azure Speech SDK and a test on a real device, which cannot be done in a cloud session. Do it as its own change, with a baseline profile from the `:macrobenchmark` module.

## Cost pass

An audit of what the running app can cost, apart from the provider calls (those are already capped by the monthly allowance in [DEMO_SPENDING.md](DEMO_SPENDING.md)). The rules are in [ARCHITECTURE_NOTES §46](ARCHITECTURE_NOTES.md).

| Area | Finding | Status |
| --- | --- | --- |
| Provider calls (Azure Translator, Speech, GenAI) | Each call reserves its maximum cost in a monthly allowance (below US$2) before it runs, and fails closed | Already capped |
| Scaling | Global `maxInstances` 10; translation and learning callables 2 | Already capped |
| Scheduled jobs | 3 jobs (the first 3 per billing account are free) | Already capped |
| Streak calendar | Every history change for a user with 30 or more records re-read the **whole** history from the server (one read per record) | Fixed: one full read per 6 hours, changes merged in between |
| Friends listeners | Any listener error restarted all three listeners every 5 seconds, forever (≈ 720 restarts an hour) | Fixed: only the failed listener restarts, waits 5 s doubling to 5 min |
| `healthcheck` | Public, no sign-in, could scale to 10 instances | Fixed: `maxInstances: 1` (needs a functions deploy) |
| Daily `pruneStaleTokens` | Reads every user once a day | Fine at demo size; revisit above a few thousand users |
| Budget alerts, `provider_requests` TTL, Azure tiers | Set in the cloud consoles, not in code | Owner action (see [DEMO_SPENDING.md](DEMO_SPENDING.md)) |

**Decision — refresh the full activity every 6 hours, not never.** Merging snapshots keeps new and recently deleted records exact. A record deleted from far back in history (older than the newest 30) stays counted until the next full read. Six hours keeps that error short and still cuts the full reads from one per translation to at most 4 a day.

**Decision — friends listeners back off but never give up.** A `PERMISSION_DENIED` right after sign-in can be temporary, so stopping for good could leave the friends list empty until the app restarts. Backing off to one try every 5 minutes costs about 12 tries an hour in the worst case.

## Release 3.1.0

- `versionName` 3.0.0 → **3.1.0**, `versionCode` 57 → **58**. It ships the app icon redraw, the performance pass, the cost pass, the open-issue fixes and the Learning screen fix (#137).
- A debug build (`3.1.0-dev`) went to testers through Firebase App Distribution on 2026-12-09. It was built before #137 merged, so it still has the empty Learning screen bug. Send a new tester build from `main` after this PR merges.
- The Dependabot PRs #130–#135 were closed on 2026-12-09, like #94–#100. Each needed compileSdk 37 and AGP 9.1, a newer Kotlin compiler (Kotlin 2.4+ metadata, KGP 2.5), or TypeScript 7, which the stack in AGENTS.md §2 does not allow.

**Decision — a minor version.** Nothing in this release changes onboarding, and onboarding shows again only when the major number changes, so 3.0.0 users go straight to Home.

## Dependabot triage (December 2026)

- Dependabot PRs #152–#157 closed for the same reasons as #94–#100 and #130–#135. #152 wanted TypeScript 7 and ESLint 10 (issue #158: @typescript-eslint needs TypeScript below 6.1, ts-jest below 7, eslint-plugin-import ESLint up to 9). #153 (Navigation 2.10, Lifecycle 2.11), #154 (Compose BOM 2026.12.00) and #155 (hilt-navigation-compose 1.4) need compileSdk 37 and AGP 9.1. #153 (DataStore 1.3.0, CameraX 1.7.0, tried in #159 and its CI failed), #155 (Dagger 2.61), #156 (Firebase BOM 35) and #157 (Kotlin 2.5, coroutines 1.11, serialization 1.13) are built with Kotlin 2.2 or newer, and Kotlin 2.0 reads metadata only up to 2.1.
- Taken in #159: `@typescript-eslint/*` 8.75. #151 (firebase-admin 14.6.0) passed CI and was merged on its own.
- After #159 merged, Dependabot offered the newest versions the ignore rules allow. Hilt 2.57.2 (#160) failed because the Hilt Gradle plugin was hard-coded at 2.52 in the root build file; #164 takes the plugin from the version catalog (`hiltVersion`) so the plugin and the library always match, and replaces #160.
- January 2027 batch (#191): `@typescript-eslint/*` 8.77.0 (#185), mockito-core 5.25.0 (#186), Azure Speech SDK 1.53.2 (#188), the google-services plugin 4.6.0 (#189) and the Crashlytics plugin 3.0.8 (#190) each passed CI on their own and are taken together, so `main` runs once. Roborazzi 1.84.0 (#187, and 1.82.0 in #172) is built with Kotlin 2.3. The `.kotlin_module` metadata in the Maven files shows 1.60.0 is the last release Kotlin 2.0 can read and 1.61.0 the first it cannot, so the project uses 1.60.0.
- New ignore rules in #191: Roborazzi 1.61+, and the updates closed by hand in December that Dependabot would offer again: AGP 9 (#174) and Gradle 9 (#175), which the stack in AGENTS.md §2 does not allow, and play-services-auth 22 (#173), which removes the GoogleSignIn classes the login and profile screens use. Remove that last rule when the app moves to Credential Manager.
- After #191 merged, Dependabot opened six more. Taken together in #198: ts-jest 29.4.16 (#192), Robolectric 4.18.1 (#193), the Gradle wrapper 8.14.9 (#194, still Gradle 8) and org.json 20261213, which only the tests use (#196). Not taken: Hilt 2.61 (#195) needs AGP 9, and got past the old rule because `com.google.dagger:*` does not match the plugin id `com.google.dagger.hilt.android`; the rule is now `com.google.dagger*`. MaterialKolor 6.1.0 (#197) needs compileSdk 37, and ADR 0007 pins 2.0.0 because every palette colour is built with it.

**Decision — Dependabot runs monthly and groups minor and patch updates (#198).** AGENTS.md §5 already asked for grouped, monthly batches, but the schedule was still weekly with one pull request per library, and each one runs the full CI. Major updates still get their own pull request, so one that breaks does not block the rest.

**Decision — ignore rules in `.github/dependabot.yml`, not closing by hand each week.** This was the third round of the same PRs. Each rule names the first version that breaks the pinned stack, so Dependabot still offers the newest version that works. Remove a rule only together with the ADR that moves the stack.

## Cleanup pass

A review found code and docs that cost upkeep but do nothing. This pass removes them. No screen or feature changes.

- **Tests:** 457 tests were removed (plus 13 tests of the removed OkHttp interceptors). Each one checked a copy of the app's logic written inside the test (or a fake class, or a constant against itself), so it would still pass if the real code broke. Tests that call the real code stay.
- **Unused code:** `TimedCache`, `CacheStats`, `DataConstants`, `GenerationConstants`, `AppElevation`, `QuizVersionDoc`, `AppScreen.VoiceSettings`, `FriendsViewModel.canSendRequestTo`, and `ChatViewModel.blockFriend` / `unblockFriend` (blocking is done in Friends and Blocked users).
- **OCR script choice:** `OcrScript.forLanguage(code)` is now the one place that maps a language to an ML Kit recognizer; `MLKitOcrRepository` uses it.
- **OkHttp and Remote Config:** the app makes its calls through Firebase callables and the Azure Speech SDK. The `OkHttpClient`, `RequestIdInterceptor` and `CacheInterceptor` were built but never sent a request, and `firebase-config` had no imports. The backend's request-ID checks are separate (callable data) and stay.
- **UI text:** 16 keys that no screen used were removed from `UiTextKey`, the English list and all 16 language maps.
- **Docs:** `KMP_MIGRATION_PLAN.md` (a plan for a branch that is not active), `LEAKCANARY_EXPLANATION.md` (now one line in the README), `MCP_SKILLS_PLAYBOOK.md` and `treeOfImportantfiles.txt` were removed. The README status is shorter and points here.
- **README:** reorganised for visitors to the public repo: what the app is and its screenshots first, then features, how it works, getting started, testing, status and contributing. Data models and the App Check setup are in collapsed sections.
- **CI:** the unit test step runs with `-Proborazzi.test.verify=true`, so a screen that no longer matches its saved image fails the build. Differences are uploaded as the `screenshot-diffs` artifact.
- **Not done yet (needs a local Android build):** merging the "Profile" and "My profile" screens in Settings > Account, and fixing the oldest Detekt baseline entries.

**Decision — the coursework report no longer limits removals.** The owner said on 2026-12-11 that the FYP is graded, so code no longer has to stay because the report describes it. The README is written for visitors to the public repo.

**Decision — no file-by-file map.** `treeOfImportantfiles.txt` (867 lines) had to change in almost every PR and still drifted. The folder table in AGENTS.md §3 covers the layout, and `git ls-files` gives the exact list.

**Decision — a test must call the real code.** A test that re-implements the logic it claims to test only proves the copy works. Such tests were removed instead of rewritten; where a rule lost its only test, ARCHITECTURE_NOTES says so.

## Release 3.1.1

- `versionName` 3.1.0 → **3.1.1**, `versionCode` 58 → **59**. It ships the cleanup pass (#139) and the app change from #145: accepting a friend request now writes the request ID that the stricter Firestore rules check.
- A debug build (`3.1.1-dev`) went out through Firebase App Distribution on 2026-12-14. It is the universal APK from a manual CI run on the release branch, signed again with the local debug key, because each CI run signs with a new throwaway key and testers could not update over the previous build.

**Decision — a patch version.** There is no new feature or screen since 3.1.0, only fixes and removed code.

## CI cache fix (December 2026)

- **Decision — only the unit test job saves the CI Gradle cache (2026-12-25).** After #169 merged, Detekt finished first and saved a partial cache under the new key; the APK build on `main` restored it, hung in `checkDebugAarMetadata` for 14 minutes and failed. Now Detekt and the APK build use `actions/cache/restore`, the key prefix is `gradle-v3` (old caches are ignored), every job has `timeout-minutes`, and `assembleDebug` runs with `--stacktrace` so the next failure shows its cause.

## Offline and photo translation

Ideas from the FYP observer. The full plan, the build order (Round 1 offline text translation, Round 2 photo overlay, then release 3.2.0) and the decisions the owner agreed on 2026-12-19 are in [OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md](OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md). Both features are client-only and add no new paid calls: offline translation runs on the phone, and the photo overlay reuses the existing `translateTexts` callable online.

- **Round 1, offline text translation (merged in #169).** `HybridTranslationRepository` uses Azure online and the phone offline or when Azure cannot be reached ([ARCHITECTURE_NOTES §48](ARCHITECTURE_NOTES.md), [ADR 0009](adr/0009-on-device-translation-offline-fallback.md)). The phone checks of plan §5 part 1 (Chinese output script, pack size, English pack, OpenCC on API 26) are still to do on the owner's phone.
- **Decision — no Cancel while a pack downloads.** ML Kit has no way to cancel a download, so the row shows a spinner (and "Waiting for Wi-Fi" when the Wi-Fi-only switch holds it). The user can delete the pack after it finishes.
- **Decision — no separate use cases for the Offline languages screen.** `OfflineLanguagesViewModel` calls `LanguagePackRepository` and `TranslatePreferencesStore` directly, like `TranslateToolsViewModel` does with its store; a use case would only pass the calls on.
- **Round 2, photo overlay (merged in #177).** Built as in plan §3; what changed and the phone checks are in the plan's "Round 2 as built". The owner chose on 2026-12-25 to start it before trying Round 1 on the phone.
- **Decision — the photo screen is shown in place of Translate, not as a new route.** "Use in Translate" and "Use all text in Translate" can then fill the Translate box directly, the same way the camera is shown today.
- **Decision — offline batch translation.** `translateBatch` now works offline (phone), so a photo can be translated offline; chat "translate all" gets this too.

## Release 3.2.0

- `versionName` 3.1.1 → **3.2.0**, `versionCode` 59 → **60**. It ships offline text translation (#169, with the Wi-Fi queue fix for issue #170), the photo translation overlay (#177) and the CI cache fix (#178).
- Merged in #179. A debug build (`3.2.0-dev`) was built on the owner's PC (local debug key, so it installs over 3.1.1) and sent through Firebase App Distribution on 2026-12-26. The phone checks in the [plan](OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md) (Round 1 and Round 2 as built) are next.
- Review fixes (#184, issues #180 to #183): with "Detect language" offline, a translation is shown even when the script guess cannot name the language (only the history save is skipped); a photo run that was closed or replaced drops its late progress and result; "Use in Translate" and a tap on a recent item keep the "Offline translation by Google" label for a phone translation.
- **Lesson — a PC prompt must not overwrite the real `app/google-services.json`.** Screenshot prompts copy the CI mock only when no file exists (`cp -n`), or back up the real file and restore it. A tester-build prompt first checks that the file differs from `ci/google-services-mock.json`.
- No backend deploy: neither round changes `firestore.rules` or the indexes. The history rules already allow the photo saves (language codes and text length are checked).

**Decision — a minor version.** Two new features and a new screen, so 3.2.0, not a patch. The major number stays 3, so onboarding does not show again.

## Later (needs a backend deploy or paid calls)

These items are out of scope for now:

- Report a user or message (Google Play checklist 3.1).
- Study reminders through FCM.
- Quiz challenges between friends.
- Pronunciation scoring.
- Building prompts on the server.
- Re-enabling email sign-up.
- ~~Deploy the updated settings rules that reserve palette and history entitlements for the server.~~ Done 2026-12-04.
