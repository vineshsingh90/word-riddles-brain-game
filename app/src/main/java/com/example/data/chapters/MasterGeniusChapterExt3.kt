package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt3 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA 3: MASTER LATERAL THINKING (879 - 900)
        // ==========================================
        RiddleLevel(
            id = "lvl_479",
            number = 879,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Three Logicians in Line",
            prompt = "Logicians A, B, and C stand single-file facing a wall (A sees B & C; B sees C; C sees only the wall). Shown 3 BLACK and 2 WHITE hats, each gets one blindfolded. A says 'I don't know mine.' Then B says 'I don't know mine.' What color is C's hat?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "BLACK — C deduces it from A and B's silence!",
            options = listOf(
                "WHITE",
                "BLACK — C deduces it from A and B's silence!",
                "Impossible to know",
                "Both A and C wear WHITE"
            ),
            clue = "If C wore WHITE, what would B have realized after A couldn't tell?",
            explanation = "Since A didn't know, B & C aren't both White. Then if C wore White, B would immediately know B had Black—since B didn't, C MUST wear Black!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_480",
            number = 880,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Violet Ink Discipline",
            prompt = "DO NOT tap PURPLE or VIOLET words! Tap the tile whose INK COLOR is actually PURPLE!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "CRIMSON painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m3_st1", "PURPLE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m3_st2", "VIOLET", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m3_st3", "CRIMSON", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true),
                InteractiveOption("m3_st4", "INDIGO", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Ignore the color names—inspect the font tint on CRIMSON!",
            explanation = "'CRIMSON' wears purple ink while PURPLE, VIOLET, and INDIGO are painted red, green, and blue!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_481",
            number = 881,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Wolf, Goat & Cabbage",
            prompt = "A farmer must ferry a wolf, a goat, and a cabbage across a river in a tiny boat holding only himself + 1 item. Unattended, wolf eats goat and goat eats cabbage. Minimum one-way crossings?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "7 crossings",
            options = listOf("5 crossings", "6 crossings", "7 crossings", "9 crossings"),
            clue = "Take the goat first, and remember you can bring the goat BACK on trip 4!",
            explanation = "1: Goat over, 2: Empty back, 3: Wolf over, 4: Goat back, 5: Cabbage over, 6: Empty back, 7: Goat over = 7 crossings!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_482",
            number = 882,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mass Unit Ladder",
            prompt = "Tap these metric weight units in order from LIGHTEST to HEAVIEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "MILLIGRAM -> GRAM -> KILOGRAM -> METRIC TON -> KILOTON",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m3_wt4", "METRIC TON", sortRank = 4),
                InteractiveOption("m3_wt2", "GRAM", sortRank = 2),
                InteractiveOption("m3_wt5", "KILOTON", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("m3_wt1", "MILLIGRAM", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("m3_wt3", "KILOGRAM", sortRank = 3)
            ),
            clue = "1,000 mg = 1 g; 1,000 g = 1 kg; 1,000 kg = 1 metric ton!",
            explanation = "Milligram < Gram < Kilogram < Metric Ton < Kiloton!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_483",
            number = 883,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Sherlock's Verb",
            prompt = "Detectives gather scattered footprints, muddy tickets, and clock readings to do this—reach a logical conclusion from pure evidence! What 6-letter verb am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "DEDUCE",
            decoyLetters = "SOLVT",
            clue = "Starts with DE- and rhymes with 'reduce'!",
            explanation = "To DEDUCE is to reason cleanly from observed clues to an airtight truth!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_484",
            number = 884,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Five Pirates, 100 Gold",
            prompt = "5 strictly logical, greedy pirates (#1 eldest to #5 youngest) split 100 gold coins. #1 proposes a split; all vote (including #1). With <50% vote, #1 walks the plank and #2 proposes. Most coins #1 can safely keep?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "98 coins (giving 0, 1, 0, 1 to the others)",
            options = listOf(
                "20 coins (even split)",
                "51 coins",
                "98 coins (giving 0, 1, 0, 1 to the others)",
                "0 coins — always voted off"
            ),
            clue = "Work backward from 2 pirates (#4 keeps all 100, #5 gets 0)!",
            explanation = "With 3 left, #3 gives #5 1 coin. With 4 left, #2 bribes #4 with 1 coin. So #1 needs 3 votes (self + #3 + #5) by offering 98, 0, 1, 0, 1!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_485",
            number = 885,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Capital Geography Trap",
            prompt = "Three of these national capitals lie in Asia. Tap the ONE European capital!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "LISBON",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m3_cp1", "TOKYO", isCorrectTarget = false),
                InteractiveOption("m3_cp2", "SEOUL", isCorrectTarget = false),
                InteractiveOption("m3_cp3", "LISBON", isCorrectTarget = true),
                InteractiveOption("m3_cp4", "BANGKOK", isCorrectTarget = false)
            ),
            clue = "Which city sits along the Atlantic coast of Portugal?",
            explanation = "Lisbon (Portugal) lies in Europe, whereas Tokyo, Seoul, and Bangkok are Asian capitals!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_486",
            number = 886,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Older Twin's Later Birthday",
            prompt = "Twin sisters are born minutes apart in a non-leap year—yet the OLDER twin's birth date is March 1 and the YOUNGER twin's birth date is February 28! How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Their ship crossed the International Date Line eastward between births!",
            options = listOf(
                "Hospital clocks broke at noon",
                "Their ship crossed the International Date Line eastward between births!",
                "They were born in different leap years",
                "The older twin arrived 11 months earlier"
            ),
            clue = "Think of sailing east across the Pacific Ocean line where the calendar jumps BACK one day!",
            explanation = "Born March 1 just before crossing the International Date Line eastward resets the calendar back to Feb 28 for the younger twin!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_487",
            number = 887,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Root & Exponent Duel",
            prompt = "Tap the LARGEST true math value below! Watch out for giant-font square roots!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2^6",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("m3_rt1", "SQRT(2500)", fontSizeScale = 1.9f, isCorrectTarget = false),
                InteractiveOption("m3_rt2", "10 x 6", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("m3_rt3", "2^6", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("m3_rt4", "3^3 + 20", fontSizeScale = 1.3f, isCorrectTarget = false)
            ),
            clue = "2^6 = 64; SQRT(2500) = 50!",
            explanation = "2^6 = 64 beats 10 x 6 (60), SQRT(2500) (50), and 3^3 + 20 (47)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_488",
            number = 888,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Nine Coins, One Scale",
            prompt = "You have 9 gold coins; 8 weigh identical amounts and 1 counterfeit coin is slightly lighter. Using a two-pan balance scale, minimum weighings guaranteed to catch the fake?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "2 weighings",
            options = listOf("4 weighings", "3 weighings", "2 weighings", "1 weighing"),
            clue = "Divide 9 into three equal groups of 3 coins each!",
            explanation = "Weigh 3 vs 3 to pinpoint which trio holds the light coin, then weigh 1 vs 1 from that trio = just 2 weighings!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_489",
            number = 889,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Broken Palindrome Hunt",
            prompt = "Three of these numbers read identically forward and backward! Tap the ONLY non-palindrome!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "1231",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("m3_pl1", "121", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m3_pl2", "1331", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m3_pl3", "1231", visualTintHex = 0xFFF59E0B, isCorrectTarget = true),
                InteractiveOption("m3_pl4", "4554", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false)
            ),
            clue = "Reverse 1231—you get 1321, which doesn't match!",
            explanation = "121, 1331, and 4554 all mirror symmetrically—only 1231 breaks the palindrome!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_490",
            number = 890,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mutilated Chessboard",
            prompt = "Cut off two diagonally opposite WHITE corners from a standard 8x8 chessboard (leaving 62 squares). Can thirty-one 2x1 dominoes cover the remaining board?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "No — 32 black squares and 30 white squares remain!",
            options = listOf(
                "Yes — 62 divides evenly by 2",
                "No — 32 black squares and 30 white squares remain!",
                "Yes — if placed in a spiral",
                "Only with diagonal dominoes"
            ),
            clue = "Every 2x1 domino MUST cover 1 black square and 1 white square!",
            explanation = "Removing 2 white squares leaves 32 black vs 30 white—since each domino takes one of each color, tiling is mathematically impossible!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_491",
            number = 891,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Corner of a Polygon",
            prompt = "Where two edges of a triangle meet, or where a pyramid peaks into a sharp point, you find me! What 6-letter geometry word am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.MEDIUM,
            answer = "VERTEX",
            decoyLetters = "ANGLP",
            clue = "Plural is 'vertices'—a sharp corner point!",
            explanation = "A VERTEX is the exact corner point where two or more lines or edges meet!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_492",
            number = 892,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Birthday Room Odds",
            prompt = "How few random people need to gather in a room before there is over a 50% chance that at least TWO people share the same birthday (month & day)?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "23 people",
            options = listOf("183 people", "23 people", "75 people", "100 people"),
            clue = "With 23 people, there are 253 distinct pairs checking for a match!",
            explanation = "The famous Birthday Paradox: just 23 people produce 253 pairs, pushing match probability past 50.7%!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_493",
            number = 893,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Gold Ink Precision",
            prompt = "DO NOT tap GOLD or AMBER words! Tap the tile whose INK COLOR is AMBER/GOLD!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "SILVER painted in Amber",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("m3_gd1", "GOLD", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("m3_gd2", "AMBER", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("m3_gd3", "BRONZE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("m3_gd4", "SILVER", visualTintHex = 0xFFF59E0B, isCorrectTarget = true)
            ),
            clue = "Ignore the metal names—spot the warm golden font tint!",
            explanation = "'SILVER' is painted amber-gold while GOLD, AMBER, and BRONZE wear blue, red, and green!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_494",
            number = 894,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Island of Truth & Lies",
            prompt = "On an island, Knights ALWAYS tell the truth and Knaves ALWAYS lie. Resident Alex says: 'Both my sibling Jordan and I are Knaves.' What are they?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Alex is a Knave and Jordan is a Knight",
            options = listOf(
                "Both are Knaves",
                "Alex is a Knave and Jordan is a Knight",
                "Alex is a Knight and Jordan is a Knave",
                "Both are Knights"
            ),
            clue = "A Knight could NEVER call himself a Knave—so Alex must be lying!",
            explanation = "Since Alex is a Knave lying about 'BOTH are Knaves', Jordan cannot also be a Knave—Jordan is a Knight!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_495",
            number = 895,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Perfect Squares Dash",
            prompt = "Tap these square numbers in ascending order from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "4 -> 9 -> 16 -> 25 -> 36",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("m3_sq4", "25", sortRank = 4),
                InteractiveOption("m3_sq2", "9", sortRank = 2),
                InteractiveOption("m3_sq5", "36", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("m3_sq1", "4", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("m3_sq3", "16", sortRank = 3)
            ),
            clue = "2^2 -> 3^2 -> 4^2 -> 5^2 -> 6^2!",
            explanation = "4 -> 9 -> 16 -> 25 -> 36!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_496",
            number = 896,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Four Couples Handshakes",
            prompt = "At a dinner of 4 couples (8 people), nobody shakes hands with themselves or their own spouse. The host asks the other 7 guests for their handshake counts and gets 7 DIFFERENT numbers (0 to 6). How many did the host's spouse shake?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "3 handshakes",
            options = listOf("0 handshakes", "3 handshakes", "4 handshakes", "6 handshakes"),
            clue = "Person 6 shook hands with everyone EXCEPT their own spouse—so 6 and 0 must be married!",
            explanation = "Symmetry pairs spouses as (6,0), (5,1), (4,2)—leaving the host and the host's spouse both at 3!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_497",
            number = 897,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Angle Sum Outcast",
            prompt = "Three of these polygons ALWAYS have interior angles summing to 360 degrees. Tap the ONE whose angles sum to 180 degrees!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "TRIANGLE",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("m3_ag1", "SQUARE", isCorrectTarget = false),
                InteractiveOption("m3_ag2", "RECTANGLE", isCorrectTarget = false),
                InteractiveOption("m3_ag3", "TRIANGLE", isCorrectTarget = true),
                InteractiveOption("m3_ag4", "RHOMBUS", isCorrectTarget = false)
            ),
            clue = "Three shapes have 4 sides (quadrilaterals); one has only 3 sides!",
            explanation = "Triangles always sum to 180 degrees, whereas all quadrilaterals sum to 360 degrees!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_498",
            number = 898,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Nine Minutes, Two Glasses",
            prompt = "You have a 4-minute sandglass and a 7-minute sandglass. How can you time EXACTLY 9 minutes without guessing?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Start both; flip 4m at 4m & 7m at 7m; when 4m ends at 8m, flip 7m back (8+1=9)!",
            options = listOf(
                "Run the 7m glass plus half of 4m by eye",
                "Start both; flip 4m at 4m & 7m at 7m; when 4m ends at 8m, flip 7m back (8+1=9)!",
                "Run 4m twice and count to 60",
                "Impossible — 4 and 7 can only make multiples of 3"
            ),
            clue = "At minute 8, how much sand just dropped in the 7-minute glass since minute 7?",
            explanation = "Flip 4m at t=4 and 7m at t=7. At t=8 (when 4m finishes), 1 minute has fallen in 7m—flip 7m right back for 8 + 1 = 9 minutes!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_499",
            number = 899,
            chapter = ChapterId.MASTER_GENIUS,
            title = "25 Horses, 5 Lanes",
            prompt = "You have 25 racehorses and a 5-lane track with NO stopwatch—you only see finish order in each race. Minimum races needed to guarantee the TOP 3 fastest horses?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "7 races",
            options = listOf("5 races", "6 races", "7 races", "8 races"),
            clue = "5 initial heats + 1 race of the 5 heat winners leaves just 5 other candidates!",
            explanation = "5 heats (5 races) + 1 winners race (race 6) + 1 final among 2nd & 3rd from winning heat, 1st & 2nd from 2nd heat, and 1st from 3rd heat = 7 races!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_500",
            number = 900,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mastery Milestone",
            prompt = "Practice builds skill, wisdom shapes speed, and climbing all the way to this level earns my 7-letter title of supreme expertise! What am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.GENIUS,
            answer = "MASTERY",
            decoyLetters = "GENIUS",
            clue = "Total command of a craft—begins with MASTER + Y!",
            explanation = "MASTERY! Reaching level 900 proves razor-sharp puzzle command!",
            rewardCoins = 100,
            iqGain = 20
        )
    )
}
