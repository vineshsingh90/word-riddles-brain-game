package com.example.data

import com.example.data.chapters.ClassicRiddlesChapter
import com.example.data.chapters.ClassicRiddlesChapterExt
import com.example.data.chapters.ClassicRiddlesChapterExt2
import com.example.data.chapters.ClassicRiddlesChapterExt3
import com.example.data.chapters.ClassicRiddlesChapterExt4
import com.example.data.chapters.ClassicRiddlesChapterExt5
import com.example.data.chapters.ClassicRiddlesChapterExt6
import com.example.data.chapters.ClassicRiddlesChapterExt7
import com.example.data.chapters.LogicTrapsChapter
import com.example.data.chapters.LogicTrapsChapterExt
import com.example.data.chapters.LogicTrapsChapterExt2
import com.example.data.chapters.LogicTrapsChapterExt3
import com.example.data.chapters.LogicTrapsChapterExt4
import com.example.data.chapters.LogicTrapsChapterExt5
import com.example.data.chapters.LogicTrapsChapterExt6
import com.example.data.chapters.LogicTrapsChapterExt7
import com.example.data.chapters.MasterGeniusChapter
import com.example.data.chapters.MasterGeniusChapterExt
import com.example.data.chapters.MasterGeniusChapterExt2
import com.example.data.chapters.MasterGeniusChapterExt3
import com.example.data.chapters.MasterGeniusChapterExt4
import com.example.data.chapters.MasterGeniusChapterExt5
import com.example.data.chapters.MasterGeniusChapterExt6
import com.example.data.chapters.MasterGeniusChapterExt7
import com.example.data.chapters.TrickyTeasersChapter
import com.example.data.chapters.TrickyTeasersChapterExt
import com.example.data.chapters.TrickyTeasersChapterExt2
import com.example.data.chapters.TrickyTeasersChapterExt3
import com.example.data.chapters.TrickyTeasersChapterExt4
import com.example.data.chapters.TrickyTeasersChapterExt5
import com.example.data.chapters.TrickyTeasersChapterExt6
import com.example.data.chapters.TrickyTeasersChapterExt7
import com.example.data.chapters.WordplayLabChapter
import com.example.data.chapters.WordplayLabChapterExt
import com.example.data.chapters.WordplayLabChapterExt2
import com.example.data.chapters.WordplayLabChapterExt3
import com.example.data.chapters.WordplayLabChapterExt4
import com.example.data.chapters.WordplayLabChapterExt5
import com.example.data.chapters.WordplayLabChapterExt6
import com.example.data.chapters.WordplayLabChapterExt7
import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.PuzzleType
import com.example.model.RiddleLevel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.abs

object RiddleBank {

    const val CLASSIC_LEVEL_WIN_COINS = 10

    val chapters: List<ChapterId> = ChapterId.entries

    val levels: List<RiddleLevel> =
        (ClassicRiddlesChapter.levels +
            ClassicRiddlesChapterExt.levels +
            ClassicRiddlesChapterExt2.levels +
            ClassicRiddlesChapterExt3.levels +
            ClassicRiddlesChapterExt4.levels +
            ClassicRiddlesChapterExt5.levels +
            ClassicRiddlesChapterExt6.levels +
            ClassicRiddlesChapterExt7.levels +
            TrickyTeasersChapter.levels +
            TrickyTeasersChapterExt.levels +
            TrickyTeasersChapterExt2.levels +
            TrickyTeasersChapterExt3.levels +
            TrickyTeasersChapterExt4.levels +
            TrickyTeasersChapterExt5.levels +
            TrickyTeasersChapterExt6.levels +
            TrickyTeasersChapterExt7.levels +
            LogicTrapsChapter.levels +
            LogicTrapsChapterExt.levels +
            LogicTrapsChapterExt2.levels +
            LogicTrapsChapterExt3.levels +
            LogicTrapsChapterExt4.levels +
            LogicTrapsChapterExt5.levels +
            LogicTrapsChapterExt6.levels +
            LogicTrapsChapterExt7.levels +
            WordplayLabChapter.levels +
            WordplayLabChapterExt.levels +
            WordplayLabChapterExt2.levels +
            WordplayLabChapterExt3.levels +
            WordplayLabChapterExt4.levels +
            WordplayLabChapterExt5.levels +
            WordplayLabChapterExt6.levels +
            WordplayLabChapterExt7.levels +
            MasterGeniusChapter.levels +
            MasterGeniusChapterExt.levels +
            MasterGeniusChapterExt2.levels +
            MasterGeniusChapterExt3.levels +
            MasterGeniusChapterExt4.levels +
            MasterGeniusChapterExt5.levels +
            MasterGeniusChapterExt6.levels +
            MasterGeniusChapterExt7.levels)
            .map { it.copy(rewardCoins = CLASSIC_LEVEL_WIN_COINS) }

    val dailyPool: List<RiddleLevel> = listOf(
        RiddleLevel(
            id = "daily_01",
            number = 1001,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Daily Brain: Lighter Barrel",
            prompt = "I weigh nothing, you can see me with your eyes, and if you put me into a barrel, I make the barrel lighter. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.TRICKY,
            answer = "HOLE",
            decoyLetters = "BARELWT",
            clue = "Think about removing wood from the side of a barrel.",
            explanation = "A HOLE! Put a hole in a wooden barrel and the barrel becomes lighter.",
            rewardCoins = 50,
            iqGain = 10
        ),
        RiddleLevel(
            id = "daily_02",
            number = 1002,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Daily Brain: Midnight Rain",
            prompt = "If it is pouring rain at midnight tonight, can we expect sunny weather in 72 hours?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "No — it will be midnight again!",
            options = listOf(
                "Yes, storms clear in 3 days",
                "Maybe, depends on pressure",
                "No — it will be midnight again!",
                "Only in the summer"
            ),
            clue = "72 hours = exactly 3 full days.",
            explanation = "72 hours from midnight is midnight three nights later—the sun isn't out at midnight!",
            rewardCoins = 50,
            iqGain = 10
        ),
        RiddleLevel(
            id = "daily_03",
            number = 1003,
            chapter = ChapterId.WORDPLAY_LAB,
            title = "Daily Brain: No Doors",
            prompt = "What room has no doors, no windows, and no roof, yet is found on pizzas around the world?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "MUSHROOM",
            decoyLetters = "PIZAT",
            clue = "Look closely at the word 'room'.",
            explanation = "A MUSHROOM! Delicious on pizza, zero doors required.",
            rewardCoins = 50,
            iqGain = 10
        ),
        RiddleLevel(
            id = "daily_04",
            number = 1004,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Daily Brain: Brothers & Sisters",
            prompt = "A girl has as many brothers as sisters, but each brother has only half as many brothers as sisters. How many girls and boys are in the family?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "4 girls and 3 boys",
            options = listOf("3 girls and 3 boys", "4 girls and 3 boys", "2 girls and 4 boys", "4 girls and 2 boys"),
            clue = "Remember a child doesn't count themselves as their own sibling!",
            explanation = "Each of the 4 girls has 3 sisters and 3 brothers. Each of the 3 boys has 2 brothers and 4 sisters (half as many!).",
            rewardCoins = 50,
            iqGain = 10
        ),
        RiddleLevel(
            id = "daily_05",
            number = 1005,
            chapter = ChapterId.CLASSIC_RIDDLES,
            title = "Daily Brain: Toothless Bite",
            prompt = "I have dozens of teeth along my spine, yet I can never bite a single apple. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "COMB",
            decoyLetters = "BRUSHAT",
            clue = "Used to tame tangled hair every morning.",
            explanation = "A hair comb has neat rows of teeth that glide through hair instead of chewing!",
            rewardCoins = 50,
            iqGain = 10
        )
    )

    fun levelsForChapter(chapter: ChapterId): List<RiddleLevel> =
        levels.filter { it.chapter == chapter }

    fun findLevelById(id: String): RiddleLevel? {
        levels.firstOrNull { it.id == id }?.let { return it }
        if (id.startsWith("daily_")) {
            val today = getDailyChallenge()
            if (dailyDocIdForToday() == id || today.id == id) return today
        }
        return dailyPool.firstOrNull { it.id == id }
    }

    fun getDailyChallenge(): RiddleLevel {
        val cal = Calendar.getInstance()
        val daySeed = cal.get(Calendar.YEAR) * 366 + cal.get(Calendar.DAY_OF_YEAR)
        val idx = abs(daySeed) % dailyPool.size
        return dailyPool[idx]
    }

    fun todayDateString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    fun yesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(cal.time)
    }

    fun dailyDocIdForToday(): String {
        return "daily_" + todayDateString().replace("-", "_")
    }
}
