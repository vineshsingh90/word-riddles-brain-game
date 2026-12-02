package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt7 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 7: MASTER LATERAL THINKING (976 - 1000)
        // ==========================================
        RiddleLevel(
            id = "lvl_976",
            number = 976,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two Equally Tough Choices",
            prompt = "Between two thorny options where neither path looks painless, ethicists and puzzle solvers face my 7-letter Greek predicament! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "DILEMMA",
            decoyLetters = "CHOIC",
            clue = "Double L, double M: a hard choice between two tough alternatives.",
            explanation = "A DILEMMA tests sharp judgment when every branch carries trade-offs!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_977",
            number = 977,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Pirate Gold Split",
            prompt = "5 hyper-rational pirates (ranked Captain #1 down to #5) split 100 gold coins. Captain proposes a split; all 5 vote. If >=50% approve (ties favor Captain), it passes; otherwise Captain walks the plank and #2 proposes. MOST coins Captain #1 can keep for herself?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "98 coins (giving 1 coin to #3 and 1 coin to #5!)",
            options = listOf(
                "51 coins",
                "98 coins (giving 1 coin to #3 and 1 coin to #5!)",
                "96 coins",
                "20 coins"
            ),
            clue = "Work backward from 2 pirates (#4 & #5): #4 takes all 100 because a 1-1 tie wins—meaning #5 gets 0 unless #3 offers 1 coin!",
            explanation = "From 2 pirates (100,0) -> 3 pirates (99,0,1) -> 4 pirates (99,0,1,0) -> 5 pirates: Captain #1 wins 3 votes (#1, #3, #5) by offering 98, 0, 1, 0, 1!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_978",
            number = 978,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mirror-Balanced Harmony",
            prompt = "Butterfly wings, snowflakes, and spotless equations share my 8-letter geometric balance where left mirrors right! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "SYMMETRY",
            decoyLetters = "MIROR",
            clue = "Double M: balanced mirror likeness across an axis.",
            explanation = "SYMMETRY lets puzzle masters exploit hidden mirror shortcuts instantly!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_979",
            number = 979,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Information Hierarchy",
            prompt = "Tap these layers of understanding in order from RAWEST building block to HIGHEST mastery!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "DATA -> INFORMATION -> KNOWLEDGE -> WISDOM",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m7_dk3", "KNOWLEDGE", sortRank = 3),
                InteractiveOption("m7_dk1", "DATA", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("m7_dk4", "WISDOM", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("m7_dk2", "INFORMATION", sortRank = 2)
            ),
            clue = "Raw numbers -> structured facts -> understood patterns -> wise judgment!",
            explanation = "The DIKW pyramid climbs: Data -> Information -> Knowledge -> Wisdom!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_980",
            number = 980,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Four-Switch Box Match",
            prompt = "Sixteen round knockout teams enter a single-elimination tennis tournament. Every match eliminates 1 player cleanly. Total matches played to crown 1 champion?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "15 matches",
            options = listOf("16 matches", "15 matches", "8 matches", "31 matches"),
            clue = "How many teams must lose ONCE for a single champion to remain?",
            explanation = "Since 15 of the 16 teams must be eliminated once, exactly 15 matches are played (works for ANY bracket size N -> N - 1)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_981",
            number = 981,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Purple Ink Discipline",
            prompt = "Ignore what the letters spell! Tap the tile painted in VIOLET PURPLE ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "ORANGE painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m7_pr1", "PURPLE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m7_pr2", "VIOLET", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m7_pr3", "PLUM", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m7_pr4", "ORANGE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true)
            ),
            clue = "PURPLE, VIOLET, and PLUM wear green, red, and blue—look at ORANGE!",
            explanation = "ORANGE is drawn in rich violet purple ink!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_982",
            number = 982,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Manhole Cover Geometry",
            prompt = "Why do city engineers cast heavy street manhole covers as CIRCLES rather than squares?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "A circle has constant width so it can NEVER fall diagonally through its own hole!",
            options = listOf(
                "Squares cost more iron per gram",
                "A circle has constant width so it can NEVER fall diagonally through its own hole!",
                "Water drains faster off squares",
                "Circles stack higher on trucks"
            ),
            clue = "Compare a square's side S against its diagonal S*sqrt(2) (~1.41S)!",
            explanation = "A square lid tilted diagonally can slip straight into its own opening, whereas a circular lid's diameter never exceeds its rim!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_983",
            number = 983,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Three-Box Gold Coins",
            prompt = "Three closed chests hold 2 coins each: Chest A = 2 Gold, Chest B = 2 Silver, Chest C = 1 Gold + 1 Silver. You pick a chest at random, pull out 1 coin blind, and see it is GOLD. What is the probability the OTHER coin inside that SAME chest is also GOLD?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "2/3",
            options = listOf("1/2", "2/3", "1/3", "3/4"),
            clue = "Three gold coins exist in total—two of them live inside the GG chest!",
            explanation = "You drew one of the 3 gold coins equally likely: G1 (from GG), G2 (from GG), or G3 (from GS). In 2 of those 3 cases, the partner coin is Gold = 2/3!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_984",
            number = 984,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Clock Symmetry Match",
            prompt = "Spot and tap the ONLY tile spelling 'STRATEGY' accurately!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "STRATEGY",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m7_st1", "STRATAGY", isCorrectTarget = false),
                InteractiveOption("m7_st2", "STARTEGY", isCorrectTarget = false),
                InteractiveOption("m7_st3", "STRATEGY", isCorrectTarget = true),
                InteractiveOption("m7_st4", "STRATEJY", isCorrectTarget = false)
            ),
            clue = "Check R-A-T-E-G-Y cleanly!",
            explanation = "S-T-R-A-T-E-G-Y is the sole clean match!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_985",
            number = 985,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Desert Camel Grain",
            prompt = "A farmer must haul 3,000 bananas 1,000 km across a desert. Her camel carries at most 1,000 bananas at once and eats 1 banana every kilometer walked (even empty!). Using drop-off depots along the trail, MAXIMUM bananas she can deliver to the market at 1,000 km?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "533 bananas",
            options = listOf("0 bananas", "333 bananas", "533 bananas", "1,000 bananas"),
            clue = "Drop stockpiles at 200 km (5 one-way trips -> 2,000 left) and 533 km (3 trips -> 1,000 left)!",
            explanation = "First 200 km needs 5 crossings (burns 1,000 -> leaves 2,000); next 333.3 km needs 3 crossings (burns 1,000 -> leaves 1,000); final 466.6 km burns 467 -> 533 bananas arrive!",
            rewardCoins = 50,
            iqGain = 12
        ),
        RiddleLevel(
            id = "lvl_986",
            number = 986,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two-Glass Liquid Swap",
            prompt = "Glass A holds 100 mL pure water; Glass B holds 100 mL pure orange juice. You spoon 10 mL of juice into A and stir well, then spoon 10 mL of that mix back into B. Now compare: is there more juice in A, or more water in B?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "EXACTLY EQUAL — both swapped quantities are identical!",
            options = listOf(
                "More juice in Glass A",
                "More water in Glass B",
                "EXACTLY EQUAL — both swapped quantities are identical!",
                "Depends how hard you stirred"
            ),
            clue = "At the end, both glasses hold 100 mL again—every mL of water missing from A MUST sit in B!",
            explanation = "Total volumes return to 100 mL each, so whatever volume of water left Glass A must equal the exact volume of juice that replaced it from Glass B!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_987",
            number = 987,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Factorial Trap",
            prompt = "Careful with factorial (!) notation! Tap the tile with the GREATEST numeric value!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "6!",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m7_ft1", "5! + 500", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("m7_ft2", "25^2", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("m7_ft3", "6!", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m7_ft4", "70 x 10", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "6! = 6 x 5 x 4 x 3 x 2 x 1!",
            explanation = "6! = 720, beating 700, 625, and 620!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_988",
            number = 988,
            chapter = ChapterId.MASTER_GENIUS,
            title = "100 Locker Toggle",
            prompt = "100 closed lockers (#1..#100) stand in a hall. Student 1 opens all; Student 2 toggles every 2nd; Student 3 toggles every 3rd... up to Student 100! At the end, HOW MANY lockers remain OPEN?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "10 lockers (only the perfect squares 1, 4, 9 ... 100!)",
            options = listOf(
                "50 lockers",
                "10 lockers (only the perfect squares 1, 4, 9 ... 100!)",
                "25 lockers",
                "1 locker"
            ),
            clue = "A locker stays open ONLY if toggled an ODD number of times—meaning an ODD number of divisors!",
            explanation = "Divisors come in pairs (a x b = n) EXCEPT when a == b (perfect squares)! Only 1², 2², ..., 10² (10 lockers) have odd divisor counts and stay open!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_989",
            number = 989,
            chapter = ChapterId.MASTER_GENIUS,
            title = "False Axiom Spot",
            prompt = "Three of these puzzle heuristics are sound. Tap the ONE FALSE claim!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "A bigger sample always increases randomness",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m7_hx1", "Working backward simplifies endpoint mazes", isCorrectTarget = false),
                InteractiveOption("m7_hx2", "A bigger sample always increases randomness", isCorrectTarget = true),
                InteractiveOption("m7_hx3", "Testing extreme cases catches fragile guesses", isCorrectTarget = false),
                InteractiveOption("m7_hx4", "Invariants reveal impossible state transitions", isCorrectTarget = false)
            ),
            clue = "Law of Large Numbers: bigger sample sizes make averages MORE predictable, not noisier!",
            explanation = "Larger sample sizes stabilize averages toward true probabilities—reducing sample noise!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_990",
            number = 990,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Survivor Circle 100",
            prompt = "In Josephus's circle, 16 players (#1..#16) sit in a ring. Starting with #1, every SECOND standing player is eliminated (#2 out, #4 out, #6 out...) going around until 1 survivor remains. Which seat survives?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Seat #1!",
            options = listOf("Seat #1!", "Seat #15", "Seat #9", "Seat #16"),
            clue = "Because 16 is an exact power of 2 (2^4), each round cuts the count neatly in half without ever shifting #1's turn!",
            explanation = "Round 1 leaves odds {1,3,5,7,9,11,13,15}; Round 2 leaves {1,5,9,13}; Round 3 leaves {1,9}; Round 4 crowns #1!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_991",
            number = 991,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two-Egg Floor Drop",
            prompt = "You hold 2 identical glass eggs in a 100-story tower and must find the highest floor an egg can drop from WITHOUT breaking (using minimal worst-case drops). What floor should you test FIRST under the optimal strategy?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Floor 14 (then 27, 39, 50 ... shrinking jumps by 1 each step!)",
            options = listOf(
                "Floor 50 (binary search)",
                "Floor 10 (tens increments)",
                "Floor 14 (then 27, 39, 50 ... shrinking jumps by 1 each step!)",
                "Floor 25"
            ),
            clue = "Choose first floor X so X + (X-1) + (X-2) + ... + 1 >= 100!",
            explanation = "With N=14, 14 + 13 + 12 + ... + 1 = 105 >= 100, guaranteeing the critical floor in at most 14 drops!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_992",
            number = 992,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Airplane Seat Random",
            prompt = "100 passengers board a 100-seat jet in order (#1..#100). Passenger #1 loses his boarding pass and sits in a RANDOM seat. Each next passenger takes their own seat if open, else a random open seat. Odds Passenger #100 gets her OWN assigned seat #100?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Exactly 50% (1/2)!",
            options = listOf("1%", "Exactly 50% (1/2)!", "25%", "99%"),
            clue = "Every choice resolves the moment someone finally picks Seat #1 OR Seat #100—both equally likely!",
            explanation = "Before #100 boards, either Seat #1 was claimed (putting everyone else in place -> #100 wins!) or Seat #100 was claimed (losing!), with strict 50/50 symmetry!",
            rewardCoins = 50,
            iqGain = 12
        ),
        RiddleLevel(
            id = "lvl_993",
            number = 993,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Broken Scale 4-Weight",
            prompt = "On a 2-pan balance scale, you want to weigh ANY integer load from 1 kg up to 40 kg (putting weights on EITHER pan!) using just 4 standard stone weights. Which set of 4 weights pulls this off?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "1 kg, 3 kg, 9 kg, and 27 kg",
            options = listOf(
                "1 kg, 2 kg, 4 kg, and 8 kg",
                "1 kg, 5 kg, 10 kg, and 20 kg",
                "1 kg, 3 kg, 9 kg, and 27 kg",
                "2 kg, 4 kg, 12 kg, and 22 kg"
            ),
            clue = "Putting weights on either side allows subtracting (-), skipping (0), or adding (+)—balanced ternary powers of 3!",
            explanation = "1 + 3 + 9 + 27 = 40, and balanced ternary covers every integer 1..40 uniquely (e.g. 7 = 9 + 1 - 3)!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_994",
            number = 994,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two-Envelope Illusion",
            prompt = "A host places two sealed envelopes before you: one holds X dollars and the other holds 2X dollars. You open Envelope A and see $100 inside. Why should you NOT blindly treat switching as an infinite expected-gain loop?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Once A shows $100, the paired scenarios ($50/$100 vs $100/$200) don't share equal conditional probability under any realistic prize cap!",
            options = listOf(
                "Because $200 is less valuable than $100",
                "Once A shows $100, the paired scenarios ($50/$100 vs $100/$200) don't share equal conditional probability under any realistic prize cap!",
                "Switching always loses money",
                "The host changes bills mid-game"
            ),
            clue = "The paradox wrongly mixes two DIFFERENT base pairs: ($50, $100) and ($100, $200)!",
            explanation = "Any finite prize distribution cannot assign flat 50/50 weight to doubling forever—conditioning on seeing $100 resolves the illusion!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_995",
            number = 995,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Circle Chord Regions",
            prompt = "Take a round wooden wheel, mark points on its edge, and connect every pair cleanly so no three lines meet inside. As you go from 1 -> 2 -> 3 -> 4 -> 5 -> 6 points, how many interior regions form inside?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "1, 2, 4, 8, 16, then 31 (NOT 32 — beware hasty patterns!)",
            options = listOf(
                "1, 2, 4, 8, 16, then 32",
                "1, 2, 4, 8, 16, then 31 (NOT 32 — beware hasty patterns!)",
                "1, 2, 4, 8, 16, then 64",
                "1, 2, 4, 8, 15, then 30"
            ),
            clue = "Moser's famous circle problem breaks the 2^(n-1) doubling rule right at point #6!",
            explanation = "For 6 perimeter points, regions total C(6,4) + C(6,2) + 1 = 15 + 15 + 1 = 31—proving you should ALWAYS prove patterns rather than assume!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_996",
            number = 996,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Five-Dice Prime Sum",
            prompt = "Arrange these complexity classes from FASTEST algorithm scaling to SLOWEST scaling!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "O(1) -> O(log N) -> O(N) -> O(N^2) -> O(2^N)",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m7_bg4", "O(N^2) QUADRATIC", sortRank = 4),
                InteractiveOption("m7_bg2", "O(log N) BINARY", sortRank = 2),
                InteractiveOption("m7_bg5", "O(2^N) EXPONENTIAL", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("m7_bg1", "O(1) CONSTANT", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("m7_bg3", "O(N) LINEAR", sortRank = 3)
            ),
            clue = "Constant -> Logarithmic -> Linear -> Quadratic -> Exponential!",
            explanation = "O(1) < O(log N) < O(N) < O(N²) < O(2^N)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_997",
            number = 997,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Unexpected Hanging Test",
            prompt = "A teacher warns: 'There will be a surprise pop quiz next week (Mon–Fri)—you won't know which morning until it begins!' A student reasons it can't be Friday (known Thursday night), so not Thu, Wed, Tue, or Mon... yet Wednesday morning the quiz arrives and shocks them! Where did the logic slip?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Eliminating Friday assumed a self-referential paradox: you can't deduce 'no quiz can happen' while proving it wouldn't surprise you!",
            options = listOf(
                "Weeks actually have 7 days",
                "Eliminating Friday assumed a self-referential paradox: you can't deduce 'no quiz can happen' while proving it wouldn't surprise you!",
                "Wednesday came before Tuesday",
                "The teacher lied about Monday"
            ),
            clue = "Once the student convinced themselves NO quiz was possible, ANY day became a total surprise!",
            explanation = "That's the Unexpected Hanging Paradox: the premise 'it will surprise you' is self-referential, so assuming it away makes the Wednesday quiz completely surprising!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_998",
            number = 998,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Checkmate Two-Step",
            prompt = "A spider sits at one corner of a 1x1x1 hollow cube's outside surface and spots a sleeping fly at the diagonally opposite corner. Shortest distance the spider can crawl strictly along the cube's faces?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "sqrt(5) (~2.236 units) by unfolding two adjacent faces flat!",
            options = listOf(
                "3 units along edges",
                "1 + sqrt(2) (~2.414 units)",
                "sqrt(5) (~2.236 units) by unfolding two adjacent faces flat!",
                "sqrt(3) (~1.732 units) through thin air"
            ),
            clue = "Unfold the cube's surface into a flat 2x1 rectangle and draw the straight hypotenuse!",
            explanation = "Unfolding two touching 1x1 squares forms a 2x1 rectangle whose diagonal equals sqrt(2² + 1²) = sqrt(5) ≈ 2.236!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_999",
            number = 999,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Penultimate Crown Gate",
            prompt = "Just one step shy of 1,000! Suppose A implies B, B implies C, C implies D, and you prove D is FALSE. Which statement(s) MUST be false?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "ALL THREE — A, B, and C must every single one be false!",
            options = listOf(
                "Only C must be false",
                "Only A and C must be false",
                "ALL THREE — A, B, and C must every single one be false!",
                "None of them"
            ),
            clue = "Apply contrapositive backward step by step: NOT D -> NOT C -> NOT B -> NOT A!",
            explanation = "If A were true, B -> C -> D would all follow; since D is false, the domino chain collapses all the way back through C, B, and A!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_1000",
            number = 1000,
            chapter = ChapterId.MASTER_GENIUS,
            title = "1,000-Level Grand Finale",
            prompt = "The 1,000th Puzzle Crown! Five jewelers sit around a vault: Ada, Ben, Cam, Di, and Eli. Exactly ONE stole the diamond, and EVERY speaker tells 1 truth and 1 lie:\n• Ada: 'Ben is innocent. Di stole it.'\n• Ben: 'Cam stole it. Ada stole it.'\n• Cam: 'Ada is innocent. I didn't steal it.'\n• Di: 'Eli is innocent. Cam is innocent.'\n• Eli: 'I didn't steal it. Ben stole it.'\nWho stole the diamond?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Cam stole the diamond!",
            options = listOf("Ada", "Ben", "Cam stole the diamond!", "Di"),
            clue = "Ada eliminates Ben & Di; Ben eliminates Eli; Di eliminates Ada!",
            explanation = "If Di/Ben stole it, Ada's statements are both true/both false; if Eli stole it, Ben tells two lies; if Ada stole it, Di tells two truths. Only CAM gives every single jeweler 1 truth and 1 lie!",
            rewardCoins = 100,
            iqGain = 25
        )
    )
}
