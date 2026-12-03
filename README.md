# FYP - Translation & Learning App

An Android-based translation and language learning application with AI-powered features.

Develop in Android Studio, Android ONLY.

Poster Showcase: [Click here](https://fyp.comp.hkbu.edu.hk/poster/2025/poster.php?id=935)

**For AI agents and contributors:** read [AGENTS.md](AGENTS.md) first. It holds the rules, the checks to run and the invariants.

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
- **In progress (in review, one PR for Phases 4 and 5):**
  - Phase 4 part 1: learning sheets shown as formatted Markdown with a sticky "Start quiz" bar; quiz answers lock and show right or wrong with the explanation; a warning before submitting with unanswered questions; results with a score message, tick/cross icons and "Practice wrong answers" (no coins, not saved).
  - Phase 4 part 2: Learn hub cards, one per language, with the count, one main action and the reason Generate is off ("3 more translations needed" with a progress bar).
  - Phase 4 part 3: spaced-repetition review. "Review words" on each Learn hub card opens flip flashcards from the word bank and custom words, with Again / Hard / Good / Easy (SM-2), text-to-speech and a session summary. Review state is saved per language pair in `user_stats` (no backend change).
  - Phase 4 part 4: streak and daily goal. Home shows today's goal as a ring with the day streak; tapping it opens the new Stats screen (streak tiles, daily goal picker, last 7 days, a 12-week calendar, quiz scores and translations by language, all drawn with Canvas). Each translation, review card and real quiz answer counts as 1. Saved in `user_stats/learning_progress` (no backend change).
  - Phase 4 part 5: word bank search and filter chips (level and category) pinned above one scrolling list (no pages), and one Generate button that says how many more translations Refresh needs.
  - Phase 5 part 1: chat redesign. Day headers ("Today", "Yesterday", or the date in the app language), bubbles grouped by sender within 5 minutes with the time only on the last one, "Show original" under each translated message, a "Go to latest" button, focus kept in the input after sending, and no jump to the bottom when older messages load.
  - Phase 5 part 2: friends list and shared inbox redesign. Friends has a search pill, grouped rows, a "New" pill on requests, Accept / Reject buttons, unread counts on friends, and Block in a "More" menu. Shared inbox cards show who sent it, when, and a preview (the word and its translation, or the first lines of a sheet without Markdown).
  - Phase 5 part 3: "Send to friend" from Translate (a chip under the result) and History (a Send icon on each record). It opens the friend picker and sends the translation as a word to the friend's shared inbox, where they can add it to their words; a snackbar says "Sent to {username}".
- **Next:**
  - Phase 6 (Settings, account, onboarding, accessibility pass, docs) starts after the Phase 4 + 5 PR is merged.
- **Known problems** (each one is tracked in the roadmap):
  - Some English text still bypasses the 17-language system: the speech, translation and OCR error mappers, and error details that come straight from a service (for example the AI server's message).
  - The mic cannot be stopped mid-recognition; it stops by itself at the end of speech.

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

## 🎯 Core Features

**Translation Modes:**
- **Quick Translate (Discrete):** Real-time voice translation for short phrases with auto-detect or manual language selection
- **Live Conversation (Continuous):** Multi-turn dialogue with automatic speaker detection (Person A/B)
- Translation requests now apply a short local cooldown after upstream rate-limit responses, and continuous mode auto-stops on rate-limit errors to prevent repeated failed calls
- Continuous speaker-toggle restarts are briefly debounced to stabilize microphone/session handoff on some devices
- **Camera / OCR:** Scan text from images via camera or gallery with language hints
- Multi-language: English, Cantonese, Traditional/Simplified Chinese, Japanese, and 10+ more via Azure
- Language swap button (swaps recognized/translated text)

**Learning System:**
- AI-generated learning sheets from translation history
- Quiz system with coin rewards (anti-cheat verification: first-attempt only)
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
- Real-time chat with automatic message translation to your language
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
- First-launch and post-update onboarding (re-shown after each update)
- Except App UI language, all settings and data are tied to user accounts and synced via Firestore

**Navigation & UI:**
- Bottom navigation bar (Home, Quick Translate, Learn, Friends, Settings) with unread badge; tabs that need an account show a lock and offer sign-in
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
- Node 24 and npm for backend checks.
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
- **Android:** 234 test suites, 2,758 unit tests (from the latest `testDebugUnitTest` report, including 47 Roborazzi screenshot tests); Kover line coverage 82.93% (35% CI floor, non-blocking)
- **Backend:** 18 Jest suites, 213 tests plus 5 Firestore emulator cases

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
