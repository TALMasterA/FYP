# TalknLearn test coverage

Measured on 2026-11-28 HKT. Baseline `13d37d3d4c84590fc56429782d159ec890f92df6`. Branch code revision `429598d3fdf22ab48d3722662345ed6393ec7064`.

## Results

| Check | Baseline | Branch |
|---|---:|---:|
| Android JVM suites | 196 | 196 |
| Android JVM tests | 2,484 | 2,484 |
| Android Kover lines | 82.96% | 82.93% |
| Android Kover instructions | 80.11% | 80.07% |
| Android Kover branches | 45.60% | 45.60% |
| Android Kover methods | 60.72% | 60.72% |
| Android Kover classes | 71.43% | 71.43% |
| Backend Jest suites | 17 | 18 |
| Backend Jest tests | 195 | 214 |
| Backend statements | 94.00% | 94.82% |
| Backend branches | 79.68% | 81.06% |
| Backend functions | 93.40% | 94.73% |
| Backend lines | 94.85% | 95.61% |
| Firestore emulator | No executed suite | 5 passed |

**Current Android count (2026-12-26, review fixes #184).** **234 suites and 2,442 tests**: 2,439 confirmed by CI on #177, plus 2 `SpeechViewModelTest` tests (issues #180, #182) and 1 `PhotoTranslateViewModelTest` test (issue #181). Before that (2026-12-25, photo translation overlay, Round 2): 2,439 tests, counted as `@Test` methods in the source (2,397 + 42). This PR was written in an environment that cannot build Android, so the `testDebugUnitTest` XML report must confirm these numbers on the first local run, and this line must be corrected if it differs. New: `OverlayLayoutTest` (13), `PhotoBlocksTest` (6), `PhotoTranslationPipelineTest` (8), `PhotoTranslateViewModelTest` (8), 3 more `HybridTranslationRepositoryTest` batch tests (one old batch test replaced by four), and 4 new screenshots (`PhotoTranslateScreenshotTest`: `photo_translate_ready_light`, `photo_translate_text_list_dark`, `photo_translate_reading_light`, `photo_translate_pack_missing_dark`), so 78 screenshot tests.

**Previous Android count (2026-12-24, offline translation Round 1 #169 + Wi-Fi queue fix #170).** `testDebugUnitTest` reports **229 suites and 2,397 tests** (2,335 + 62), with 0 failures, 0 errors and 0 skipped, run with `-Proborazzi.test.verify=true`. New: `HybridTranslationRepositoryTest` (19), `LanguagePackRepositoryTest` (12), `ChineseScriptConverterTest` (6, real OpenccJava dictionaries), `OfflineLanguageTest` (4), `OfflineScriptDetectorTest` (4), `FirebaseTranslationNetworkFailureTest` (4), `OfflineLanguagesViewModelTest` (7), and 6 new screenshots (`OfflineLanguagesScreenshotTest`: `offline_languages_light`, `offline_languages_states_dark`, `offline_languages_wifi_wait_light`, `font200_offline_languages`; `TranslateScreenshotTest`: `translate_offline_result_light`, `translate_offline_pack_dark`), so 74 screenshot tests. `settings_light`, `settings_dark` and `font200_settings` were re-recorded for the new Offline languages row.

**Previous Android count (2026-12-14, Review card fix #150).** `testDebugUnitTest` has **221 suites and 2,335 tests** (CI green on the PR head; 2,335 `@Test` methods in 221 files). New: `ReviewViewModelTest` gains `each shown card gets a new shownCount, also the same word after Again`. No screenshot changed.

**Previous Android count (2026-12-11, cleanup follow-up #143).** `testDebugUnitTest` reports **221 suites and 2,334 tests**, with 0 failures, 0 errors and 0 skipped. `PersistentRateLimiterTest` checks the four production scope names stored on devices. CI verifies the 68 screenshot tests with `-Proborazzi.test.verify=true`.

**Previous Android count (2026-12-11, cleanup pass):** `testDebugUnitTest` reports **220 suites and 2,333 tests**, including 68 screenshot tests, now run with `-Proborazzi.test.verify=true` in CI. 470 tests were removed: 457 checked a copy of the logic inside the test (or a fake, or a constant against itself) instead of the app code, and 13 tested the removed OkHttp interceptors. See the roadmap "Cleanup pass". The Kover figures in the table above are from before this pass.

**Previous count (2026-12-09, Learning screen fix #137):** `testDebugUnitTest` reports **244 suites and 2,803 tests**, with 0 failures, 0 errors and 0 skipped, including 68 screenshot tests. New: `LearningViewModelTest` gains `cards appear when another screen loads the shared counts later` and `manual refresh that replaces a running metadata load shows no error`; `WordBankViewModelTest` gains `clusters appear when another screen loads the shared counts later`. No screenshot changed.

**Previous count (2026-12-07, open-issue fixes):** `testDebugUnitTest` reports **244 suites and 2,800 tests**, with 0 failures, 0 errors and 0 skipped, including 68 screenshot tests. New: `LanguageDetectionCacheTest` (4 Robolectric tests, the same contract as `TranslationCacheTest`), and both suites gain a regression test for a `clearAll()` during the first disk load (issue #122). No screenshot changed.

**Previous count (2026-12-06, cost pass):** `testDebugUnitTest` reports **243 suites and 2,795 tests**, with 0 failures, 0 errors and 0 skipped, including 68 screenshot tests. New: in `SharedHistoryDataSourceExtendedLogicTest`, merging new records without a second full history read (and the 6-hour refresh) and dropping deleted records; in `SharedFriendsDataSourceTest`, the retry delays and restarting only the failed listener. No screenshot changed.

**Previous count (2026-12-06, performance pass):** `testDebugUnitTest` reports **243 suites and 2,791 tests**, with 0 failures, 0 errors and 0 skipped, including 68 screenshot tests. New: `TranslationCacheTest` (3 Robolectric tests: a cached entry is readable at once, it reaches disk in the background, and `clearAll` wins over a pending disk write). No screenshot changed.

**Previous Android count (2026-12-04, known-issue fixes):** `testDebugUnitTest` reports **242 suites and 2,788 tests**, with 0 failures, 0 errors and 0 skipped, including 68 screenshot tests. New: 4 screenshots at 200% font (`font200_translate`, `font200_learn_hub`, `font200_settings`, `font200_review_back`); `StatusTextTest` gains 2 tests (a key detail is translated at display time; `withDetail` prefers the key and falls back to the raw text); `SpeechResultTest` gains 1 (an error built from a key has the English message and the key); `ContinuousConversationControllerTest` gains 1 (a rate-limited translation shows the rate-limit status and stops). `ErrorMessageMapperTest` and `ErrorHandlingTest` now test the key-returning mappers through their English text. `settings_light`, `settings_dark` and `settings_guest_light` were re-recorded for the text-size preview line height and the "In use" palette label.

**Previous Android count (2026-12-04):** `testDebugUnitTest` reported **242 suites and 2,780 tests**, including 64 screenshot tests. The history tests now exercise the shared data source and verify that a delayed request from an old account cannot populate the new account's state.

**Current Firestore emulator check (2026-12-04):** 6 passed. The settings tests cover normal preference changes, account isolation, and the server boundary for paid entitlements.

**Latest count (Phase 6 part 4, 2026-12-03):** `LargeFontScreenshotTest` is new (4 screenshots at 200% system font: `font200_onboarding_language`, `font200_onboarding_info`, `font200_login`, `font200_home`). `word_bank_light`, `word_bank_dark` and `word_bank_filtered_light` were re-recorded with 48 dp icon buttons. `testDebugUnitTest` reports **242 suites and 2,782 tests**, with 0 failures, 0 errors and 0 skipped. There are now 64 screenshot baselines.

**Previous count (Phase 6 part 3, 2026-12-03):** `PermissionFlowLogicTest` is new (6 tests: granted skips the explanation, the first visit explains, a single denial still explains, a blocked permission sends to Settings, the notification offer needs Android 13 and a signed-in user, and it is made once and only while Android can still ask). `NativeLanguageNameTest` is new (3 tests: each language named in itself, English, an unknown code falls back to the code). `OnboardingPagesTest` is new (3 tests: 4 pages, the last page, the "Page 1 of 4" label in English and Chinese). `OnboardingScreenshotTest` (`onboarding_language_dark`, `onboarding_info_light`) and `PermissionScreenshotTest` (`permission_mic_light`, `permission_mic_blocked_dark`, `shop_coin_header_light`) are new; `onboarding_light` and `onboarding_dark` were re-recorded with the language page. `testDebugUnitTest` reports **241 suites and 2,778 tests**, with 0 failures, 0 errors and 0 skipped. There are now 60 screenshot baselines.

**Previous count (Phase 6 part 2, 2026-12-03):** `LoginScreenLogicTest` was rewritten: its old tests checked copies of the rules inside the test, so it now has 17 tests of the real rules in `LoginForm.kt` (which field each error belongs to, the Register checks, when an edit clears an error, the mode switch, the rotation saver never keeps passwords) plus the 2 Google client id tests. `LoginScreenRulesTest` was deleted for the same reason. `LoginScreenshotTest` is new (`login_light`, `login_dark`, `login_field_error`, `login_general_error_loading`, `login_register_mismatch`). `testDebugUnitTest` reports **236 suites and 2,761 tests**, with 0 failures, 0 errors and 0 skipped (fewer tests than before because the deleted tests did not test app code). There are now 55 screenshot baselines.

**Previous count (Phase 6 part 1, 2026-12-03):** `SettingsViewModelTest` gains 7 tests (guest settings come from the device store; guest theme and text size are saved there; a signed-in user never touches it; the daily goal is read from learning progress; `updateDailyGoal` saves and shows it; guests and goals below 1 are ignored). `FontScaleSliderTest` is new (2 tests: 6 slider steps between 80% and 150%; the percent label). `SettingsScreenshotTest` is new (`settings_light`, `settings_dark`, `settings_guest_light`), and the Stats screenshots were re-recorded without the goal picker. `testDebugUnitTest` reports **236 suites and 2,770 tests**, with 0 failures, 0 errors and 0 skipped. There are now 50 screenshot baselines.

**Previous count (Phase 5 part 3, 2026-12-03):** `SendToFriendViewModelTest` is new (6 tests: start and cancel, guests and incomplete items ignored, a send shares the trimmed word and names the friend, a failed send shows the error, send with nothing pending does nothing, a second send while one runs is ignored). `TranslateToolsTest` has 1 new test (a History record becomes the item to save or send). `HistoryScreenshotTest` (`history_list_light`, `history_list_dark`) is new, and the Translate result screenshots were re-recorded. `testDebugUnitTest` reports **234 suites and 2,758 tests**, with 0 failures, 0 errors and 0 skipped. There are now 47 screenshot baselines.

**Latest count (Phase 5 part 2, 2026-12-03):** `SharedItemPreviewTest` is new (6 tests: a word preview with languages and notes, missing fields, a sheet excerpt with Markdown removed, other sheet title forms, the language pair, an empty excerpt). `SharedInboxScreenshotTest` (`shared_inbox_light`, `shared_inbox_dark`) and `FriendsScreenshotTest` (`friends_light`, `friends_delete_dark`) are new. `testDebugUnitTest` reports **232 suites and 2,749 tests**, with 0 failures, 0 errors and 0 skipped. There are now 45 screenshot baselines.

**Latest count (Phase 5 part 1, 2026-12-03):** `ChatTimelineTest` is new (7 tests: no rows, a day header before each day, one group per sender within five minutes, a longer gap starts a new group, stable row keys, Today / Yesterday / date labels with the year only when needed, merging keeps one copy with the live copy first). `ChatViewModelTest` gains 2 tests (the text comes back after a failed send; a new live message keeps the older pages already loaded) and its `clearTranslation` test now checks `clearTranslationError` keeps the translation. `ChatScreenshotTest` is new (3 screenshots: `chat_light`, `chat_dark`, `chat_translated_light`). `testDebugUnitTest` reports **229 suites and 2,739 tests**, with 0 failures, 0 errors and 0 skipped. There are now 41 screenshot baselines.

**Phase 4 part 5 count (2026-11-29):** `WordBankFilterTest` is new (11 tests: an empty filter keeps every word, the keyword matches the word, translation or example ignoring case and spaces, a blank keyword hides nothing, level and category ignore case, all parts must match, categories without blanks or case duplicates sorted A to Z, known levels first then others, translated level labels, the first word bank can always be generated, Refresh off with the count still needed, Refresh on with enough records and off while generating). `WordBankScreenshotTest` is new (3 screenshots: `word_bank_light`, `word_bank_dark`, `word_bank_filtered_light`). `testDebugUnitTest` reports **227 suites and 2,727 tests**, with 0 failures, 0 errors and 0 skipped. There are now 38 screenshot baselines.

**Phase 4 part 4 count (2026-11-29):** `LearningStreakTest` is new (10 tests: streak ending today, a streak that ended yesterday still counts, a missed day ends it, no activity, the longest run, one action per translation, last days oldest first, the summary week and calendar, the goal-progress cap, the local day follows the time zone). `FirestoreLearningProgressRepositoryTest` is new (4 tests: no document gives the defaults, goal and days read, bad day keys and counts skipped, a missing or non-positive goal falls back to 10). `StatsLogicTest` is new (7 tests: top languages without the primary language, the top-5 limit, quiz scores oldest first in whole percent, loading until progress arrives, week labels, calendar levels, the shared progress flow for guests and users). `HomeScreenLogicTest` gains 4 tests (no summary while loading, none for guests, saved activity plus today's translations, the local day of a record). `LearningSheetViewModelTest` gains 1 test (each answered quiz question counts; practice rounds do not) and `ReviewViewModelTest` gains 1 (each grade counts once). `AppScreenRoutesExtendedTest` gains 1 Stats route test. `StatsScreenshotTest` is new (3 screenshots: `stats_light`, `stats_dark`, `stats_empty_light`); `home_light` and `home_dark` were re-recorded with the Today card. `testDebugUnitTest` reported **225 suites and 2,713 tests**, with 0 failures, 0 errors and 0 skipped, and 35 screenshot baselines.

**Previous count (Phase 4 part 3, 2026-11-29):** `ReviewSchedulerTest` is new (15 tests: Good gives 1, 6, then interval × ease days; Again resets and lowers ease; the ease floor; Easy and Hard ease; button intervals Hard < Good < Easy; new-card intervals; the 365-day cap; `isDue`; session order (most overdue first, then new); the 10-new, 20-card and 1,500-tracked caps; stale keys ignored; `daysUntilNextDue`). `ReviewDeckTest` is new (7 tests: card sides for word bank words and both custom-word directions, other pairs skipped, blank ids and sides skipped, duplicates removed). `ReviewViewModelTest` is new (13 tests: session start, grade before flip ignored, Good saves and finishes, Again re-queues, caught up with days, due before new, no words, error and retry, not logged in, deleted word bank cards removed, custom cards kept when none loaded, speech in the target language, blank codes). `FirestoreReviewRepositoryTest` is new (5 tests: doc id, round trip, Long numbers, defaults and bad entries, no document). `AppScreenRoutesExtendedTest` gains 1 Review route test. `ReviewScreenshotTest` is new (4 screenshots: `review_front_light`, `review_back_light`, `review_back_dark`, `review_summary_light`); the 3 Learn hub baselines were re-recorded for the "Review words" button. `testDebugUnitTest` reports **221 suites and 2,682 tests**, with 0 failures, 0 errors and 0 skipped. There are now 32 screenshot baselines.

**Older count (Phase 4 part 2, 2026-11-29):** `LearnHubTest` is new (14 tests: Loading while sheet data loads; the first sheet is Ready; zero records needs 5; Generating and WaitingForOther; an unchanged count and fewer than 5 new records need more, with the right number and progress; 5 new records is Ready; a count below the saved count after deleting history shows the true number; Open sheet stays on while generating; `hasEnoughNewRecords` and `recordsNeededFor`). `LearningScreenLogicTest` drops 6 tests that checked a copy of the Generate rule inside the test file (now 12). `LearnHubScreenshotTest` is new (3 screenshots: `learn_hub_light`, `learn_hub_dark`, `learn_hub_idle_light`). `testDebugUnitTest` reports **216 suites and 2,637 tests**, with 0 failures, 0 errors and 0 skipped. There are now 28 screenshot baselines.

**Older count (Phase 4 part 1, 2026-11-29):** `MarkdownTest` is new (10 tests: headings, nested lists, quotes and dividers; paragraphs join until a blank line; table header and separator; code fences and blank text; `#tag` is not a heading; bold and italic; italic inside bold; code and links; unclosed markers stay as typed; `snake_case` and escaped stars). `QuizFeedbackTest` is new (7 tests: answer lookup and lock, unanswered count and first unanswered index, option feedback before and after an answer, the practice round has only missed questions with no answers, no practice round when all are right, score bands). `LearningSheetViewModelTest` gains 5 tests (a locked answer cannot change, a practice round is scored but never saved, no practice round when all are right, `loadQuizIfNeeded` loads once per quiz version, reset ends practice). `BaselineScreenshotTest` gains 3 screenshots (`learning_sheet_light`, `learning_sheet_dark`, `quiz_wrong_answer_light`); the 4 quiz baselines were re-recorded. `testDebugUnitTest` reports **214 suites and 2,626 tests**, with 0 failures, 0 errors and 0 skipped. There are now 25 screenshot baselines.

**Older count (Phase 3 part 3, 2026-11-29):** `FavoritesPhrasebookTest` is new (4 tests: note cleaning and the 200-character cap, language pairs once in list order, the chosen filter falls back to All, filter by pair). `FavoritesViewModelTest` gains 3 `saveNote` tests (cleaned note saved with a message, unchanged or unknown favorite not written, failure keeps the old note and sets an error). `TranslateToolsViewModelTest` gains 3 tests for the "Translate after speaking" switch (on by default, a saved choice loads, only a change is saved). `SpeechViewModelTest` gains 3 tests for `onRecognized` (runs after a result, skipped for blank text or an error, runs after the detected language for auto-detect). `FavoritesScreenshotTest` is new (2 screenshots, light and dark); the 3 Translate baselines were re-recorded for the switch. `testDebugUnitTest` reports **212 suites and 2,601 tests**, with 0 failures, 0 errors and 0 skipped. There are now 22 screenshot baselines.

**Older count (Phase 3 part 2, 2026-11-29):** `TranslateToolsTest` (9 tests: saved-pair rules, known source language, share text), `TranslateLanguageSelectionTest` (7 tests: swap, auto mode, detected language, auto-detect candidates, recent items, restore) and `TranslateToolsViewModelTest` (14 tests: recent list for signed-in users and guests, saved pair load and save, Save to favorites saved / duplicate / full / failure, Add to my words cleaned text / duplicate / too long / failure, guests cannot save, snackbar messages) are new. `QuickTranslateLogicTest` was deleted: its 9 tests only checked local variables. `TranslateScreenshotTest` is new (3 screenshots: a result in light and dark, and the recent list). `testDebugUnitTest` reports **210 suites and 2,586 tests**, with 0 failures, 0 errors and 0 skipped. There are now 20 screenshot baselines.

**Older count (Phase 3 part 1, 2026-11-29):** `HomeScreenLogicTest` was rewritten: its 8 old tests only checked local variables, and the 10 new ones test the Home rules (newest 3 records, records without text skipped, guests see no history, display-name fallback, one-line previews). `HomeScreenshotTest` is new (3 screenshots: Home signed in, light and dark, and as a guest). `testDebugUnitTest` reports **207 suites and 2,562 tests**, with 0 failures, 0 errors and 0 skipped. There are now 17 screenshot baselines.

**Older count (Phase 2d, 2026-11-29):** `NavigationShellTest` is new (6 tests: tab roots, guest locks, tab-switch rule, badge text, locked tap, normal tap), `OnboardingLogicTest` gains 4 tests for the major-version rule, and `NavigationShellScreenshotTest` adds 2 screenshots (the bottom bar, signed in and guest, light and dark). `StartupScreenLogicTest` and the `startup_light` screenshot were deleted with `StartupScreen`. `testDebugUnitTest` reports **206 suites and 2,557 tests**, with 0 failures, 0 errors and 0 skipped. There are now 14 screenshot baselines.

**Older count (Phase 2c part 2, 2026-11-29):** `ComponentKitTest` gains 2 tests (`SettingsRow` is one switch node that toggles; `ListRow` runs its action and `SectionHeader` is a heading) and `ComponentKitScreenshotTest` gains 2 screenshots (a settings-style list in light and dark mode). `testDebugUnitTest` reports **205 suites and 2,547 tests**, with 0 failures, 0 errors and 0 skipped. There are now 13 screenshot baselines.

**Older count (Phase 2c part 1, 2026-11-29):** after adding `ComponentKitTest` (2 tests: `ChoiceCard` is a radio button with a selected state; `AppSnackbarEffect` clears its message only after the snackbar closes) and `ComponentKitScreenshotTest` (4 screenshots: tab-root and detail scaffolds in light and dark mode), `testDebugUnitTest` reports **205 suites and 2,543 tests**, with 0 failures, 0 errors and 0 skipped. There are now 11 screenshot baselines; the 2 Quiz taking baselines were re-recorded for `ChoiceCard`. The Kover numbers above were not re-measured.

**Phase 2b count (2026-11-29):** after adding `SeedColorSchemeTest` (8 tests: contrast of 23 text pairs and the extended roles for all 11 palettes in light and dark mode, outline visibility, brand seed, soft containers, distinct schemes, dark surfaces, seed parsing), `testDebugUnitTest` reports **203 suites and 2,537 tests**, with 0 failures, 0 errors and 0 skipped. The 7 screenshot baselines were re-recorded for the new theme. The Kover numbers above were not re-measured.

**Phase 1 part 5 count (2026-11-28):** after adding `CustomWordValidationTest` (8 tests), `testDebugUnitTest` reports **202 suites and 2,529 tests**, with 0 failures, 0 errors and 0 skipped. Learning, learning sheet, Word bank, custom words and Favorites ViewModel tests now compare `StatusText` keys or resolve messages with `StatusText?.english()`. The old `fromException` tests in `ErrorMessagesTest` now call `statusFromException(e).english()` with the same expected text. The Kover numbers above were not re-measured.

**Phase 1 part 4 count:** after adding `ErrorMessageMapperKeyTest` (3 tests) and 3 Feedback tests (too short, too long, unknown error fallback), `testDebugUnitTest` reports **201 suites and 2,521 tests**, with 0 failures, 0 errors and 0 skipped. Settings, Shop, Profile, Login and Feedback ViewModel tests now compare keys or resolve messages with `StatusText?.english()`. The Kover numbers above were not re-measured.

**Phase 1 part 3 count:** after adding 7 `statusFromException` / `StatusText.raw` tests to `ErrorMessagesTest`, `testDebugUnitTest` reports **200 suites and 2,515 tests**, with 0 failures, 0 errors and 0 skipped. Social ViewModel tests now resolve messages with the `StatusText?.english()` helper (`model/ui/StatusTextEnglish.kt` in the test sources) or compare keys. The Kover numbers above were not re-measured.

**Phase 1 part 2 count:** after adding `StatusTextTest` (4 tests), **200 suites and 2,508 tests**.

**Phase 1 part 1 count:** after adding `PromptRecordSelectorTest` (7 tests) and `DeviceLocaleMatcherTest` (6 tests), `testDebugUnitTest` reports **199 suites and 2,504 tests**, with 0 failures, 0 errors and 0 skipped. There are now 201 JVM test files. The Kover numbers above were not re-measured. (Phase 0 count: 197 suites, 2,491 tests, after adding the 7 Roborazzi screenshot tests.)

The six additional Android measured lines came from request ID handling. Covered lines stayed at 13,643 and covered branches at 1,393. Detekt, the mock-config debug APK build and macrobenchmark assembly passed on both revisions. The app has 269 tracked production Kotlin files and 197 JVM test files, including the shared `FakePersistentRateLimiter.kt` test double.

## Reproduce

In a clean checkout with JDK 17, SDK Platform 36 and the checked-in Gradle wrapper, run from the repository root:

```powershell
Copy-Item ci/google-services-mock.json app/google-services.json
.\gradlew.bat testDebugUnitTest :app:koverXmlReportDebug :app:koverHtmlReportDebug :app:koverVerifyDebug :app:detekt assembleDebug :macrobenchmark:assemble
```

Under `fyp-backend/functions` with Node 24:

```text
npm ci
npm run lint
npm run build
npm run test:coverage -- --runInBand
```

With the same backend build, JDK 21 and Firebase CLI 15.36.0, run from `fyp-backend`:

```text
firebase emulators:exec --only firestore --project demo-talknlearn "npm --prefix functions run test:emulator"
```

JUnit XML is in `app/build/test-results/testDebugUnitTest`. Kover emits `app/build/reports/kover/reportDebug.xml` and `htmlDebug/index.html`. Jest emits `fyp-backend/functions/coverage/coverage-summary.json` and LCOV. The Android line floor remains 35%. CI uploads Kover and treats that step as non-blocking. The backend CI run requires 90% statements, 78% branches, 90% functions and 90% lines, plus a separate passing Firestore emulator step.

## Coverage boundaries

JVM tests do not exercise emulator hardware, signed Google Sign-In, Play Integrity or live providers. The Firestore emulator exercises owner access, denied cross-user access, invalid settings, denied access to server quota state and concurrent quota transactions using synthetic data. Provider dispatch tests use mocked responses. The Android instrumented login smoke source and macrobenchmark compilation are distinct from JVM and Firestore tests.

Kover excludes selected Hilt/Dagger/KSP classes, localization tables, DI modules, `BuildConfig`, resources, and functions or classes matched by the Compose, Hilt module and singleton annotations. Some generated Hilt Java files still appear in the XML. `CloudGenAiClient` is annotated with `Singleton` and therefore outside the measured report. Android device execution is needed for the direct Azure Speech SDK, Android permissions and audible output.

## Android emulator smoke

On a dedicated API 30 x86_64 emulator, the mock-config APK cold-launched and all four `LoginScreenSmokeTest` cases passed. They exercise email and password display, typing, the enabled login button, and scrolling to the confirmation field after switching form modes. Google Sign-In, real translation, audio, learning generation, and a second account require an authorized live installation. No macrobenchmark measurements were taken.

The checked-in mock key is sufficient to build. Firebase Performance validates key format at runtime, so the local emulator run used a syntactically valid dummy value in the ignored config. Use the following only in a clean test checkout and on a dedicated offline emulator:

```powershell
$config = Get-Content ci/google-services-mock.json -Raw | ConvertFrom-Json
foreach ($client in $config.client) {
    foreach ($entry in $client.api_key) {
        $entry.current_key = 'AIza' + ('0' * 35)
    }
}
$config | ConvertTo-Json -Depth 20 | Set-Content -Encoding utf8 app/google-services.json
.\gradlew.bat :app:assembleDebug :app:assembleDebugAndroidTest
```

Install the x86_64 debug APK and instrumentation APK on that emulator. Target its serial explicitly:

```text
adb -s <emulator-serial> shell am instrument -w -r -e class com.translator.TalknLearn.screens.login.LoginScreenSmokeTest com.translator.TalknLearn.test/com.translator.TalknLearn.HiltTestRunner
```

**Firebase Admin 14 check (2026-12-04):** 18 Jest suites and 213 tests passed. Backend coverage was 94.83% statements, 81.06% branches, 94.73% functions and 95.62% lines.

## Backend files with partial coverage

No production backend file has zero lines. Each Jest run reports the exact uncovered lines and branches in LCOV.

| Production file | Lines | Branches |
|---|---:|---:|
| `accountDeletion.ts` | 91.17% | 53.33% |
| `coins.ts` | 98.29% | 82.05% |
| `health.ts` | 100% | 83.33% |
| `helpers.ts` | 87.69% | 78.64% |
| `learning.ts` | 99.00% | 83.23% |
| `maintenance.ts` | 100% | 82.75% |
| `notifications.ts` | 92.96% | 74.28% |
| `providerAllowance.ts` | 100% | 94.36% |
| `translation.ts` | 96.15% | 84.55% |

The new tests target exhausted or missing allowances, malformed inputs, duplicate retries, provider failures, UTC month rollover, cross-account contention, bounded notification reads and nested account-deletion cleanup. Remaining branch gaps include account-deletion failure paths, notification outcomes and provider error variants.

## Android files with zero or partial measured lines

Both revisions have 240 source-file entries with line counters, including generated Java. Both have 80 entries at zero and 54 at partial coverage. The following lists cover tracked Kotlin files present in the branch XML.


**Zero.** `AiModelAttribution.kt`, `AppLanguageState.kt`, `AppNavigation.kt`, `AzureSpeechProvider.kt`, `AzureSpeechRepository.kt`, `ChatScreen.kt`, `CustomWordBankView.kt`, `Dimens.kt`, `FirestoreBlockHelper.kt`, `FirestoreFriendListHelper.kt`, `FirestoreFriendRequestHelper.kt`, `FirestoreProfileHelper.kt`, `FirestoreQuizRepository.kt`, `FriendsChatGraph.kt`, `FYPApplication.kt`, `HapticFeedback.kt`, `HistoryRepository.kt`, `ImageCaptureComponents.kt`, `LearningContentRepositoryImpl.kt`, `LearningWordBankGraph.kt`, `LoadingSkeletons.kt`, `LocalAppLanguage.kt`, `MainActivity.kt`, `MainFeatureGraph.kt`, `MyProfileScreen.kt`, `NavigationHelpers.kt`, `SettingsProfileGraph.kt`, `SharedInboxScreen.kt`, `StartupAuthGraph.kt`, `Type.kt`, `UiLanguageCacheStore.kt`, `UiLanguageStateController.kt`, `WordBankDetailView.kt`, `WordBankGenerationRepository.kt`.

**Partial.** `AppViewModel.kt`, `AuditLogger.kt`, `AzureLanguageConfig.kt`, `BlockUserDelegate.kt`, `ChatRepository.kt`, `ChatViewModel.kt`, `CloudSpeechTokenClient.kt`, `CloudTranslatorClient.kt`, `CommonUi.kt`, `ContinuousConversationController.kt`, `CustomWordsViewModel.kt`, `ErrorMessageMapper.kt`, `FavoritesViewModel.kt`, `FcmNotificationService.kt`, `FeedbackViewModel.kt`, `FirebaseTranslationRepository.kt`, `FirestoreLearningSheetsRepository.kt`, `FirestoreUserSettingsRepository.kt`, `FontSizeUtils.kt`, `FriendListDelegate.kt`, `FriendRequestDelegate.kt`, `FriendSearchDelegate.kt`, `FriendsRepository.kt`, `FriendsViewModel.kt`, `HistoryViewModel.kt`, `LanguageDetectionCache.kt`, `LearningSheetsRepository.kt`, `LearningSheetViewModel.kt`, `LearningViewModel.kt`, `Logger.kt`, `LoginScreen.kt`, `NetworkRetry.kt`, `OnboardingScreen.kt`, `ParseAndStoreQuizUseCase.kt`, `PerformanceTracer.kt`, `ProfileViewModel.kt`, `Quiz.kt`, `QuizGenerationRepositoryImpl.kt`, `QuizParser.kt`, `QuizRepository.kt`, `SecurityUtils.kt`, `SettingsViewModel.kt`, `SharedInboxViewModel.kt`, `ShopViewModel.kt`, `SpeechRepository.kt`, `SpeechViewModel.kt`, `TranslationCache.kt`, `UserSettings.kt`, `ValueTypes.kt`, `WordBankCacheDataStore.kt`, `WordBankGenerationDelegate.kt`, `WordBankShareDelegate.kt`, `WordBankSpeechDelegate.kt`, `WordBankViewModel.kt`.
