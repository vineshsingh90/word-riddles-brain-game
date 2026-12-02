package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt5 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 5: MASTER LATERAL THINKING (926 - 950)
        // ==========================================
        RiddleLevel(
            id = "lvl_726",
            number = 926,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Five-Liter Jug Riddle",
            prompt = "At a clear flowing fountain you hold ONLY an unmarked 3-liter bucket and an unmarked 5-liter bucket. Minimum steps to end up holding EXACTLY 4 liters in the 5-liter bucket?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Fill 5L -> pour into 3L (leaving 2L) -> empty 3L -> pour 2L into 3L -> fill 5L -> top off 3L (leaving 4L!)",
            options = listOf(
                "Fill both halfway by eyeball",
                "Fill 5L -> pour into 3L (leaving 2L) -> empty 3L -> pour 2L into 3L -> fill 5L -> top off 3L (leaving 4L!)",
                "Fill 3L twice into 5L and subtract 2",
                "Impossible without a 1L cup"
            ),
            clue = "Trap 2 liters inside the 3-liter bucket so the next 5-liter pour only loses 1 liter!",
            explanation = "5 - 3 = 2L -> move 2L to 3L jug (leaving 1L empty space) -> fill 5L and pour 1L out -> 4 liters remain cleanly!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_727",
            number = 927,
            chapter = ChapterId.MASTER_GENIUS,
            title = "100-Hat Parity Line",
            prompt = "100 prisoners stand single-file facing forward, each wearing a RED or BLUE hat (unknown to themselves; each sees ALL hats ahead). Back-to-front, each says ONLY 'Red' or 'Blue'. Using a parity strategy agreed beforehand, how many prisoners can they GUARANTEE to save?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "At least 99 out of 100 prisoners!",
            options = listOf(
                "50 out of 100 prisoners",
                "75 out of 100 prisoners",
                "At least 99 out of 100 prisoners!",
                "67 out of 100 prisoners"
            ),
            clue = "Prisoner #100 (at the back) sacrifices his single guess to announce whether the count of RED hats ahead is even or odd!",
            explanation = "Prisoner #100 calls 'Red' if he sees an ODD number of red hats ahead (50/50 for himself). Every prisoner ahead counts remaining red hats + prior guesses to deduce their own exact hat color 100% cleanly!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_728",
            number = 928,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Faulty Reasoning Trap",
            prompt = "A flawed argument looks convincing at first glance until sharp logic catches the hidden error inside. What 7-letter word names a deceptive error in reasoning?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.TRICKY,
            answer = "FALLACY",
            decoyLetters = "LOGIC",
            clue = "Starts with 'fall'—like a strawman or circular argument.",
            explanation = "A FALLACY masquerades as sound reasoning while hiding a logical crack!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_729",
            number = 929,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Birthday Paradox Check",
            prompt = "In a room full of strangers (ignoring Feb 29), what is the SMALLEST crowd size needed before the odds that TWO people share the same birthday exceed 50%?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Just 23 people!",
            options = listOf("183 people", "92 people", "Just 23 people!", "50 people"),
            clue = "23 people form 253 unique pairs comparing birthdays against each other!",
            explanation = "With 23 people there are 253 pairs—giving a 50.7% chance of at least one shared birthday!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_730",
            number = 930,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Logic Gate Hierarchy",
            prompt = "Tap these number sets in order from NARROWEST subset to BROADEST superset!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "NATURAL -> INTEGER -> RATIONAL -> REAL",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m5_ns3", "RATIONAL", sortRank = 3),
                InteractiveOption("m5_ns1", "NATURAL", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("m5_ns4", "REAL", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("m5_ns2", "INTEGER", sortRank = 2)
            ),
            clue = "1,2,3 (Natural) -> adds negatives/0 (Integer) -> adds fractions (Rational) -> adds pi/sqrt(2) (Real)!",
            explanation = "Natural ⊂ Integer ⊂ Rational ⊂ Real!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_731",
            number = 931,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Fox, Goose & Bag of Beans",
            prompt = "Suppose 100 red and 100 blue dragons live on an island; if any dragon learns its own eye color, it flies away at midnight. No mirrors exist and they never speak. A visitor announces aloud: 'At least one dragon here has red eyes.' Wait—everyone ALREADY saw 99+ red dragons! What happens?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Nothing for 99 nights — then ALL 100 red-eyed dragons fly away together on Night 100!",
            options = listOf(
                "Nothing ever happens because everyone knew",
                "1 red dragon leaves on Night 1",
                "Nothing for 99 nights — then ALL 100 red-eyed dragons fly away together on Night 100!",
                "All 200 leave on Night 2"
            ),
            clue = "Induction! If there were 1 red dragon, it leaves Night 1; if 2, both wait Night 1 and leave Night 2...",
            explanation = "Making 'at least 1 red' COMMON KNOWLEDGE starts an exact N-night induction chain—all 100 leave together on Night 100!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_732",
            number = 932,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Hidden Logic Word Spot",
            prompt = "Spot and tap the ONLY tile spelling 'GENIUS' cleanly with zero subtle typos!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "GENIUS",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m5_gn1", "GENUIS", isCorrectTarget = false),
                InteractiveOption("m5_gn2", "GEN1US", isCorrectTarget = false),
                InteractiveOption("m5_gn3", "GENIUS", isCorrectTarget = true),
                InteractiveOption("m5_gn4", "GEMIUS", isCorrectTarget = false)
            ),
            clue = "Check I-U order and watch out for 'M' or '1'!",
            explanation = "G-E-N-I-U-S is the only error-free spelling among GENUIS, GEN1US, and GEMIUS!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_733",
            number = 933,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Crime Scene Proof",
            prompt = "Muddy bootprints, ticket stubs, and shattered watch glass—detectives collect physical clues under this 8-letter legal noun before building a case. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "EVIDENCE",
            decoyLetters = "CLUE",
            clue = "Starts with E and backs up claims in court.",
            explanation = "EVIDENCE grounds sharp deduction in verifiable facts rather than guesswork!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_734",
            number = 934,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Two-Child Probability",
            prompt = "A math teacher tells you: 'I have two children, and AT LEAST ONE of them is a boy.' Assuming equal 50/50 boy-girl odds, what is the probability BOTH children are boys?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "1/3",
            options = listOf("1/2", "1/3", "1/4", "2/3"),
            clue = "List the 4 equally likely pairs (BB, BG, GB, GG), cross out GG, and count how many remaining pairs are BB!",
            explanation = "Out of {BB, BG, GB}, only 1 pair is BB—so the probability is 1/3, not 1/2!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_735",
            number = 935,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Grandmaster Game Plan",
            prompt = "Tactics win the next move, while I am the overarching long-term master game plan guiding the entire match. What 8-letter word am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "STRATEGY",
            decoyLetters = "CHESS",
            clue = "Big-picture planning in chess, business, or puzzles.",
            explanation = "STRATEGY maps out the long-horizon path to victory!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_736",
            number = 936,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Broken Clock Hand Gap",
            prompt = "How many times during a full 12-hour span (from 12:00 to 12:00) do the hour and minute hands of an analog clock form a straight 180-degree opposite line?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "11 times",
            options = listOf("12 times", "11 times", "10 times", "22 times"),
            clue = "Around 6:00 they're opposite—just like overlaps skip 11, opposites skip 5–7 once!",
            explanation = "Just like overlaps, exact 180° oppositions happen 11 times every 12 hours!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_737",
            number = 937,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Blue Ink Discipline",
            prompt = "Watch the color, NOT the word! Tap the tile whose text is drawn in BLUE ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "YELLOW painted in Blue",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m5_bl1", "BLUE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m5_bl2", "CYAN", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m5_bl3", "INDIGO", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("m5_bl4", "YELLOW", visualTintHex = 0xFF2563EB, isCorrectTarget = true)
            ),
            clue = "BLUE, CYAN, and INDIGO are painted red, green, and purple—inspect YELLOW!",
            explanation = "'YELLOW' wears blue paint while the blue-sounding names use decoy colors!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_738",
            number = 938,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Cube Paint Slices",
            prompt = "A big 3x3x3 wooden cube is painted blue on all 6 outer faces, then sliced into 27 small 1x1x1 unit cubes. How many small cubes have ZERO blue paint on them?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Just 1 inner core cube",
            options = listOf("0 cubes", "Just 1 inner core cube", "6 cubes", "8 cubes"),
            clue = "Only cubes completely buried inside the 3x3x3 block touch zero outer faces!",
            explanation = "Peeling off the outer shell leaves a 1x1x1 inner core = 1 unpainted cube!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_739",
            number = 939,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Scientific First Guess",
            prompt = "Before running experiments, scientists form a testable educated prediction bearing this 10-letter Greek name. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.TRICKY,
            answer = "HYPOTHESIS",
            decoyLetters = "THEORY",
            clue = "Test-ready educated guess starting with HYPO-.",
            explanation = "A HYPOTHESIS frames a crisp prediction that experiments can confirm or refute!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_740",
            number = 940,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Ants on a Meter Stick",
            prompt = "20 ants stand scattered along a 1-meter narrow beam, walking at 1 cm/sec either left or right. Whenever two ants bump head-on, both reverse direction instantly. Longest time before EVERY ant falls off an end?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "100 seconds",
            options = listOf("200 seconds", "100 seconds", "50 seconds", "2,000 seconds"),
            clue = "When two identical ants bounce off each other, it's identical to them passing straight through each other!",
            explanation = "Swapping identities on collision means each ant simply walks straight to an edge—taking at most 100 cm ÷ 1 cm/s = 100 seconds!",
            rewardCoins = 45,
            iqGain = 11
        ),
        RiddleLevel(
            id = "lvl_741",
            number = 941,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Cube & Exponent Trap",
            prompt = "Don't let larger font size trick you! Tap the tile with the GREATEST numeric value!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "7^3",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m5_fc1", "3^4 + 19", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("m5_fc2", "15 x 16", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("m5_fc3", "7^3", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m5_fc4", "2^8", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "Compute 7 x 7 x 7 and compare with 256, 240, and 100!",
            explanation = "7^3 = 343, beating 2^8 (256), 15 x 16 (240), and 3^4 + 19 (100)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_742",
            number = 942,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Chocolate Bar Breaks",
            prompt = "A rectangular 6x8 chocolate bar has 48 squares scored along grid lines. Minimum straight snaps needed to separate ALL 48 individual squares (no stacking pieces)?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "47 snaps",
            options = listOf("14 snaps", "24 snaps", "47 snaps", "48 snaps"),
            clue = "Every single snap increases the total number of separate pieces by exactly 1!",
            explanation = "Starting from 1 piece and ending at 48 pieces takes exactly 48 - 1 = 47 snaps—no matter which order you snap!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_743",
            number = 943,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Read Between Lines",
            prompt = "Sherlock deduces top-down from big laws; scientists also do this 5-letter verb—reading between subtle clues to conclude what went unspoken. What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "INFER",
            decoyLetters = "GUESS",
            clue = "Five letters: draw a reasoned conclusion from hints.",
            explanation = "To INFER is to connect implicit evidence into clear insight!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_744",
            number = 944,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Paradoxical Barber Set",
            prompt = "In a logic riddle, a town rule states: 'The barber shaves ALL men in town—and ONLY those men—who do NOT shave themselves.' Wait: who shaves the barber?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Logical paradox — no such barber rule can consistently exist!",
            options = listOf(
                "He shaves himself on Sundays",
                "Another barber visits from next door",
                "Logical paradox — no such barber rule can consistently exist!",
                "He wears a full beard"
            ),
            clue = "If he shaves himself -> he violates 'only those who DON'T'; if he doesn't -> he MUST shave himself!",
            explanation = "That's Bertrand Russell's famous set-theory paradox—proving the stated rule is self-contradictory!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_745",
            number = 945,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Probability Ranking",
            prompt = "Tap these fair coin/dice outcomes in order from LEAST likely to MOST likely!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "SNAKE EYES (1/36) -> ROLLING A 6 (1/6) -> HEADS ON COIN (1/2) -> ROLLING <=5 (5/6)",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m5_pb3", "HEADS ON COIN", sortRank = 3),
                InteractiveOption("m5_pb1", "TWO 1s ON 2 DICE", fontSizeScale = 1.2f, sortRank = 1),
                InteractiveOption("m5_pb4", "1 TO 5 ON A DIE", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("m5_pb2", "ROLLING A 6 ON 1 DIE", sortRank = 2)
            ),
            clue = "Compare fractions: 1/36 < 1/6 < 1/2 < 5/6!",
            explanation = "1/36 (2.8%) < 1/6 (16.7%) < 1/2 (50%) < 5/6 (83.3%)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_746",
            number = 946,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Odd Symmetry Number",
            prompt = "Three of these geometry/math truths always hold. Tap the ONE FALSE claim!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "All rectangles are squares",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m5_gm1", "All squares are rectangles", isCorrectTarget = false),
                InteractiveOption("m5_gm2", "All rectangles are squares", isCorrectTarget = true),
                InteractiveOption("m5_gm3", "All equilateral triangles are isosceles", isCorrectTarget = false),
                InteractiveOption("m5_gm4", "A cube has 6 equal faces", isCorrectTarget = false)
            ),
            clue = "Think of a 2x5 postcard—is it a rectangle or a square?",
            explanation = "Every square is a rectangle, but a 2x5 rectangle proves NOT all rectangles are squares!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_747",
            number = 947,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Infinite Hotel Room",
            prompt = "Hilbert's Grand Hotel has infinitely many numbered rooms (#1, #2, #3...) and EVERY single room is currently occupied! A brand-new guest arrives. Can the manager fit them in cleanly?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Yes — ask every guest in Room N to shift to Room N + 1, freeing Room #1!",
            options = listOf(
                "No — full means zero empty rooms",
                "Yes — ask every guest in Room N to shift to Room N + 1, freeing Room #1!",
                "Only by sharing Room #1",
                "Impossible without building Room 0"
            ),
            clue = "Infinity plus 1 simply shifts every existing guest one door up!",
            explanation = "With infinite rooms, moving guest N -> N + 1 leaves Room #1 open while every previous guest still has a room!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_748",
            number = 948,
            chapter = ChapterId.MASTER_GENIUS,
            title = "100-Step Stair Parity",
            prompt = "You climb 1 or 2 steps per stride. How many distinct ways can you climb a tiny 5-step staircase?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "8 ways",
            options = listOf("5 ways", "6 ways", "8 ways", "10 ways"),
            clue = "Follow Fibonacci steps: 1 step -> 1 way, 2 steps -> 2, 3 -> 3, 4 -> 5, 5 -> ?",
            explanation = "Ways(5) = Ways(4) + Ways(3) = 5 + 3 = 8 distinct climb combinations!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_749",
            number = 949,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Truth Table Check",
            prompt = "If P implies Q ('If it is Sunday, the bakery is closed'), and you walk past and see the bakery is OPEN today, what MUST be true?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Today is definitely NOT Sunday",
            options = listOf(
                "Today might still be Sunday",
                "Today is definitely NOT Sunday",
                "The bakery closed yesterday",
                "It must be Monday"
            ),
            clue = "Contrapositive rule: if 'P -> Q', then 'NOT Q -> NOT P'!",
            explanation = "Since the bakery is open (NOT Q), it cannot be Sunday (NOT P)—a classic contrapositive deduction!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_750",
            number = 950,
            chapter = ChapterId.MASTER_GENIUS,
            title = "950-Level Milestone",
            prompt = "A 950th-level crown challenge! One grandfather, one grandmother, two fathers, two mothers, four children, three grandchildren, one brother, two sisters, two sons, two daughters, one father-in-law, one mother-in-law, and one daughter-in-law sit at one dinner table. SMALLEST possible number of people seated?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "7 people (Grandparents + Son + Daughter-in-law + 2 Granddaughters + 1 Grandson)",
            options = listOf(
                "14 people",
                "10 people",
                "7 people (Grandparents + Son + Daughter-in-law + 2 Granddaughters + 1 Grandson)",
                "5 people"
            ),
            clue = "Count overlapping family roles: Grandpa + Grandma + their Son & Wife + their 2 Daughters & 1 Son!",
            explanation = "All 23 roles belong to just 7 people: Grandpa & Grandma (grandparents & in-laws), their Son & his Wife (second father/mother & daughter-in-law), and their 3 kids (1 brother/grandson + 2 sisters/granddaughters)!",
            rewardCoins = 50,
            iqGain = 15
        )
    )
}
