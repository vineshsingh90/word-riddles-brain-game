package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object LogicTrapsChapterExt2 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 3 EXTRA 2: LOGIC & MATH TRAPS (461 - 480)
        // ==========================================
        RiddleLevel(
            id = "lvl_337",
            number = 461,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Fence Post Spacing",
            prompt = "A gardener plants 10 wooden fence posts in a straight line, leaving exactly 2 meters between each neighboring pair. Total distance from the 1st post to the 10th post?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "18 meters",
            options = listOf("20 meters", "18 meters", "22 meters", "16 meters"),
            clue = "Count the GAPS between 10 posts—not the posts themselves!",
            explanation = "10 posts have only 9 gaps between them: 9 x 2 meters = 18 meters!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_338",
            number = 462,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Prime Staircase",
            prompt = "Tap these prime numbers in order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "2 -> 7 -> 13 -> 19 -> 29",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("l2_pr4", "19", sortRank = 4),
                InteractiveOption("l2_pr2", "7", sortRank = 2),
                InteractiveOption("l2_pr5", "29", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("l2_pr1", "2", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("l2_pr3", "13", sortRank = 3)
            ),
            clue = "Go strictly in ascending numerical order from 2 up to 29!",
            explanation = "2 < 7 < 13 < 19 < 29—all five are prime numbers in order!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_339",
            number = 463,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Socks in Pitch Black",
            prompt = "Your drawer holds 12 loose blue socks and 12 loose red socks in total darkness. Minimum number of socks you must grab to GUARANTEE one matching pair?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "3 socks",
            options = listOf("2 socks", "3 socks", "13 socks", "4 socks"),
            clue = "Note it says ANY matching pair—either two blue OR two red!",
            explanation = "With only 2 colors, picking 3 socks guarantees at least two share the same color!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_340",
            number = 464,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Half Dozen Apples",
            prompt = "A basket contains 6 fresh apples and 6 hungry kids each take 1 apple—yet 1 apple remains sitting inside the basket. How is that possible?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The last kid took the basket with the apple inside!",
            options = listOf(
                "One kid dropped theirs back in",
                "The last kid took the basket with the apple inside!",
                "There were 7 apples",
                "Two kids shared one apple"
            ),
            clue = "Did the 6th child have to lift the apple OUT of the basket?",
            explanation = "The 6th child simply carried off the entire basket with the 6th apple still sitting inside!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_341",
            number = 465,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Clock Chime Intervals",
            prompt = "An antique wall clock takes exactly 5 seconds to strike 6 o'clock (6 chimes). At that steady chime pace, how long will it take to strike 12 o'clock?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "11 seconds",
            options = listOf("10 seconds", "11 seconds", "12 seconds", "9 seconds"),
            clue = "6 chimes have 5 pauses between them—so each pause is 1 second!",
            explanation = "6 chimes = 5 gaps (1 sec each). 12 chimes = 11 gaps, which takes 11 seconds!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_342",
            number = 466,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Hidden Divisible Trap",
            prompt = "Three of these numbers divide evenly by 3! Tap the ONLY number that leaves a remainder!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "124",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("l2_d1", "111", isCorrectTarget = false),
                InteractiveOption("l2_d2", "234", isCorrectTarget = false),
                InteractiveOption("l2_d3", "124", isCorrectTarget = true),
                InteractiveOption("l2_d4", "501", isCorrectTarget = false)
            ),
            clue = "Add up each number's digits—a multiple of 3 always has digits summing to a multiple of 3!",
            explanation = "1+1+1=3, 2+3+4=9, 5+0+1=6—only 124 (1+2+4=7) is NOT divisible by 3!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_343",
            number = 467,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Subtract Until One",
            prompt = "Start with 100. How many times can you subtract 10 from 100 (without changing the starting number)?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Only once — after that you subtract from 90!",
            options = listOf(
                "10 times",
                "9 times",
                "Only once — after that you subtract from 90!",
                "Infinite times"
            ),
            clue = "The second time you subtract 10, are you still subtracting from 100?",
            explanation = "Once you subtract 10 from 100 once, you're left with 90—never 100 again!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_344",
            number = 468,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Three-Letter Crowd",
            prompt = "Two mothers, two daughters, one grandmother, and one granddaughter walk into a bakery, yet only THREE people walk in. Spell that count!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "THREE",
            decoyLetters = "SIXFOUR",
            clue = "Grandma -> Mom -> Daughter share overlapping family roles!",
            explanation = "THREE women (grandmother, her daughter, and her granddaughter) make 2 moms and 2 daughters!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_345",
            number = 469,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Fraction Comparison Trap",
            prompt = "Tap the LARGEST true numeric fraction below! Don't get tricked by huge denominators!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2 / 3",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("l2_f1", "9 / 20", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("l2_f2", "49 / 100", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("l2_f3", "2 / 3", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("l2_f4", "3 / 8", fontSizeScale = 1.2f, isCorrectTarget = false)
            ),
            clue = "Convert each to a decimal: 2/3 is ~0.67 while the others sit under 0.50!",
            explanation = "2/3 (~66.7%) easily beats 49/100 (49%), 9/20 (45%), and 3/8 (37.5%)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_346",
            number = 470,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Log Sawing Time",
            prompt = "A carpenter takes 6 minutes to saw a wooden log into 2 pieces. Working at that exact speed, how many minutes to saw a fresh log into 4 pieces?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "18 minutes",
            options = listOf("12 minutes", "18 minutes", "24 minutes", "15 minutes"),
            clue = "Cutting into 2 pieces takes 1 cut; cutting into 4 pieces takes how many cuts?",
            explanation = "1 cut = 6 minutes (yields 2 pieces). Making 4 pieces needs 3 cuts: 3 x 6 = 18 minutes!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_347",
            number = 471,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Snail in a Well",
            prompt = "A tiny snail sits at the bottom of a 10-meter well. Each day it climbs 3 meters up, then slips 2 meters down each night. On which day does it reach the rim?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Day 8",
            options = listOf("Day 10", "Day 9", "Day 8", "Day 7"),
            clue = "Once it touches the top at 10m during daytime, it doesn't slide back!",
            explanation = "After 7 days/nights it reaches 7 meters. On Day 8, climbing +3m reaches 10m and it escapes!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_348",
            number = 472,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Lily Pad Doubling",
            prompt = "A magic lily pad doubles in size every single day. It covers the entire pond on Day 30. On which day did it cover HALF the pond?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Day 29",
            options = listOf("Day 15", "Day 28", "Day 29", "Day 20"),
            clue = "Work ONE step backward from full coverage on Day 30!",
            explanation = "Because it doubles daily, half-full on Day 29 doubles into completely full on Day 30!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_349",
            number = 473,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Endless Sideways Loop",
            prompt = "Cut me vertically down the middle and you get zero; twist me flat on my side and I turn into infinity! Spell this 5-letter number!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "EIGHT",
            decoyLetters = "ZEROIN",
            clue = "Digit formed by two stacked circles: 8.",
            explanation = "EIGHT splits vertically into two 0s and turns into the infinity symbol sideways!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_350",
            number = 474,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Geometry Angle Sprint",
            prompt = "Tap these polygons in order from FEWEST sides to MOST sides!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "TRIANGLE -> SQUARE -> PENTAGON -> HEXAGON -> OCTAGON",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("l2_pg4", "HEXAGON", sortRank = 4),
                InteractiveOption("l2_pg2", "SQUARE", sortRank = 2),
                InteractiveOption("l2_pg5", "OCTAGON", sortRank = 5),
                InteractiveOption("l2_pg1", "TRIANGLE", sortRank = 1),
                InteractiveOption("l2_pg3", "PENTAGON", sortRank = 3)
            ),
            clue = "Tri = 3, Penta = 5, Hexa = 6, Octa = 8!",
            explanation = "Triangle (3) < Square (4) < Pentagon (5) < Hexagon (6) < Octagon (8)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_351",
            number = 475,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Ten Trees in Five Rows",
            prompt = "How can you plant 10 apple trees so there are 5 straight rows with 4 trees in EVERY single row?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Plant them at the vertices & crossings of a 5-pointed star!",
            options = listOf(
                "Plant them in two parallel squares",
                "Plant them at the vertices & crossings of a 5-pointed star!",
                "Impossible — needs 20 trees",
                "Plant them in a single circle"
            ),
            clue = "Think of intersecting lines where each tree counts toward TWO rows!",
            explanation = "Draw a 5-pointed star: 5 outer tips + 5 inner intersections = 10 trees forming 5 lines of 4!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_352",
            number = 476,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Calendar Leap Logic",
            prompt = "If the day AFTER tomorrow is Thursday, what day was the day BEFORE yesterday?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Sunday",
            options = listOf("Saturday", "Sunday", "Monday", "Friday"),
            clue = "First find Today: two days before Thursday is Tuesday!",
            explanation = "If today + 2 = Thursday, today is Tuesday. Two days before Tuesday is Sunday!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_353",
            number = 477,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Take Half & Match",
            prompt = "I am an odd number. Take away just ONE letter from my English spelling and I become EVEN! Spell this 4-letter number!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "FIVE",
            decoyLetters = "SEVNO",
            clue = "Drop the F and read the Roman numeral that remains!",
            explanation = "Drop the 'F' from FIVE and you're left with IV — Roman numeral 4 (an even number)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_354",
            number = 478,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Spot the Real Equation",
            prompt = "Three equations below contain sneaky math errors! Tap the ONLY mathematically TRUE statement!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "12 / 4 + 3 = 6",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("l2_eq1", "2 + 3 x 4 = 20", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("l2_eq2", "12 / 4 + 3 = 6", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("l2_eq3", "5^0 = 0", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("l2_eq4", "8 - 2 x 3 = 18", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Remember order of operations (multiply/divide BEFORE add/subtract)!",
            explanation = "12 / 4 + 3 = 3 + 3 = 6! Meanwhile 2 + 3x4 = 14, 5^0 = 1, and 8 - 2x3 = 2!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_355",
            number = 479,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Coin Toss Memory",
            prompt = "You flip a fair silver coin 4 times and get Heads every single time. On the 5th flip, what is the probability of flipping Heads?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Still 50% — coins have no memory!",
            options = listOf(
                "Less than 10% (Tails is due)",
                "Still 50% — coins have no memory!",
                "Over 90% (Heads is hot)",
                "Zero percent"
            ),
            clue = "Each fair toss is completely independent of past tosses!",
            explanation = "Avoiding the gambler's fallacy: every fair coin flip has an exact 50% chance of Heads!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_356",
            number = 480,
            chapter = ChapterId.LOGIC_TRAPS,
            title = "Five Machines, Five Widgets",
            prompt = "If 5 factory machines need 5 minutes to make 5 widgets total, how many minutes do 100 machines need to make 100 widgets?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "5 minutes",
            options = listOf("100 minutes", "20 minutes", "5 minutes", "1 minute"),
            clue = "Work out how long ONE machine takes to craft ONE widget!",
            explanation = "Each machine crafts 1 widget in 5 minutes—so 100 machines working side-by-side make 100 widgets in 5 minutes!",
            rewardCoins = 35,
            iqGain = 9
        )
    )
}
