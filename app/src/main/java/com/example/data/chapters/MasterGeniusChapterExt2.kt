package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt2 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 2: MASTER LATERAL THINKING (859 - 878)
        // ==========================================
        RiddleLevel(
            id = "lvl_377",
            number = 859,
            chapter = ChapterId.MASTER_GENIUS,
            title = "The Silent Twin Witnesses",
            prompt = "Two people sit on opposite sides of a chessboard. Neither looks up once, yet both immediately notice a third person slip an envelope under the door. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "One sat facing the door — only 'neither looked up' was mentioned!",
            options = listOf(
                "They watched a mirror on the ceiling",
                "One sat facing the door — only 'neither looked up' was mentioned!",
                "The envelope was glowing neon",
                "They had three eyes"
            ),
            clue = "Did they have to look UP to see a door straight ahead—or notice the shadow/sound?",
            explanation = "Wait: sitting across a board means looking ahead toward the door—they didn't look *up*, they looked forward!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_378",
            number = 860,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two Trains, One Bird",
            prompt = "Two trains 100 km apart race directly toward each other at 50 km/h each. A super-fast bird flies back and forth between their noses at 120 km/h until they meet. Total distance flown by the bird?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "120 km",
            options = listOf("100 km", "120 km", "60 km", "240 km"),
            clue = "Don't add infinite bounces! Just find HOW LONG the trains travel before meeting!",
            explanation = "Closing speed = 50 + 50 = 100 km/h, so they meet in 1 hour. Flying 120 km/h for 1 hour = 120 km!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_379",
            number = 861,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Courtroom Shield",
            prompt = "Detectives ask for me right away: proof you were miles across town when the alarm rang! What 5-letter defense am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "ALIBI",
            decoyLetters = "PROFSW",
            clue = "Latin word meaning 'elsewhere'!",
            explanation = "An ALIBI proves a suspect was somewhere else when an incident occurred!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_380",
            number = 862,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Cyan Stroop Gauntlet",
            prompt = "DO NOT tap TEAL or BLUE words! Tap the tile whose INK COLOR is SKY BLUE!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "CRIMSON painted in Blue",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m2_st1", "BLUE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m2_st2", "CRIMSON", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("m2_st3", "TEAL", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m2_st4", "AZURE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false)
            ),
            clue = "Inspect the ink color of 'CRIMSON' carefully!",
            explanation = "'CRIMSON' is drawn in bright blue ink while 'BLUE', 'TEAL', and 'AZURE' use decoy colors!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_381",
            number = 863,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Unwanted Catch",
            prompt = "You can catch me in chilly winter winds without a net or baseball glove, yet you can never throw me back! What 4-letter annoyance am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "COLD",
            decoyLetters = "SNEEZ",
            clue = "Pack tissues and warm tea when you catch one!",
            explanation = "You can catch a COLD—and sadly you cannot simply toss it back!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_382",
            number = 864,
            chapter = ChapterId.MASTER_GENIUS,
            title = "The Poisoned Banquet",
            prompt = "A king receives 8 bottles of rare juice; 1 bottle is spoiled. How can royal tasters identify the 1 spoiled bottle using only 3 tasting cups in ONE round?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Mix drops using a 3-bit binary code across the 3 cups!",
            options = listOf(
                "Impossible — needs 7 cups",
                "Mix drops using a 3-bit binary code across the 3 cups!",
                "Smell each bottle twice",
                "Pour half into 2 cups"
            ),
            clue = "Number bottles 0 to 7 in binary (000 to 111)—one bit per cup!",
            explanation = "Each of the 3 cups tests one binary bit (4 bottles per cup); the exact combination that curdles pinpoints the bottle!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_383",
            number = 865,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Energy Scale Sequence",
            prompt = "Tap these physical speeds & scales in order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "ATOM -> CELL -> ANT -> MOUNTAIN -> PLANET",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m2_sc4", "MOUNTAIN", sortRank = 4),
                InteractiveOption("m2_sc2", "CELL", sortRank = 2),
                InteractiveOption("m2_sc5", "PLANET", fontSizeScale = 0.8f, sortRank = 5),
                InteractiveOption("m2_sc1", "ATOM", fontSizeScale = 1.35f, sortRank = 1),
                InteractiveOption("m2_sc3", "ANT", sortRank = 3)
            ),
            clue = "Millions of atoms form a molecule/cell; millions of cells form an ant!",
            explanation = "Atom < Cell < Ant < Mountain < Planet!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_384",
            number = 866,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Green Door Rule",
            prompt = "Behind the Green Glass Door, there are TREES, BOOKS, and APPLES—but NO leaves, NO pages, and NO oranges! Which of these fits behind the Green Glass Door?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "COFFEE",
            options = listOf("TEA", "COFFEE", "JUICE", "MILK"),
            clue = "Look closely at the letters inside GREEN GLASS DOOR, TREE, BOOK, APPLE!",
            explanation = "Every allowed word has consecutive double letters (EE, OO, PP)—so COFFEE fits, while tea/juice/milk do not!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_385",
            number = 867,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Missing Letter Sequence",
            prompt = "Three of these four words can be formed from the letters of 'MASTERMIND'. Tap the ONE word that CANNOT!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "STAIRS",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m2_an1", "STREAM", isCorrectTarget = false),
                InteractiveOption("m2_an2", "TRAINED", isCorrectTarget = false),
                InteractiveOption("m2_an3", "STAIRS", isCorrectTarget = true),
                InteractiveOption("m2_an4", "MINDSET", isCorrectTarget = false)
            ),
            clue = "Count how many 'S' letters exist in MASTERMIND!",
            explanation = "MASTERMIND has only ONE 'S', so you cannot spell STAIRS (needs two S's)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_386",
            number = 868,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Hotel Missing Dollar",
            prompt = "Three friends split a $30 bill ($10 each). The manager lowers it to $25 and sends $5 back; the bellhop pockets $2 and returns $1 each. Each paid $9 ($27) + bellhop $2 = $29. Where is the missing $1?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "No dollar is missing — $27 includes the bellhop's $2!",
            options = listOf(
                "Lost in tax rounding",
                "The manager accidentally kept $26",
                "No dollar is missing — $27 includes the bellhop's $2!",
                "Bellhop returned $0"
            ),
            clue = "Add the actual destinations of the cash: $25 hotel + $2 bellhop = $27 paid!",
            explanation = "You must SUBTRACT the bellhop's $2 from $27 ($27 - $2 = $25), not add them—plus $3 refunded = $30!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_387",
            number = 869,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two Fuse Timers",
            prompt = "You have two uneven ropes that each take exactly 60 minutes to burn completely—but burn at wildly uneven speeds along their length. How can you time EXACTLY 45 minutes?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Light Rope A at both ends + Rope B at one end; when A ends (30m), light B's other end!",
            options = listOf(
                "Fold Rope A into quarters and cut",
                "Light Rope A at both ends + Rope B at one end; when A ends (30m), light B's other end!",
                "Burn both ropes halfway and blow out",
                "Impossible with uneven speed"
            ),
            clue = "Lighting a 60-min rope at BOTH ends always burns it out in 30 min, regardless of uneven thickness!",
            explanation = "When Rope A burns out (30 min), Rope B has 30 min left; lighting B's second end burns the rest in 15 min (30+15=45)!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_388",
            number = 870,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Odd-Sum Checker",
            prompt = "Three of these multiplication pairs produce an EVEN product! Tap the ONLY pair whose answer is ODD!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "17 x 23",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m2_od1", "14 x 99", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m2_od2", "17 x 23", visualTintHex = 0xFFF59E0B, isCorrectTarget = true),
                InteractiveOption("m2_od3", "31 x 42", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m2_od4", "88 x 15", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false)
            ),
            clue = "An odd times an odd is always odd—any even factor forces the whole product even!",
            explanation = "17 and 23 are both odd, so 17 x 23 = 391 (odd)! Every other pair has an even factor!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_389",
            number = 871,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Factorial Power Trap",
            prompt = "Tap the LARGEST true math value! Watch out for factorials (!) and exponents!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "5!",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m2_fc1", "9^2", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("m2_fc2", "4! x 4", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("m2_fc3", "5!", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m2_fc4", "100 / 2", fontSizeScale = 1.3f, isCorrectTarget = false)
            ),
            clue = "5! = 5 x 4 x 3 x 2 x 1!",
            explanation = "5! = 120 beats 4! x 4 (96), 9^2 (81), and 100 / 2 (50)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_390",
            number = 872,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mislabeled Candy Jars",
            prompt = "Three opaque jars are labeled APPLES, ORANGES, and MIXED—and ALL THREE labels are guaranteed WRONG! Minimum pieces to taste to label all 3 jars correctly?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Just 1 piece — from the jar labeled MIXED!",
            options = listOf(
                "3 pieces (one per jar)",
                "2 pieces",
                "Just 1 piece — from the jar labeled MIXED!",
                "Impossible without peeking"
            ),
            clue = "Since MIXED is wrong, that jar MUST be either all apples or all oranges!",
            explanation = "Pick 1 fruit from 'MIXED'. Say it's an apple: that jar is APPLES! Since 'ORANGES' is wrong, it must be MIXED, leaving the last jar ORANGES!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_391",
            number = 873,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Desert Rescue Note",
            prompt = "A hiker leaves a note beside an empty canteen: 'I went north, turned east twice, and returned—facing the exact sun at noon.' Where is the hiker on Earth?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Near the South Pole (North is the only direction from the pole!)",
            options = listOf(
                "At the Equator",
                "Near the South Pole (North is the only direction from the pole!)",
                "Inside the Sahara Desert",
                "Crossing the Date Line"
            ),
            clue = "Wait—where on Earth do you walk North, turn right/east, and see noon sun northward?",
            explanation = "At the South Pole, every single path leaves heading North—the famous Antarctic polar twist!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_392",
            number = 874,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Greek Alphabet Order",
            prompt = "Tap these Greek letters in their traditional alphabet order from FIRST to LAST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ALPHA -> BETA -> GAMMA -> DELTA -> OMEGA",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m2_gr4", "DELTA", sortRank = 4),
                InteractiveOption("m2_gr2", "BETA", sortRank = 2),
                InteractiveOption("m2_gr5", "OMEGA", sortRank = 5),
                InteractiveOption("m2_gr1", "ALPHA", sortRank = 1),
                InteractiveOption("m2_gr3", "GAMMA", sortRank = 3)
            ),
            clue = "Alpha & Beta start the alphabet; Omega closes it!",
            explanation = "Alpha -> Beta -> Gamma -> Delta ... -> Omega!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_393",
            number = 875,
            chapter = ChapterId.MASTER_GENIUS,
            title = "100 Lockers Paradox",
            prompt = "100 closed lockers sit in a hall. Student 1 opens all; Student 2 toggles every 2nd; Student 3 toggles every 3rd... up to Student 100. Which lockers end up OPEN?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Only the 10 perfect squares (1, 4, 9, 16 ... 100)",
            options = listOf(
                "Only prime-numbered lockers",
                "All even lockers",
                "Only the 10 perfect squares (1, 4, 9, 16 ... 100)",
                "Only locker #1 and #100"
            ),
            clue = "A locker stays open ONLY if it has an ODD number of divisors!",
            explanation = "Divisors come in pairs except for square roots—only perfect squares (10 of them) are toggled an odd number of times!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_394",
            number = 876,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Odd-One-Out Logic Gate",
            prompt = "Three of these statements are logically GUARANTEED true if 'All squares are rectangles' and 'All rectangles have 4 corners'. Tap the FALSE statement!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "All rectangles are squares",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m2_lg1", "Squares have 4 corners", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m2_lg2", "All rectangles are squares", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("m2_lg3", "Squares are rectangles", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("m2_lg4", "No triangle is a square", visualTintHex = 0xFFF59E0B, isCorrectTarget = false)
            ),
            clue = "Watch out for reversing 'All A are B' into 'All B are A'!",
            explanation = "A long 2x10 rectangle isn't a square—reversing 'All squares are rectangles' is a classic fallacy!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_395",
            number = 877,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Monty's Three Doors",
            prompt = "On a game show you pick Door 1 out of 3 (1 prize, 2 goats). The host knows where the prize is and opens Door 3 showing a goat, then lets you SWITCH to Door 2. Should you switch?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Yes — switching doubles your odds from 1/3 to 2/3!",
            options = listOf(
                "No difference — both are 50/50",
                "Never switch — 1/3 is safer",
                "Yes — switching doubles your odds from 1/3 to 2/3!",
                "Stay — host always hides behind #1"
            ),
            clue = "There was a 2/3 chance your original pick was WRONG—and the host eliminated the other wrong door!",
            explanation = "Classic Monty Hall problem: staying wins 1/3 of the time; switching captures the remaining 2/3!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_396",
            number = 878,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Ultimate Engine",
            prompt = "I weigh only three pounds inside a silent dark vault, burn zero fuel like gasoline, yet conjure galaxies, solve every riddle, and wrote this very puzzle! What 5-letter wonder am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.GENIUS,
            answer = "BRAIN",
            decoyLetters = "MINDST",
            clue = "Resting safely right inside your skull—and sharpening with every level solved!",
            explanation = "Your BRAIN — the unstoppable puzzle-solving engine inside your skull!",
            rewardCoins = 75,
            iqGain = 15
        )
    )
}
