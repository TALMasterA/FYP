package com.translator.TalknLearn.domain.learning

import kotlin.math.roundToInt

/** How well the user remembered a card. [quality] is the SM-2 score from 0 to 5. */
enum class ReviewGrade(val quality: Int) {
    Again(1),
    Hard(3),
    Good(4),
    Easy(5),
}

/**
 * The saved review state of one word.
 *
 * @property intervalDays days between the last review and [dueEpochDay].
 * @property ease how fast the interval grows (SM-2 "easiness factor").
 * @property repetitions correct answers in a row.
 * @property dueEpochDay the day the card is next due, as [java.time.LocalDate.toEpochDay].
 */
data class ReviewCard(
    val intervalDays: Int = 0,
    val ease: Double = ReviewScheduler.DEFAULT_EASE,
    val repetitions: Int = 0,
    val dueEpochDay: Long = 0,
)

/**
 * Spaced repetition based on SM-2 (SuperMemo 2). Pure Kotlin, no I/O.
 *
 * Good follows SM-2: 1 day, then 6 days, then the last interval times the
 * ease. Hard is shorter and Easy is longer than Good, so the four buttons
 * always show different times after the first review. Again resets the card.
 */
object ReviewScheduler {
    const val DEFAULT_EASE = 2.5
    const val MIN_EASE = 1.3
    const val MAX_INTERVAL_DAYS = 365

    /** New cards added to one session at most. */
    const val MAX_NEW_PER_SESSION = 10

    /** Cards in one session at most (due cards first). */
    const val MAX_SESSION_SIZE = 20

    /** Words tracked per language pair at most; keeps the review document small. */
    const val MAX_TRACKED_CARDS = 1500

    private const val SECOND_INTERVAL_DAYS = 6
    private const val HARD_FACTOR = 0.6
    private const val EASY_FACTOR = 1.3
    private const val PERFECT = 5
    private const val PASS_QUALITY = 3

    /** The card after it was graded [grade] on [todayEpochDay]. [card] is null for a new word. */
    fun schedule(card: ReviewCard?, grade: ReviewGrade, todayEpochDay: Long): ReviewCard {
        val old = card ?: ReviewCard()
        val ease = nextEase(old.ease, grade.quality)
        if (grade.quality < PASS_QUALITY) {
            return ReviewCard(intervalDays = 1, ease = ease, repetitions = 0, dueEpochDay = todayEpochDay + 1)
        }
        val interval = intervalFor(old, grade)
        return ReviewCard(
            intervalDays = interval,
            ease = ease,
            repetitions = old.repetitions + 1,
            dueEpochDay = todayEpochDay + interval,
        )
    }

    /** Days until the card is due again if it is graded [grade] now; shown on each button. */
    fun previewInterval(card: ReviewCard?, grade: ReviewGrade): Int =
        schedule(card, grade, todayEpochDay = 0).intervalDays

    fun isDue(card: ReviewCard, todayEpochDay: Long): Boolean = card.dueEpochDay <= todayEpochDay

    /**
     * The keys for one session, in order: due cards (most overdue first),
     * then new words in deck order. New words are only added while fewer
     * than [MAX_TRACKED_CARDS] deck words are tracked.
     */
    fun pickSession(deckKeys: List<String>, cards: Map<String, ReviewCard>, todayEpochDay: Long): List<String> {
        val due = deckKeys
            .filter { key -> cards[key]?.let { isDue(it, todayEpochDay) } == true }
            .sortedBy { cards.getValue(it).dueEpochDay }
            .take(MAX_SESSION_SIZE)
        val tracked = deckKeys.count { it in cards }
        val newRoom = minOf(MAX_NEW_PER_SESSION, MAX_SESSION_SIZE - due.size, MAX_TRACKED_CARDS - tracked)
        val fresh = if (newRoom > 0) deckKeys.filter { it !in cards }.take(newRoom) else emptyList()
        return due + fresh
    }

    /** Days until the next tracked deck card is due, or null when none is tracked. */
    fun daysUntilNextDue(deckKeys: List<String>, cards: Map<String, ReviewCard>, todayEpochDay: Long): Long? =
        deckKeys.mapNotNull { cards[it]?.dueEpochDay }.minOrNull()?.let { (it - todayEpochDay).coerceAtLeast(0) }

    private fun intervalFor(old: ReviewCard, grade: ReviewGrade): Int {
        val good = when (old.repetitions) {
            0 -> 1
            1 -> SECOND_INTERVAL_DAYS
            else -> (old.intervalDays * old.ease).roundToInt()
        }
        val interval = when (grade) {
            ReviewGrade.Hard -> (good * HARD_FACTOR).roundToInt()
            ReviewGrade.Easy -> maxOf(good + 1, (good * EASY_FACTOR).roundToInt())
            else -> good
        }
        return interval.coerceIn(1, MAX_INTERVAL_DAYS)
    }

    /** SM-2: EF' = EF + (0.1 - (5 - q) * (0.08 + (5 - q) * 0.02)), never below [MIN_EASE]. */
    @Suppress("MagicNumber")
    private fun nextEase(ease: Double, quality: Int): Double {
        val miss = PERFECT - quality
        return (ease + (0.1 - miss * (0.08 + miss * 0.02))).coerceAtLeast(MIN_EASE)
    }
}
