# Cloud Functions API Reference

Callable functions are Firebase Cloud Functions v2 (`onCall`) and currently use the platform default region (`us-central1`) because no explicit callable region is configured in code.
The backend also exposes an HTTP readiness endpoint (`onRequest`) for deployment checks.
Notification triggers and scheduled jobs are explicitly configured to run in `us-central1`.

## App Check (§2.3)

All 8 v2 callable functions are created through `onAppCheckCall`, which injects `enforceAppCheck: true`:
`getSpeechToken`, `translateText`, `translateTexts`, `detectLanguage`,
`generateLearningContent`, `awardQuizCoins`, `spendCoins`, `deleteAccountAndData`.
Requests without a valid App Check token are rejected by the platform
before the handler runs. Debug builds use the Firebase Debug provider. Local
debug APKs read the registered token from gitignored `local.properties`
(`appCheckDebugToken`) or CI's `APP_CHECK_DEBUG_TOKEN` and supply it through a
debug-only Firebase Component Discovery registrar. If no token is configured,
the SDK prints a generated debug secret that must be registered in the Firebase
console.

`app-check-wrapper.test.ts` fails backend CI if production source files import
`onCall` / `onRequest` from `firebase-functions/v2/https` directly instead of
using `functionWrappers.ts`. HTTP endpoints that are intentionally public must
go through `onPublicRequest`, making the exception explicit in review.

## Per-function runtime options (§2.10)

The backend default is 10 maximum instances per function. The provider callables each use a maximum of two instances and 90-second timeouts. Concurrency is four for translation, detection and Speech token issuance, and two for generation.

All five provider callables accept an optional `requestId` using 16–64 letters, digits, underscores or hyphens. `already-exists` indicates a previously reserved request. `resource-exhausted` also covers paused or exhausted monthly allowances. `unavailable` covers reservation infrastructure failure. See [Demo spending and rollout](DEMO_SPENDING.md).

---

## Stability classification (§10, item 54)

Each callable below carries a **Stability** tag so SDK consumers know which
contracts are guaranteed across non-major releases.

| Tag | Contract guarantee |
|-----|---------------------|
| `stable` | Request and response shapes will not break in a non-major release. Bug-fix changes only. |
| `experimental` | Shape may change without a deprecation period; integrators should pin a version and watch the changelog. |

All currently shipped callables are `stable`. Future additions (e.g. learning-content tuning helpers) should be introduced as `experimental` first and promoted once the shape stabilises.

---

## Translation & Speech

### `getSpeechToken`
Returns a short-lived Azure Speech SDK token for recognition and synthesis, including History read-aloud.

**Stability:** stable
**Auth:** Required
**Request:** _(no parameters)_
**Response:**
```json
{ "token": "string", "region": "string" }
```

---

### `translateText`
Translates a single text string.

**Stability:** stable
**Auth:** Required
**Request:**
| Field  | Type   | Required | Description                |
|--------|--------|----------|----------------------------|
| `text` | string | yes      | Text to translate (max 5000 chars) |
| `to`   | string | yes      | Target language code       |
| `from` | string | no       | Source language code (auto-detect if omitted) |

`from`/`to` must use supported app language codes (BCP-47 style, e.g. `en-US`).
Backward compatibility currently accepts legacy `en` and normalizes it to `en-US`.

**Response:**
```json
{ "translatedText": "string" }
```

When `from` is omitted (auto-detect mode), the response also includes:
```json
{
  "translatedText": "string",
  "detectedLanguage": {
    "language": "en",
    "score": 0.98
  }
}
```

**Error Codes:**
- `invalid-argument` — Invalid/missing language parameters or invalid upstream request
- `resource-exhausted` — Azure Translator rate limit exceeded (HTTP 429)
- `unavailable` — Upstream service/network temporarily unavailable
- `failed-precondition` — Translator service authentication/configuration issue

---

### `translateTexts`
Batch-translates multiple texts in a single API call. Server internally chunks into 100-element Azure API requests with **350 ms inter-chunk throttle** and **per-chunk retry** (up to 3 retries for Azure HTTP 429, honoring Azure `Retry-After` up to six seconds when provided and otherwise using exponential backoff).

**Stability:** stable
**Auth:** Required
**Rate Limit:** 20 requests per 10 minutes (per user)

**Request:**
| Field   | Type     | Required | Description                  |
|---------|----------|----------|------------------------------|
| `texts` | string[] | yes      | Up to 800 items, 5,000 UTF-16 code units each, 50,000 total |
| `to`    | string   | yes      | Target language code         |
| `from`  | string   | no       | Source language code         |

`from`/`to` use the same validation and backward-compatibility normalization as `translateText`.

**Response:**
```json
{ "translatedTexts": ["string", "string", ...] }
```

**Error Codes:**
- `invalid-argument` — Invalid/missing language parameters or payload too large
- `resource-exhausted` — Server-side rate limit exceeded **or** Azure Translator rate limit (HTTP 429)
- `unavailable` — Upstream service/network temporarily unavailable
- `failed-precondition` — Translator service authentication/configuration issue

---

### `detectLanguage`
Detects the language of a given text.

**Stability:** stable
**Auth:** Required
**Request:**
| Field  | Type   | Required | Description            |
|--------|--------|----------|------------------------|
| `text` | string | yes      | Text to detect         |

**Response:**
```json
{
  "language": "string",
  "score": 0.99,
  "isTranslationSupported": true,
  "alternatives": [{ "language": "string", "score": 0.5 }]
}
```

**Error Codes:**
- `unavailable` — Upstream service/network temporarily unavailable
- `failed-precondition` — Translator service authentication/configuration issue
- `invalid-argument` — Invalid upstream request

---

## AI Learning Content

### `generateLearningContent`
Generates learning content through an OpenAI-compatible endpoint. The branch caps prompts at 32,768 UTF-8 bytes and requests at most 4,096 output tokens.

**Stability:** stable
**Auth:** Required
**Rate Limit:** 10 requests per hour per user
**Timeout:** 90 seconds
**Request:**
| Field        | Type   | Required | Description                 |
|--------------|--------|----------|-----------------------------|
| `deployment` | string | yes      | Provider deployment name. The installed Android default `gpt-5-mini` is routed by the server. |
| `prompt`     | string | yes      | The generation prompt        |

**Response:**
```json
{ "content": "string", "model": "gpt-6-luna-2026-09-22" }
```

The optional `model` field contains the model ID reported by the provider.

**Error Codes:**
- `resource-exhausted` — Rate limit exceeded
- `failed-precondition` — Secrets not configured or auth failed
- `not-found` — Deployment not found
- `unavailable` — Service temporarily unavailable

**Operational Notes:**
- Android sends `gpt-5-mini`. The server routes that alias to `gpt-6-luna` by default. Set `GENAI_DEFAULT_DEPLOYMENT` in the Functions environment and redeploy `generateLearningContent` to change the alias target.
- GenAI config is validated before request execution (required values, HTTPS base URL, and API version format).
- Rate-limit checks are fail-closed for Firestore read errors and malformed stored rate-limit payloads.

---

## Health & Readiness

### `healthcheck` (HTTP)
Readiness endpoint for backend configuration validation.

**Stability:** stable
**Type:** HTTP function (`onRequest`), public, `maxInstances: 1` (see ARCHITECTURE_NOTES §46)
**Method:** `GET`
**Auth:** Not required

**Success Response (200):**
```json
{
  "status": "ok",
  "timestamp": "2026-03-20T12:34:56.000Z",
  "checks": {
    "genAiConfig": "ok"
  }
}
```

**Failure Response (500):**
```json
{
  "status": "error",
  "timestamp": "2026-03-20T12:34:56.000Z",
  "checks": {
    "genAiConfig": "error"
  },
  "message": "Service is misconfigured"
}
```

**Invalid Method (405):**
```json
{
  "status": "error",
  "message": "Method not allowed"
}
```

---

## Coins & Shop

### `awardQuizCoins`
Awards coins for a quiz attempt with server-side anti-cheat verification.

**Stability:** stable
**Auth:** Required
**Request:**
| Field                            | Type   | Required | Description                     |
|----------------------------------|--------|----------|---------------------------------|
| `attemptId`                      | string | yes      | Unique attempt identifier       |
| `primaryLanguageCode`            | string | yes      | Source language (`xx` or `xx-XX`, e.g. `en`, `en-US`) |
| `targetLanguageCode`             | string | yes      | Target language (e.g. "zh-HK") |
| `generatedHistoryCountAtGenerate`| number | yes      | History count at quiz generation |
| `totalScore`                     | number | yes      | Score (max 50)                  |

**Response:**
```json
{ "awarded": true, "coinsAwarded": 10, "newTotal": 150 }
```
or
```json
{ "awarded": false, "reason": "already_awarded" }
```

**Rejection reasons:** `zero_score`, `already_awarded`, `no_quiz_version`, `invalid_quiz_version`, `version_mismatch`, `insufficient_records`

---

### `spendCoins`
Processes a shop purchase using coins.

**Stability:** stable
**Auth:** Required
**Request (history_expansion):**
| Field          | Type   | Required | Description             |
|----------------|--------|----------|-------------------------|
| `purchaseType` | string | yes      | `"history_expansion"`   |

**Request (palette_unlock):**
| Field          | Type   | Required | Description                                      |
|----------------|--------|----------|--------------------------------------------------|
| `purchaseType` | string | yes      | `"palette_unlock"`                                |
| `paletteId`    | string | yes      | One of: ocean, sunset, lavender, rose, mint, crimson, amber, indigo, emerald, coral |

**Response:**
```json
{ "success": true, "newBalance": 990 }
```
or
```json
{ "success": false, "reason": "insufficient_coins" }
```

---

## User Account Lifecycle

### `deleteAccountAndData`
Deletes the authenticated user's app data and Firebase Auth account from the backend.

**Stability:** stable
**Auth:** Required
**App Check:** Required
**Manual client guard:** Android re-authenticates email/password users before calling this endpoint.

**Request:** _(no parameters)_

**Response:**
```json
{ "success": true, "confirmationEmailQueued": true }
```

`confirmationEmailQueued` is `true` only when `ACCOUNT_DELETION_EMAIL_ENABLED=true`
and a Firebase Trigger Email-compatible `mail` collection is configured.

**Deletion scope:**
- `users/{uid}` subcollections: history, word banks, learning sheets, quiz attempts/stats, generated quizzes, quiz versions, favorites, custom words, sessions, coin awards, last awarded quiz, user stats, friends, shared inbox, favorite sessions, blocked users, and FCM tokens.
- `users/{uid}/profile/{settings,info,public}`.
- Top-level lookup docs in `usernames` and `user_search`.
- Firebase Auth user via Admin SDK.

**Error Codes:**
- `unauthenticated` — Missing Auth/App Check context
- `not-found` — Auth user record could not be loaded
- `internal` — Backend cleanup failed before completion

**Operational email setup:** Install/configure Firebase's Trigger Email extension
or an equivalent processor for the `mail` collection, set
`ACCOUNT_DELETION_EMAIL_ENABLED=true` on deployed Functions, and enable Firestore
TTL on the queued mail document's `ttlAt` field so confirmation-email documents
do not persist indefinitely.

---

## Firestore Triggers

These are not callable functions — they fire automatically on Firestore document events.

| Function                           | Trigger                                          | Description                        |
|------------------------------------|--------------------------------------------------|------------------------------------|
| `sendChatNotification`             | `chats/{chatId}/messages/{messageId}` created    | Notifies recipient of new message; enforces 10/min rate limit (notification suppressed on exceed) |
| `sendFriendRequestNotification`    | `friend_requests/{requestId}` created            | Notifies recipient of new request; enforces 5/hour rate limit (request deleted on exceed) |
| `sendRequestAcceptedNotification`  | `friend_requests/{requestId}` updated            | Notifies sender when request accepted |
| `sendSharedInboxNotification`      | `users/{userId}/shared_inbox/{itemId}` created   | Notifies recipient of new shared item |
| `enforceFeedbackRateLimit`         | `feedback/{feedbackId}` created                  | Enforces 3/hour feedback rate limit (feedback deleted on exceed) |
| `syncQuizVersionFromLearningSheet` | `users/{userId}/learning_sheets/{sheetId}` written | Syncs or deletes quiz version metadata for anti-cheat validation |

---

## Scheduled Maintenance

| Function               | Schedule              | Description                              |
|------------------------|-----------------------|------------------------------------------|
| `pruneStaleTokens`     | Daily at 03:00 UTC    | Removes FCM tokens older than 60 days    |
| `pruneStaleRateLimits` | Sundays at 04:00 UTC  | Removes rate-limit docs inactive >30 days |
| `repairFriendsData`    | Sundays at 05:00 UTC  | Deletes legacy `CANCELLED` friend requests and repairs malformed `user_search` / legacy profile discoverability fields |

---

## Friend System Backend Contract

Friend operations (send/accept/reject/cancel/remove) are currently **Firestore-driven** from the Android app, not callable Cloud Functions.

- Unfriend deletes two mirror documents in one client batch:
  - `users/{currentUserId}/friends/{friendId}`
  - `users/{friendId}/friends/{currentUserId}`
- Firestore rules explicitly allow counterpart `create` (accept flow) and counterpart `delete` (reciprocal unfriend cleanup), while keeping arbitrary field updates owner-only.

This is the current production contract until/unless a dedicated callable friend-management API is introduced.

---

## Language Code Mapping

The backend normalises app language codes to Azure Translator API codes:

| App Code | Azure Code |
|----------|------------|
| `zh-HK`  | `yue`      |
| `zh-TW`  | `zh-Hant`  |
| `zh-CN`  | `zh-Hans`  |
| Others   | Pass-through |
