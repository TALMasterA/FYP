# Plan: offline text translation and Lens-style photo translation

Status: **Round 1 (offline text translation) merged in #169; Round 2 (photo
overlay) merged in #177; Round 3 (release 3.2.0) merged in #179, tester build sent
2026-12-26.** Written 2026-12-19 after a talk with the owner
about two ideas from the FYP observer. On 2026-12-19 the owner agreed with
every recommended answer in §7, so those answers are now decisions. The phone
checks for both rounds are still to do; see "Round 1 as built" and "Round 2 as
built" below.

1. Translation that works without internet.
2. Photo translation like Google Lens, where the translation is drawn on top of
   the original sentences in the photo.

Choices the owner has already made:

- Offline mode covers **text only**: typed text and text read from a photo.
  Speech (mic, continuous conversation) and listening (text to speech) still
  need internet.
- First languages: **Cantonese / Chinese, English and Japanese.**
- Language packs are **not shipped inside the app**. Users download a pack when
  they need it, and can delete it, from a settings screen.

File paths marked *(new)* do not exist yet; they are where the code is planned
to go.

## 1. Current state (checked in the code on 2026-12-19)

**Text translation is online only.**
`SpeechViewModel.translate()` → `TranslateTextUseCase` →
`TranslationRepository` (bound to `FirebaseTranslationRepository` in
`data/di/DaggerModule.kt`) → `CloudTranslatorClient` → the `translateText`,
`translateTexts` and `detectLanguage` callables → Azure Translator.

- `FirebaseTranslationRepository` checks `TranslationCache` first (30 days,
  memory plus disk). So a sentence that was translated before already works
  offline today, but only if it is exactly the same text and language pair.
- `CloudTranslatorClient` retries 3 times with a 30-second timeout. With no
  network, a user waits a long time before seeing an error.
- Translation needs a signed-in user (`SpeechStatusLoginRequired`), because the
  callables need Firebase Auth and App Check.
- The server maps `zh-HK` to Azure `yue` (written Cantonese) and `zh-TW` to
  `zh-Hant` (`fyp-backend/functions/src/helpers.ts`). So online "Cantonese" output
  is real written Cantonese (嘅, 咗, 唔).
- `translateTexts` allows 20 requests per 10 minutes per user, up to 800 texts
  and 50,000 characters per request (`fyp-backend/functions/src/translation.ts`).

**Photo translation only fills the text box.**
`ImageSourceDialog` → `CameraCaptureScreen` (CameraX) or the gallery →
`SpeechViewModel.recognizeTextFromImage()` → `RecognizeTextFromImageUseCase` →
`MLKitOcrRepository`.

- OCR is already **on-device and offline**: bundled ML Kit Text Recognition v2
  16.0.1 with Latin, Chinese, Japanese and Korean models. `OcrScript.forLanguage`
  picks the recognizer from the "From" language.
- `MLKitOcrRepository` keeps each block's text and `boundingBox`
  (`model/OcrResult.kt`, `TextBlock`), but the ViewModel only uses the joined
  text: it puts it in the source box and the user taps Translate. The positions
  are thrown away.

**Offline detection is UI only.**
`core/connectivity/ConnectivityObserver.kt` has `rememberConnectivityState()`, a
Composable used by `AppNavigation` to show `OfflineBanner`. It checks
`NET_CAPABILITY_INTERNET` but not `NET_CAPABILITY_VALIDATED`, so a Wi-Fi with a
login page (captive portal) counts as "online". Repositories and ViewModels have
no way to ask whether the phone is online.

**Stack limits that matter here** (AGENTS.md §2): Kotlin 2.0.21, AGP 8.13.2,
compileSdk 36, minSdk 26. Kotlin 2.0 reads library metadata only up to 2.1, so new
libraries must not need a newer Kotlin. Java libraries are fine.

## 2. Feature 1: offline text translation

### 2.1 How it works for the user

- When the phone is online, translation works exactly as now (Azure). Nothing
  changes for online users.
- When the phone is offline, typed text and photo text are translated on the
  phone, if the needed language packs are downloaded.
- If a pack is missing, the user sees a clear message: "To translate Japanese to
  English without internet, download Japanese in Offline languages." The message
  has a button that opens the Offline languages screen.
- The mic, continuous conversation and the speaker (listen) buttons are
  disabled while offline, with the text "Needs internet". (AGENTS.md §4: do not
  show the state by colour alone, so the label is needed.)
- An offline result has a small label under it: "Offline translation by Google".
  This is required by Google's attribution rules (see §2.8), and it also tells
  the user why the quality may be lower.

### 2.2 Engine: Google ML Kit on-device Translation

**Choice:** `com.google.mlkit:translate:17.0.3` (the newest release; last
updated August 2024 with 16 KB page support). It is a Java/Android library with
no Kotlin metadata problem, so it fits the pinned stack.

Why ML Kit:

- It is free and has no usage limit, so it adds no paid calls (AGENTS.md §8
  "No new paid calls").
- Packs are downloaded at runtime, one per language, and can be deleted.
  This matches the owner's wish: the app ships with no packs.
- The app already uses ML Kit for OCR, so the team already knows the API.

What it cannot do (from Google's docs):

- It is "intended for casual and simple translations". Quality is lower than
  Azure, which is why Azure stays the main engine.
- It has one Chinese language, `zh` ("Chinese"), with no script or region and
  **no Cantonese**.
- It translates through English. Japanese → Chinese becomes
  Japanese → English → Chinese, which can lose meaning.
- It can be used only in apps for phones, tablets and computers (fine for us).

Other options looked at and not chosen:

| Option | Why not |
| --- | --- |
| Azure offline containers / Azure on-device | Needs an Azure commercial agreement, approval and large models. Not possible for this project. |
| Run an open model on the phone (for example an NLLB or Opus-MT model with ONNX Runtime) | Better Chinese support, but each model is hundreds of MB, needs a native runtime and is much more work to keep fast. Too big for the gain. |
| Gemini Nano / Android AICore | Works only on a few new phones and is not a translation API. |

### 2.3 Chinese, Cantonese and Traditional characters

The app has three Chinese languages: `zh-HK` (shown as "Cantonese"), `zh-TW`
(Traditional Chinese) and `zh-CN` (Simplified Chinese). ML Kit has one `zh`
model. The plan:

- **One "Chinese" pack serves all three.** The Offline languages screen shows
  it once, as "Chinese (Cantonese, Traditional, Simplified)".
- **Output.** ML Kit's Chinese output is expected to be Simplified (Google's
  docs do not say; Phase 1 part 1 checks this on a phone). We convert it on the
  phone with **OpenccJava** (`io.github.laisuk:openccjava:1.6.1`):
  - `zh-HK` target: Simplified → Hong Kong Traditional (OpenCC `s2hk`).
  - `zh-TW` target: Simplified → Taiwan Traditional with Taiwan phrases
    (`s2twp`).
  - `zh-CN` target: no conversion.
- **Input.** ML Kit may handle Traditional input worse than Simplified.
  Part 1 tests both, and if Simplified input gives better results, we convert
  `zh-HK` and `zh-TW` input to Simplified first (`hk2s`, `tw2sp`).
- **Honest label.** Offline "Cantonese" output is **standard written Chinese
  in Hong Kong characters, not written Cantonese**. Online it stays real
  written Cantonese (Azure `yue`). The Offline languages screen and the
  offline result label say this in one short line.

Why OpenccJava:

- Pure Java 8 bytecode, **no dependencies**, MIT licence. The jar is 1.4 MB and
  holds the full OpenCC dictionaries, including the Hong Kong and Taiwan
  variants.
- OpenCC converts by phrase, not only by character, so cases like 头发 → 頭髮
  and 发展 → 發展 come out right. A character-only table gets many of these
  wrong.
- It works offline and needs no download.

Other options looked at:

| Option | Why not |
| --- | --- |
| `android.icu.text.Transliterator` ("Hans-Hant") | Built into Android, but only from API 29 (our minSdk is 26), and it maps mostly by character with no Hong Kong forms. |
| `opencc4j` (com.github.houbb) | Also phrase-based, but pulls in `jieba-analysis`, `heaven` and `nlp-common`, so it is much bigger. |
| Native OpenCC through JNI | Fast, but needs native builds for every ABI. Not worth it for short texts. |

Risk to check in part 1: OpenccJava uses `java.nio.file` and streams, which
exist on Android from API 26, and its first load reads a 2.5 MB JSON
dictionary. We load it once, lazily, on `Dispatchers.Default`, and keep it in
memory while the app runs.

### 2.4 Language packs: download, delete, storage

- ML Kit downloads and stores the models itself, in the app's private storage.
  They are removed when the app is uninstalled or its data is cleared. We do
  not choose the folder.
- `RemoteModelManager` gives: the list of downloaded models, download (with
  `DownloadConditions`, for example Wi-Fi only) and delete.
- ML Kit gives **no download progress and no exact size**. The screen shows a
  spinner while downloading and an approximate size (about 30 MB per language
  is the figure usually quoted; part 1 measures it on a phone and the screen
  uses the measured number).
- Pack state is **per phone, not per account**. It is not saved in Firestore or
  DataStore; the app asks ML Kit each time. This fits AGENTS.md §8 (DataStore
  only for non-authoritative local state) and needs no Firestore rules change.
- English: ML Kit pivots through English, so English must be present for every
  offline pair. Part 1 checks whether English is built in or needs its own
  download. If it is built in, the screen shows it as "Built in" with no Delete.
  If not, downloading Chinese or Japanese also downloads English.

### 2.5 Offline detection and fallback

New `ConnectivityMonitor` *(new, `core/connectivity/ConnectivityMonitor.kt`)*: a
Hilt `@Singleton` with a `StateFlow<Boolean>` from `ConnectivityManager`
callbacks, using `NET_CAPABILITY_VALIDATED` so a captive portal counts as
offline. `rememberConnectivityState()` and `OfflineBanner` switch to it, so the
UI and the data layer always agree.

New `HybridTranslationRepository` *(new, `data/repositories/`)* implements
`TranslationRepository` and wraps the current `FirebaseTranslationRepository`.
DI binds the hybrid one. The rule for each request:

1. **Cache first.** Look in `TranslationCache` (Azure results). A hit is used
   even offline, and it is the best quality.
2. **Online** (validated network): call Azure as now.
   - If Azure fails with a network error (`UNAVAILABLE`, `DEADLINE_EXCEEDED`,
     an `IOException`) or the service is busy or rate-limited, and the packs are
     there, translate on the phone instead.
   - If Azure fails for another reason (invalid input, not signed in, language
     not supported), show that error as now. No fallback, so real bugs stay
     visible.
3. **Offline**: go straight to the on-device engine. Do not call Azure at all,
   so there is no 90-second wait from 3 retries of 30 seconds.
4. **On-device results are not written to `TranslationCache`.** Otherwise a
   weaker offline result would be returned for 30 days, even online. If later
   we want an offline cache, it gets its own key prefix.

**Auto-detect ("auto" From language) offline.** Azure detection is online only.
For the three offline languages, a simple script check is enough and needs no
library: kana present → Japanese; Han characters → Chinese; Latin letters →
English. Anything else asks the user to pick the From language. (ML Kit
Language ID, `com.google.mlkit:language-id:17.0.6`, is the upgrade path if more
offline languages are added later.)

**New parts in the data layer** (all *(new)*):

- `data/offline/OnDeviceTranslator.kt`: an interface plus `MlKitOnDeviceTranslator`.
  It keeps one ML Kit `Translator` per language pair, closes them when the app
  no longer needs them, and maps ML Kit errors to `UiTextKey`s (AGENTS.md §4:
  repositories return keyed errors, never English text).
- `data/offline/LanguagePackRepository.kt`: list, download and delete packs; a
  `StateFlow` of pack states for the screen.
- `data/offline/ChineseScriptConverter.kt`: wraps OpenccJava (`s2hk`, `s2twp`,
  and the reverse if part 1 needs it).
- `domain/offline/` use cases for the screen (get packs, download, delete).

**History and coins.** Offline translations are saved to history like online
ones. Firestore queues the write and sends it when the phone is back online
(the app already has a 50 MB Firestore cache). The record gets one extra field,
`engine: "on_device"`, so the app can mark it. The history rules
(`fyp-backend/firestore.rules`, `isValidHistoryRecord`) check required fields but
allow extra ones, so **no rules change and no backend deploy**. Coins do not
change: they are still only awarded by the server for quizzes.

### 2.6 UI: the Offline languages screen

- **Where:** Settings → a new `ListRow` "Offline languages" in the Learning
  section, under Voice settings (`LearningSection` in
  `screens/settings/SettingsSections.kt`), opening a new screen *(new, `screens/settings/OfflineLanguagesScreen.kt`)*.
  The "pack missing" message on Translate links here too.
- **Layout:** `StandardScreenScaffold`, a short intro ("Translate typed text and
  photos without internet. Speech still needs internet."), then a `ListGroup`
  with one row per language:
  - English: "Built in" (or the same row as the others, see §2.4).
  - Chinese (Cantonese, Traditional, Simplified): about 30 MB, Download.
  - Japanese: about 30 MB, Download.
- **Row states:** Not downloaded (Download button), Downloading (spinner and
  Cancel), Downloaded (a check icon, the word "Downloaded" and a Delete button),
  Failed (error text and Retry). State is shown with an icon and a word, not
  colour alone.
- **Delete** asks first with the shared `ConfirmationDialog` ("Delete
  Japanese? You can download it again later.").
- **Wi-Fi only:** a `SettingsRow` switch "Download over Wi-Fi only", on by
  default. Its value is a local setting in DataStore (non-authoritative).
- **Footer:** the line that offline Cantonese gives standard written Chinese in
  Hong Kong characters, and the Google attribution line.
- All new text uses `UiTextKey` in all 17 languages (AGENTS.md §4,
  ui-text-localization skill). The screen is stateless so Roborazzi can take
  screenshots of each state, plus one at 200% font.

### 2.7 UI changes on Translate

- Offline and both packs present: Translate works; the result has the
  "Offline translation by Google" label.
- Offline and a pack missing: the inline message from §2.1 with an "Offline
  languages" button.
- Offline: mic, continuous conversation and listen buttons are disabled with
  "Needs internet".
- The language pickers do not hide any language offline; the message explains
  what is needed instead. (Hiding languages would be confusing when the user
  goes back online.)

### 2.8 Google attribution

ML Kit's usage rules say apps must follow the Google Cloud Translation
attribution rules: show "Powered by Google Translate" (or the approved text
style) next to the translation results, make clear that the text is an
automatic translation, and mention it in the app's description and help.
So:

- The offline result label (§2.1), in the photo result (§3), and a line on the
  Offline languages screen.
- A line in the Help & Notes screen and in the Play Store description.
- `docs/PRIVACY_AND_COMPLIANCE.md` gets a row: offline translation runs on the
  phone; packs are downloaded from Google. Check whether ML Kit sends usage
  data, and update the Play Data safety form if it does.

## 3. Feature 2: photo translation drawn on the photo (like Google Lens)

### 3.1 How it works for the user

1. On Translate, the camera button opens the same choice as now (camera or
   gallery).
2. After the photo, a new **Photo translation** screen *(new,
   `screens/speech/PhotoTranslateScreen.kt`)* shows the photo with every block of
   text covered by its translation, in the same place, at a size that fits.
3. A toggle switches between **Translated** and **Original**, so the user can
   compare.
4. Tapping a block opens a bottom sheet with the original text, the
   translation, Copy, Listen (online only), "Save to history" and "Use in
   Translate".
5. A **Text list** button shows all blocks as a plain list (original →
   translation). This is also the accessible view: TalkBack cannot read text
   drawn on a picture.
6. "Use all text in Translate" keeps today's behaviour (the joined text goes to
   the source box), so nothing the user knows is lost.

This works online (Azure) and offline (on-device, with packs), because OCR is
already on the phone.

### 3.2 Pipeline

1. **Load the image** on `Dispatchers.Default`. Respect EXIF rotation.
   Downscale very large photos (long edge over about 3,000 px; tune on a phone)
   to save memory. Keep the same `Bitmap` for OCR and drawing, so the
   coordinates match.
2. **OCR** with the current recognizer choice (`OcrScript.forLanguage`). Change
   `MLKitOcrRepository` and `TextBlock` to also keep each block's lines, each
   line's `boundingBox`, `cornerPoints` and `angle` (ML Kit Text v2 has these).
   This is a small, compatible change to existing code.
3. **Group:** one block = one paragraph = one translation unit. Translating
   whole blocks gives much better sentences than translating line by line,
   because one sentence often wraps over several lines. Lines are joined with a
   space for Latin text and with nothing for Chinese and Japanese. Very small or
   empty blocks are skipped.
4. **Translate all blocks in one call:** `translateBatch` → one `translateTexts`
   callable online (one rate-limit count per photo), or a loop over the
   on-device translator offline.
5. **Draw** (*(new)* `screens/speech/photo/TranslationOverlayRenderer.kt`), on a
   copy of the bitmap with `android.graphics.Canvas`:
   - **Cover:** for each block, fill the union of its line boxes, slightly
     padded and rotated by the line angle, with the **background colour**,
     taken as the median colour of a thin ring of pixels just outside the box.
     The median ignores the text strokes themselves.
   - **Text colour:** black or white, whichever has the higher contrast with
     the background (WCAG contrast ratio).
   - **Fit:** lay out the translation with `StaticLayout` inside the block's
     box. Start at the original line height and shrink (binary search) down to a
     minimum size. If it still does not fit at the minimum size, let the box grow
     downward, and if that hits the next block, cut the text with "…" (the full
     text is in the bottom sheet and the Text list).
6. **Show** the result bitmap with pinch zoom, and keep the original for the
   toggle.

Drawing into a bitmap (instead of Compose `Canvas` over the image) was chosen
because it keeps the photo and the text together when zooming, it can later be
saved or shared as one image, and the pure layout maths (§3.3) can be tested on
the JVM.

### 3.3 Code shape

- Pure functions, unit-tested on the JVM *(new, `screens/speech/photo/OverlayLayout.kt`)*:
  join lines into a block's text, choose the text colour from the background,
  find the font size that fits (with a fake text measurer), and the box growth
  and "…" rule.
- `TranslationOverlayRenderer` does the Android drawing using those functions.
- `PhotoTranslateViewModel` *(new)* runs OCR → translate → draw and exposes a
  `StateFlow` UI state (Loading, Ready with blocks, Error with a `UiTextKey`).
  `SpeechViewModel` is already large (602 lines), so the photo flow gets its own
  ViewModel, as `TranslateToolsViewModel` did in Phase 3.
- `PhotoTranslateScreen` is stateless (takes the state and callbacks) so
  Roborazzi can screenshot it with a sample bitmap.

### 3.4 Limits to accept and write down

- Vertical Japanese and Chinese text (top to bottom) is read by ML Kit, but
  drawing horizontal translations into tall narrow boxes looks poor. First
  version: draw it horizontally over the box, smaller; note it as a known
  limit.
- Curved text, very busy backgrounds (photos behind text) and text on
  gradients: the single background colour will show as a patch. That is
  normal for this kind of feature.
- Handwriting: ML Kit OCR is made for printed text.
- Mixed languages in one photo: the recognizer follows the From language, as
  now.

### 3.5 Live camera (later)

Not in the first version. Later, a live mode would use CameraX `ImageAnalysis`,
run OCR a few times a second, reuse translations of text it has seen, keep the
boxes steady between frames, and use the **on-device** engine only, so a live
view does not send many Azure requests. It needs its own plan after the still
photo version is tried on a phone.

## 4. Risks and limits

| Risk | What we do |
| --- | --- |
| Offline quality is lower, and Japanese ↔ Chinese goes through English | Azure stays the main engine; offline results carry a label; test real sentences in part 1. |
| Offline "Cantonese" is not written Cantonese | Say so on the screen and under results; online stays Azure `yue`. |
| ML Kit Chinese output script is not documented | Check in part 1 before building the screen; OpenCC handles either case. |
| No download progress or size from ML Kit | Spinner and a measured size estimate. |
| OpenccJava on Android API 26 (`java.nio.file`, 2.5 MB dictionary load) | Part 1 runs it on a phone; load once, lazily, off the main thread. |
| App size grows (ML Kit translate code, the 1.4 MB OpenCC jar) | Measure the release APK per ABI before and after; the ABI splits already help. |
| Photo translation uses more Azure characters online | One batch call per photo, inside the existing rate limits and monthly allowance; no new callable. |
| A slow Wi-Fi with a login page looks online | `NET_CAPABILITY_VALIDATED` plus fallback on network errors. |
| Large photos use a lot of memory | Downscale before OCR and drawing; recycle bitmaps when leaving the screen. |
| Google's usage rules change | Keep the attribution in one place so it is easy to update. |

## 5. Build order (small, batched PRs)

Following AGENTS.md §5 (one draft PR per round, parts as commits, test locally
before pushing):

| Round | PR | What is in it |
| --- | --- | --- |
| 0 | This PR | The plan (docs only). |
| 1 | Offline text translation | Part 1: a short phone check (Chinese output script, Traditional input, English pack, real pack size, OpenccJava on API 26), written into this doc. Part 2: ADR 0009 (on-device translation as offline fallback; ML Kit and OpenccJava), the dependencies, `ConnectivityMonitor`, `OnDeviceTranslator`, `LanguagePackRepository`, `ChineseScriptConverter`, `HybridTranslationRepository`, with unit tests. Part 3: the Offline languages screen, the Translate screen offline states, the `engine` history field, UI text in 17 languages, screenshots, docs (AGENTS.md §2 table, ARCHITECTURE_NOTES, PRIVACY_AND_COMPLIANCE, Help text). |
| 2 | Photo translation overlay | OCR keeps lines and corner points; `OverlayLayout` with tests; renderer; `PhotoTranslateViewModel` and screen; Text list and bottom sheet; Translate's camera button opens it; screenshots; docs. |
| 3 | Release 3.2.0 | Version bump (minor, so onboarding does not show again), tester build through Firebase App Distribution, then Google Play. |
| Later | Ideas, each with its own plan | Live camera translation; save or share the translated photo; more offline languages; offline for guests. |

Each round is tried on the owner's phone before the next one starts.

### Round 1 as built (#169)

Built as planned in §2, with these changes and open points:

- **Part 1 (phone check) is not done yet.** The code works whichever way the
  answers fall: Chinese input is always given to the model in Simplified
  (`hk2s`, `tw2sp`, `t2s`) and the output is always converted to the target
  script (`s2hk`, `s2twp`, `t2s`), which leaves text already in that script
  unchanged. English is downloaded with the first language if ML Kit does not
  list it, and it is never offered for deletion. The screen shows "About 30 MB"
  until the real size is measured.
- **No Cancel** while a pack downloads: ML Kit has no cancel call. A Wi-Fi-only
  download off Wi-Fi shows "Waiting for Wi-Fi".
- **Between Chinese variants** (for example zh-CN → zh-HK) offline, only the
  script is converted, and no pack is needed.
- **Offline auto-detect** maps Han text with Traditional characters to zh-HK
  and other Han text to zh-CN.
- **Live conversation** (the "Switch to conversation" button) is also off
  offline, with "Needs internet", because it is speech.
- **Help:** the Help screen has an "Offline languages" section with the
  attribution line. The Play Store description line is for the owner to add
  at the 3.2.0 release.
- **Not done in Round 1:** the history list does not show the `engine` mark
  yet (the field is saved); batch translation (chat) stays online only.

Phone checks for the owner (Round 1):

1. Settings > Offline languages: download Japanese on Wi-Fi; English comes
   with it. Note the real size (Android Settings > Apps > TalknLearn >
   Storage, before and after).
2. Turn the Wi-Fi-only switch on, use mobile data, download Chinese: the row
   should say "Waiting for Wi-Fi". Turn the switch off and try again.
3. Airplane mode, Translate: English → Japanese, Japanese → English,
   English → Cantonese, Cantonese → English, Japanese → Traditional Chinese.
   Check that the result says "Offline translation by Google", that Cantonese
   output is in Hong Kong characters, and that the mic, Speak and conversation
   buttons say "Needs internet".
4. Airplane mode with a missing pack (delete Japanese): the card with the
   "Offline languages" button should appear.
5. Airplane mode, "Detect language": Japanese, Chinese and English text.
6. Translate a few sentences offline, then go online: they should appear in
   history once synced.
7. A Wi-Fi with no internet (or a login page): Translate should still work on
   the phone.
8. Time the first offline Chinese translation after the app starts (OpenCC
   loads its dictionary then).

### Round 2 as built (photo overlay)

Built as planned in §3, with these changes and open points:

- **Code:** `screens/speech/photo/`: `OverlayLayout` (pure maths: joining
  lines, text colour, fitting, box growth and "…", photo scaling, EXIF
  rotation), `PhotoBlocks` (OCR blocks to translation units, one batch call),
  `PhotoLoader` (decode, EXIF, long edge at most 2,560 px),
  `TranslationOverlayRenderer` (draws into a copy of the bitmap),
  `PhotoTranslationPipeline` (read → translate → draw, testable with fakes),
  `PhotoTranslateViewModel` and `PhotoTranslateScreen`.
- **OCR:** `TextBlock` now keeps `lines` (`TextLine` with a plain `TextBox`
  and `angle`), and `MLKitOcrRepository` reads a `Bitmap` too, so the boxes
  match the bitmap that is drawn on. Corner points are not kept: the axis-aligned
  line boxes are enough for the fill, and the text is tilted by the median line
  angle (only up to 30°; steeper text is drawn flat).
- **Batch translation offline:** `HybridTranslationRepository.translateBatch`
  now works offline (saved Azure result first, then the phone; the first keyed
  error, such as a missing pack, stops the batch as a `LocalizedException`).
  Online it is still one Azure call. Chat "translate all" uses the same path,
  so it also works offline now.
- **Who sees it:** signed-in users. Guests keep the old behaviour (the text goes
  into the box), because translation needs sign-in (§7, decision 4).
- **Screen:** shown in place of Translate (like the camera), not as a new route,
  so "Use in Translate" and "Use all text in Translate" can fill the Translate
  box directly. Each block has an invisible tap target over the photo, which
  also gives TalkBack the translation. The text list replaces the photo (top
  bar button). The block sheet has Copy, Speak (online only), Save to history
  and Use in Translate.
- **History:** a block is saved only on "Save to history" (decision 7), as a
  `discrete` record, with `engine: "on_device"` when offline. With "Detect
  language" the block's language is detected first, because the history rules
  need a real language code; if it cannot be found the user is asked to choose
  the From language. No rules change.
- **Not done:** bitmaps are not recycled by hand (they are dropped with the
  state and freed by the garbage collector); vertical text is drawn flat
  (§3.4); live camera stays for later (§3.5).

Phone checks for the owner (Round 2):

1. Signed in, Translate > camera: photograph an English notice with From
   English, To Cantonese. The translation should cover each block of text, in
   black or white, whichever reads better.
2. Switch Translated / Original; pinch to zoom and pan.
3. Tap a block: the sheet shows the original and translation; try Copy, Speak,
   Save to history (then check History) and Use in Translate.
4. Text list (top bar button), then back to the photo; the phone's Back button
   should close the sheet, then the list, then the screen.
5. A Hong Kong menu or street sign (Traditional), a Japanese label, a dark
   background, a photo taken sideways, and a very large photo from the gallery.
6. Airplane mode with the packs downloaded: the result says "Offline translation
   by Google". Delete a pack: the screen shows the "Offline languages" button.
7. "Detect language" as From, then Save to history on a block.
8. Signed out: the camera still puts the text in the box, as before.

## 6. Testing

**On the JVM (part of `testDebugUnitTest`):**

- `HybridTranslationRepository` with fakes: cache hit offline; online success;
  online network error → on-device; online "invalid argument" → no fallback;
  offline with a missing pack → the keyed "pack missing" error; on-device
  results are not cached.
- The script check for offline auto-detect.
- `ChineseScriptConverter` with real OpenccJava (it is pure Java, so it runs in
  unit tests): known phrases for `s2hk` and `s2twp` (for example 头发, 发展,
  软件 → 軟件 for Hong Kong and 軟體 for Taiwan).
- `LanguagePackRepository` state changes with a fake model manager.
- `OverlayLayout`: text colour choice, font fitting, box growth and "…".
- `UiTextCompletenessTest` and `UiTextAlignmentTest` for the new keys.
- Roborazzi: Offline languages screen in every row state and at 200% font;
  Translate offline states; Photo translation screen with a sample bitmap.

**On a real phone (cannot be tested on the JVM or in CI):**

- Download, cancel, delete and re-download each pack; Wi-Fi-only switch on
  mobile data.
- Airplane mode: typed text, photo text, the "pack missing" message, disabled
  speech buttons, and history records that sync when back online.
- A Wi-Fi with a login page (or Wi-Fi with no internet).
- Photo overlay on real things: a Hong Kong menu or street sign (Traditional),
  a Japanese product label, an English notice, a dark background, a rotated
  photo, a very large photo.
- App size per ABI, memory on a large photo, and first-use speed of the
  OpenCC dictionary.

## 7. Decisions (were open questions)

The owner agreed with every recommended answer below on 2026-12-19. Later work
follows them; change one only with the owner's say-so, and write the change
here.

1. **One "Chinese" pack for Cantonese, Traditional and Simplified, with
   Cantonese giving standard written Chinese in Hong Kong characters offline?**
   Agreed: yes. ML Kit has no Cantonese, and this is the honest best
   option.
2. **When online and a pack is downloaded, which engine?** Agreed: Azure,
   because it is better and gives real written Cantonese. The phone engine is
   only for offline and for network or busy errors.
3. **Download over Wi-Fi only by default?** Agreed: yes, with a switch to
   allow mobile data.
4. **Offline translation for guests (not signed in)?** Agreed: not in
   Round 1. Keep the current "sign in to translate" rule so history and the
   learning features keep working the same way; look again later.
5. **Save offline translations to history (with `engine: "on_device"`)?**
   Agreed: yes. No rules change is needed.
6. **Photo translation online: one `translateTexts` call per photo, using the
   existing allowance?** Agreed: yes. It is not a new paid call type, but
   it uses more characters than one typed sentence.
7. **Photo translation and history:** save automatically, or only when the
   user taps "Save to history" on a block? Agreed: only on tap. A whole
   menu as one history record makes poor learning material.
8. **The camera button on Translate:** open the new Photo translation screen
   (with "Use all text in Translate" for the old way)? Agreed: yes.
9. **Live camera translation:** later, after still photos are tried on a
   phone? Agreed: yes, later, on-device only.
10. **Version:** ship both rounds together as 3.2.0? Agreed: yes, one
    release after Round 2, so testers get both at once.

## Sources

- ML Kit translation overview (quality, pivot through English, packs):
  https://developers.google.com/ml-kit/language/translation
- ML Kit translation languages (`zh` "Chinese", no Cantonese):
  https://developers.google.com/ml-kit/language/translation/translation-language-support
- ML Kit on-device translation usage guidelines:
  https://developers.google.com/ml-kit/language/translation/translation-terms
- Google Cloud Translation attribution requirements:
  https://cloud.google.com/translate/attribution
- ML Kit release notes (translate 17.0.3, language-id 17.0.6, text-recognition
  16.0.1): https://developers.google.com/ml-kit/release-notes
- OpenccJava (MIT): https://github.com/laisuk/OpenccJava
- Android ICU Transliterator (API 29+):
  https://developer.android.com/reference/android/icu/text/Transliterator
