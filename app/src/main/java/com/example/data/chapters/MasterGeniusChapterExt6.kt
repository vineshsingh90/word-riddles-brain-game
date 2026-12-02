package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt6 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 6: MASTER LATERAL THINKING (951 - 975)
        // ==========================================
        RiddleLevel(
            id = "lvl_951",
            number = 951,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Unlock Hidden Script",
            prompt = "Crack secret codes, untangle sloppy handwriting, or translate ancient stone inscriptions using this 8-letter verb meaning 'decode'! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "DECIPHER",
            decoyLetters = "CRACK",
            clue = "DE- + CIPHER: turn scrambled symbols back into clear text.",
            explanation = "To DECIPHER is to uncover clear meaning hidden behind cryptic symbols!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_952",
            number = 952,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Wolf, Goat & Cabbage",
            prompt = "A farmer must ferry a wolf, a goat, and a cabbage across a river in a tiny boat holding ONLY the farmer plus 1 item at a time. Left unwatched, the wolf eats the goat or the goat eats the cabbage. What MUST the farmer carry across on Trip #1?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "The Goat (so wolf and cabbage stay safely together!)",
            options = listOf(
                "The Wolf first",
                "The Cabbage first",
                "The Goat (so wolf and cabbage stay safely together!)",
                "Cross empty first"
            ),
            clue = "The wolf has zero interest in eating cabbage!",
            explanation = "Ferry the Goat first (leaving Wolf + Cabbage safely), return empty, bring Wolf (and bring Goat BACK!), swap Goat for Cabbage, then return once more for the Goat!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_953",
            number = 953,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Logic Foundation",
            prompt = "'All mammals breathe air; whales are mammals...' Both starting statements feeding a deductive conclusion bear this 7-letter logical noun!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.TRICKY,
            answer = "PREMISE",
            decoyLetters = "PROFS",
            clue = "Starting assumption of a syllogism.",
            explanation = "Every sound conclusion stands on solid, true PREMISES!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_954",
            number = 954,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Scientific Method Order",
            prompt = "Tap these steps of disciplined investigation from FIRST to LAST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "OBSERVE -> HYPOTHESIZE -> EXPERIMENT -> ANALYZE -> CONCLUDE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m6_sm4", "ANALYZE DATA", sortRank = 4),
                InteractiveOption("m6_sm2", "HYPOTHESIZE", sortRank = 2),
                InteractiveOption("m6_sm5", "CONCLUDE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("m6_sm1", "OBSERVE", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("m6_sm3", "EXPERIMENT", sortRank = 3)
            ),
            clue = "Notice something curious -> guess why -> test it -> inspect results -> conclude!",
            explanation = "Observe -> Hypothesize -> Experiment -> Analyze -> Conclude!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_955",
            number = 955,
            chapter = ChapterId.MASTER_GENIUS,
            title = "8-Ball Weighing",
            prompt = "Eight identical-looking gold coins sit on a table, EXCEPT 1 counterfeit coin is slightly HEAVIER than the rest. Using a classic 2-pan balance scale, MINIMUM weighings to guarantee finding the heavy fake?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Just 2 weighings!",
            options = listOf("1 weighing", "Just 2 weighings!", "3 weighings", "4 weighings"),
            clue = "Split 8 coins into 3 vs 3 (leaving 2 aside) on Weighing #1!",
            explanation = "Weigh 3 vs 3: if equal, weigh the remaining 1 vs 1 (#2). If one trio dips heavy, weigh 1 vs 1 from that heavy trio (#2)!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_956",
            number = 956,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Magnitude & Direction",
            prompt = "Speed just states how fast, whereas velocity packs BOTH magnitude AND pointing direction as this 6-letter arrow-shaped physics quantity!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "VECTOR",
            decoyLetters = "ARROW",
            clue = "Six letters: starts with V, ends with TOR.",
            explanation = "A VECTOR captures both size and direction cleanly in physics and math!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_957",
            number = 957,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Green Ink Discipline",
            prompt = "Ignore the printed words! Tap the ONLY tile whose text is actually drawn in GREEN ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "CRIMSON painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m6_gr1", "GREEN", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m6_gr2", "EMERALD", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m6_gr3", "LIME", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("m6_gr4", "CRIMSON", visualTintHex = 0xFF10B981, isCorrectTarget = true)
            ),
            clue = "GREEN, EMERALD, and LIME wear red, blue, and amber—inspect CRIMSON!",
            explanation = "CRIMSON is rendered in bright emerald green ink!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_958",
            number = 958,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Monty Hall Doors",
            prompt = "On a game show with 3 closed doors (1 car, 2 goats), you pick Door #1. The host—who knows where the car hides—opens Door #3 showing a goat and asks if you want to SWITCH to Door #2. Best mathematical move?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "SWITCH to Door #2 — it doubles your odds from 1/3 to 2/3!",
            options = listOf(
                "Stay — both remaining doors are 50/50",
                "SWITCH to Door #2 — it doubles your odds from 1/3 to 2/3!",
                "Stay — first gut instinct is 2/3",
                "Switching lowers odds to 1/4"
            ),
            clue = "Your initial pick only had a 1/3 chance; the 2/3 chance of the other two doors concentrates onto the ONE unopened alternative!",
            explanation = "Whenever you originally picked one of the 2 goats (2/3 of the time!), switching wins the car cleanly—making SWITCH win 2/3 of games!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_959",
            number = 959,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Single-Move Maneuver",
            prompt = "Strategy charts the whole season, while I am the nimble single-turn chess fork or clever short-range maneuver under this 6-letter symmetrical word! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "TACTIC",
            decoyLetters = "MOVES",
            clue = "Look at the word: T-A-C-T-I-C.",
            explanation = "A sharp TACTIC wins immediate gains that support your wider strategy!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_960",
            number = 960,
            chapter = ChapterId.MASTER_GENIUS,
            title = "45-Minute Rope Timers",
            prompt = "You hold two uneven fuses that each burn completely in exactly 60 minutes, though parts burn faster than others (so half-length is NOT 30 minutes). How can you measure EXACTLY 45 minutes using just a lighter?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Light Rope A at BOTH ends AND Rope B at 1 end; when A finishes (30m), light Rope B's other end (15m left)!",
            options = listOf(
                "Fold one rope in quarters and light the middle",
                "Light Rope A at BOTH ends AND Rope B at 1 end; when A finishes (30m), light Rope B's other end (15m left)!",
                "Burn both ropes sequentially at one end",
                "Impossible with uneven ropes"
            ),
            clue = "Lighting BOTH ends of a 60-minute uneven fuse always burns it in exactly 30 minutes!",
            explanation = "When Rope A (lit both ends) burns out, 30 minutes have elapsed and Rope B has 30 minutes left—lighting B's second end burns the rest in 15 minutes (30 + 15 = 45m)!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_961",
            number = 961,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Odd Fallacy Check",
            prompt = "Three of these are real logical principles. Tap the ONE well-known logical FALLACY!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "Correlation proves causation",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m6_lf1", "Occam's Razor prefers simpler explanations", isCorrectTarget = false),
                InteractiveOption("m6_lf2", "Correlation proves causation", isCorrectTarget = true),
                InteractiveOption("m6_lf3", "Counterexample disproves 'always true'", isCorrectTarget = false),
                InteractiveOption("m6_lf4", "Contrapositive preserves truth", isCorrectTarget = false)
            ),
            clue = "Ice cream sales and sunburns both spike in July—does ice cream cause sunburns?!",
            explanation = "Two trends moving together often share a third hidden cause (summer heat)—correlation does NOT prove causation!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_962",
            number = 962,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Combine Into One Whole",
            prompt = "Analysis breaks an idea into pieces; my 9-letter opposite fuses separate clues or thesis + antithesis into one higher unified whole! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.GENIUS,
            answer = "SYNTHESIS",
            decoyLetters = "MERGE",
            clue = "Starts with SYN- (together): thesis, antithesis, ___.",
            explanation = "SYNTHESIS weaves separate insights together into a stronger, unified idea!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_963",
            number = 963,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Switch Outside Bulb Room",
            prompt = "Outside a closed room sit 3 identical OFF light switches; inside sits 1 ordinary filament bulb (cool now). You may flip switches freely, then walk inside ONCE. How do you guarantee knowing WHICH switch controls the bulb?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Flip #1 ON for 5 minutes -> turn #1 OFF -> flip #2 ON -> walk in and feel bulb warmth!",
            options = listOf(
                "Flip all 3 ON at once",
                "Flip #1 ON for 5 minutes -> turn #1 OFF -> flip #2 ON -> walk in and feel bulb warmth!",
                "Flip #1 and #2 ON and leave #3 OFF",
                "Impossible in one visit"
            ),
            clue = "Use a second sense besides sight: heat!",
            explanation = "Lit bulb = Switch #2; dark WARM bulb = Switch #1; dark COLD bulb = Switch #3!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_964",
            number = 964,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Exponential Trap",
            prompt = "Ignore deceptive font scale! Tap the GREATEST numeric outcome!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2^9",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m6_ex1", "9^2", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("m6_ex2", "20 x 20", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("m6_ex3", "2^9", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m6_ex4", "6^3 + 100", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "Compute 2^9 = 512 vs 400, 316, and 81!",
            explanation = "2^9 = 512 cleanly beats 20x20 (400), 6^3+100 (316), and 9^2 (81)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_965",
            number = 965,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Gold Chain Link Cuts",
            prompt = "A traveler has 5 separate 3-link gold pieces and wants them joined into ONE continuous 15-link loop. Each cut-and-weld costs $1. MINIMUM cost to forge a single 15-link circle?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "$3 (cut ALL 3 links of ONE piece open and use them to bridge the other 4 pieces into a ring!)",
            options = listOf(
                "$5 (cut 1 end of every piece)",
                "$4 (join 5 pieces in a line)",
                "$3 (cut ALL 3 links of ONE piece open and use them to bridge the other 4 pieces into a ring!)",
                "$6"
            ),
            clue = "Instead of cutting one link off each piece, sacrifice ONE whole 3-link piece as 3 loose connector rings!",
            explanation = "Open all 3 links of piece #1 ($3), then weld those 3 single links between the remaining 4 three-link bars to close a 15-link loop!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_966",
            number = 966,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Top-Down Reasoning",
            prompt = "Sherlock Holmes's trademark 9-letter craft: applying general rules cleanly step-by-step to prove one undeniable certainty! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "DEDUCTION",
            decoyLetters = "CLUES",
            clue = "Opposite of induction—proving specifics from premises.",
            explanation = "DEDUCTION eliminates possibilities systematically until only the truth remains!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_967",
            number = 967,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Hidden Insight Word",
            prompt = "Spot and tap the ONLY tile spelling 'DEDUCTION' cleanly with zero disguised typos!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "DEDUCTION",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m6_dd1", "DEDUCTOIN", isCorrectTarget = false),
                InteractiveOption("m6_dd2", "DEDUCITON", isCorrectTarget = false),
                InteractiveOption("m6_dd3", "DEDUCTION", isCorrectTarget = true),
                InteractiveOption("m6_dd4", "DECUCTION", isCorrectTarget = false)
            ),
            clue = "Scan D-E-D-U-C-T-I-O-N carefully!",
            explanation = "DEDUCTION is the single cleanly spelled tile!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_968",
            number = 968,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Bridge Torch Crossing",
            prompt = "Four hikers must cross a dark rickety bridge at night holding 1 flashlight (max 2 cross together at the slower hiker's pace). Crossing times: 1m, 2m, 5m, 10m. FASTEST possible time for all 4 to reach the far bank?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "17 minutes",
            options = listOf("19 minutes", "17 minutes", "18 minutes", "21 minutes"),
            clue = "Send 1 & 2 over first (2m), send 1 back (1m), send 5 & 10 TOGETHER (10m!), then send 2 back (2m) to fetch 1 (2m)!",
            explanation = "2 + 1 + 10 + 2 + 2 = 17 minutes—pairing the two slowest hikers saves 3 precious minutes over escorting them one by one!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_969",
            number = 969,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Smart Shortcut Rule",
            prompt = "When solving huge mazes takes too long by brute force, clever thinkers and computer scientists apply a fast 'rule-of-thumb' shortcut bearing this 9-letter Greek name!",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.GENIUS,
            answer = "HEURISTIC",
            decoyLetters = "SHORT",
            clue = "Starts with HEU- (same root as 'Eureka!').",
            explanation = "A HEURISTIC finds smart, practical answers quickly by prioritizing promising paths!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_970",
            number = 970,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two Knights & Liars",
            prompt = "You meet Alice and Bob on Knights & Knaves Island (Knights always tell truth, Knaves always lie). Alice says: 'At least one of us is a Knave.' Bob says nothing. Who is Alice and who is Bob?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Alice is a Knight and Bob is a Knave",
            options = listOf(
                "Both are Knights",
                "Alice is a Knave and Bob is a Knight",
                "Alice is a Knight and Bob is a Knave",
                "Both are Knaves"
            ),
            clue = "If Alice were a Knave, her statement 'at least one is a Knave' would actually be TRUE—contradiction!",
            explanation = "Alice cannot be a Knave without making her claim true, so Alice is a Knight—meaning the 'at least one Knave' MUST be Bob!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_971",
            number = 971,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Poisoned Goblet Binary",
            prompt = "A king holds 8 sealed wine bottles—1 is poisoned (any sip is fatal only at midnight, 1 hour away). How many tasters minimum do you need to identify the ONE poisoned bottle in time for tonight's midnight check?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Just 3 tasters (using 3-bit binary 000..111!)",
            options = listOf("7 tasters", "4 tasters", "Just 3 tasters (using 3-bit binary 000..111!)", "8 tasters"),
            clue = "Number bottles 0 to 7 in binary (000 through 111) and assign each bit position to 1 taster!",
            explanation = "With 3 binary tasters (2^3 = 8 combinations), whoever falls ill encodes the exact 3-bit bottle number from 000 to 111!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_972",
            number = 972,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Chessboard Domino Cover",
            prompt = "Take a standard 8x8 chessboard (64 squares) and saw off TWO opposite corners (say top-left white and bottom-right white), leaving 62 squares. Can thirty-one 2x1 dominoes cover all 62 remaining squares without overlapping?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Impossible — every domino covers 1 black + 1 white square, yet 32 black & 30 white remain!",
            options = listOf(
                "Yes, with a spiral layout",
                "Yes, leaving 2 edges shifted",
                "Impossible — every domino covers 1 black + 1 white square, yet 32 black & 30 white remain!",
                "Only if rotated 45 degrees"
            ),
            clue = "Check the color parity: diagonally opposite chessboard corners ALWAYS share the SAME color!",
            explanation = "Removing two white corners leaves 32 black and 30 white squares—since each 2x1 domino must cover 1 black + 1 white, an exact tiling is mathematically impossible!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_973",
            number = 973,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Well-Tested Framework",
            prompt = "Far stronger than an untested hunch, Einstein's Relativity earned this 6-letter scientific title after countless experiments confirmed its predictions! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "THEORY",
            decoyLetters = "HYPOS",
            clue = "Scientific explanation backed by broad evidence.",
            explanation = "A scientific THEORY explains wide natural laws confirmed across repeated experiments!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_974",
            number = 974,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Pigeonhole Sock Colors",
            prompt = "A dark chest holds 6 red, 8 blue, and 10 green gloves (all identical ambidextrous mittens). MINIMUM draws blindfolded to GUARANTEE having at least 1 matching pair of ANY color?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "4 mittens",
            options = listOf("3 mittens", "4 mittens", "9 mittens", "12 mittens"),
            clue = "Worst case for first 3 draws: 1 red, 1 blue, 1 green—what MUST draw #4 match?",
            explanation = "With 3 colors, drawing 4 guarantees at least two share one color!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_975",
            number = 975,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Truths From Thin Air",
            prompt = "Three clever guards stand before 2 doors (1 Freedom, 1 Trap). Wait—simpler: ONE guard ALWAYS tells truth, ONE guard ALWAYS lies, and you don't know which is which. Using 1 YES/NO question to ONE guard, how do you locate Freedom?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Ask either guard: 'Which door would the OTHER guard say leads to Freedom?' — then pick the OPPOSITE door!",
            options = listOf(
                "Ask 'Is the left door safe?'",
                "Ask either guard: 'Which door would the OTHER guard say leads to Freedom?' — then pick the OPPOSITE door!",
                "Ask 'Are you the liar?'",
                "Pick left if they smile"
            ),
            clue = "Chaining Truth x Lie (or Lie x Truth) ALWAYS produces a guaranteed lie!",
            explanation = "Both the Truth-teller reporting the Liar's answer AND the Liar inverting the Truth-teller's answer point to the TRAP—so picking the opposite door guarantees Freedom!",
            rewardCoins = 45,
            iqGain = 11
        )
    )
}
