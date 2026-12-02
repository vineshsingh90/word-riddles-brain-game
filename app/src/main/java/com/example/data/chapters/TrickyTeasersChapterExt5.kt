package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt5 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 5: TRICKY BRAIN TEASERS (326 - 350)
        // ==========================================
        RiddleLevel(
            id = "lvl_576",
            number = 326,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Twin Birthday Twist",
            prompt = "Maya and Leo have the exact same parents, were born in the same hospital on the same day of the same year, yet they are NOT twins. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "They are two of a set of triplets (or quadruplets)!",
            options = listOf(
                "One was born before midnight",
                "They are two of a set of triplets (or quadruplets)!",
                "They are cousins born together",
                "Hospital clocks jumped backwards"
            ),
            clue = "Two isn't the only possible number of babies born together!",
            explanation = "Maya and Leo are two members of triplets (three babies born at once)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_577",
            number = 327,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Polygon Side Climb",
            prompt = "Tap these shapes in order from FEWEST sides to MOST sides!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "TRIANGLE -> SQUARE -> PENTAGON -> HEXAGON -> OCTAGON",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t5_sh4", "HEXAGON", sortRank = 4),
                InteractiveOption("t5_sh2", "SQUARE", sortRank = 2),
                InteractiveOption("t5_sh5", "OCTAGON", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t5_sh1", "TRIANGLE", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t5_sh3", "PENTAGON", sortRank = 3)
            ),
            clue = "Tri = 3, Square = 4, Penta = 5, Hexa = 6, Octa = 8!",
            explanation = "Triangle (3) < Square (4) < Pentagon (5) < Hexagon (6) < Octagon (8)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_578",
            number = 328,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Unbroken Ten-Foot Drop",
            prompt = "A builder drops a raw, unboiled chicken egg onto a solid concrete floor from ten feet high, and it lands without cracking a millimeter. Why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Concrete floors are super tough — a single egg can't crack concrete!",
            options = listOf(
                "He soaked it in vinegar first",
                "Concrete floors are super tough — a single egg can't crack concrete!",
                "Air resistance slowed it down",
                "It landed upright on its tip"
            ),
            clue = "Read 'it lands without cracking' carefully: what's 'it' referring to in this classic pun?",
            explanation = "Sure, the egg broke—but the solid CONCRETE FLOOR didn't crack a bit!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_579",
            number = 329,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Gas State Oddity",
            prompt = "At room temperature, three of these elements are invisible gases—tap the ONE liquid metal!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "MERCURY",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t5_el1", "OXYGEN", isCorrectTarget = false),
                InteractiveOption("t5_el2", "HELIUM", isCorrectTarget = false),
                InteractiveOption("t5_el3", "MERCURY", isCorrectTarget = true),
                InteractiveOption("t5_el4", "NITROGEN", isCorrectTarget = false)
            ),
            clue = "Silvery liquid element famously used in vintage thermometers!",
            explanation = "MERCURY is liquid at room temperature, while oxygen, helium, and nitrogen are gases!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_580",
            number = 330,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ten-Foot Ladder Tide",
            prompt = "A rope ladder hangs down the side of an anchored sailboat with 6 rungs spaced 1 foot apart; the bottom rung just kisses the ocean. If the tide rises 3 feet, how many rungs go underwater?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Still 0 rungs — the floating boat rises right up with the tide!",
            options = listOf(
                "3 rungs go underwater",
                "4 rungs go underwater",
                "Still 0 rungs — the floating boat rises right up with the tide!",
                "2 rungs go underwater"
            ),
            clue = "Does a boat stay nailed to the ocean floor when water rises?",
            explanation = "Because the sailboat floats on the surface, the boat and its attached ladder rise 3 feet with the tide!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_581",
            number = 331,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Purple Ink Hunt",
            prompt = "Tap the tile written in PURPLE ink — ignore the actual word spelled inside!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ORANGE painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t5_pr1", "PURPLE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t5_pr2", "LAVENDER", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t5_pr3", "PLUM", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t5_pr4", "ORANGE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true)
            ),
            clue = "PURPLE, LAVENDER, and PLUM are all painted other colors—check ORANGE!",
            explanation = "'ORANGE' is tinted purple while the purple-themed names are green, red, and blue!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_582",
            number = 332,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Half-Empty Trick",
            prompt = "If it takes 10 minutes to hard-boil ONE chicken egg in a pot of bubbling water, how long does it take to boil FIVE chicken eggs together in the same pot?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "10 minutes — they all cook at the same time",
            options = listOf(
                "50 minutes",
                "25 minutes",
                "10 minutes — they all cook at the same time",
                "15 minutes"
            ),
            clue = "Do eggs wait in single file to absorb boiling heat?",
            explanation = "All five eggs simmer simultaneously in the same boiling pot, taking just 10 minutes!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_583",
            number = 333,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spot the Exact Word",
            prompt = "Scan carefully and tap the tile spelling 'BRAIN' with zero tricks!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "BRAIN",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t5_hw1", "BRA1N", isCorrectTarget = false),
                InteractiveOption("t5_hw2", "BRIAN", isCorrectTarget = false),
                InteractiveOption("t5_hw3", "BRAIN", isCorrectTarget = true),
                InteractiveOption("t5_hw4", "BRAINN", isCorrectTarget = false)
            ),
            clue = "Check the I-N order and make sure there's no '1' or extra 'N'!",
            explanation = "B-R-A-I-N is the exact word—not BRA1N, BRIAN, or BRAINN!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_584",
            number = 334,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Hole Half-Full",
            prompt = "How many cubic yards of dirt sit inside a rectangular garden hole that measures 3 yards deep, 4 yards wide, and 5 yards long?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Zero — there is no dirt inside a hole!",
            options = listOf(
                "60 cubic yards",
                "12 cubic yards",
                "Zero — there is no dirt inside a hole!",
                "30 cubic yards"
            ),
            clue = "Don't multiply dimensions before asking what a 'hole' actually is!",
            explanation = "A hole is empty space—if there were dirt inside it, it wouldn't be a hole!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_585",
            number = 335,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Memory Size Trap",
            prompt = "Font size is lying again! Tap the tile holding the BIGGEST amount of digital storage!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "2 GIGABYTES",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t5_mem1", "900 MB", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t5_mem2", "500,000 KB", fontSizeScale = 1.2f, isCorrectTarget = false),
                InteractiveOption("t5_mem3", "2 GIGABYTES", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t5_mem4", "1,500 MB", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "1 Gigabyte is roughly 1,000 Megabytes!",
            explanation = "2 GIGABYTES (~2,000 MB) beats 1,500 MB, 900 MB, and ~500 MB!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_586",
            number = 336,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Sleepy Doctor Mystery",
            prompt = "Before the discovery of Mount Everest in 1852 as the world's highest peak, what was the tallest mountain on Earth?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Mount Everest — it was still tallest before humans measured it!",
            options = listOf(
                "K2",
                "Mount Kilimanjaro",
                "Mount Everest — it was still tallest before humans measured it!",
                "Mount Olympus"
            ),
            clue = "Did Everest suddenly sprout out of the ground when surveyors first measured it?",
            explanation = "Mount Everest was already standing tallest long before surveyors recorded its height!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_587",
            number = 337,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Musical Pitch Climb",
            prompt = "Tap these brass & string instruments in order from HIGHEST pitch to LOWEST bass pitch!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "VIOLIN -> VIOLA -> CELLO -> DOUBLE BASS",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t5_st3", "CELLO", sortRank = 3),
                InteractiveOption("t5_st1", "VIOLIN", fontSizeScale = 0.85f, sortRank = 1),
                InteractiveOption("t5_st4", "DOUBLE BASS", fontSizeScale = 1.3f, sortRank = 4),
                InteractiveOption("t5_st2", "VIOLA", sortRank = 2)
            ),
            clue = "Notice the prompt asks HIGHEST pitch FIRST down to LOWEST pitch!",
            explanation = "As string instruments grow larger, pitch drops: Violin -> Viola -> Cello -> Double Bass!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_588",
            number = 338,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two-Week Month",
            prompt = "Some months boast 31 days and others pack 30 days. Exactly how many months on a standard calendar have 28 days?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "All 12 months have at least 28 days!",
            options = listOf(
                "Only 1 (February)",
                "All 12 months have at least 28 days!",
                "4 months",
                "6 months"
            ),
            clue = "Read carefully: does it say 'ONLY 28 days', or simply 'have 28 days'?",
            explanation = "Every single one of all 12 months reaches day 28!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_589",
            number = 339,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ocean Impostor",
            prompt = "Three of these are real oceans on Earth. Tap the ONE body of water that is a SEA, not an ocean!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "MEDITERRANEAN",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t5_oc1", "PACIFIC", isCorrectTarget = false),
                InteractiveOption("t5_oc2", "ATLANTIC", isCorrectTarget = false),
                InteractiveOption("t5_oc3", "MEDITERRANEAN", isCorrectTarget = true),
                InteractiveOption("t5_oc4", "INDIAN", isCorrectTarget = false)
            ),
            clue = "Sandwiched between Southern Europe and North Africa!",
            explanation = "The MEDITERRANEAN is an enclosed sea, whereas Pacific, Atlantic, and Indian are major oceans!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_590",
            number = 340,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Basement Window Escape",
            prompt = "A clever detective escapes from a locked windowless concrete tower using only a mirror and a wooden table. Wait—how did he get out in this classic joke?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "He saw what he saw, took the saw, cut the table in half, put two halves together to make a whole, and climbed out the hole!",
            options = listOf(
                "He dug beneath the foundation with a spoon",
                "He saw what he saw, took the saw, cut the table in half, put two halves together to make a whole, and climbed out the hole!",
                "He shattered the mirror to signal guards",
                "He waited for daylight to unlock the door"
            ),
            clue = "It's a classic pun chain: 'saw' -> 'halves' -> 'whole/hole'!",
            explanation = "Pure wordplay magic: saw (past of see) -> saw (tool) -> two halves make a whole (hole)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_591",
            number = 341,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Emerald Word Discipline",
            prompt = "Tap the tile painted in GREEN ink — do NOT tap any tile just because it spells GREEN!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "CRIMSON painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t5_gr1", "GREEN", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t5_gr2", "LIME", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t5_gr3", "CRIMSON", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("t5_gr4", "EMERALD", visualTintHex = 0xFFF59E0B, isCorrectTarget = false)
            ),
            clue = "Check the font hue on CRIMSON!",
            explanation = "'CRIMSON' is painted in green ink while GREEN, LIME, and EMERALD are purple, red, and amber!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_592",
            number = 342,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "One-Story Paint Job",
            prompt = "In a cheerful single-story yellow house, the walls are yellow, carpets are yellow, curtains are yellow, and sofas are yellow. What color are the stairs?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "There are no stairs in a single-story house!",
            options = listOf(
                "Bright canary yellow",
                "Crisp white oak",
                "There are no stairs in a single-story house!",
                "Warm beige"
            ),
            clue = "Count how many floors a 'single-story' house has!",
            explanation = "A one-story house has only one floor—so it doesn't have any upstairs staircase!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_593",
            number = 343,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Time Value Illusion",
            prompt = "Small fonts can hide big spans! Tap the tile representing the LONGEST stretch of time!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "2 HOURS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t5_hr1", "95 MINUTES", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t5_hr2", "3,600 SECONDS", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("t5_hr3", "2 HOURS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t5_hr4", "1.5 HOURS", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "Convert everything into minutes: 1 hour = 60 minutes, 3,600 seconds = 60 minutes!",
            explanation = "2 HOURS = 120 minutes, beating 95 minutes, 90 minutes (1.5 h), and 60 minutes (3,600 s)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_594",
            number = 344,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Sharp Focus Spot",
            prompt = "Find and tap the exact word 'FOCUS' among these sneaky near-twins!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "FOCUS",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t5_fc1", "FOCVS", isCorrectTarget = false),
                InteractiveOption("t5_fc2", "F0CUS", isCorrectTarget = false),
                InteractiveOption("t5_fc3", "FOCSU", isCorrectTarget = false),
                InteractiveOption("t5_fc4", "FOCUS", isCorrectTarget = true)
            ),
            clue = "Watch out for a zero '0', swapped 'SU', or 'V'!",
            explanation = "F-O-C-U-S is spelled cleanly with O, U, and S in order!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_595",
            number = 345,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Cold Coat Decision",
            prompt = "You arrive at a frosty mountain lodge with zero heating yet, holding a dry coat, wool gloves, and thick socks. Wait—what keeps your body warm: the coat's own heat or your body heat?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Your own body heat — coats only trap warmth inside!",
            options = listOf(
                "Wool fibers generate electricity",
                "Your own body heat — coats only trap warmth inside!",
                "Zippers radiate friction",
                "Coats push cold air into gloves"
            ),
            clue = "Does an empty coat sitting on a chair warm up by itself?",
            explanation = "Insulating clothes don't create heat—they trap air pockets that keep your own body warmth from escaping!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_596",
            number = 346,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Temperature Climb",
            prompt = "Tap these states of water in order from COLDEST to HOTTEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "GLACIER ICE -> MELTING SLUSH -> TAP WATER -> STEAM",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t5_wt3", "TAP WATER", sortRank = 3),
                InteractiveOption("t5_wt1", "GLACIER ICE", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("t5_wt4", "STEAM", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("t5_wt2", "MELTING SLUSH", sortRank = 2)
            ),
            clue = "Solid cold glacier below 0°C -> 0°C slush -> room temp -> 100°C+ steam!",
            explanation = "Glacier Ice < Melting Slush < Tap Water < Boiling Steam!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_597",
            number = 347,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Mammal Under Waves",
            prompt = "Three of these ocean dwellers breathe underwater through gills. Tap the ONE that surfaces to breathe AIR through lungs!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "ORCA",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t5_sea1", "SALMON", isCorrectTarget = false),
                InteractiveOption("t5_sea2", "TUNA", isCorrectTarget = false),
                InteractiveOption("t5_sea3", "ORCA", isCorrectTarget = true),
                InteractiveOption("t5_sea4", "SHARK", isCorrectTarget = false)
            ),
            clue = "Also known as the killer whale—an ocean mammal!",
            explanation = "ORCAS are marine mammals with blowholes for breathing air, while salmon, tuna, and sharks are fish with gills!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_598",
            number = 348,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Blind Coin Check",
            prompt = "In a bright room, a cashier hands you two normal US coins totaling 30 cents, and tells you: 'One of them is NOT a nickel.' Which two coins are they?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "A quarter (25¢) and a nickel (5¢)",
            options = listOf(
                "Three dimes",
                "A quarter (25¢) and a nickel (5¢)",
                "Two dimes and two nickels",
                "One half-dollar minus twenty cents"
            ),
            clue = "ONE of the two coins isn't a nickel—what about the OTHER coin?",
            explanation = "The quarter is the one that is NOT a nickel—leaving the other coin free to be a nickel (25¢ + 5¢ = 30¢)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_599",
            number = 349,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Backwards Race Finish",
            prompt = "At a quirky carnival, competitors must cross the finish line riding someone ELSE'S bicycle—slowest rider across wins! Riders stall forever until a clever bystander whispers two words and everyone pedals frantically. What did he say?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Switch bikes!",
            options = listOf(
                "Pedal backwards!",
                "Drop your chains!",
                "Switch bikes!",
                "Walk beside it!"
            ),
            clue = "Your bike only wins if it arrives LAST—so what happens if you ride a rival's bike?",
            explanation = "By switching bikes, each rider wants the bike under them (a rival's bike!) to cross FIRST so their own bike finishes last!",
            rewardCoins = 35,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_600",
            number = 350,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Crimson Ink Finale",
            prompt = "Final Chapter 2 reflex check: tap the tile painted in RED ink — NOT the word RED!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "AZURE painted in Red",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t5_fn1", "RED", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t5_fn2", "SCARLET", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t5_fn3", "RUBY", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t5_fn4", "AZURE", visualTintHex = 0xFFEF4444, isCorrectTarget = true)
            ),
            clue = "RED, SCARLET, and RUBY are decoy paint tints—inspect AZURE!",
            explanation = "'AZURE' is printed in crisp red ink while RED, SCARLET, and RUBY wear green, blue, and amber!",
            rewardCoins = 30,
            iqGain = 7
        )
    )
}
