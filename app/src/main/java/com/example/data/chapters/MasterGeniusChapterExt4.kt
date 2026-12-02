package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt4 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 4: MASTER LATERAL THINKING (901 - 925)
        // ==========================================
        RiddleLevel(
            id = "lvl_701",
            number = 901,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Three-Switch Attic Bulb",
            prompt = "Downstairs stand 3 identical OFF light switches (A, B, C). Upstairs in a closed attic sits 1 incandescent bulb. You may flip switches freely downstairs, then climb upstairs ONCE only. How do you identify which switch controls the bulb?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Flip A ON for 5 minutes, turn A OFF, flip B ON, then go upstairs and check light + warmth!",
            options = listOf(
                "Flip A and B both ON at the same time",
                "Flip A ON for 5 minutes, turn A OFF, flip B ON, then go upstairs and check light + warmth!",
                "Listen for electricity humming in the stairs",
                "Impossible in a single trip upstairs"
            ),
            clue = "An incandescent bulb produces BOTH light AND lingering heat!",
            explanation = "If the bulb is lit -> B. If dark and warm -> A. If dark and cold -> C!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_702",
            number = 902,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Gold Coin Bag Scale",
            prompt = "You have 10 open bags of gold coins. Nine bags hold genuine 10 g coins; ONE bag holds counterfeit 9 g coins. Using an exact digital gram scale ONCE only, how do you pinpoint the fake bag?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Take 1 coin from Bag 1, 2 from Bag 2 ... up to 10 from Bag 10 (55 coins total) and weigh once",
            options = listOf(
                "Weigh 5 bags against 5 bags",
                "Take 1 coin from every bag and divide by 10",
                "Take 1 coin from Bag 1, 2 from Bag 2 ... up to 10 from Bag 10 (55 coins total) and weigh once",
                "Impossible in fewer than 4 weighings"
            ),
            clue = "Each counterfeit coin subtracts 1 gram—so match the number of coins taken to the bag's label!",
            explanation = "55 genuine coins weigh 550 g. Whatever grams are missing (550 - scale reading) directly names the fake bag #1–#10!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_703",
            number = 903,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two Rope Timers",
            prompt = "You hold two non-uniform fuses that each burn completely in exactly 60 minutes, though unevenly (half a rope won't burn in 30 min). How do you measure EXACTLY 45 minutes?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Light Rope 1 at BOTH ends and Rope 2 at ONE end; when Rope 1 finishes (30m), light Rope 2's other end!",
            options = listOf(
                "Cut Rope 1 into four equal lengths",
                "Light Rope 1 at BOTH ends and Rope 2 at ONE end; when Rope 1 finishes (30m), light Rope 2's other end!",
                "Burn Rope 1 halfway by ruler, then start Rope 2",
                "It's impossible with uneven fuses"
            ),
            clue = "Burning a 60-min rope from BOTH ends simultaneously always takes 30 minutes regardless of uneven thickness!",
            explanation = "Rope 1 burns out in 30 min; Rope 2 now has 30 min left on one end—lighting its second end burns that remainder in 15 min -> 30 + 15 = 45 min!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_704",
            number = 904,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Self-Evident Starting Truth",
            prompt = "Euclid built geometry upon five crisp foundation rules assumed true without needing prior proof. What 5-letter Greek-rooted word names a self-evident foundation truth?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.TRICKY,
            answer = "AXIOM",
            decoyLetters = "LOGIC",
            clue = "Five-letter math word starting with A and containing X.",
            explanation = "An AXIOM is a fundamental premise accepted as the solid starting point of a logical system!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_705",
            number = 905,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Scale Weight Balance",
            prompt = "Tap these historical computing milestones in order from EARLIEST invention to MOST RECENT!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ABACUS -> PRINTING PRESS -> TELEGRAPH -> MICROCHIP",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m4_inv3", "TELEGRAPH", sortRank = 3),
                InteractiveOption("m4_inv1", "ABACUS", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("m4_inv4", "MICROCHIP", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("m4_inv2", "PRINTING PRESS", sortRank = 2)
            ),
            clue = "Ancient counting beads -> Gutenberg (~1440) -> Morse (~1830s) -> Silicon (~1958)!",
            explanation = "Abacus -> Printing Press -> Telegraph -> Microchip!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_706",
            number = 906,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Silent Chess Clock Alibi",
            prompt = "A mansion safe is cracked between 7:00 PM and 8:00 PM. Three suspects claim: Leo says 'I read my book in the dark.' Mia says 'My analog wall clock was stopped all day, yet it still matched exact time twice.' Noah says 'I walked outside and saw my crisp midday shadow pointing north.' Whose alibi is IMPOSSIBLE?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Both Leo (reading in pitch dark) and Noah (midday shadow at 7 PM)!",
            options = listOf(
                "Only Mia's clock claim",
                "Only Leo's claim",
                "Both Leo (reading in pitch dark) and Noah (midday shadow at 7 PM)!",
                "Only Noah's shadow claim"
            ),
            clue = "A stopped 12-hour analog clock actually IS right twice every 24 hours—what about reading in the dark or a midday shadow at 7 PM?",
            explanation = "Mia's stopped clock tells exact time twice daily! Reading in pitch darkness and casting a midday sun shadow at 7 PM fail reality!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_707",
            number = 907,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Green Ink Precision",
            prompt = "Focus! Tap the tile whose INK COLOR is GREEN — ignore every painted color word!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "PURPLE painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m4_st1", "GREEN", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m4_st2", "EMERALD", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m4_st3", "JADE", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("m4_st4", "PURPLE", visualTintHex = 0xFF10B981, isCorrectTarget = true)
            ),
            clue = "Check the actual paint hue on PURPLE!",
            explanation = "'PURPLE' is drawn in green ink while GREEN, EMERALD, and JADE wear red, blue, and amber!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_708",
            number = 908,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Eight Coins, Two Weighings",
            prompt = "You hold 8 identical-looking gold coins, except 1 counterfeit coin is slightly LIGHTER. With a classic 2-pan balance scale, minimum weighings needed to GUARANTEE finding the fake coin?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "2 weighings",
            options = listOf("4 weighings", "3 weighings", "2 weighings", "1 weighing"),
            clue = "Put 3 coins vs. 3 coins first (leaving 2 aside)!",
            explanation = "Weigh 3 vs 3: if balanced, weigh the 2 remaining (1 vs 1). If unbalanced, take the lighter 3 and weigh 1 vs 1!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_709",
            number = 909,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Knight & Knave Door",
            prompt = "Two guards stand by two doors (one Freedom, one Trap). One ALWAYS tells the truth; one ALWAYS lies. You don't know who is who. What single question to ONE guard guarantees finding Freedom?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "'Which door would the OTHER guard say leads to Freedom?' — then pick the OPPOSITE door!",
            options = listOf(
                "'Are you the truth-teller?'",
                "'Which door leads to Freedom?'",
                "'Which door would the OTHER guard say leads to Freedom?' — then pick the OPPOSITE door!",
                "'Does the other guard lie?'"
            ),
            clue = "Composing Truth + Lie (in either order!) ALWAYS produces a Lie!",
            explanation = "Both the truth-teller (reporting the liar's lie) and the liar (inverting the truth-teller's truth) point to the TRAP door—so taking the opposite door guarantees Freedom!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_710",
            number = 910,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Airtight Deduction",
            prompt = "Mathematicians call a step-by-step logical demonstration that leaves zero room for doubt this 5-letter word (also baked into sourdough bread!). What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "PROOF",
            decoyLetters = "DOUBT",
            clue = "Five-letter word meaning ironclad evidence AND bread dough's final rise.",
            explanation = "A mathematical PROOF locks truth beyond doubt, just as bakers proof dough before baking!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_711",
            number = 911,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Bridge & Single Torch",
            prompt = "Four explorers cross a dark bridge max 2 at a time carrying 1 shared torch (walking at the slower partner's pace). Times: A=1 min, B=2 min, C=5 min, D=10 min. Minimum total minutes for all 4 to cross?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "17 minutes",
            options = listOf("19 minutes", "17 minutes", "18 minutes", "21 minutes"),
            clue = "Send slow C & D TOGETHER so you only suffer the 10-minute wait ONCE!",
            explanation = "A+B cross (2m), A back (1m), C+D cross (10m), B back (2m), A+B cross (2m) = 2+1+10+2+2 = 17 minutes!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_712",
            number = 912,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Logical Fallacy Spotter",
            prompt = "Three of these statements follow valid logic. Tap the ONE flawed reasoning trap!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "All cats are mammals; Rex is a mammal; so Rex is a cat",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m4_lg1", "If it rains, grass gets wet; it rained; grass is wet", isCorrectTarget = false),
                InteractiveOption("m4_lg2", "All cats are mammals; Rex is a mammal; so Rex is a cat", isCorrectTarget = true),
                InteractiveOption("m4_lg3", "No fish fly; trout is a fish; trout doesn't fly", isCorrectTarget = false),
                InteractiveOption("m4_lg4", "Either A or B; not A; therefore B", isCorrectTarget = false)
            ),
            clue = "Can a mammal be a dog or whale instead of a cat?",
            explanation = "Dogs are mammals too! 'All cats are mammals' doesn't mean 'All mammals are cats'!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_713",
            number = 913,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Poisoned Wine Chalices",
            prompt = "A king holds 100 barrels of cider; 1 is spoiled (turning strips blue 24h after tasting). Minimum test strips needed to pinpoint the spoiled barrel in 24 hours by mixing drops cleanly?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "7 strips (using binary encoding 2^7 = 128 >= 100)",
            options = listOf(
                "10 strips",
                "50 strips",
                "7 strips (using binary encoding 2^7 = 128 >= 100)",
                "100 strips"
            ),
            clue = "Think in binary (0/1) bit patterns across test strips!",
            explanation = "Label barrels 1..100 in 7-bit binary; dab barrel #k onto each strip whose bit is 1. The glowing strips spell the exact spoiled barrel!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_714",
            number = 914,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Pigeonhole Sock Extreme",
            prompt = "10 red, 8 blue, and 6 green marbles sit mixed in an opaque jar. Minimum draws without looking to GUARANTEE 3 marbles of the SAME color?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "7 marbles",
            options = listOf("3 marbles", "7 marbles", "9 marbles", "17 marbles"),
            clue = "Worst case before getting 3 of one color is 2 red + 2 blue + 2 green!",
            explanation = "Worst case draws 2 of each (2+2+2 = 6). The 7th marble MUST complete a trio of one color!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_715",
            number = 915,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Exponential Growth Trap",
            prompt = "Small fonts disguise giant powers! Tap the tile with the LARGEST true numeric value!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2^10",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m4_pw1", "10^2", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("m4_pw2", "3^5", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("m4_pw3", "2^10", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m4_pw4", "30 x 30", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "2^10 = 1,024! Compare with 100, 243, and 900!",
            explanation = "2^10 = 1,024 beats 30 x 30 (900), 3^5 (243), and 10^2 (100)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_716",
            number = 916,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Missing Chess Rook Pair",
            prompt = "Remove two diagonally opposite corners (a1 and h8) from a standard 8x8 chessboard (leaving 62 squares). Can 31 standard 2x1 dominoes cover all 62 squares without overlap?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "No — removing opposite corners leaves 32 of one color and 30 of the other!",
            options = listOf(
                "Yes, with a spiral pattern",
                "Yes, 62 ÷ 2 = 31 divides evenly",
                "No — removing opposite corners leaves 32 of one color and 30 of the other!",
                "Only if rotated 45 degrees"
            ),
            clue = "Every 2x1 domino MUST cover 1 black square AND 1 white square!",
            explanation = "a1 and h8 are the SAME color! Removing them leaves 32 of one color and 30 of the other, so 31 dominoes (requiring 31+31) can never fit!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_717",
            number = 917,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Proven Math Truth",
            prompt = "Once an axiom-built proof succeeds—like Pythagoras's right-triangle law—the resulting proven statement earns this 7-letter mathematical title. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "THEOREM",
            decoyLetters = "PROOF",
            clue = "Pythagorean ___ or Fermat's Last ___!",
            explanation = "A THEOREM is a mathematical truth rigorously proven from axioms and earlier results!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_718",
            number = 918,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Airplane Window Seat",
            prompt = "Suppose 100 passengers board a 100-seat plane single file. Passenger #1 loses his ticket and picks a random seat. Every later passenger sits in their assigned seat if free, or picks randomly if taken. Probability Passenger #100 gets her OWN assigned seat?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Exactly 50% (1/2)",
            options = listOf("1%", "10%", "Exactly 50% (1/2)", "99%"),
            clue = "Only TWO special seats ever end the random chain: Seat #1 and Seat #100!",
            explanation = "Before #100 boards, every seat #2..#99 is taken unless already chosen. By symmetry, whichever of Seat #1 or Seat #100 gets taken first is equally likely—leaving 1/2!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_719",
            number = 919,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Clock Symmetry Check",
            prompt = "A digital 24-hour clock reads 01:10 (a palindrome). What is the NEXT palindrome time after 23:32 on the clock?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "00:00 (midnight)",
            options = listOf("24:42", "00:00 (midnight)", "01:10", "23:59"),
            clue = "What time comes 28 minutes after 23:32?",
            explanation = "24:42 doesn't exist—midnight rolls cleanly to 00:00, which reads identically backward!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_720",
            number = 920,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Data Structure Order",
            prompt = "Tap these data quantities in order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "BIT -> NIBBLE -> BYTE -> KILOBYTE -> MEGABYTE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m4_dt4", "KILOBYTE", sortRank = 4),
                InteractiveOption("m4_dt2", "NIBBLE", sortRank = 2),
                InteractiveOption("m4_dt5", "MEGABYTE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("m4_dt1", "BIT", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("m4_dt3", "BYTE", sortRank = 3)
            ),
            clue = "1 bit -> 4 bits (a nibble!) -> 8 bits (1 byte) -> 1,024 B -> 1,024 KB!",
            explanation = "Bit (1) < Nibble (4) < Byte (8) < Kilobyte < Megabyte!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_721",
            number = 921,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Monty Hall Switch",
            prompt = "On a game show, 1 prize hides behind 3 closed doors. You pick Door 1. The host (who knows where the prize is) opens empty Door 3 and asks: 'Stick with Door 1, or switch to Door 2?' What maximizes your odds?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Switch to Door 2 — odds double from 1/3 to 2/3!",
            options = listOf(
                "Stick with Door 1 — both are 50/50",
                "Switch to Door 2 — odds double from 1/3 to 2/3!",
                "Never switch after picking first",
                "Both doors have 1/3 chance"
            ),
            clue = "2 out of 3 times your first pick was wrong—meaning the prize was in the OTHER two doors!",
            explanation = "Switching wins whenever your original pick was wrong (2/3 of the time!), doubling your chance from 1/3 to 2/3!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_722",
            number = 922,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Jury's Final Call",
            prompt = "After hearing every witness, reading every clue, and weighing every alibi, the twelve jurors rise to announce their final 7-letter judgment. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "VERDICT",
            decoyLetters = "JUDGE",
            clue = "Guilty or not guilty decision delivered in court.",
            explanation = "A VERDICT literally means 'true-saying'—the closing formal decision after all evidence is weighed!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_723",
            number = 923,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Circular Island Ferry",
            prompt = "A circular moat 10 meters wide rings a castle island, and you have ONLY two wooden planks, each 9.5 meters long (no nails, rope, or glue). How can you cross the 10-meter moat?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Lay Plank 1 diagonally across a sharp corner of the outer bank, then bridge Plank 2 from its midpoint to the island!",
            options = listOf(
                "Lay them end-to-end floating",
                "Lay Plank 1 diagonally across a sharp corner of the outer bank, then bridge Plank 2 from its midpoint to the island!",
                "Jump the last half meter",
                "Mathematically impossible with 9.5 m"
            ),
            clue = "Wait: what if the outer moat has a square outer bank corner—or triangle trick across a corner?",
            explanation = "By spanning Plank 1 diagonally across a corner of the outer square bank, its midpoint sits closer to the island—shortening the remaining gap well under 9.5 m!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_724",
            number = 924,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Odd Prime Paradox",
            prompt = "Three of these numbers equal a sum of TWO consecutive numbers (e.g. 5 = 2+3). Tap the ONE number that CANNOT be split into two consecutive whole numbers!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "44",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m4_cs1", "19", isCorrectTarget = false),
                InteractiveOption("m4_cs2", "35", isCorrectTarget = false),
                InteractiveOption("m4_cs3", "44", isCorrectTarget = true),
                InteractiveOption("m4_cs4", "99", isCorrectTarget = false)
            ),
            clue = "Any n + (n + 1) = 2n + 1 must ALWAYS be an ODD number!",
            explanation = "The sum of two consecutive integers is always ODD! 44 is even, so it can never be n + (n+1)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_725",
            number = 925,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Amber Focus Challenge",
            prompt = "Last puzzle of this set: tap ONLY the tile written in AMBER GOLD ink — ignore every color word!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "NAVY painted in Gold",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m4_fn1", "GOLD", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m4_fn2", "AMBER", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m4_fn3", "NAVY", visualTintHex = 0xFFF59E0B, isCorrectTarget = true),
                InteractiveOption("m4_fn4", "YELLOW", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "GOLD, AMBER, and YELLOW are blue, red, and green decoys—check NAVY!",
            explanation = "'NAVY' wears amber gold paint while every yellow-toned word is painted another color!",
            rewardCoins = 30,
            iqGain = 8
        )
    )
}
