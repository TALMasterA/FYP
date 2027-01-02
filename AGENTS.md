# AGENTS.md — rules for AI coding agents

This is the **single source of rules** for any AI agent (Claude Code, Copilot,
Codex, Cursor, and others) and for human contributors. `CLAUDE.md` and
`.github/copilot-instructions.md` only point here. Change rules in this file only.

## 1. What this project is

**TalknLearn** is an Android app for translation and language learning, built as
a final-year project (FYP). The FYP is already graded. The current work is
portfolio polish: a UI/UX redesign plus client-only learning features. Phase 6 merged in #107. See
[`docs/ROADMAP.md`](docs/ROADMAP.md) for the plan and the status of each phase.

- **Current status** (done, in progress, next, known problems): the "Current status" section of [`README.md`](README.md#current-status). Keep it current in every PR. Readers see this text after the PR merges, so once the PR is open and has a number, write its own entry as merged (`Done (#N)` in the ROADMAP table, "merged in #N" in README), not "in review". "In review" text goes stale on merge and has needed a follow-up issue every time (#120, #124, #126).
- **Decisions:** the ADRs in §9 and the "Decisions" parts of `docs/ROADMAP.md`. Also listed in the README "Decisions" section.

- **Android app:** `app/`, package `com.translator.TalknLearn`.
- **Backend:** `fyp-backend/`, holding Firebase Cloud Functions (TypeScript) and the Firestore rules.
- **Startup benchmark:** `macrobenchmark/`.

## 2. Tech stack (do not change without an ADR)

| Area | Choice |
| --- | --- |
| Language | Kotlin 2.0, JVM target 11, JDK 17+ |
| UI | Jetpack Compose with Material 3 (Compose BOM `2024.09.00`) and Navigation Compose |
| Theme colours | Every colour role is built from the palette seed with MaterialKolor `material-color-utilities` 2.0.0 ([ADR 0007](docs/adr/0007-materialkolor-seed-color-scheme.md)) |
| Architecture | MVVM + Clean Architecture: UI → ViewModel → UseCase → Repository |
| Dependency injection | Hilt |
| Async | Coroutines + Flow |
| Data | Firestore only (no Room). DataStore is only for non-authoritative local state ([ADR 0003](docs/adr/0003-firestore-only-data-layer.md)) |
| Backend | Firebase Auth, Firestore, Cloud Functions v2 behind App Check, FCM |
| Speech and translation | Azure Speech SDK and Azure Translator, through tokens issued by callables |
| Offline translation | Google ML Kit on-device Translation when offline or when Azure cannot be reached, and OpenccJava for Chinese scripts ([ADR 0009](docs/adr/0009-on-device-translation-offline-fallback.md)) |
| AI generation | Server-side only; the key never reaches the app ([ADR 0004](docs/adr/0004-azure-openai-for-generation.md)) |
| UI strings | Hardcoded Kotlin maps for 17 languages, not `strings.xml` ([ADR 0005](docs/adr/0005-hardcoded-ui-translations.md)) |
| Tests | JUnit 4, mockito-kotlin, kotlinx-coroutines-test, hand-written fakes, and Roborazzi screenshots ([ADR 0006](docs/adr/0006-roborazzi-screenshot-tests.md)) |
| Static analysis | Detekt with ktlint formatting and a baseline (`app/detekt-baseline.xml`) |

Versions live in `gradle/libs.versions.toml`. Do not bump the Compose BOM,
Kotlin or AGP unless the user asks for it. Check both the required compile SDK
and Kotlin metadata when reviewing an Android update. Dependabot PRs #94, #95, #97, #99, #100,
#130–#135, #152–#157, #172, #174, #175, #187, #195 and #197 include releases that require Android API 37, AGP 9, Gradle 9, or a newer Kotlin compiler.
Kotlin 2.0 reads library metadata only up to 2.1. `.github/dependabot.yml` ignores those versions;
change its `ignore` rules only together with the ADR that moves the stack.
The backend keeps the current ESLint configuration and TypeScript 5. Use Firebase Admin's modular imports. Jest runs with Node VM modules to load the SDK’s ESM dependencies. The npm overrides keep the test-tool and Firestore client dependencies on patched gRPC, glob and minimatch releases.

## 3. Folder layout

The paths below are inside `app/src/main/java/com/translator/TalknLearn/`.

| Folder | What lives there |
| --- | --- |
| `navigation/` | The Compose nav graph (`AppNavigation.kt`) and its feature sub-graphs |
| `appstate/` | App-wide state: auth, badges, offline, UI language |
| `screens/<feature>/` | One folder per feature, holding its Screen composables and ViewModels |
| `domain/` | Use cases and pure business rules, unit-tested with no Android dependencies |
| `data/` | Repositories, Cloud Function clients, caches and Firestore wrappers |
| `core/` | Shared utilities. `core/ui/CommonUi.kt` holds `StandardScreenScaffold` (top bar, insets; large collapsing title on tab roots), `StandardScreenBody` and `ConfirmationDialog` |
| `ui/theme/` | Theme (`FYPTheme`), palettes, the seed colour scheme (`SeedColorScheme.kt`, `ExtendedColors.kt`), `Shape.kt`, typography and `Dimens.kt` (spacing, corner, size and motion tokens) |
| `model/ui/strings/` | `UiTextKey` (in `UiTextCore.kt`), the English base texts and `translations/` (16 locale maps) |

Other locations:

- Unit tests mirror the main package under `app/src/test/java/...`.
- Screenshot tests are under `app/src/test/java/.../screenshots/`, and their images go in `app/src/test/screenshots/`.
- The app icon source (a Python generator, SVG previews and the 512 px store icon) is in `design/icon/`.

## 4. Code style

- **Follow the existing structure and patterns.** Do not restructure folders or replace libraries unless the user asks.
- **Layering:** UI never calls repositories or Firebase directly. ViewModels expose `StateFlow` UI state, and screens collect it with `collectAsStateWithLifecycle()`.
- **Firestore writes:** use `update()` with dot-notation for nested fields ([ARCHITECTURE_NOTES §2](docs/ARCHITECTURE_NOTES.md)).
- **Screens:** build them with `StandardScreenScaffold` and the tokens in `ui/theme/Dimens.kt` (`AppSpacing`, `AppCorners`, `AppSizes`, `AppMotion`) and `MaterialTheme.shapes`. Do not hardcode colors; use `MaterialTheme.colorScheme`, or `MaterialTheme.extendedColors` for the brand hero card and success (right answer) colours. The one exception is a third-party brand mark that must keep its own colours (`res/drawable/ic_google_logo.xml`, Google's branding rules).
- **Component kit (`ui/components/`):** use the shared pieces before writing your own.
  - **Messages after an action** (shared, saved, failed) go to the one app-wide snackbar host: `AppSnackbarEffect(message, isError) { clear() }`, or `LocalAppSnackbarHostState.current.showAppSnackbar(...)`. Never place a `Snackbar` or a `SnackbarHost` inside a screen. Clear the ViewModel message in the callback, after the snackbar closes.
  - **Tab roots** (Home, Translate, Learn, Friends, Settings) pass `hasBottomNav = true` to `StandardScreenScaffold`. They get a large title that collapses on scroll and no back arrow.
  - **A whole screen failed to load:** `ErrorStateView` with Retry. **Loaded but empty:** `EmptyStateView`.
  - **Single choice** (quiz options, theme mode): `ChoiceCard` inside a `Modifier.selectableGroup()` parent.
  - **Lists of settings or links** (`ListRows.kt`): a `SectionHeader` (a TalkBack heading) above a `ListGroup` that holds `ListRow`s (open a screen or run an action; chevron) and `SettingsRow`s (on/off switch; the whole row toggles). Do not build label + `Switch` rows by hand.
  - **Accessibility:** touch targets are at least `AppSizes.minTouchTarget` (48 dp); never shrink an `IconButton` with `Modifier.size(...)` (size the `Icon` instead). A tappable card or row says what it is: `Card(onClick)` / `Surface(onClick)` for a button, `toggleable(role = Role.Checkbox)` with `Checkbox(onCheckedChange = null)` for a checkable row, `selectable(role = Role.RadioButton)` inside `selectableGroup()` for one choice, and `onClickLabel` when the action is not obvious ("Expand"). Never show a state by colour alone; add an icon, a word or a role. Layouts must survive 200% font: wrap or stack instead of cutting words. For side-by-side buttons or cards use `StackOnLargeFont` (a `Row` that becomes a `Column` from a font scale of 1.3), or branch on `isLargeFontScale()` (`ui/components/LargeFontLayout.kt`). Add a 200% screenshot with the `LargeFont` helper (`screenshots/ScreenshotSupport.kt`) for a new screen.
- **Runtime permissions** (`core/permissions/PermissionFlow.kt`): explain first, then ask. Use `rememberPermissionFlow(permission)` and show `PermissionExplainCard` (in a screen) or `PermissionExplainDialog`; the Android dialog opens only from its button. When `step` is `OpenSettings`, the button calls `openAppSettings`. Never call `launchPermissionRequest` or a permission launcher straight from a `LaunchedEffect`. Do not block a whole screen on a permission when part of it works without one: gate only the action (for the mic, `rememberMicrophonePermissionGate(onGranted)` in `core/permissions/PermissionUi.kt`).
- **Navigation shell (`navigation/`):** screen transitions come from `NavTransitions.kt` (fade through between tabs, a short slide into a screen and back); do not set per-route transitions. The tabs and the guest rule live in `BottomNavItem.kt`: tabs that require an account are disabled while auth is loading. Guests can tap the locked tabs to get a sign-in prompt. There is no in-app splash: the OS splash stays up until `AppNavigation` knows whether to start on Home or Onboarding. Onboarding shows again only on a major version change (ARCHITECTURE_NOTES §22).
- **Home dashboard (`screens/home/`):** `HomeViewModel` only combines flows the app already has (auth state, `SharedHistoryDataSource`). Do not add Firestore reads or listeners for Home; new dashboard data must come from a shared source that another screen already loads. Get the username from the activity-wide `AppViewModel` (passed in), never with `hiltViewModel<AppViewModel>()` inside a nav destination, which creates a second instance.
- **Colour pairs:** put text on a colour with its matching "on" role (`onPrimaryContainer` on `primaryContainer`, `onSurfaceVariant` on `surfaceContainer*`). Do not tint a container with `.copy(alpha = …)` behind text; use a `surfaceContainer*` role instead. `SeedColorSchemeTest` guards the pairs.
- **User-facing text:** always use `t(UiTextKey.X)`. No English literals in UI or ViewModels, and that includes `contentDescription`. ViewModels have no translator: emit a `UiTextKey` (for example an `errorKey` field) or a `StatusText(key, args)` (`model/ui/StatusText.kt`) when the text contains data, and let the screen resolve it. Args hold data only, never English UI text. Map exceptions with `ErrorMessages.statusFromException(e, fallbackKey)`; use `StatusText.raw(text)` only to pass through text from the data layer. Repositories return keyed errors, never English text for the user: `SpeechResult.Error(UiTextKey)`, `OcrResult.Error(UiTextKey)`, or `Result.failure(LocalizedException(key))`; the `ErrorMessageMapper.*Key` functions turn service errors into keys. Show them with `error.status(templateKey)` or `StatusText.withDetail(...)`, which put the key in `keyArgs` so it is translated at display time. Check an error's kind by its key, never by its text.
- **Formatting:** Detekt and ktlint. New code must not add Detekt issues; the baseline only covers old code. Keep imports sorted (lexicographic, with `java`, `javax` and `kotlin` last). `@Composable` functions use PascalCase names; Detekt allows this (`FunctionNaming.ignoreAnnotated` in `config/detekt/detekt.yml`).
- **Previews are allowed.** Write them as `private @Preview` functions wrapped in `FYPTheme(dynamicColor = false) { }`. They are the one exception to the "no unwired code" rule in §7.
- **Screenshot tests:** screens must render from plain parameters, as stateless composables, so they can be screenshot-tested. Test helpers (`ScreenshotTheme`, `SampleData`) are in `screenshots/ScreenshotSupport.kt` in the test sources.

## 5. Branches and pull requests

- **Never push to `main` and never merge.** Only the user merges.
- Work on a feature branch. Each piece of work gets one **draft** PR. For the redesign (`docs/ROADMAP.md`), that is one PR per phase: push each part of the phase as a new commit to the same PR, without waiting for a merge between parts.
- Fill in the `.github/PULL_REQUEST_TEMPLATE.md` headings, including the test counts and, for UI changes, screenshots.
- Update the docs (README, `docs/`, this file) **in the same PR** as the code change.
- Never commit secrets or gitignored config: `app/google-services.json`, `local.properties`, `firebase-sa.json`, `.env`.

### Saving GitHub Actions minutes

The owner's rule (16 Dec 2026). The owner's account is close to its monthly Actions minutes, and every push, pull request and merge starts a run, so every agent follows these:

- Batch the work: one pull request per round, not many small ones.
- Run the tests and the build locally first, then push once, not after every small fix.
- Open pull requests as drafts while you work, and mark them ready only when they are done.
- Put `[skip ci]` in the message of a commit that only changes docs (README, AGENTS.md, docs/), and only when the whole pull request is docs-only. GitHub skips every workflow when the newest commit's message has it anywhere, the body included, so on a pull request with code the checks do not run. A squash merge also copies every commit's message into the merge commit, so the run on `main` (the deploy) is skipped too: when you squash a pull request that has code, write the merge commit's message yourself, without the marker.
- Merge a batch, then deploy once.
- Take Dependabot changes in grouped, monthly batches, not one pull request per package.
- Do not re-run a failed or flaky job blindly: find the cause and fix the flaky test.
- Android emulator tests are the most expensive job: run them only before a release or by hand.

## 6. Checks to run before you say "done"

```bash
cp -n ci/google-services-mock.json app/google-services.json   # once, in a clean checkout
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
./gradlew :app:detekt
./gradlew :app:verifyRoborazziDebug        # screenshot checks; use recordRoborazziDebug after an intended UI change
```

The checks need `ANDROID_HOME` set, or `sdk.dir` in `local.properties`, pointing
to an SDK that has platform 36. On Windows, run `gradlew.bat` instead.

If you changed the backend:

```bash
cd fyp-backend/functions && npm ci && npm run lint && npm run build && npm run test:coverage -- --runInBand
```

## 7. End-of-task checklist (mandatory for every change to the repo)

1. **Folder map.** If you add, remove or move a folder in the table in §3, update the table. There is no file-by-file map: it went out of date with every PR, and `git ls-files` gives the real list.
2. **Docs audit.** Run the **docs-accuracy-audit** skill (`.github/skills/docs-accuracy-audit/SKILL.md`). At minimum check:
   - The test counts in `docs/TEST_COVERAGE.md` and `README.md` match the `testDebugUnitTest` XML output exactly.
   - The security constants (for example the minimum password length in `SecurityUtils.kt`) match all 17 UI string files.
   - The callable names in `docs/CLOUD_FUNCTIONS_API.md` match the exports in `fyp-backend/functions/src/index.ts`.
   - The symbols named in `docs/ARCHITECTURE_NOTES.md` still exist.
   - Every file path named in the docs exists.
   - Numbers written in code comments match the constants they describe.
3. **UI text.** Every new or changed `UiTextKey` is in English **and** all 16 locale maps. Use the **ui-text-localization** skill and run `UiTextCompletenessTest`.
4. **Quality gates.** Run the checks in §6 and report the results honestly. If something failed or you skipped it, say so.
5. **Summary.** Put the docs-accuracy-audit table (PASS / FAIL / N/A for each check) in your final summary and in the PR.

**No dead code, and the docs stay truthful:**
- Every new file, function or class must be called from at least one production code path. `@Preview` functions and test-only code are the exceptions. Check usages with grep before you finish.
- The FYP is graded (the owner, 2026-12-11), so the coursework report no longer limits what can be removed. Unused code can go.
- Never document a feature that does not actually work.

## 8. Things not to change (invariants)

These rules are explained in full in [`docs/ARCHITECTURE_NOTES.md`](docs/ARCHITECTURE_NOTES.md). Breaking one costs money, opens a cheat, or loses data.

**Account sync (signed-in data is shared across devices)**
- **Fetch the newest server state before the user can play or edit.** Account data lives in Firestore, and the app keeps a 50 MB on-device cache (`provideFirestore()` in `data/di/DaggerModule.kt`), so a read can return an old copy from another session. For a one-shot read that a screen edits or plays from, use `get(Source.SERVER)` and fall back to the cache only when that fails (offline), as `FirestoreUserSettingsRepository.fetchUserSettings` and `FirestoreLearningSheetsRepository` do. Keep edit controls off while the UI state is loading (for example `SettingsUiState.isLoading`).
- A snapshot listener can send the cached copy first. Do not delete or prune data from such a copy: check `metadata.isFromCache` and `hasPendingWrites()` first, as `FirestoreCustomWordsRepository.readCustomWordsSnapshot` does before review cards are pruned.
- Write only the fields that changed (`update()` with dot-notation, or a merge-set), so an older copy on one device does not overwrite newer fields from another.
- Coins, palettes and limits always come from the server, never from DataStore (see §44 below).

**Strings and language**
- **UiText alignment (§1):** `UiTextKey` ordinals map 1-to-1 onto `BaseUiTexts`. Add new keys only at the end of their group, keep the order, and never reorder existing keys.
- **Learning language (§24.2):** learning, word bank and quiz content is keyed by the account's **primary language**, not by the app's UI language.

**Firestore cost**
- **History limit (§7):** keep the display listener capped and new history reads bounded per query. Learning activity uses the shared history source. AI prompts query the target language before limiting records.
- **Shared listeners (§6, `SharedHistoryDataSource`):** keep one shared listener. Do not add per-screen listeners on history or friends.
- **Shared language counts (§47):** collect `SharedHistoryDataSource.languageCounts`; never read `.value` once after your own refresh (only the newest request publishes, so the read can be empty). In a `catch (e: Exception)` around a suspend call, rethrow `CancellationException` first.

**Coins and anti-cheat**
- **Coins (§5, §28):** coins are awarded only by the server. The client's eligibility logic must match the server's.
- **Purchased settings:** only the server modifies history expansion and palette entitlements. Clients can select a palette already available to the account.
- **Favorites limit (§37):** the server counts the favorites limit. Do not move that check to the client only.

**Account deletion (§4)**
- If you add a new per-user subcollection, you must also add it to `USER_SUBCOLLECTIONS` in `fyp-backend/functions/src/accountDeletion.ts` and to `AccountDeletionGuardTest`, and that needs a backend deploy.
- Prefer storing new client-only data in `users/{uid}/user_stats/*`, which is already deleted with the account and is writable by its owner.

**Learning loop (§41–44)**
- **Review and progress data (§41):** reviews live in `user_stats/reviews_{primary}__{target}` and the streak and goal in `user_stats/learning_progress`. Write them with merge-sets only; never use them to grant coins.
- **SM-2 (§42):** only `ReviewScheduler` computes intervals. Keep its limits (365-day interval, 20-card session, 1,500 cards per pair).
- **Streak (§43):** translations are counted from history, never written to `learning_progress`; days are local epoch days.
- **DataStore (§44):** only local, non-authoritative state (UI language, a guest's theme and text size, Translate choices, caches). Never coins, palettes or limits.

**Offline translation (§48)**
- `HybridTranslationRepository` is the bound `TranslationRepository`. Online it uses Azure and falls back to the phone only on network or busy errors; offline it never calls Azure. Never write phone (ML Kit) results to `TranslationCache`.

**Photo translation (§49)**
- OCR and drawing use the same upright bitmap from `PhotoLoader`. A photo is translated with one `translateBatch` call, never one call per block. A block goes to history only when the user taps "Save to history".
- Language pack state is per phone and read from ML Kit; do not store it in Firestore or DataStore. English is never offered for deletion (every pair needs it).

**Performance (§45)**
- Do not make a caller wait for a disk write: `TranslationCache` and `LanguageDetectionCache` update memory and write to disk in the background; `clearAll()` must stay serialised with that write (logout privacy).
- Keep Keystore reads (`SecureStorage`), JSON of large blobs and `toObjects()` on big snapshots off the main thread.

**Cost (§46)**
- Never re-read a whole collection on every snapshot or change. `SharedHistoryDataSource` reads the full history at most once per `FULL_ACTIVITY_REFRESH_MS` and merges listener snapshots in between.
- A listener that fails must retry with backoff (see `SharedFriendsDataSource.listenWithBackoff`), never on a short fixed timer, and must restart only itself.
- Every public (`onPublicRequest`) function sets a low `maxInstances`.

**App icon**
- The launcher icon, themed icon, splash logo and notification icon are generated by `design/icon/generate_icon.py`. Do not edit `ic_launcher_*.xml`, `ic_splash_logo.xml` or `ic_stat_notification.xml` by hand; change the script and run it again (see `design/icon/README.md`).
- Notifications use `R.drawable.ic_stat_notification` as the small icon, never the launcher icon (Android shows a small icon as a white silhouette, so a full-colour icon becomes a white square).

**Backend**
- **App Check:** create callables through `functionWrappers.ts`, never with a raw `onCall` or `onRequest`.
- **Provider spending (§1.3.2, `docs/DEMO_SPENDING.md`):** do not remove the monthly allowance, the rate limits or the request-ID checks.
- **No new paid calls:** do not add new paid AI or Azure calls without the user's approval. New features should reuse the data the app already stores.

## 9. Decision log

Large decisions are recorded as ADRs in [`docs/adr/`](docs/adr/README.md). Read
them before you change a related area. If you need to change a decision, write
a new ADR that supersedes the old one; do not edit an accepted ADR.

| ADR | Decision |
| --- | --- |
| 0001 | Jetpack Compose for all UI |
| 0002 | Hilt for dependency injection |
| 0003 | Firestore is the only data layer (no Room) |
| 0004 | AI generation stays on the server (Azure OpenAI-compatible gateway) |
| 0005 | UI translations are hardcoded Kotlin maps |
| 0006 | Roborazzi JVM screenshot tests, plus private `@Preview`s |
| 0007 | Theme colours built from each palette seed with MaterialKolor; extra brand and success roles |
| 0008 | Spaced-repetition review state is client-only: SM-2 on the device, one `user_stats/reviews_{pair}` doc per pair |
| 0009 | Offline translation on the phone with ML Kit (Azure stays first when online); OpenccJava converts Chinese scripts |

Smaller decisions and the phase plan are in [`docs/ROADMAP.md`](docs/ROADMAP.md).

## 10. Repo skills

Step-by-step guides for common jobs are in `.github/skills/`:

| Skill | Use it for |
| --- | --- |
| `android-quality-gates-and-docs` | Running the Android checks and updating the docs |
| `backend-quality-gates-and-build` | Running the backend checks and build |
| `backend-test-gap-audit` | Finding gaps in backend tests |
| `comprehensive-quality-workflow` | A full fix-test-document pass |
| `create-reusable-skill` | Writing a new skill |
| `dead-code-prevention` | Checking that new code is wired in |
| `docs-accuracy-audit` | The mandatory final docs check |
| `ui-text-localization` | Adding UI text in all 17 languages |
