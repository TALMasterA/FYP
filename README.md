# TalknLearn: speak, translate and learn

TalknLearn is an Android app that translates speech, typed text and photos, and turns your own translations into lessons: AI-written learning sheets, quizzes, a word bank and spaced-repetition review. Friends can chat with automatic translation and share words with each other. The app itself is available in 17 languages.

It started as a final year project at Hong Kong Baptist University and has been graded. It is now a portfolio project: a full UI/UX redesign and client-only learning features were added after grading.

[Project poster](https://fyp.comp.hkbu.edu.hk/poster/2025/poster.php?id=935) · Android 8.0 (API 26) and later · version 3.2.0

![CI](https://github.com/TALMasterA/FYP/actions/workflows/ci.yml/badge.svg)
![CodeQL](https://github.com/TALMasterA/FYP/actions/workflows/codeql.yml/badge.svg)

**AI agents and contributors:** read [AGENTS.md](AGENTS.md) first. It holds the rules, the checks to run and the invariants.

**Backend compatibility.** Use the Android build that includes the friend request ID when accepting a request. Older builds cannot accept requests under the new rules. Quiz rewards require a matching server answer key and a saved attempt. Previously cached quizzes without a key remain playable but do not earn coins.

## Screenshots

These are the screenshot-test reference images, rendered on the JVM from the real Compose code. They update in the same PR as any UI change, and CI fails if a screen stops matching them.

| Home | Translate | Learn | Review |
|---|---|---|---|
| ![Home](app/src/test/screenshots/home_light.png) | ![Translate](app/src/test/screenshots/translate_result_light.png) | ![Learn hub](app/src/test/screenshots/learn_hub_light.png) | ![Review card](app/src/test/screenshots/review_back_light.png) |

| Quiz | Stats | Chat | Settings |
|---|---|---|---|
| ![Quiz answer feedback](app/src/test/screenshots/quiz_wrong_answer_light.png) | ![Stats](app/src/test/screenshots/stats_dark.png) | ![Chat](app/src/test/screenshots/chat_dark.png) | ![Settings](app/src/test/screenshots/settings_light.png) |

| Onboarding | Login | Word bank | 200% font |
|---|---|---|---|
| ![Onboarding language picker](app/src/test/screenshots/onboarding_language_dark.png) | ![Login](app/src/test/screenshots/login_light.png) | ![Word bank](app/src/test/screenshots/word_bank_dark.png) | ![Home at 200% font](app/src/test/screenshots/font200_home.png) |

## Features

**Translate**
- **Quick Translate:** speak a short phrase, with auto-detect or a chosen language. Typed input works too, and "Translate after speaking" is on by default.
- **Live Conversation:** a two-person dialogue that switches speakers (Person A / B) and saves as a session you can rename or delete.
- **Camera / OCR:** read text from a photo or the gallery with on-device ML Kit.
- A language bar with a swap button, and result actions: copy, share, save to favorites, add to my words, send to a friend.
- History with language and keyword filters (30 to 60 records, more with coins), and favorites for single translations or whole conversations.

**Learn**
- **Learning sheets** written by AI from your own translation history, shown as formatted Markdown, with a "Start quiz" bar.
- **Quizzes** that lock each answer and explain it. The first attempt on each sheet version earns coins.
- **Word bank** generated from your history, plus your own custom words, with search and filters.
- **Review:** spaced-repetition flashcards (SM-2) with Again / Hard / Good / Easy.
- **Streak and daily goal**, and a Stats screen with translations per language, quiz accuracy, words learned and a streak calendar.
- Generation needs history first: a sheet needs at least 1 translation in that language and 5 more to regenerate; a quiz regenerates only when its sheet changes; the word bank refreshes after 20 more records and adds words without overwriting.

**Friends**
- Find friends by username or user ID, with an optional note.
- Chat that translates each message into your language, with "Show original".
- Share words and learning sheets; a shared inbox to accept or dismiss them.
- Block and unblock, enforced by Firestore rules. Friend requests are limited to 5 an hour.

**Make it yours**
- App language: 17 languages built in (English, Cantonese, Traditional and Simplified Chinese, Japanese, Korean, French, German, Spanish, Indonesian, Vietnamese, Thai, Filipino, Malay, Portuguese, Italian, Russian). Switching is instant, with no API calls.
- Light, dark or system theme; text size from 80% to 150%; 11 colour palettes (1 free, 10 unlocked with coins).
- Voice settings per language, push and badge notification settings, and in-app feedback.
- Your primary (learning) language and your username can each change once every 30 days.

**Accounts, navigation and accessibility**
- Email or Google sign-in (email sign-up is turned off for the demo), password reset, and account deletion that removes your data on the server. The app signs you out after a version update.
- Signed-in settings and data sync across devices through Firestore. Guests can still change the app language, theme and text size on the device.
- A Home dashboard (greeting, daily goal, streak, quick actions, newest translations), a bottom bar with unread badges, an offline banner, and a Help & Notes screen.
- Onboarding with a language picker, shown on first launch and once per major version. Microphone, camera and notification permissions are explained before Android asks.
- 48 dp touch targets, TalkBack labels and roles, no meaning shown by colour alone, and layouts checked at 200% font size.

## How it works

```
Compose UI → ViewModel → use cases → repositories → Firestore / Cloud Functions → Azure and the AI gateway
```

- **Android:** Kotlin, Jetpack Compose (Material 3), Hilt, Coroutines and Flow, DataStore, MaterialKolor for theme colours, ML Kit for OCR. MVVM with Clean Architecture layers.
- **Backend:** Firebase Auth, Firestore, Cloud Functions (TypeScript) and FCM. Azure Speech and Translator, and an OpenAI-compatible gateway for learning content, are called only from Cloud Functions, so no API key is in the app.
- **Cost and abuse limits:** every paid call reserves its cost in a monthly allowance (under US$2) before it runs, Firebase App Check guards every callable, and rate limits apply on the client and the server. See [DEMO_SPENDING.md](docs/DEMO_SPENDING.md).

The folder layout is in [AGENTS.md §3](AGENTS.md). `fyp-backend/functions/` holds the Cloud Functions. Deeper notes are in [ARCHITECTURE_NOTES.md](docs/ARCHITECTURE_NOTES.md), and the Cloud Functions API is in [CLOUD_FUNCTIONS_API.md](docs/CLOUD_FUNCTIONS_API.md).

### Decisions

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
| [0009](docs/adr/0009-on-device-translation-offline-fallback.md) | Offline translation on the phone (ML Kit), OpenccJava for Chinese scripts | Free, no usage limit, packs downloaded on demand; Azure stays the main engine |

Smaller decisions are in the "Decisions" parts of [docs/ROADMAP.md](docs/ROADMAP.md).

## Getting started

**You need:** Android Studio, JDK 17, Android SDK Platform 36, and Node 24 (24.12 or later) with npm for the backend.

1. Clone the repo and copy `ci/google-services-mock.json` to `app/google-services.json`.
2. Open the root folder in Android Studio and run the `app` module on an emulator or a device (API 26+).

With the mock config the app builds and the tests run, but sign-in and live data need the operator's Firebase project and an App Check debug token. The full steps are in the [installation guide](INSTALLATION_GUIDE.md).

**Build:** `./gradlew :app:assembleDebug`

**Deploy:** the backend with `firebase deploy --only <target> --project <project-id>`, only with the owner's approval ([demo spending](docs/DEMO_SPENDING.md)); the Android app through the [Google Play release checklist](docs/GOOGLE_PLAY_RELEASE_CHECKLIST.md). Backend secrets: [SECRETS_ROTATION.md](docs/SECRETS_ROTATION.md).

<details>
<summary>Firebase App Check for debug builds</summary>

Release builds attest with the Play Integrity provider. Debug builds use the Firebase Debug provider. For local debug APKs, keep the registered debug token in gitignored `local.properties` as `appCheckDebugToken=...`, or provide it with the `APP_CHECK_DEBUG_TOKEN` environment variable. Never share a build with an embedded debug token.

If no token is configured, the Firebase SDK prints `Enter this debug secret into the allow list in the Firebase Console`; copy that token into **Firebase Console → App Check → Apps → Manage debug tokens**. Without a valid token, every v2 callable function rejects the call with `unauthenticated`.

Backend callables are created through `functionWrappers.ts`, so App Check stays enforced by default. A Jest guard fails CI if production code imports `onCall` / `onRequest` directly.
</details>

## Testing and CI

```bash
./gradlew :app:testDebugUnitTest      # unit and screenshot tests
./gradlew :app:verifyRoborazziDebug   # fail if a screen no longer matches its screenshot
./gradlew :app:recordRoborazziDebug   # re-record screenshots after an intended UI change
./gradlew :app:detekt                 # static analysis and ktlint
cd fyp-backend/functions && npm ci && npm run lint && npm run build && npm run test:coverage -- --runInBand
```

- **Android:** 234 test suites, 2,442 unit tests, including 78 Roborazzi screenshot tests that CI checks against the saved images (2,439 confirmed by CI on #177, plus 3 from the review fixes in #184; see [TEST_COVERAGE.md](docs/TEST_COVERAGE.md)). Kover line coverage was 82.93% when last measured on 2026-11-28 (35% CI floor, non-blocking).
- **Backend:** 18 Jest suites, 219 tests plus 8 Firestore emulator cases.
- **CI (`ci.yml`)** runs the Android tests with the screenshot check, Detekt, the debug APK build, and the backend lint, build, Jest coverage (90/78/90/90 threshold) and Firestore emulator tests. Pull requests build with the mock Firebase config. Only the unit test job saves the Gradle cache; Detekt and the APK build only restore it, and every job has a time limit (fix for the stuck APK build on `main` on 2026-12-24). **CodeQL (`codeql.yml`)** runs semantic analysis when enabled.
- Screenshot tests use Roborazzi with Robolectric, so no emulator is needed ([ADR 0006](docs/adr/0006-roborazzi-screenshot-tests.md)). The tests are in `app/src/test/java/com/translator/TalknLearn/screenshots/` and the images in `app/src/test/screenshots/`.

Some of the key suites: `UiTextAlignmentTest` (the enum and the English list stay the same length), `QuizCoinEarningGuardTest` (coin anti-cheat), `GenerationEligibilityTest` (regeneration rules), `OnboardingLogicTest`, `SecurityUtilsTest` and `FriendSystemIntegrationTest`. The full breakdown, Kover tasks and the `:macrobenchmark` startup module are in [TEST_COVERAGE.md](docs/TEST_COVERAGE.md).

## Current status

Private users can read their own profiles and send friend requests (fix merged in #148). Quiz rewards check that the submitted score matches the saved selections and limit payouts per version. The app receives the answer key for local grading and can write those selections. A modified client can still earn coins by copying the key.

The FYP has been graded. The current work is portfolio polish: the redesign plus client-only learning features, meaning no new paid AI or Azure calls. The plan and the status of each phase are in [docs/ROADMAP.md](docs/ROADMAP.md).

- **Done:** all of the FYP features, and the whole redesign plan (Phases 0 to 6: theme, component kit, navigation, Home, learning loop, social, Settings, onboarding and accessibility). Each phase, and each pass after it (known-issue fixes #115, app icon #117, performance #121, cost #125, open-issue fixes #127, Learning screen fix #137), is in the [roadmap](docs/ROADMAP.md) status table.
- **Version 3.2.0** (versionCode 60, merged in #179): 3.1.1 plus offline text translation (#169), photo translation overlay (#177) and the CI cache fix (#178). It is a minor version, so onboarding does not show again for users on 3.x. A debug build (`3.2.0-dev`) went out through Firebase App Distribution on 2026-12-26; the phone checks in the [plan](docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md) are next. Review fixes #180 to #183 are in #184.
- **Version 3.1.1** (versionCode 59, merged in #149): 3.1.0 plus the cleanup pass (#139) and the app side of the stricter friend-request rules (#145). A debug build (`3.1.1-dev`) went out through Firebase App Distribution on 2026-12-14. That build came before the review card fix (#150) and the dependency updates (#159 to #164), so send a new build from `main` before the Play release.
- **Version 3.1.0** (versionCode 58): 3.0.0 plus the new app icon, the performance and cost passes, the open-issue fixes and the Learning screen fix. It is a minor version, so onboarding does not show again for users on 3.0.0. A debug build went out through Firebase App Distribution on 2026-12-09, before the Learning screen fix.
- **Version 3.0.0** (versionCode 57): the first version with the full redesign. Users who update from 2.x see onboarding once more.
- **Backend deploy (done 2026-12-04):** the history indexes and the settings rules were deployed to `isa-fyp` with `firebase deploy --only firestore:indexes,firestore:rules`. Do not release the Android update until both history indexes show "Enabled" in the Firebase console (Firestore > Indexes). Deploy again only when `fyp-backend/firestore.rules` or `firestore.indexes.json` changes.
- **Known problems** (each one is tracked in the roadmap):
  - Error details that come straight from a service with no matching key (for example the AI server's own message) are still shown in English.
  - The mic cannot be stopped mid-recognition; it stops by itself at the end of speech.
  - Only 9 screens have a 200% font screenshot; the others need a check on a device.
  - Offline translation: ML Kit gives no download progress, size or cancel, and offline quality is lower than Azure (it translates through English).
  - Photo translation: text on curved or busy backgrounds is covered with one flat colour, and vertical Chinese or Japanese is drawn flat.
- **Cleanup pass (merged in #139):** tests that only checked copies of app logic, the unused OkHttp client, 16 unused UI text keys and four old docs are removed, CI now runs the screenshot check, and this README is reorganised for visitors. See the [roadmap](docs/ROADMAP.md) "Cleanup pass".
- **Cleanup follow-up (merged in #143).** The rate limiter's persisted scope names have a regression test. The privacy and screenshot testing docs reflect the current cleanup targets and CI settings.
- **Review card fix (merged in #150).** After a grade, the next flashcard no longer shows its answer for a moment while it turns back to the question.
- **Dependabot triage (merged in #159).** The safe part of the December Dependabot PRs is in (@typescript-eslint 8.75), #152–#157 are closed, and `.github/dependabot.yml` now ignores the versions the pinned stack cannot build, so they stop coming back.
- **Hilt 2.57.2 (merged in #164).** The Hilt Gradle plugin now comes from the version catalog, so it always matches the Hilt library.
- **mockito-core 5.23.0 (merged in #166).** The version catalog now pins the mockito-core that mockito-kotlin 6.4.0 uses (issue #165). Since #191 it is 5.25.0; keep it at or above the version mockito-kotlin asks for.
- **Dependency batch, January 2027 (merged in #191).** Takes the five safe Dependabot updates (#185, #186, #188, #189, #190) in one pull request, and Roborazzi 1.60.0 instead of 1.84.0 (#187), which the Kotlin 2.0 compiler cannot read. `.github/dependabot.yml` now also ignores Roborazzi 1.61+, AGP 9, Gradle 9 and play-services-auth 22. The Azure Speech SDK changed (1.53.2), so try speech on a phone in the next tester build. See the [roadmap](docs/ROADMAP.md) "Dependabot triage".
- **Second dependency batch (merged in #198).** ts-jest 29.4.16 (#192), Robolectric 4.18.1 (#193), Gradle 8.14.9 (#194) and org.json 20261213 for tests (#196) in one pull request. Hilt 2.61 (#195) and MaterialKolor 6.1.0 (#197) cannot be built here and are now ignored. Dependabot runs monthly and groups the small updates.
- **Saving GitHub Actions minutes (16 Dec 2026).** The account is close to its monthly Actions minutes, so agents follow the rules in [AGENTS.md §5](AGENTS.md): one PR per round, test locally before pushing, `[skip ci]` on docs-only commits.
- **Offline and photo translation plan (merged in #168).** The FYP observer suggested translation without internet and Google Lens-style photo translation. The plan is in [docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md](docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md): on-device ML Kit translation as the offline fallback (text only; English, Chinese and Japanese packs that users download or delete), OpenCC for Hong Kong and Taiwan characters, and a photo screen that draws each translation over its original text. Nothing is built yet. The owner agreed with all ten recommended answers in the plan's §7 on 2026-12-19.
- **Offline text translation, Round 1 (merged in #169).** With no internet, typed text is translated on the phone by Google ML Kit, and Azure network errors fall back to it too ([ADR 0009](docs/adr/0009-on-device-translation-offline-fallback.md)). Settings > Offline languages downloads and deletes the English, Chinese and Japanese packs (Wi-Fi only by default). OpenCC gives Hong Kong and Taiwan characters; offline Cantonese is standard written Chinese. Speech, listening and live conversation say "Needs internet". Offline results show "Offline translation by Google" and are saved to history with `engine: "on_device"` (no rules change). The phone checks in the plan ("Round 1 as built") are still to do.
- **Photo translation overlay, Round 2 (merged in #177).** For signed-in users, the Translate camera button opens a Photo translation screen that draws each translation over its original text, online (Azure, one batch call per photo) and offline (phone). Translated / Original toggle, pinch zoom, a text list, and a sheet per block with Copy, Speak, Save to history and Use in Translate. Guests keep the old behaviour. Details and the phone checks are in the plan ("Round 2 as built"). Its 4 screenshots are recorded; it still needs a phone try.
- **In progress:** nothing on `main`. Open work is in draft pull requests on GitHub.
- **Next:** try both rounds on the 3.2.0 tester build (the checks in the [plan](docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md)). Also: release 3.2.0 on Google Play once both history indexes show "Enabled" ([release checklist](docs/GOOGLE_PLAY_RELEASE_CHECKLIST.md)). Two cleanup items need a local Android build: merging the "Profile" and "My profile" screens, and shrinking the old Detekt baseline. After that, the "Later" items in the [roadmap](docs/ROADMAP.md) (they need a backend deploy or paid calls, so only with the owner's approval).

Dependency maintenance keeps the current Android Gradle plugin, SDK and Kotlin versions. The backend uses Firebase Admin 14 with its modular imports, and Jest uses Node VM modules for the SDK's ESM dependencies. See [AGENTS.md](AGENTS.md) for the Android upgrade boundary.

## Contributing

- **Rules:** [AGENTS.md](AGENTS.md) is the single source of rules for people and AI agents. `CLAUDE.md` and `.github/copilot-instructions.md` only point to it. Before you finish, follow its end-of-task checklist: the §3 folder table if folders changed, the docs-accuracy-audit skill, UI text in all 17 languages, the unit tests, debug build, Detekt and screenshot checks, and the audit table. A workflow that is likely to recur goes in a shared skill under `.github/skills/`.
- **Adding UI text** (full steps in `.github/skills/ui-text-localization/SKILL.md`): add the key to `enum class UiTextKey` in `UiTextCore.kt`, add the English text to the matching base list in the same order, use capitalised placeholders such as `{Coins}`, add the key to all 16 locale maps in `model/ui/strings/translations/`, use it with `t(UiTextKey.YourKey)`, and run `UiTextAlignmentTest` and `UiTextCompletenessTest`.
- **Backend dependencies:** keep `fyp-backend/functions/package-lock.json` committed. Change `package.json` on purpose and run a clean `npm install`; avoid `npm audit fix --force`, which can suggest Firebase downgrades that break deploy analysis.
- **Good to know:**
  - The Learning and Word bank screens show a language only after you have translation history in it.
  - `SharedHistoryDataSource` gives History, Learning and Word bank one shared Firestore listener, with language counts cached and refreshed after 5 seconds of quiet.
  - The manifest sets `android:allowBackup="false"`, so app data is not backed up to the cloud or another device.
  - Debug builds include LeakCanary, which shows a notification with a leak trace when it finds a memory leak.

<details>
<summary>Data models and Firestore collections</summary>

**Key entities:**
- `TranslationRecord`: one translation (source and target, languages, mode, session, timestamp)
- `UserSettings`: preferences (language, font scale, theme, palette, voice, history limit, notifications)
- `QuizAttempt`: a full quiz with answers, scores and timestamps
- `FavoriteRecord` / `FavoriteSession`: bookmarks and saved conversations
- `CustomWord`: user-defined vocabulary
- `HistorySession`: Live Conversation metadata
- `PublicUserProfile`: searchable profile (username, `isDiscoverable`)
- `FriendRequest`, `FriendRelation`, `FriendMessage`, `SharedItem`: friend system models

**Firestore collections:**
- `users/{uid}/history`: translation records
- `users/{uid}/sessions`: Live Conversation sessions
- `users/{uid}/profile/settings`: user settings
- `users/{uid}/profile/public`: public profile (username, isDiscoverable)
- `users/{uid}/learning_sheets/{pair}`: generated content per language pair
- `users/{uid}/quiz_attempts/{attemptId}`, `users/{uid}/quiz_stats/{pair}`: quiz data
- `users/{uid}/generated_quizzes/{pair}`: cached quiz questions
- `users/{uid}/user_stats/coins`: coin balance
- `users/{uid}/user_stats/language_counts`: per-language history record counts
- `users/{uid}/favorites/{favoriteId}`, `users/{uid}/favorite_sessions/{sessionId}`: bookmarks
- `users/{uid}/word_banks/{pair}`, `users/{uid}/custom_words/{wordId}`: vocabulary
- `users/{uid}/friends/{friendUid}`, `users/{uid}/shared_inbox/{itemId}`, `users/{uid}/blocked_users/{blockedUid}`: friend system
- `users/{uid}/shared_inbox/{itemId}/content/body`: a shared item's full content
- `users/{uid}/fcm_tokens/{token}`: notification tokens (pruned after 60 days)
- `users/{uid}/last_awarded_quiz/{pair}`, `users/{uid}/quiz_versions/{pair}`, `users/{uid}/coin_awards/{versionKey}`: server-side anti-cheat state
- `usernames/{username}`, `user_search/{uid}`: username registry and search index
- `friend_requests/{requestId}`, `chats/{chatId}/messages/{messageId}`: requests and messages
- `rate_limits/{docId}`: server-side rate limiting
- `feedback/{feedbackId}`: user feedback
</details>

## Security and privacy

- Firestore security rules protect all user data; coins, palettes and limits are decided on the server.
- API keys stay in Cloud Functions and are never in the app; App Check guards every callable.
- Audio is used only for recognition and is not stored.
- Signing out and deleting the account clear the on-device caches; account deletion requires sign-in within five minutes and removes private records, friend requests and reciprocal friendships. Messages and materials already shared with other users can remain.
- Profile visibility (public or private) and blocking, enforced in Firestore rules.
- FCM tokens are pruned after 60 days, and release builds are obfuscated with ProGuard.
- More in [PRIVACY_AND_COMPLIANCE.md](docs/PRIVACY_AND_COMPLIANCE.md).

**Last updated:** December 11, 2026
