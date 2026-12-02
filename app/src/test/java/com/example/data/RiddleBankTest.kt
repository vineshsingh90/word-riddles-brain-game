package com.example.data

import com.example.model.ChapterId
import com.example.model.InteractiveMechanic
import com.example.model.PuzzleType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RiddleBankTest {

    @Test
    fun allChapters_haveExpandedLevelCounts_andSequentialUniqueNumbers() {
        assertEquals(200, RiddleBank.levelsForChapter(ChapterId.CLASSIC_RIDDLES).size)
        assertEquals(200, RiddleBank.levelsForChapter(ChapterId.TRICKY_TEASERS).size)
        assertEquals(200, RiddleBank.levelsForChapter(ChapterId.LOGIC_TRAPS).size)
        assertEquals(200, RiddleBank.levelsForChapter(ChapterId.WORDPLAY_LAB).size)
        assertEquals(200, RiddleBank.levelsForChapter(ChapterId.MASTER_GENIUS).size)
        assertEquals(1000, RiddleBank.levels.size)

        assertEquals((1..1000).toList(), RiddleBank.levels.map { it.number })

        val allNumbers = (RiddleBank.levels + RiddleBank.dailyPool).map { it.number }
        assertEquals("Duplicate level numbers detected", allNumbers.size, allNumbers.toSet().size)
        assertTrue(
            "All chapter levels should award 10 coins on win",
            RiddleBank.levels.all { it.rewardCoins == 10 }
        )
    }

    @Test
    fun allLevels_haveUniqueIds_uniqueWordAnswers_andValidContent() {
        val all = RiddleBank.levels + RiddleBank.dailyPool
        val ids = all.map { it.id }
        assertEquals("Duplicate level IDs detected", ids.size, ids.toSet().size)

        val wordAnswers = all
            .filter { it.type == PuzzleType.WORD_RIDDLE }
            .map { it.answer.uppercase().filter { ch -> ch.isLetter() } }
        assertEquals("Duplicate WORD_RIDDLE answers detected", wordAnswers.size, wordAnswers.toSet().size)

        all.forEach { level ->
            assertTrue("${level.id} title blank", level.title.isNotBlank())
            assertTrue("${level.id} prompt blank", level.prompt.isNotBlank())
            assertTrue("${level.id} answer blank", level.answer.isNotBlank())
            assertTrue("${level.id} clue blank", level.clue.isNotBlank())
            assertTrue("${level.id} explanation blank", level.explanation.isNotBlank())

            when (level.type) {
                PuzzleType.WORD_RIDDLE -> {
                    val letters = level.answer.uppercase().filter { it.isLetter() }
                    assertTrue("${level.id} answer must have at least 3 letters", letters.length >= 3)
                    assertTrue("${level.id} decoyLetters must not be blank", level.decoyLetters.isNotBlank())
                }

                PuzzleType.TRICKY_QUIZ -> {
                    assertEquals("${level.id} must have 4 options", 4, level.options.size)
                    assertEquals("${level.id} must have 4 unique options", 4, level.options.toSet().size)
                    assertTrue(
                        "${level.id} options must contain exact answer",
                        level.options.contains(level.answer)
                    )
                }

                PuzzleType.BRAIN_INTERACTIVE -> {
                    assertTrue("${level.id} interactiveOptions must not be empty", level.interactiveOptions.isNotEmpty())
                    val optionIds = level.interactiveOptions.map { it.id }
                    assertEquals("${level.id} interactiveOption ids must be unique", optionIds.size, optionIds.toSet().size)
                    if (level.interactiveMechanic == InteractiveMechanic.TAP_SEQUENCE) {
                        val ranks = level.interactiveOptions.map { it.sortRank }.sorted()
                        assertEquals(
                            "${level.id} TAP_SEQUENCE ranks must be 1..N",
                            (1..level.interactiveOptions.size).toList(),
                            ranks
                        )
                    } else {
                        assertTrue(
                            "${level.id} must have at least one correct target",
                            level.interactiveOptions.any { it.isCorrectTarget }
                        )
                    }
                }
            }
        }
    }
}
