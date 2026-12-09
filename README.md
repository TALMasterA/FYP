# FYP - Translation & Learning App

An Android-based translation and language learning application with AI-powered features.

Develop in Android Studio, Android ONLY.

Poster Showcase: [Click here](https://fyp.comp.hkbu.edu.hk/poster/2025/poster.php?id=935)

**For AI agents and contributors:** read [AGENTS.md](AGENTS.md) first. It holds the rules, the checks to run and the invariants.

**Quick start**
- **Install:** JDK 17, Android SDK Platform 36, Node 24. Copy `ci/google-services-mock.json` to `app/google-services.json`. Full steps: [installation guide](INSTALLATION_GUIDE.md).
- **Run:** open the root folder in Android Studio and run the `app` module on an emulator or device (API 26+). Live sign-in and data need the operator's Firebase config and an App Check debug token (see [Development Setup](#-development-setup)).
- **Test:** `./gradlew :app:testDebugUnitTest :app:detekt :app:verifyRoborazziDebug`; backend: `cd fyp-backend/functions && npm ci && npm run lint && npm run build && npm run test:coverage -- --runInBand`.
- **Build:** `./gradlew :app:assembleDebug`.
- **Deploy:** the backend with `firebase deploy --only <target> --project <project-id>`, only with the owner's approval ([demo spending](docs/DEMO_SPENDING.md)); the Android app through the [Google Play release checklist](docs/GOOGLE_PLAY_RELEASE_CHECKLIST.md).

--------------------------------------------------------------

## 📌 Current status

The FYP has been graded. The current work is **portfolio polish**: a full UI/UX redesign plus client-only learning features. Client-only means no new paid AI or Azure calls. The plan and the status of each phase are in [docs/ROADMAP.md](docs/ROADMAP.md).

- **Done:**
  - All of the FYP features listed below.
  - Phase 0: the agent rules file (`AGENTS.md`), the roadmap, and JVM screenshot tests (Roborazzi).
  - Phase 1 part 1: correctness fixes (newest same-language records in AI prompts, quiz history order, system back, keyboard insets, Settings fixes, device language on first launch).
  - Phase 1 part 2: localization sweep for icon labels, History and Speech/Translate (46 new keys in all 17 languages).
  - Phase 1 part 3: localization of the social area messages (Friends, requests, block, Chat, My profile, Shared inbox, Shared material) and `ErrorMessages.kt` (73 new keys in all 17 languages).
  - Phase 1 part 4: localization of the Settings, Shop, Profile, Login and Feedback messages, and a key-based `ErrorMessageMapper.mapKey` (58 new keys in all 17 languages).
  - Phase 1 part 5: localization of Learning, learning sheets and quiz, Word bank, custom words, Favorites, the `EmptyStateView` titles, Help and Startup (48 new keys in all 17 languages).
  - Phase 2a: the redesign mockup, approved.
  - Phase 2b: the theme. Every colour role is built from the palette seed (MaterialKolor, ADR 0007), so all 11 palettes pass WCAG contrast in light and dark mode. New shape, size and motion tokens; Startup and Quiz results use theme colours.
  - Phase 2c part 1: the component kit starts. One app-wide snackbar host (with an error style), a large collapsing title on the tab screens, `ChoiceCard` for quiz options (radio semantics, 48 dp) and `ErrorStateView` with Retry.
  - Phase 2c part 2: section headers and list rows (`SectionHeader`, `ListRow`, `SettingsRow`) in Settings, Notification settings and Help; theme modes as radio cards.
  - Phase 2d: the navigation shell. One splash (the OS splash, no extra 1.8 s wait), onboarding once per major version, fade-through and slide transitions, and a bottom bar where guest-locked tabs show a lock and offer sign-in.
  - Phase 3: the Home dashboard (greeting or guest card, quick actions, 3 newest translations), translation tools (language bar with swap, typed input, result actions, recent list), "Translate after speaking", and the Favorites phrasebook with notes.
  - Phase 4: the learning loop. Learning sheets as formatted Markdown with a sticky "Start quiz" bar; quiz answers that lock and show right or wrong; Learn hub cards with the reason Generate is off; spaced-repetition review flashcards (SM-2); a streak and daily goal with a Stats screen (Canvas charts); word bank search and filters.
  - Phase 5: social. Chat with day headers, grouped bubbles and "Show original"; a redesigned friends list and shared inbox with previews; "Send to friend" from Translate and History.
  - Phase 6 part 1: Settings regrouped into Account, Appearance, Learning, Notifications and About. Guests can change the app language, theme and text size (saved on the device). Logout moved from Home to Settings, and the daily goal moved from Stats to Settings. The text-size preview is no longer scaled twice.
  - Phase 6 part 2: Login polish. Errors show under the field they are about and stay until you edit it; keyboard Next / Done; autofill for password managers; a loading button; a Google sign-in button with the "G" mark.
  - Phase 6 part 3: Onboarding starts with a language picker (each language in its own words). The microphone, camera and notification permissions are each explained before Android asks, with an "Open settings" button when blocked. The Shop explains how to earn and spend coins.
  - Phase 6 part 4: accessibility pass. Every icon button is at least 48 dp; tappable cards tell TalkBack what they do (button, checkbox or radio); a 200% font-size check for the first screens, where the Home shortcuts now stack instead of cutting words.
- **Known-issue fixes (merged in #115):** Translate works without the mic permission (the mic button asks when tapped); the selected palette says "In use"; Translate, Learn hub, Settings and Review checked at 200% font and fixed; speech, translation and OCR errors are shown in the user's language (15 new keys in all 17 languages); Live Conversation stops on rate limits again.
- **Maintenance:** Learning activity and generation use history beyond the display limit. The app also handles review cleanup, authentication loading, Translate preferences, recoverable errors and the dark splash. Firestore rules protect purchased settings.
- **New app icon (merged in #117):** two speech bubbles ("A" and "文") on a navy background, redrawn to fit Android's safe zone. It adds a themed (monochrome) icon for Android 13+, a matching splash logo, and a proper white notification icon. All of them come from one script, `design/icon/generate_icon.py`; see [design/icon/README.md](design/icon/README.md).
- **Performance pass (merged in #121):** a new translation shows without waiting for the translation cache to be saved to disk (that write now runs in the background). Opening Translate no longer reads encrypted storage on the main thread. History snapshots are turned into objects on a background thread, and the History screen no longer re-filters and re-sorts its list on every redraw. See [ARCHITECTURE_NOTES §45](docs/ARCHITECTURE_NOTES.md).
- **Cost pass (merged in #125):** the paid AI and Azure calls were already capped by a monthly allowance under US$2. This pass closes the other ways cost could grow: the streak calendar no longer re-reads the whole history after every translation, a failing friends listener retries slowly (5 s doubling to 5 min) instead of every 5 seconds, and the public health check runs on at most one server instance. The health-check change needs a functions deploy. See [ARCHITECTURE_NOTES §46](docs/ARCHITECTURE_NOTES.md) and [DEMO_SPENDING.md](docs/DEMO_SPENDING.md).
- **Open-issue fixes (merged in #127):** logging out while the translation or language-detection cache was still loading from disk could put the previous user's entries back (#122); both caches now keep a clear, and `LanguageDetectionCacheTest` covers them (#123). Doc fixes: #119, #120, #124.
- **Learning screen fix (merged in #137):** on app open the Learning screen showed no languages (so no learning sheets) until you pulled to refresh, and that refresh showed an error. Learning and Word bank now follow the shared language counts and update when they arrive, and a refresh that replaces a running load no longer reports an error. See [ARCHITECTURE_NOTES §47](docs/ARCHITECTURE_NOTES.md).
- **Version 3.1.0** (versionCode 58): 3.0.0 plus the new app icon, the performance and cost passes, the open-issue fixes and the Learning screen fix above. It is a minor version, so onboarding does not show again for users on 3.0.0. A debug build was sent to testers through Firebase App Distribution on 2026-12-09, before the Learning screen fix was merged, so send a new tester build from `main` before the Play release.
- **Version 3.0.0** (versionCode 57): the first version with the full redesign. It is a major version, so users who update from 2.x see onboarding once more (language picker and permission explanations).
- **Backend deploy (done 2026-12-04):** the history indexes and the settings rules were deployed to `isa-fyp` with `firebase deploy --only firestore:indexes,firestore:rules`. Do not release the Android update until both history indexes show "Enabled" in the Firebase console (Firestore > Indexes). Deploy again only when `fyp-backend/firestore.rules` or `firestore.indexes.json` changes.
- **Known problems** (each one is tracked in the roadmap):
  - Error details that come straight from a service with no matching key (for example the AI server's own message) are still shown in English.
  - The mic cannot be stopped mid-recognition; it stops by itself at the end of speech.
  - Only 8 screens have a 200% font screenshot; the others need a check on a device.
- **In progress:** nothing on `main`. Open work is in draft pull requests on GitHub.
- **Next:** release 3.1.0 on Google Play once both history indexes show "Enabled" ([release checklist](docs/GOOGLE_PLAY_RELEASE_CHECKLIST.md)). After that, the "Later" items in the [roadmap](docs/ROADMAP.md) (they need a backend deploy or paid calls, so only with the owner's approval).

Dependency maintenance keeps the current Android Gradle plugin, SDK and Kotlin versions. The backend uses Firebase Admin 14 with its modular imports. Jest uses Node VM modules for the SDK’s ESM dependencies. See [AGENTS.md](AGENTS.md) for the Android upgrade boundary.

--------------------------------------------------------------

## 📸 Screenshots

These images are the Roborazzi reference screenshots, rendered on the JVM from the real Compose code (see [Testing](#-testing)). They update in the same PR as the UI change.

| Home | Translate | Learn | Review |
|---|---|---|---|
| ![Home](app/src/test/screenshots/home_light.png) | ![Translate](app/src/test/screenshots/translate_result_light.png) | ![Learn hub](app/src/test/screenshots/learn_hub_light.png) | ![Review card](app/src/test/screenshots/review_back_light.png) |

| Quiz | Stats | Chat | Settings |
|---|---|---|---|
| ![Quiz answer feedback](app/src/test/screenshots/quiz_wrong_answer_light.png) | ![Stats](app/src/test/screenshots/stats_dark.png) | ![Chat](app/src/test/screenshots/chat_dark.png) | ![Settings](app/src/test/screenshots/settings_light.png) |

| Onboarding | Login | Word bank | 200% font |
|---|---|---|---|
| ![Onboarding language picker](app/src/test/screenshots/onboarding_language_dark.png) | ![Login](app/src/test/screenshots/login_light.png) | ![Word bank](app/src/test/screenshots/word_bank_dark.png) | ![Home at 200% font](app/src/test/screenshots/font200_home.png) |

--------------------------------------------------------------

## 🛠️ Tech Stack

**Frontend:** Android Studio, Kotlin, Compose
**Backend:** Firebase Auth, Firestore and Cloud Functions, Azure Speech and Translator, and an OpenAI-compatible learning gateway
**Key Libraries:** Hilt (DI), Coroutines & Flow, Serialization, OkHttp, DataStore, MaterialKolor (theme colours)

--------------------------------------------------------------

## 🛠️ CI & Quality Checks

**GitHub Actions workflows:**
1. **CI (`ci.yml`)**: Android unit tests, debug APK build, backend linting, backend build, Jest coverage (90/78/90/90 threshold), and Firestore emulator tests
2. **CodeQL (`codeql.yml`)**: Defines scheduled, main-push and PR semantic analysis when the workflow is enabled

**Status:**
![CI](https://github.com/TALMasterA/FYP/actions/workflows/ci.yml/badge.svg)
![CodeQL](https://github.com/TALMasterA/FYP/actions/workflows/codeql.yml/badge.svg)

--------------------------------------------------------------

## ⚠️ Development Cautions

**Firebase in CI:** Pull requests build with the mock configuration. Other CI runs use the authorized configuration when the repository secret is available.

**USB Debugging:** Enable in Developer Options when testing; disable after (security risk for online banking). Alternatively, use Android Studio emulator.

**Firebase setup:** Use the mock config for a local build or test. Live demo flows require authorized Firebase configuration and App Check.

**Backup/Security Posture:** App manifest sets `android:allowBackup="false"` to avoid unintended cloud/device backup of app data by default.

**Demo access:** The app disables email/password registration in its ViewModel. Google Sign-In can create a Firebase account when project signup is enabled.

**Language Pair Visibility:** When there are no related translation records, the Learning screen and Word Bank screen will NOT show that language/sheet pair for generation. Users must first create translation history for a language pair before it becomes visible for learning content generation.

--------------------------------------------------------------

## 🧭 Decisions

Big decisions are ADRs in [docs/adr/](docs/adr/README.md). To change one, write a new ADR that replaces it; do not edit an accepted one.

| ADR | What | Why (short) |
| --- | --- | --- |
| [0001](docs/adr/0001-jetpack-compose.md) | Jetpack Compose for all UI | Less glue code than XML layouts; easy theming and font scaling |
| [0002](docs/adr/0002-hilt-di.md) | Hilt for dependency injection | One shared instance of each client, and fakes in tests |
| [0003](docs/adr/0003-firestore-only-data-layer.md) | Firestore is the only data layer (no Room) | Data is multi-device; Firestore already syncs and caches, so no own sync engine |
| [0004](docs/adr/0004-azure-openai-for-generation.md) | AI generation stays on the server | Student credit and HK region; the key stays on the server |
| [0005](docs/adr/0005-hardcoded-ui-translations.md) | UI text in hardcoded Kotlin maps (17 languages) | Switch language inside the app instantly, with no API calls |
| [0006](docs/adr/0006-roborazzi-screenshot-tests.md) | Roborazzi JVM screenshot tests | Every UI change can be seen without an emulator |
| [0007](docs/adr/0007-materialkolor-seed-color-scheme.md) | Colour roles built from each palette seed (MaterialKolor) | All 11 palettes pass WCAG contrast |
| [0008](docs/adr/0008-client-only-review-state.md) | Review (SM-2) state on the client, in `user_stats` | No new paid calls and no backend deploy |

Smaller decisions are in the "Decisions" parts of [docs/ROADMAP.md](docs/ROADMAP.md).

--------------------------------------------------------------

## 🎯 Core Features

**Translation Modes:**
- **Quick Translate (Discrete):** Real-time voice translation for short phrases with auto-detect or manual language selection
- **Live Conversation (Continuous):** Multi-turn dialogue with automatic speaker detection (Person A/B)
- Translation requests now apply a short local cooldown after upstream rate-limit responses, and continuous mode auto-stops on rate-limit errors to prevent repeated failed calls
- Continuous speaker-toggle restarts are briefly debounced to stabilize microphone/session handoff on some devices
- **Camera / OCR:** Scan text from images via camera or gallery with language hints
- Multi-language: English, Cantonese, Traditional/Simplified Chinese, Japanese, and 10+ more via Azure
- Language bar with a swap button; the chosen languages are remembered on the device
- Typed input next to speech; "Translate after speaking" setting (on by default)
- Result actions: copy, share, save to favorites, add to my words, send to a friend; a recent-translations list

**Learning System:**
- AI-generated learning sheets from translation history, shown as formatted Markdown with a sticky "Start quiz" bar
- Quiz system with coin rewards (anti-cheat verification: first-attempt only); each answer locks and shows right or wrong with the explanation
- Review: spaced-repetition flashcards (SM-2) over the word bank and custom words, with Again / Hard / Good / Easy
- Streak and daily goal (set in Settings), with a Stats screen: translations per language, quiz accuracy, words learned and a streak calendar
- Word bank search plus category and difficulty filters
- Auto-generated word bank with progress bar toward next regen
- Learning actions stay disabled until account sheet metadata finishes loading, preventing premature generate/open operations on stale fetch state
- Learning sheet, word bank, and quiz language pairs are controlled by account primary language (not App UI language)
- Generation rules (per non-primary language, using your translation history counts):
  - **Learning sheet:** needs at least 1 translation involving the language; first generate is allowed, regenerate only after 5+ additional records (blocks if counts drop).
  - **Quiz:** locked to sheet versions; first quiz is allowed, later regeneration only when the sheet’s saved history count changes (one quiz per sheet version).
  - **Word bank:** needs translation history for the target; first generate is allowed, refresh only after 20+ additional records since last generation and it appends new words without overwriting existing entries.
- Custom word bank for user-defined vocabulary
- Favorites for bookmarking translations and saving full conversation sessions (20-record limit; sessions count as N records where N is the number of messages inside)
- Word/share actions now fail fast on incomplete language payloads and show a retry hint instead of submitting malformed requests

**Friend System:**
- Search & add friends by username or User ID with optional note (≤80 chars)
- Real-time chat with automatic message translation to your language; day headers, grouped bubbles and a "Show original" toggle
- Chat mark-read uses aggregated unread counters (no per-message read loop)
- Share words and learning materials with friends
- Shared inbox for received items with accept/dismiss actions
- Shared inbox actions are single-flight guarded (rapid repeated taps are ignored while one action is processing)
- Accepting shared words adds them directly to Custom Words only (no extra bank routing or receiver-side retranslation)
- Block/unblock users; Firestore rules prevent blocked users from sending requests
- Client & server friend-request rate limiting: 5 per hour, persisted across app restarts
- Username changes have 30-day cooldown (same as primary language changes)
- Red dot badges clear only by viewing their corresponding screen (active/resumed Chat, Shared Inbox, Friends); refresh actions do not clear badges

**Customization:**
- UI language: 17 languages fully hardcoded (English, Cantonese, Traditional Chinese, Simplified Chinese, Japanese, Korean, French, German, Spanish, Indonesian, Vietnamese, Thai, Filipino, Malay, Portuguese, Italian, Russian) — instant switching, no API calls
- Primary language selector (30-day cooldown) in Settings
- Theme: Light / Dark / System (smooth animated transitions)
- Font size: 80%–150%
- 11 color palettes (1 free + 10 unlockable at 10 coins each)
- Voice settings per language
- Custom Words entries can update target language per word, and translation is regenerated for the selected language
- Word direction is unified across generated and custom banks: top text is the source/original side, bottom text is its translation (including accepted shared words)
- Changing a custom word's translation language now keeps the original/source text fixed and only refreshes the translated side
- Notification settings (push + badge toggles) accessible from the Friends bell icon flow
- Feedback submission is available in `Settings -> Feedback`

**History & Organization:**
- Translation history (30–60 records, configurable)
- Filter by language/keyword; retry on error; pull-to-refresh
- Session management for Live Conversation (rename, delete)
- Cloud sync via Firestore with offline persistence

**Coin System:**
- Earn coins through quiz performance
- Unlock color palettes (10 coins each)
- Expand history limit (1000 coins per 10-record increment)
- Anti-cheat: history count snapshotted at quiz generation

**User Accounts:**
- Email/password authentication via Firebase
- Google Sign-In (Firebase Auth Google provider; classic `play-services-auth` flow)
- Profile management (username, server-side account and data deletion)
- Password reset via email
- Auto sign-out on app version update
- Onboarding on first launch and once per major version: a language picker first, then three pages
- Signed-in settings and data are tied to the account and synced via Firestore. The App UI language, and for guests the theme and text size, are saved on the device

**Navigation & UI:**
- Home dashboard: greeting, today's goal ring and streak, quick actions and the 3 newest translations (guests see a sign-in card)
- Bottom navigation bar (Home, Quick Translate, Learn, Friends, Settings) with unread badge; tabs that need an account show a lock and offer sign-in
- Microphone, camera and notification permissions are explained before Android asks, with "Open settings" when blocked
- Accessibility: 48 dp touch targets, TalkBack roles and labels on tappable cards, meaning not shown by colour alone, and a 200% font-size screenshot check
- Offline banner when connectivity lost
- Help & Notes screen (Cautions, Features, Tips, Friend System, Privacy)
- App-wide troubleshooting guidance: if an action stays unavailable after required steps, restart the app and try again
- Centralized error handling: auto-dismiss (3s), list screens auto-scroll to errors, Crashlytics logging with hashed message metadata only
- Edge-to-edge display with proper system insets handling

--------------------------------------------------------------

## 📂 Project Structure

**MVVM + Clean Architecture**

Key directories:
- `navigation/` — Compose nav graph with sub-graphs for major features
- `appstate/` — Top-level app state (auth, badges, offline)
- `screens/` — UI screens & ViewModels (home, speech, history, learning, wordbank, friends, settings, login, onboarding)
- `model/` — Data models (TranslationRecord, UserSettings, Quiz, etc.) and UI text system (`UiTextKey` enum + hardcoded translations)
- `domain/` — Use cases & business logic
- `data/` — Repositories, Cloud Function clients, caching, Firestore wrappers
- `core/` — Common utilities (logging, audio, permissions, pagination, security, performance)
- `ui/` — Theme (colors, typography, dimensions)
- `fyp-backend/functions/` — Firebase Cloud Functions (TypeScript): translation, speech token, AI generation, FCM, maintenance

See [Important files](docs/treeOfImportantfiles.txt) for the project map.

--------------------------------------------------------------

## 🔧 Development Setup

**Prerequisites:**
- Android Studio (latest)
- JDK 17 and Android SDK Platform 36. The minimum device version is API 26.
- Node 24.12 or later in the Node 24 series and npm for backend checks.
- For live demo setup, see the [installation guide](INSTALLATION_GUIDE.md).

**Configuration:**
1. In a clean checkout, copy `ci/google-services-mock.json` to `app/google-services.json`. For live features use the authorized configuration for the current Android package.
2. Operators configure backend secrets for their explicitly selected Firebase project. See [Secrets rotation](docs/SECRETS_ROTATION.md).

**Backend setup:**
```bash
cd fyp-backend/functions
npm ci
npm run lint
npm run build
npm run test:coverage -- --runInBand
```

Keep `fyp-backend/functions/package-lock.json` committed. If Firebase backend dependencies need updating, edit `fyp-backend/functions/package.json` intentionally and run a clean `npm install`; avoid `npm audit fix --force` here because npm can suggest incompatible Firebase package downgrades that break deploy analysis.

See [Demo spending and rollout](docs/DEMO_SPENDING.md) before making production changes.

**Firebase App Check (debug builds):**

Release builds attest with the Play Integrity provider. Debug builds use the
Firebase Debug provider. For local debug APKs, keep the registered debug token
in gitignored `local.properties` as `appCheckDebugToken=...`, or provide it in
private build tooling with the `APP_CHECK_DEBUG_TOKEN` environment variable. Never share a build with an embedded debug token. The debug build wires
that value through Firebase Component Discovery so callable Functions receive a
valid App Check token. If no token is configured, the Firebase SDK falls back to
printing `Enter this debug secret into the allow list in the Firebase Console`;
copy that generated token into **Firebase Console → App Check → Apps → Manage
debug tokens**. Without a valid debug token, all v2 callable functions reject
the call with `unauthenticated` / App Check failure.

Backend callables are created through `functionWrappers.ts` so App Check stays
enforced by default. The backend Jest suite includes a static guard that fails
CI if a production source file imports `onCall` / `onRequest` directly.

--------------------------------------------------------------

## 💻 Development Workflow

**Adding New UI Text** (full steps in `.github/skills/ui-text-localization/SKILL.md`):
1. Add the key to `enum class UiTextKey` in `UiTextCore.kt`.
2. Add the English text to the matching base list, in the same order as the enum.
3. Use capitalised placeholders (for example `{Coins}`) so translation does not change the tokens.
4. Add the key to **all 16** locale maps in `model/ui/strings/translations/`, with the same placeholders.
5. Use it in a composable with `t(UiTextKey.YourKey)`.
6. Run `UiTextAlignmentTest` and `UiTextCompletenessTest`.

**UI Language System:**
- All 17 UI languages are hardcoded — switching is instant with zero API calls
- Dropdown order: English → Cantonese → Traditional Chinese → others

**Data Flow:**
1. Compose UI → ViewModel → Use Cases → Repositories → Firestore / Cloud Functions → Azure APIs

**Shared Data Pattern:**
- `SharedHistoryDataSource` provides single Firestore listener shared by History, Learning, WordBank ViewModels
- Includes language count caching with debounced refresh (5s) to reduce reads

**Agent Completion Policy (mandatory for repository-changing prompts):**
- The single source is [AGENTS.md](AGENTS.md). `CLAUDE.md` and `.github/copilot-instructions.md` only point to it.
- Before you finish, follow its end-of-task checklist:
  - tree file;
  - the docs-accuracy-audit skill;
  - UI text in all 17 languages;
  - the unit tests, debug build, Detekt and screenshot checks;
  - the audit table.
- If a repeated workflow is likely to recur, create or refine a shared repo skill under `.github/skills/`.

--------------------------------------------------------------

## 🚀 Commands

**Build & Test:**
```bash
./gradlew compileDebugKotlin
./gradlew testDebugUnitTest
./gradlew testDebugUnitTest --tests "com.translator.TalknLearn.domain.learning.GenerationEligibilityTest"
./gradlew assembleDebug
./gradlew :app:recordRoborazziDebug   # re-record screenshots after an intended UI change
./gradlew :app:verifyRoborazziDebug   # fail if a screen no longer matches its screenshot
```

**Firebase:**
```bash
firebase deploy --only functions
firebase deploy
```

**GitHub CLI:**
```bash
winget install --id GitHub.cli
gh auth login
gh pr checkout "PR number"
```

--------------------------------------------------------------

## 🧪 Testing

**Coverage:**
- **Android:** 244 test suites, 2,803 unit tests (from the latest `testDebugUnitTest` report, including 68 Roborazzi screenshot tests); Kover line coverage 82.93% (35% CI floor, non-blocking)
- **Backend:** 18 Jest suites, 214 tests plus 6 Firestore emulator cases

See `docs/TEST_COVERAGE.md` for detailed breakdown, including Kover tasks (`koverHtmlReportDebug`, `koverXmlReportDebug`, `koverVerifyDebug`) and the `:macrobenchmark` startup benchmark module (run locally with `:macrobenchmark:connectedBenchmarkAndroidTest`; CI assembles only).

**Key test suites:**
- `OnboardingLogicTest` — First-launch & major-version re-show
- `GenerationEligibilityTest` — Word bank & learning sheet regen rules
- `QuizCoinEarningGuardTest` — Coin award anti-cheat
- `UiTextAlignmentTest` — Critical guard: enum count == list count
- `SecurityUtilsTest` — Input validation & encoding correctness
- `ChatRepositoryLogicTest` — Chat ID generation, unread math
- `FriendSystemIntegrationTest` — Full friend workflow rules
- `DataLayerIntegrationTest` — Cross-repository consistency

**Screenshot tests:**
- Roborazzi with Robolectric renders key screens on the JVM, so no emulator is needed ([ADR 0006](docs/adr/0006-roborazzi-screenshot-tests.md)).
- The tests are in `app/src/test/java/com/translator/TalknLearn/screenshots/`.
- The reference images are in `app/src/test/screenshots/`.

**Running tests:**
```bash
./gradlew testDebugUnitTest
cd fyp-backend/functions && npm test
```

--------------------------------------------------------------

## 📊 Data Models

**Key entities:**
- `TranslationRecord` — Single translation (source/target, languages, mode, session, timestamp)
- `UserSettings` — Preferences (language, font scale, theme, palette, voice, history limit, notifications)
- `QuizAttempt` — Full quiz with answers, scores, timestamps
- `FavoriteRecord` / `FavoriteSession` — Bookmarks & saved conversations
- `CustomWord` — User-defined vocabulary
- `HistorySession` — Continuous conversation metadata
- `PublicUserProfile` — Searchable profile (username, `isDiscoverable`)
- `FriendRequest`, `FriendRelation`, `FriendMessage`, `SharedItem` — Friend system models

**Firestore collections:**
- `users/{uid}/history` — Translation records
- `users/{uid}/sessions` — Continuous sessions
- `users/{uid}/profile/settings` — User settings (theme, font, language prefs)
- `users/{uid}/profile/public` — Public profile (username, isDiscoverable)
- `users/{uid}/learning_sheets/{pair}` — Generated content per language pair
- `users/{uid}/quiz_attempts/{attemptId}`, `users/{uid}/quiz_stats/{pair}` — Quiz data
- `users/{uid}/generated_quizzes/{pair}` — Cached quiz questions
- `users/{uid}/user_stats/coins` — Coin balance
- `users/{uid}/favorites/{favoriteId}`, `users/{uid}/favorite_sessions/{sessionId}` — Bookmarks
- `users/{uid}/word_banks/{pair}`, `users/{uid}/custom_words/{wordId}` — Vocabulary
- `users/{uid}/friends/{friendUid}`, `users/{uid}/shared_inbox/{itemId}`, `users/{uid}/blocked_users/{blockedUid}` — Friend system
- `users/{uid}/shared_inbox/{itemId}/content/body` — Shared item full-content document
- `users/{uid}/fcm_tokens/{token}` — Notification tokens (pruned after 60 days)
- `users/{uid}/last_awarded_quiz/{pair}` — Anti-cheat last quiz award state
- `users/{uid}/quiz_versions/{pair}` — Server-side quiz version tracking (anti-cheat)
- `users/{uid}/coin_awards/{versionKey}` — Server-side coin award history (anti-cheat)
- `users/{uid}/user_stats/language_counts` — Per-user, per-language history record counts cache
- `usernames/{username}`, `user_search/{uid}` — Username registry & searchable index
- `friend_requests/{requestId}`, `chats/{chatId}/messages/{messageId}` — Requests & messages
- `rate_limits/{docId}` — Server-side rate limiting (learning content generation and write throttles)
- `feedback/{feedbackId}` — User feedback submissions

--------------------------------------------------------------

## 🔐 Security & Privacy

- All user data in Firestore with security rules
- API keys protected via Cloud Functions (never exposed to client)
- Audio captured only for recognition, not stored
- Firebase Authentication for secure login
- Auto sign-out on app version update
- Profile visibility setting (Public/Private)
- Block system (server-side enforcement in Firestore rules)
- FCM tokens pruned after 60 days
- ProGuard obfuscation in release builds

--------------------------------------------------------------

**Last Updated:** November 28, 2026
