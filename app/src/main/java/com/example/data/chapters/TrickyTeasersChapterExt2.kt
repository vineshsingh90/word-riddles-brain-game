package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt2 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 2: TRICKY BRAIN TEASERS (261 - 280)
        // ==========================================
        RiddleLevel(
            id = "lvl_317",
            number = 261,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Feather vs Brick",
            prompt = "Which weighs MORE on a standard kitchen scale: one full kilogram of fluffy goose feathers or one full kilogram of solid iron bricks?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "They weigh the exact same!",
            options = listOf(
                "Iron bricks are heavier",
                "They weigh the exact same!",
                "Goose feathers float lighter",
                "Depends on humidity"
            ),
            clue = "Read the unit carefully: ONE kilogram of each!",
            explanation = "One kilogram equals 1,000 grams either way—only the volume differs!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_318",
            number = 262,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Magenta Ink Illusion",
            prompt = "Tap the card whose INK COLOR is PURPLE — ignore every word printed inside!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "YELLOW painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t2_p1", "PURPLE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t2_p2", "RED", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t2_p3", "YELLOW", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true),
                InteractiveOption("t2_p4", "VIOLET", visualTintHex = 0xFFEF4444, isCorrectTarget = false)
            ),
            clue = "Check the font tint itself—purple ink spells out a sunny color!",
            explanation = "'YELLOW' is painted in violet/purple ink while 'PURPLE' wears green!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_319",
            number = 263,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Dry Rain Mystery",
            prompt = "A runner walks two miles without an umbrella, hat, or raincoat through heavy storm clouds, yet not a single hair on her head gets wet. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "She is completely bald",
            options = listOf(
                "She ran faster than the drops",
                "She is completely bald",
                "She held a newspaper overhead",
                "The rain blew sideways"
            ),
            clue = "What needs to be on her head in order to get wet?",
            explanation = "Not a single hair got wet because she didn't have any hair at all!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_320",
            number = 264,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Animal Lifespan Sprint",
            prompt = "Tap these living creatures in order from SMALLEST body size to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "ANT -> FROG -> DOG -> HORSE -> BLUE WHALE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t2_an4", "HORSE", sortRank = 4),
                InteractiveOption("t2_an2", "FROG", sortRank = 2),
                InteractiveOption("t2_an5", "BLUE WHALE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t2_an1", "ANT", fontSizeScale = 1.35f, sortRank = 1),
                InteractiveOption("t2_an3", "DOG", sortRank = 3)
            ),
            clue = "Ignore the card font sizes—think of real-world animal sizes!",
            explanation = "Ant < Frog < Dog < Horse < Blue Whale (the largest creature on Earth)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_321",
            number = 265,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Empty Bus Trap",
            prompt = "A bright yellow city bus leaves Depot A with 14 riders. At Stop 1, 5 hop off and 3 board. At Stop 2, 7 hop off and 2 board. What color are the driver's shoes?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "You weren't told — stop counting passengers!",
            options = listOf(
                "Black leather",
                "Yellow like the bus",
                "You weren't told — stop counting passengers!",
                "14 sizes bigger"
            ),
            clue = "Notice the question didn't ask how many riders remained!",
            explanation = "Classic focus trap: passenger math doesn't tell you anything about shoe colors!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_322",
            number = 266,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Berry Impostor",
            prompt = "Three of these fruits naturally grow on trees. Tap the ONE that grows low on a ground vine!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "WATERMELON",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t2_fr1", "APPLE", isCorrectTarget = false),
                InteractiveOption("t2_fr2", "CHERRY", isCorrectTarget = false),
                InteractiveOption("t2_fr3", "WATERMELON", isCorrectTarget = true),
                InteractiveOption("t2_fr4", "PEACH", isCorrectTarget = false)
            ),
            clue = "Imagine a heavy green summer melon—it would snap a thin branch!",
            explanation = "Apples, cherries, and peaches grow on trees; watermelons grow along ground vines!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_323",
            number = 267,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Glass Without Cracking",
            prompt = "How can you drop a raw chicken egg 3 feet straight onto a concrete patio without cracking the shell at all?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Drop it 4 feet — the first 3 feet won't crack it!",
            options = listOf(
                "Freeze it solid first",
                "Drop it 4 feet — the first 3 feet won't crack it!",
                "Spin it sideways",
                "Concrete slabs are too soft"
            ),
            clue = "Think about falling through open air BEFORE hitting the patio!",
            explanation = "Drop it from 4 feet high—during the first 3 feet of open air it stays intact!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_324",
            number = 268,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Find the Real Element",
            prompt = "Ignore every fake system warning! Tap the ONLY real chemical element below!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "HELIUM",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t2_el1", "ERROR 404", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t2_el2", "LOADING...", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t2_el3", "HELIUM", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("t2_el4", "TAP TO RETRY", isCorrectTarget = false)
            ),
            clue = "Which word belongs on the Periodic Table and floats party balloons?",
            explanation = "HELIUM is element #2 on the periodic table—the other cards are playful UI decoys!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_325",
            number = 269,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Midnight Lunch",
            prompt = "What two common meals can you NEVER eat for breakfast—no matter how hungry you wake up?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Lunch and dinner",
            options = listOf(
                "Soup and salad",
                "Lunch and dinner",
                "Steak and cake",
                "Pizza and pasta"
            ),
            clue = "Even if you eat pizza at 8 AM, it's still your breakfast!",
            explanation = "By definition, the first meal of the day is breakfast—never lunch or dinner!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_326",
            number = 270,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Temperature Trap",
            prompt = "Tap the WARMEST real temperature! Don't let big negative numbers fool you!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "5 C",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t2_tm1", "-40 C", fontSizeScale = 1.9f, isCorrectTarget = false),
                InteractiveOption("t2_tm2", "0 C", fontSizeScale = 1.3f, isCorrectTarget = false),
                InteractiveOption("t2_tm3", "5 C", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t2_tm4", "-18 C", fontSizeScale = 1.5f, isCorrectTarget = false)
            ),
            clue = "Above zero is warmer than below zero!",
            explanation = "5 C is above freezing, beating 0 C and freezing cold negative numbers -18 C and -40 C!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_327",
            number = 271,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Rooster on a Barn",
            prompt = "A rooster sits directly on the sharp ridge of a steep barn roof facing east. The wind blows north. Which side does the egg roll down?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Roosters don't lay eggs!",
            options = listOf(
                "The south slope",
                "Straight east",
                "Roosters don't lay eggs!",
                "Balanced on the ridge"
            ),
            clue = "Check the bird's gender before studying wind direction!",
            explanation = "Hens lay eggs—roosters never lay eggs at all!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_328",
            number = 272,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Word Match Only",
            prompt = "Tap the card that SPELLS the word ORANGE — ignore all text colors!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ORANGE",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t2_or1", "BLUE", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t2_or2", "ORANGE", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("t2_or3", "GREEN", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t2_or4", "BLACK", visualTintHex = 0xFFEF4444, isCorrectTarget = false)
            ),
            clue = "Read the spelling O-R-A-N-G-E regardless of its blue ink!",
            explanation = "ORANGE is spelled right there in bright blue ink!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_329",
            number = 273,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Hole in the Ground",
            prompt = "How much dirt sits inside an empty rectangular hole measuring 3 meters wide, 4 meters long, and 2 meters deep?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "None — it's a hole!",
            options = listOf(
                "24 cubic meters",
                "12 cubic meters",
                "None — it's a hole!",
                "9 cubic meters"
            ),
            clue = "If dirt were inside it, would it still be an empty hole?",
            explanation = "Zero dirt! An empty hole contains air, not dirt!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_330",
            number = 274,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Time Span Ladder",
            prompt = "Tap these units of time in order from SHORTEST to LONGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SECOND -> MINUTE -> HOUR -> WEEK -> DECADE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t2_ti4", "WEEK", sortRank = 4),
                InteractiveOption("t2_ti2", "MINUTE", sortRank = 2),
                InteractiveOption("t2_ti5", "DECADE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t2_ti1", "SECOND", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t2_ti3", "HOUR", sortRank = 3)
            ),
            clue = "60 seconds in a minute, 10 years in a decade!",
            explanation = "Second < Minute < Hour < Week < Decade!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_331",
            number = 275,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Backyard Fence Border",
            prompt = "A farmer builds a tall fence directly along the property border between Canada and the USA. If a hen lays an egg right on the line, who owns the egg?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "The farmer who owns the hen!",
            options = listOf(
                "Canada gets half",
                "The USA keeps it",
                "The farmer who owns the hen!",
                "Split down the yolk"
            ),
            clue = "Forget countries for a second—who bought and feeds the chicken?",
            explanation = "A hen's egg belongs to the farmer who owns the hen—no customs treaty needed!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_332",
            number = 276,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Instrument Impostor",
            prompt = "Three of these instruments use stretched strings. Tap the ONE woodwind horn!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "FLUTE",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t2_in1", "VIOLIN", isCorrectTarget = false),
                InteractiveOption("t2_in2", "GUITAR", isCorrectTarget = false),
                InteractiveOption("t2_in3", "FLUTE", isCorrectTarget = true),
                InteractiveOption("t2_in4", "CELLO", isCorrectTarget = false)
            ),
            clue = "Which one do you blow across instead of plucking or bowing?",
            explanation = "Violin, guitar, and cello all rely on strings—only the flute is played with breath!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_333",
            number = 277,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ten Lit Candles",
            prompt = "Ten tall wax candles burn brightly on a table. A cool breeze blows out two, and later one more goes out. If you don't relight them, how many candles remain tomorrow morning?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "3 — the seven lit ones burned away completely!",
            options = listOf(
                "7 candles",
                "10 candles",
                "3 — the seven lit ones burned away completely!",
                "None remain"
            ),
            clue = "Think about what happens to candles that KEEP burning all night!",
            explanation = "The 7 still-burning candles melted all the way down overnight, leaving only the 3 blown-out ones!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_334",
            number = 278,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Data Storage Giant",
            prompt = "Tap the LARGEST digital storage space below! Watch out for giant numbers with tiny units!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "1 TB",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t2_st1", "50,000 KB", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("t2_st2", "4,000 MB", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("t2_st3", "1 TB", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t2_st4", "64 GB", fontSizeScale = 1.2f, isCorrectTarget = false)
            ),
            clue = "1 Terabyte = 1,000 Gigabytes (approx)!",
            explanation = "1 TB (~1,000 GB) dwarfs 64 GB, 4,000 MB (4 GB), and 50,000 KB (50 MB)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_335",
            number = 279,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Electric Train Smoke",
            prompt = "A sleek modern electric high-speed train races north at 120 km/h while a stiff wind blows south at 40 km/h. Which way does its smoke blow?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Electric trains produce zero smoke!",
            options = listOf(
                "Straight south at 160 km/h",
                "Gentle curve southwest",
                "Electric trains produce zero smoke!",
                "Northward ahead of the train"
            ),
            clue = "Re-read the power source in the very first sentence!",
            explanation = "Electric trains run on overhead wires or third rails—there's no coal smoke to blow anywhere!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_336",
            number = 280,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spot the True Star",
            prompt = "Three of these glow brightly in space only by reflecting sunlight. Tap the ONE self-shining STAR!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "THE SUN",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t2_sp1", "THE MOON", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t2_sp2", "MARS", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t2_sp3", "THE SUN", visualTintHex = 0xFFF59E0B, isCorrectTarget = true),
                InteractiveOption("t2_sp4", "VENUS", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Which celestial object makes its own light through nuclear fusion?",
            explanation = "The Sun is our Solar System's glowing star—Moon, Mars, and Venus only reflect its shine!",
            rewardCoins = 25,
            iqGain = 6
        )
    )
}
