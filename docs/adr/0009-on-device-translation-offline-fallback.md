# 0009. Translate on the phone with ML Kit when offline; OpenccJava for Chinese scripts

- **Status:** Accepted
- **Date:** 2026-12-19

## Context

The FYP observer asked for translation without internet. Translation was
Azure only (through the `translateText` callable), so with no network the
Translate screen waited for three 30-second attempts and then failed. The
owner chose (plan §7, `docs/OFFLINE_AND_PHOTO_TRANSLATION_PLAN.md`):

- offline covers typed text (and, in Round 2, text read from a photo), not
  speech or listening;
- English, Chinese (Cantonese, Traditional, Simplified) and Japanese first;
- language packs are downloaded and deleted by the user, not shipped in the APK;
- Azure stays the main engine when online.

The stack is pinned (Kotlin 2.0.21, AGP 8.13.2, compileSdk 36, minSdk 26), so
a new library must not need newer Kotlin metadata, and AGENTS.md §8 allows no
new paid calls.

## Decision

- **Engine:** Google ML Kit on-device Translation
  (`com.google.mlkit:translate:17.0.3`), a Java library that is free and has
  no usage limit. Its packs (about 30 MB each) are downloaded at runtime with
  `RemoteModelManager` and can be deleted.
- **Chinese script:** ML Kit has one `zh` model and no Cantonese. Its output
  is converted with **OpenccJava** (`io.github.laisuk:openccjava:1.6.1`, pure
  Java 8, MIT, no dependencies): `s2hk` for zh-HK, `s2twp` for zh-TW, `t2s`
  for zh-CN. Traditional input is converted to Simplified before the model
  (`hk2s`, `tw2sp`). Offline "Cantonese" is therefore standard written Chinese
  in Hong Kong characters, not written Cantonese; the app says so.
- **Where it plugs in:** `HybridTranslationRepository` is the bound
  `TranslationRepository`. It wraps the old `FirebaseTranslationRepository`:
  online it calls Azure and falls back to the phone only when Azure cannot be
  reached or is busy (`SpeechResult.Error.isNetworkFailure`); offline it uses a
  saved Azure result first, then the phone, and never calls Azure. Phone
  results are not cached. Batch translation stays online only.
- **Online check:** one `ConnectivityMonitor` (`NET_CAPABILITY_VALIDATED`,
  so a Wi-Fi login page counts as offline) is shared by the data layer and the
  offline banner.
- **Pack state** is per phone, read from ML Kit each time; it is not stored in
  Firestore or DataStore. Only the "Download over Wi-Fi only" switch is a local
  DataStore setting.
- **History:** an offline translation is saved like any other, with the extra
  field `engine: "on_device"`. The history rules allow extra fields, so there
  is no rules change and no backend deploy.

## Consequences

### Positive

- Typed text can be translated in airplane mode once the packs are there.
- No paid calls, no backend deploy, no new Firestore data.
- A slow or broken network no longer means a 90-second wait: offline goes to
  the phone at once, and Azure network errors fall back too.

### Negative / accepted trade-offs

- Offline quality is lower than Azure, and ML Kit translates through English
  (Japanese → English → Chinese).
- The app grows by the ML Kit translate code and the 1.4 MB OpenCC jar.
- ML Kit gives no download progress, no exact size and no way to cancel a
  download, so the screen shows a spinner and an approximate size.
- English is needed for every pair, so it is never offered for deletion.
- Results must carry Google's attribution ("Offline translation by Google").

### Follow-ups

- Phone checks (plan §5, Round 1 part 1): ML Kit's Chinese output script,
  Traditional input quality, whether English is built in, the real pack size,
  and OpenccJava's first-load time on API 26.
- Round 2 reuses the same repository for photo translation.
