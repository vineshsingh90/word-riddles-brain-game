package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object LogicTrapsChapterExt3 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 3 EXTRA 3: LOGIC & MATH TRAPS (481 - 500)
        // ==========================================
        RiddleLevel(
            id = "lvl_437",
            number = 481,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Single Torn Sheet",
            prompt = "In a standard novel (pages 1 & 2 share sheet 1, pages 3 & 4 share sheet 2, etc.), you tear out page 7 and page 8. How many physical paper sheets did you remove?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Just 1 sheet",
            options = listOf("2 sheets", "Just 1 sheet", "4 sheets", "3 sheets"),
            clue = "Check which page numbers sit on the front and back of the 4th sheet!",
            explanation = "Pages 7 and 8 are printed on the front and back of the exact same single leaf of paper!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_438",
            number = 482,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Fibonacci Climb",
            prompt = "Tap these Fibonacci numbers in ascending order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "1 -> 2 -> 3 -> 5 -> 8",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("l3_fb4", "5", sortRank = 4),
                InteractiveOption("l3_fb2", "2", sortRank = 2),
                InteractiveOption("l3_fb5", "8", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("l3_fb1", "1", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("l3_fb3", "3", sortRank = 3)
            ),
            clue = "Each number adds the two before it: 1 + 2 = 3, 2 + 3 = 5, 3 + 5 = 8!",
            explanation = "1 -> 2 -> 3 -> 5 -> 8 is the classic ascending Fibonacci staircase!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_439",
            number = 483,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Slice of a Slice",
            prompt = "What is exactly one half of one quarter of 80?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "10",
            options = listOf("20", "10", "5", "40"),
            clue = "First take 1/4 of 80, then cut that result in half!",
            explanation = "One quarter of 80 is 20, and half of 20 is 10!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_440",
            number = 484,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Sum Equals Product Too",
            prompt = "I am an even single-digit number equal to BOTH 1 + 2 + 3 AND 1 x 2 x 3! Spell my 3-letter English name!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "SIX",
            decoyLetters = "TWONER",
            clue = "Number of faces on a standard cubic die.",
            explanation = "SIX equals both the sum and product of 1, 2, and 3!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_441",
            number = 485,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Dark Glove Bin",
            prompt = "A dark box contains 10 left-hand black gloves and 10 right-hand black gloves. Minimum gloves you must grab blindly to GUARANTEE one wearable pair (1 left + 1 right)?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "11 gloves",
            options = listOf("3 gloves", "11 gloves", "12 gloves", "2 gloves"),
            clue = "Unlike socks, left gloves only fit left hands—what's the worst-case streak?",
            explanation = "In the worst case your first 10 picks are all left-handed; the 11th is guaranteed to be right-handed!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_442",
            number = 486,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Fake Prime Scout",
            prompt = "Three of these are true PRIME numbers! Tap the ONE composite number hiding among them!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "39",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("l3_pr1", "11", isCorrectTarget = false),
                InteractiveOption("l3_pr2", "23", isCorrectTarget = false),
                InteractiveOption("l3_pr3", "39", isCorrectTarget = true),
                InteractiveOption("l3_pr4", "41", isCorrectTarget = false)
            ),
            clue = "Check divisibility by 3: 3 + 9 = 12!",
            explanation = "39 = 3 x 13, while 11, 23, and 41 are all prime!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_443",
            number = 487,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Four Years Ago",
            prompt = "Four years ago, Leo was exactly 3 times as old as Maya. Today Maya turns 10 years old. How old is Leo today?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "22 years old",
            options = listOf("30 years old", "22 years old", "26 years old", "18 years old"),
            clue = "Find Maya's age 4 years ago FIRST (6), triple it (18), then add 4 years back!",
            explanation = "Four years ago Maya was 6 and Leo was 18 (3x6). Adding 4 years puts Leo at 22 today!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_444",
            number = 488,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Upside-Down Nine",
            prompt = "Flip my Arabic numeral completely upside down and I shrink by 3 to look like 6! Spell my 4-letter English number!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "NINE",
            decoyLetters = "SIXTWO",
            clue = "One less than ten—and the square of three!",
            explanation = "Flip 9 upside down and it turns into 6 (9 - 3 = 6)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_445",
            number = 489,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Square Root Power Trap",
            prompt = "Tap the LARGEST true numeric expression below! Watch out for giant-font square roots!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2^4",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("l3_pw1", "SQRT(144)", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("l3_pw2", "3^2 + 5", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("l3_pw3", "2^4", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("l3_pw4", "100 / 10", fontSizeScale = 1.25f, isCorrectTarget = false)
            ),
            clue = "Evaluate each: 2 x 2 x 2 x 2 = 16!",
            explanation = "2^4 = 16 beats 3^2 + 5 (14), SQRT(144) (12), and 100 / 10 (10)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_446",
            number = 490,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Sawing One Corner",
            prompt = "You take a flat 4-cornered square wooden tabletop and saw off just ONE sharp corner with a single straight cut. How many corners does the tabletop have now?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "5 corners",
            options = listOf("3 corners", "4 corners", "5 corners", "6 corners"),
            clue = "Removing 1 sharp corner replaces it with TWO new edges meeting the cut!",
            explanation = "Slicing off 1 corner of a square creates 2 corners in its place: 4 - 1 + 2 = 5 corners!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_447",
            number = 491,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Opposite Die Face",
            prompt = "On every standard 6-sided board game die, opposite faces always add up to 7. If 2 dots face straight up, how many dots press against the table?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "5",
            options = listOf("4", "5", "6", "1"),
            clue = "Subtract the top number from 7!",
            explanation = "Since opposite faces sum to 7, the bottom face across from 2 is 7 - 2 = 5!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_448",
            number = 492,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Garden Perimeter",
            prompt = "A perfectly square flower garden has a total area of 36 square meters. How many meters of wooden fence wrap completely around all 4 sides?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "24 meters",
            options = listOf("36 meters", "18 meters", "24 meters", "12 meters"),
            clue = "First find ONE side length (since side x side = 36), then multiply by 4 sides!",
            explanation = "A 36 m^2 square has 6m sides, so its perimeter is 4 x 6 = 24 meters!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_449",
            number = 493,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Binary Doubling Sprint",
            prompt = "Tap these powers of 2 in order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "2 -> 4 -> 8 -> 16 -> 32",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("l3_bn4", "16", sortRank = 4),
                InteractiveOption("l3_bn2", "4", sortRank = 2),
                InteractiveOption("l3_bn5", "32", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("l3_bn1", "2", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("l3_bn3", "8", sortRank = 3)
            ),
            clue = "Start at 2 and keep doubling up to 32!",
            explanation = "2 -> 4 -> 8 -> 16 -> 32!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_450",
            number = 494,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Counting All Zeros",
            prompt = "If you write out every whole number from 1 up to 100 on paper, how many times do you write the digit '0'?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "11 times",
            options = listOf("9 times", "10 times", "11 times", "20 times"),
            clue = "Count 10 through 90 (9 zeros), then look closely at 100!",
            explanation = "10, 20, 30, 40, 50, 60, 70, 80, 90 give 9 zeros—and 100 adds 2 more for 11 total!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_451",
            number = 495,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Splitting 12 Liters",
            prompt = "A full 12-liter milk can must be split into two exact 6-liter halves using only an empty 7-liter jug and an empty 5-liter jug. Is it possible?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Yes — pour 7L, move 5L out (leaving 2L), repeat twice more for 6L!",
            options = listOf(
                "Impossible — odd jugs only make odd liters",
                "Yes — pour 7L, move 5L out (leaving 2L), repeat twice more for 6L!",
                "Only if you spill 1 liter out",
                "Need an extra 6L bucket"
            ),
            clue = "7 - 5 leaves 2 liters, and 3 x 2 = 6!",
            explanation = "Since 7 - 5 = 2, transferring 2L three times yields 6L in the 7L jug (actually even faster in 6 pours: 12->7->5->12->7->5->12->7->5)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_452",
            number = 496,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Full Century Number",
            prompt = "I am ten tens put together, a century of years, and a perfect exam score! Spell my 7-letter English number!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "HUNDRED",
            decoyLetters = "TENSC",
            clue = "Starts with H and equals 10 x 10.",
            explanation = "One HUNDRED = 10 x 10 = a full century!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_453",
            number = 497,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Verify the Arithmetic",
            prompt = "Three equations hide multiplication traps! Tap the ONLY mathematically TRUE equation!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "7 x 8 = 56",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("l3_eq1", "6 x 9 = 56", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("l3_eq2", "7 x 8 = 56", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("l3_eq3", "9^0 = 0", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("l3_eq4", "12 - 4 x 2 = 16", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Check 5, 6, 7, 8: 56 = 7 x 8!",
            explanation = "7 x 8 = 56 is exact! Meanwhile 6x9=54, 9^0=1, and 12 - 4x2 = 4!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_454",
            number = 498,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Elevator Floor Hop",
            prompt = "Mia steps into an elevator on Floor 1. She rides UP 8 floors, rides DOWN 3 floors, then rides UP 6 more floors. Which floor is she on now?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Floor 12",
            options = listOf("Floor 11", "Floor 12", "Floor 13", "Floor 10"),
            clue = "Don't forget she started on Floor 1, NOT Floor 0!",
            explanation = "1 + 8 = 9, 9 - 3 = 6, 6 + 6 = Floor 12!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_455",
            number = 499,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Clock Hand Overlap",
            prompt = "In a continuous 12-hour span (counting 12:00 noon once, up to 11:59 PM), how many times do a clock's hour and minute hands overlap perfectly?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "11 times",
            options = listOf("12 times", "11 times", "10 times", "24 times"),
            clue = "Try finding an overlap between 11:01 and 11:59 — the minute hand doesn't catch up until 12:00!",
            explanation = "The minute hand laps the hour hand 11 times in 12 hours (once every ~65.45 minutes)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_456",
            number = 500,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Meeting on the Track",
            prompt = "Express Train A leaves Chicago at 90 km/h and Freight Train B leaves Dallas (1,500 km away) at 60 km/h toward each other. When they pass nose-to-nose, which train is closer to Chicago?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Both are at the exact same distance from Chicago!",
            options = listOf(
                "Express Train A is closer",
                "Freight Train B is closer",
                "Both are at the exact same distance from Chicago!",
                "Depends on wind speed"
            ),
            clue = "When two trains meet at the exact same milepost, where are they?",
            explanation = "At the instant they pass each other, both trains occupy the same spot—equidistant from Chicago!",
            rewardCoins = 25,
            iqGain = 6
        )
    )
}
