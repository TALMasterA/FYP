# 0008. Keep spaced-repetition review state on the client, in `user_stats`

- **Status:** Accepted
- **Date:** 2026-11-29

## Context

Phase 4 adds flashcard review over the word bank and custom words. Each card
needs a small amount of state (interval, ease, repetitions, due day). The
portfolio-polish rules say new features must be client-only: no new paid AI
or Azure calls, and no backend deploy if we can avoid one.

A new top-level collection or a new per-user collection would need a
Firestore rules change and an update to account deletion
(`fyp-backend/functions/src/accountDeletion.ts`), so a backend deploy.

## Decision

We schedule cards on the device with a pure Kotlin **SM-2** scheduler
(`domain/learning/ReviewScheduler.kt`) and store the state in **one document
per language pair**: `users/{uid}/user_stats/reviews_{primary}__{target}`,
field `cards` = a map from card key (`w_<wordId>` or `c_<customWordId>`) to
`{i, e, r, d}` (interval days, ease, repetitions, due epoch day).

- The generic owner-write rule already covers `users/{uid}/user_stats/*`, and
  account deletion already removes `user_stats`. No backend change.
- Each grade is a `set(merge)` of one map entry, without waiting for the
  server. The Firestore offline cache keeps it if the phone is offline.
- Caps keep the document small: 1,500 tracked cards per pair (well under the
  1 MiB document limit), 10 new cards and 20 cards per session.
- Cards for deleted words are removed when a session starts, but a source is
  only checked when it loaded words, so a failed read never wipes progress.

## Consequences

### Positive

- No deploy, no new cost, works offline.
- The scheduler is a pure function, so it is fully unit-tested.
- One read per session for the whole pair.

### Negative / accepted trade-offs

- A modified client can write any review state. This only affects the user's
  own study schedule; review gives no coins.
- Two devices grading the same card at once: the last write wins.
- SM-2 is simpler than newer schedulers (for example FSRS), but it is well
  known, easy to explain and needs no training data.

### Follow-ups

- Streak and daily goal (Phase 4 part 4) go in `user_stats/learning_progress`
  under the same rules. Done: fields `dailyGoal` and `days` (a map from local
  epoch day to the number of review cards graded and real quiz answers). Each
  action is a merge-write of `FieldValue.increment` on one day. Translations
  are not written there; they are counted from the history records the app
  already listens to. Old days are not pruned: about 3,650 entries in ten
  years is far below the 1 MiB limit.
