package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = DEFAULT_PROFILE_ID,
    val displayName: String = "Puzzle Master",
    val coins: Long = 150L,
    val iqScore: Long = 100L,
    val streakCount: Long = 0L,
    val lastDailyDate: String = "",
    val solvedCount: Long = 0L,
    val hintsUsed: Long = 0L,
    val hapticsEnabled: Boolean = true,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
) {
    companion object {
        const val DEFAULT_PROFILE_ID = 1
    }
}

@Entity(tableName = "solved_levels")
data class SolvedLevelRecord(
    @PrimaryKey val levelId: String,
    val levelTitle: String,
    val category: String,
    val attempts: Long = 1L,
    val hintsUsed: Long = 0L,
    val coinsEarned: Long = 10L,
    val solvedWithSkip: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

enum class PuzzleType(val label: String) {
    WORD_RIDDLE("Word Riddle"),
    TRICKY_QUIZ("Tricky Quiz"),
    BRAIN_INTERACTIVE("Brain Test")
}

enum class Difficulty(val label: String) {
    EASY("Warm-Up"),
    MEDIUM("Clever"),
    TRICKY("Tricky"),
    GENIUS("Genius")
}

enum class ChapterId(
    val title: String,
    val subtitle: String,
    val badgeText: String
) {
    CLASSIC_RIDDLES(
        title = "Classic Word Riddles",
        subtitle = "Spell out timeless mystery answers with letter tiles",
        badgeText = "Wordplay"
    ),
    TRICKY_TEASERS(
        title = "Tricky Brain Teasers",
        subtitle = "Spot lateral-thinking traps that fool common sense",
        badgeText = "Brain Test"
    ),
    LOGIC_TRAPS(
        title = "Logic & Math Traps",
        subtitle = "Watch out for sneaky wording in numbers & riddles",
        badgeText = "Logic"
    ),
    WORDPLAY_LAB(
        title = "Wordplay & Metaphors",
        subtitle = "Poetic word puzzles that bend meaning and letters",
        badgeText = "Letters"
    ),
    MASTER_GENIUS(
        title = "Master Lateral Thinking",
        subtitle = "Top-tier detective riddles for true puzzle masters",
        badgeText = "Genius"
    )
}

enum class InteractiveMechanic {
    STROOP_COLOR,
    TAP_SEQUENCE,
    ODD_ONE_OUT,
    HIDDEN_WORD_TAP,
    LARGEST_VALUE_TRAP
}

data class InteractiveOption(
    val id: String,
    val label: String,
    val visualTintHex: Long? = null,
    val fontSizeScale: Float = 1.0f,
    val sortRank: Int = 0,
    val isCorrectTarget: Boolean = false
)

data class RiddleLevel(
    val id: String,
    val number: Int,
    val chapter: ChapterId,
    val title: String,
    val prompt: String,
    val type: PuzzleType,
    val difficulty: Difficulty,
    val answer: String,
    val options: List<String> = emptyList(),
    val interactiveMechanic: InteractiveMechanic? = null,
    val interactiveOptions: List<InteractiveOption> = emptyList(),
    val decoyLetters: String = "",
    val clue: String,
    val explanation: String,
    val rewardCoins: Int = 10,
    val iqGain: Int = 4
)
