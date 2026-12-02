package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt6 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 6: TRICKY BRAIN TEASERS (351 - 375)
        // ==========================================
        RiddleLevel(
            id = "lvl_801",
            number = 351,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Empty Glass Pour",
            prompt = "A neat row of 6 drinking glasses stands on a tray: the first 3 are filled to the brim with orange juice, and the last 3 are completely empty. Moving ONLY ONE glass, how can you rearrange them so full and empty glasses alternate?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Pick up the 2nd filled glass, pour its juice into the 5th empty glass, and set it back down!",
            options = listOf(
                "Slide glass #2 past glass #6",
                "Pick up the 2nd filled glass, pour its juice into the 5th empty glass, and set it back down!",
                "Tilt the entire tray sideways",
                "Impossible in just 1 move"
            ),
            clue = "Does 'moving' a glass forbid pouring what's inside it?",
            explanation = "Pouring glass #2 into glass #5 and returning #2 to its spot leaves Full-Empty-Full-Empty-Full-Empty in a single move!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_802",
            number = 352,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Magenta Ink Switch",
            prompt = "Don't read the color words—tap the tile painted in RED ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SILVER painted in Red",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t6_rd1", "RED", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t6_rd2", "MAROON", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t6_rd3", "SILVER", visualTintHex = 0xFFEF4444, isCorrectTarget = true),
                InteractiveOption("t6_rd4", "CORAL", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Ignore RED, MAROON, and CORAL—check SILVER's font color!",
            explanation = "'SILVER' is printed in bright red ink while the red-named words wear purple, green, and blue!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_803",
            number = 353,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Solar System Spin",
            prompt = "Three of these planets spin counterclockwise (like Earth) on their axes. Tap the ONE planet that spins BACKWARD (retrograde, sun rising in the west)!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "VENUS",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t6_pl1", "MERCURY", isCorrectTarget = false),
                InteractiveOption("t6_pl2", "MARS", isCorrectTarget = false),
                InteractiveOption("t6_pl3", "VENUS", isCorrectTarget = true),
                InteractiveOption("t6_pl4", "JUPITER", isCorrectTarget = false)
            ),
            clue = "Earth's fiery cloud-wrapped neighbor rotates clockwise!",
            explanation = "VENUS rotates clockwise (retrograde), so the Sun actually rises in the west there!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_804",
            number = 354,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Silent Apple Bite",
            prompt = "What is worse than finding a tiny green worm inside a crisp red apple you are snacking on?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Finding HALF a worm!",
            options = listOf(
                "Finding a bruised brown spot",
                "Finding HALF a worm!",
                "Dropping the apple in grass",
                "Discovering it's sour"
            ),
            clue = "Think about where the OTHER half of that worm went!",
            explanation = "Finding HALF a worm means you already ate the first half!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_805",
            number = 355,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Coin Size Versus Value",
            prompt = "Tap these standard US coins in order from LOWEST face value to HIGHEST face value (don't sort by physical coin width!)!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "PENNY -> NICKEL -> DIME -> QUARTER -> HALF DOLLAR",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t6_cn4", "QUARTER", sortRank = 4),
                InteractiveOption("t6_cn2", "NICKEL", fontSizeScale = 1.15f, sortRank = 2),
                InteractiveOption("t6_cn5", "HALF DOLLAR", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t6_cn1", "PENNY", sortRank = 1),
                InteractiveOption("t6_cn3", "DIME", fontSizeScale = 0.9f, sortRank = 3)
            ),
            clue = "Remember a tiny DIME (10¢) is worth more than a wider NICKEL (5¢)!",
            explanation = "1¢ Penny < 5¢ Nickel < 10¢ Dime < 25¢ Quarter < 50¢ Half Dollar!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_806",
            number = 356,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Seven-Day Month Gap",
            prompt = "Without using any calendar tricks, how can a woman go 8 full days without sleeping a single wink and still feel completely refreshed?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "She sleeps every NIGHT!",
            options = listOf(
                "She drinks iced espresso",
                "She sleeps every NIGHT!",
                "She takes 10-minute power naps",
                "She lives near the North Pole"
            ),
            clue = "Notice the wording: '8 full DAYS without sleeping'!",
            explanation = "She stays awake all 8 days because she sleeps soundly every single NIGHT!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_807",
            number = 357,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Hidden Word Precision",
            prompt = "Find and tap the tile spelling 'SPARK' cleanly with zero disguised typos!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SPARK",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t6_sp1", "SPRAK", isCorrectTarget = false),
                InteractiveOption("t6_sp2", "5PARK", isCorrectTarget = false),
                InteractiveOption("t6_sp3", "SPARK", isCorrectTarget = true),
                InteractiveOption("t6_sp4", "SHARK", isCorrectTarget = false)
            ),
            clue = "Check S-P-A-R-K without '5', 'H', or swapped 'RA'!",
            explanation = "S-P-A-R-K is the clean match among SPRAK, 5PARK, and SHARK!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_808",
            number = 358,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Midnight Train Crossing",
            prompt = "Two long freight trains approach each other from opposite cities along the EXACT SAME single railroad track with no side switches, yet neither crashes or stops. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "They arrived at DIFFERENT times of day!",
            options = listOf(
                "One train jumped over the other",
                "They arrived at DIFFERENT times of day!",
                "They coupled together mid-track",
                "One train drove backward"
            ),
            clue = "Did the story say they traveled on that track AT THE SAME MOMENT?",
            explanation = "The prompt never said they ran simultaneously—one crossed in the morning and the other at night!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_809",
            number = 359,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Volume Value Trap",
            prompt = "Giant labels try to trick you! Tap the container holding the MOST liquid volume!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "2 LITERS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t6_vl1", "950 ML", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t6_vl2", "1,500 ML", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("t6_vl3", "2 LITERS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t6_vl4", "1.2 LITERS", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "1 Liter = 1,000 milliliters (mL)!",
            explanation = "2 LITERS = 2,000 mL, beating 1,500 mL, 1,200 mL, and 950 mL!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_810",
            number = 360,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Dry Towel Mystery",
            prompt = "A spotless white cotton towel falls straight into a swimming pool full of water—and yet when you pull it back out, it isn't wet at all. Wait: what happened to the pool?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "The swimming pool was frozen solid into ice!",
            options = listOf(
                "Cotton repels chlorine",
                "The swimming pool was frozen solid into ice!",
                "Air bubbles shielded it",
                "It fell horizontally"
            ),
            clue = "What state is water in during a deep January freeze?",
            explanation = "If the pool water is frozen solid into hard ice, the towel lands dry right on top!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_811",
            number = 361,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spiny Mammal Spot",
            prompt = "Three of these creatures lay soft or leathery eggs. Tap the ONE animal that gives LIVE birth instead!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "BAT",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t6_an1", "PLATYPUS", isCorrectTarget = false),
                InteractiveOption("t6_an2", "ECHIDNA", isCorrectTarget = false),
                InteractiveOption("t6_an3", "BAT", isCorrectTarget = true),
                InteractiveOption("t6_an4", "PENGUIN", isCorrectTarget = false)
            ),
            clue = "Platypus and echidna are the famous egg-laying monotremes—what about the winged mammal?",
            explanation = "BATS are placental mammals that give live birth, whereas platypuses, echidnas, and penguins all lay eggs!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_812",
            number = 362,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spelling Bee Trap",
            prompt = "Read slowly: if the word 'Y-E-S' is pronounced 'yes', what does 'E-Y-E-S' pronounce?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Eyes!",
            options = listOf("E-yes", "Ayes", "Eyes!", "Why-es"),
            clue = "Don't add 'e-' in front of 'yes'—read the actual English word!",
            explanation = "E-Y-E-S is simply the everyday plural noun 'eyes'!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_813",
            number = 363,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Green Ink Discipline",
            prompt = "Ignore the words—tap ONLY the tile drawn in GREEN ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "BLACK painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t6_gr1", "GREEN", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t6_gr2", "OLIVE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t6_gr3", "MINT", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t6_gr4", "BLACK", visualTintHex = 0xFF10B981, isCorrectTarget = true)
            ),
            clue = "Check the font color on BLACK!",
            explanation = "'BLACK' wears emerald green ink while GREEN, OLIVE, and MINT wear blue, red, and amber!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_814",
            number = 364,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Unbroken Window Toss",
            prompt = "A boy tosses a solid leather softball straight through a clear glass living-room windowpane—yet not a single crack appears in the glass. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The window was wide open!",
            options = listOf(
                "The ball was made of foam",
                "The window was wide open!",
                "Tempered glass bends inward",
                "He threw it super gently"
            ),
            clue = "When can an object pass cleanly 'through a window' without touching glass?",
            explanation = "Sliding the window wide open lets the ball sail cleanly through the open frame!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_815",
            number = 365,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Rainbow Order Dash",
            prompt = "Tap these rainbow colors in order from LONGEST wavelength (top of arc) to SHORTEST wavelength (inner arc)!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "RED -> YELLOW -> GREEN -> BLUE -> VIOLET",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t6_rb4", "BLUE", sortRank = 4),
                InteractiveOption("t6_rb2", "YELLOW", sortRank = 2),
                InteractiveOption("t6_rb5", "VIOLET", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t6_rb1", "RED", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("t6_rb3", "GREEN", sortRank = 3)
            ),
            clue = "Follow ROY G. BIV from Red down to Violet!",
            explanation = "Red -> Yellow -> Green -> Blue -> Violet!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_816",
            number = 366,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Missing Step Hotel",
            prompt = "A hungry traveler checks into a historic hotel and sees NO elevator—just a sign saying 'Walk up 40 steps to Floor 3.' Wait: if you jump 2 steps at a time from Step 0, how many jumps reach Step 40? Wait—actually, why did a careless clerk fall 20 feet down a ladder without getting bruised?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "He fell from the BOTTOM rung just 1 foot off the floor!",
            options = listOf(
                "He wore steel-toe boots",
                "He fell from the BOTTOM rung just 1 foot off the floor!",
                "The ladder was made of rubber",
                "He landed on a haystack"
            ),
            clue = "A 20-foot ladder has rungs near the top AND rungs near the ground!",
            explanation = "Standing on the bottom rung of a 20-foot ladder puts you inches off the ground—no bruise at all!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_817",
            number = 367,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Fast Finger Word Check",
            prompt = "Scan sharply and tap the ONLY tile spelling 'QUICK' properly!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "QUICK",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t6_qk1", "QUCIK", isCorrectTarget = false),
                InteractiveOption("t6_qk2", "QU1CK", isCorrectTarget = false),
                InteractiveOption("t6_qk3", "QUICK", isCorrectTarget = true),
                InteractiveOption("t6_qk4", "OUICK", isCorrectTarget = false)
            ),
            clue = "Watch out for 'O' instead of 'Q', '1' instead of 'I', or swapped 'CI'!",
            explanation = "Q-U-I-C-K is the exact match among QUCIK, QU1CK, and OUICK!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_818",
            number = 368,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two Brothers Birthday",
            prompt = "An older twin born in March always celebrates his birthday ONE DAY BEFORE his younger twin—even though they were born only ten minutes apart! Wait: actually in 2024 it was normal, how can a brother born SECOND be OLDER on paper when flying westward?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Crossing the International Date Line (or Daylight Saving clock fallback!)",
            options = listOf(
                "Leap years reverse birth order",
                "Crossing the International Date Line (or Daylight Saving clock fallback!)",
                "Hospital clocks run counterclockwise",
                "Twins inherit reversed ages"
            ),
            clue = "Think of crossing time-zone midnight OR the autumn 2:00 AM -> 1:00 AM Daylight Saving fallback!",
            explanation = "If Twin A is born at 1:55 AM before the 2:00 AM autumn clock fallback, Twin B born 10 minutes later is recorded at 1:05 AM—earlier on paper!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_819",
            number = 369,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Temperature Trap",
            prompt = "Ignore giant font tricks! Tap the temperature reading that is WARMEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "30° CELSIUS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t6_tp1", "75° FAHRENHEIT", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t6_tp2", "20° CELSIUS", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("t6_tp3", "30° CELSIUS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t6_tp4", "68° FAHRENHEIT", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "30°C = 86°F, while 20°C = 68°F!",
            explanation = "30° Celsius (86°F) is comfortably warmer than 75°F, 20°C (68°F), and 68°F!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_820",
            number = 370,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Heavy Ship Anchor",
            prompt = "Wait: a massive iron ship weighs 50,000 tons, yet floats effortlessly across deep oceans—what happens if you drop a small solid steel coin beside it?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The coin sinks because its solid metal has no air-filled hull!",
            options = listOf(
                "It floats beside the hull",
                "The coin sinks because its solid metal has no air-filled hull!",
                "Saltwater magnetizes coins",
                "It bounces off ocean waves"
            ),
            clue = "Archimedes' principle compares AVERAGE density—hollow ship hull vs. solid coin!",
            explanation = "Ships float because their wide hollow hulls trap lots of air, lowering average density below water—unlike a solid coin!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_821",
            number = 371,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Capital City Trap",
            prompt = "Three of these famous cities are the official CAPITAL of their country. Tap the ONE city that is NOT its nation's capital!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "SYDNEY",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t6_ct1", "OTTAWA", isCorrectTarget = false),
                InteractiveOption("t6_ct2", "CANBERRA", isCorrectTarget = false),
                InteractiveOption("t6_ct3", "SYDNEY", isCorrectTarget = true),
                InteractiveOption("t6_ct4", "TOKYO", isCorrectTarget = false)
            ),
            clue = "Australia's largest harbor city vs. its planned capital!",
            explanation = "CANBERRA is Australia's capital, NOT SYDNEY (while Ottawa and Tokyo are capitals of Canada and Japan)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_822",
            number = 372,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two Coins, One Rule",
            prompt = "A baker places 3 fresh pies on a rack, cuts each pie into 4 equal slices, and eats 2 slices. Wait—no: a farmer owns 4 black sheep, 3 white sheep, and 1 spotted goat. If you call a goat's tail a leg, how many legs does a goat have?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Still 4 legs — calling a tail a leg doesn't turn it into one!",
            options = listOf(
                "5 legs",
                "Still 4 legs — calling a tail a leg doesn't turn it into one!",
                "6 legs",
                "3 legs"
            ),
            clue = "Classic Abraham Lincoln riddle: labels don't change anatomy!",
            explanation = "Calling a tail a leg doesn't make it a leg—a goat still walks on 4 real legs!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_823",
            number = 373,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Purple Ink Reflex",
            prompt = "Ignore every word's meaning—tap ONLY the tile painted in PURPLE ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "GOLD painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t6_pr1", "PURPLE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t6_pr2", "ORCHID", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t6_pr3", "GOLD", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true),
                InteractiveOption("t6_pr4", "LILAC", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "PURPLE, ORCHID, and LILAC are red, blue, and green traps—tap GOLD!",
            explanation = "'GOLD' wears royal purple paint while the purple-sounding labels wear decoy inks!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_824",
            number = 374,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Left vs Right Mirror",
            prompt = "Stand facing a flat bathroom mirror and raise your RIGHT hand. Looking at your reflection's perspective, wait—mirrors don't actually swap left and right! What axis DO flat mirrors really reverse?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Front-to-back (depth along the axis perpendicular to the glass!)",
            options = listOf(
                "Up and down vertically",
                "Left and right horizontally",
                "Front-to-back (depth along the axis perpendicular to the glass!)",
                "Clockwise spin only"
            ),
            clue = "Point toward the mirror and your reflection points BACK toward you—your left side stays on the left side of the glass!",
            explanation = "A flat mirror flips FRONT-to-BACK (inside-out along the mirror normal), NOT left-to-right!",
            rewardCoins = 35,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_825",
            number = 375,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ocean Depth Layering",
            prompt = "Tap these Earth layers in order from OUTERMOST sky down to INNERMOST core!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ATMOSPHERE -> CRUST -> MANTLE -> OUTER CORE -> INNER CORE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t6_er4", "OUTER CORE", sortRank = 4),
                InteractiveOption("t6_er2", "CRUST", sortRank = 2),
                InteractiveOption("t6_er5", "INNER CORE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t6_er1", "ATMOSPHERE", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("t6_er3", "MANTLE", sortRank = 3)
            ),
            clue = "Sky air first -> surface rock -> hot mantle -> liquid outer -> solid inner!",
            explanation = "Atmosphere -> Crust -> Mantle -> Outer Core -> Inner Core!",
            rewardCoins = 25,
            iqGain = 6
        )
    )
}
