package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object MasterGeniusChapterExt {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 5 EXTRA: MASTER LATERAL THINKING (839 - 858)
        // ==========================================
        RiddleLevel(
            id = "lvl_277",
            number = 839,
            chapter = ChapterId.MASTER_GENIUS,
            title = "The Round House Case",
            prompt = "A diamond vanishes from a round circular tower home. Suspects say: Maid: 'I was dusting the corners.' Chef: 'I was kneading dough.' Gardener: 'I was watering ivy.' Who lied?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "The Maid — a round house has no corners!",
            options = listOf(
                "The Chef",
                "The Gardener",
                "The Maid — a round house has no corners!",
                "All three lied"
            ),
            clue = "Picture the geometry of a circular room!",
            explanation = "A round house has curved walls and zero corners—the Maid's alibi is impossible!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_278",
            number = 840,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Friday Ride",
            prompt = "A lone traveler rides into town on Friday, rests at an inn for three full days, and rides out on Friday. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "His horse is named Friday",
            options = listOf(
                "He crossed a time zone",
                "He stayed a whole week",
                "His horse is named Friday",
                "The calendar misprinted"
            ),
            clue = "What did he ride into town ON?",
            explanation = "He arrived and departed riding his loyal horse named Friday!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_279",
            number = 841,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Detective's Breadcrumb",
            prompt = "Detectives hunt for me at crime scenes, crossword fans lean on me daily, and pressing 'Hint' in this app reveals me! What 4-letter word am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "CLUE",
            decoyLetters = "HINTSA",
            clue = "Four letters starting with C!",
            explanation = "A CLUE points investigators—and puzzle solvers—toward the hidden truth!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_280",
            number = 842,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Amber Focus Trap",
            prompt = "DO NOT tap GOLD or AMBER! Tap the tile whose INK COLOR is AMBER/GOLD!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "EMERALD painted in Amber",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("mg_g", "GOLD", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("mg_a", "AMBER", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("mg_e", "EMERALD", visualTintHex = 0xFFF59E0B, isCorrectTarget = true),
                InteractiveOption("mg_r", "RUBY", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "Ignore the color words and look purely at the golden-amber ink!",
            explanation = "'EMERALD' wears bright amber/gold ink while 'GOLD' is red and 'AMBER' is blue!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_281",
            number = 843,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Four Silent Letters",
            prompt = "Which 5-letter English word keeps the EXACT same pronunciation even after you erase its last four letters?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "QUEUE",
            options = listOf("EIGHT", "QUEUE", "GHOST", "PSALM"),
            clue = "Remove U-E-U-E and say the remaining single letter aloud!",
            explanation = "QUEUE is pronounced like the single letter 'Q'—even with four silent vowels trailing behind!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_282",
            number = 844,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Shipwreck Wordplay",
            prompt = "A ferry capsizes in calm water and every SINGLE person aboard sinks, yet two passengers walk away dry. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "They were married (not single)!",
            options = listOf(
                "They wore lifejackets",
                "They swam to a buoy",
                "They were married (not single)!",
                "They jumped before impact"
            ),
            clue = "Think of 'single' as unmarried status!",
            explanation = "Every *single* (unmarried) person drowned, while the two married spouses survived!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_283",
            number = 845,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Constant Ordering",
            prompt = "Tap these math numbers & constants from SMALLEST to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "0.5 -> SQRT(2) -> e -> PI -> 10",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("mc4", "PI", sortRank = 4),
                InteractiveOption("mc2", "SQRT(2)", sortRank = 2),
                InteractiveOption("mc5", "10", sortRank = 5),
                InteractiveOption("mc1", "0.5", sortRank = 1),
                InteractiveOption("mc3", "e (~2.72)", sortRank = 3)
            ),
            clue = "Compare: 0.5 < 1.414 < 2.718 < 3.1416 < 10!",
            explanation = "0.5 < √2 (~1.41) < Euler's e (~2.72) < π (~3.14) < 10!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_284",
            number = 846,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Vintage Currency Trap",
            prompt = "Why are 1990 dollar bills worth noticeably more than 1989 dollar bills—even if every bill is brand new?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "1,990 bills is $1 more than 1,989 bills",
            options = listOf(
                "Different treasury ink",
                "Rare 1990 misprint",
                "1,990 bills is $1 more than 1,989 bills",
                "Inflation adjustment"
            ),
            clue = "Read '1990' as a QUANTITY of bills, not a calendar year!",
            explanation = "1,990 one-dollar bills equals $1,990, which beats 1,989 one-dollar bills by $1!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_285",
            number = 847,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Anagram Squad",
            prompt = "Three of these 6-letter words share the EXACT same six letters! Tap the ONE impostor!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "SIGNAL",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("an1", "LISTEN", isCorrectTarget = false),
                InteractiveOption("an2", "SILENT", isCorrectTarget = false),
                InteractiveOption("an3", "ENLIST", isCorrectTarget = false),
                InteractiveOption("an4", "SIGNAL", isCorrectTarget = true)
            ),
            clue = "Check for E, I, L, N, S, T in each card!",
            explanation = "LISTEN, SILENT, and ENLIST are all anagrams of {E,I,L,N,S,T}—SIGNAL has G and A!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_286",
            number = 848,
            chapter = ChapterId.MASTER_GENIUS,
            title = "The Silent Parrot",
            prompt = "A pet store promises a parrot will repeat every single word it hears. A buyer returns it a week later because it never said a word—yet the shopkeeper told the truth. Why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "The parrot is completely deaf",
            options = listOf(
                "The buyer only whispered",
                "The parrot is completely deaf",
                "It spoke another language",
                "It was asleep all day"
            ),
            clue = "Look closely at the guarantee: 'repeat every word IT HEARS.'",
            explanation = "Because the parrot is deaf, it never heard any words to repeat—so the guarantee wasn't broken!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_287",
            number = 849,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Leafy Spine",
            prompt = "I have a stiff spine and hundreds of crisp leaves, yet I am not a tree or an animal—and I open minds worldwide. What 4-letter object am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.EASY,
            answer = "BOOK",
            decoyLetters = "PAGELN",
            clue = "Pages are sometimes called leaves, bound along a spine!",
            explanation = "A BOOK has a binding spine and paper leaves waiting to be read!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_288",
            number = 850,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Vault Password Clue",
            prompt = "A spy leaves a coded keypad hint for the months: 'April = 5, May = 3, June = 4, July = 4.' What secret digit unlocks August?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "6",
            options = listOf("8", "6", "5", "7"),
            clue = "Count the letters in each month's spelling: A-P-R-I-L (5), M-A-Y (3)!",
            explanation = "Each number is simply the letter count of that month—A-U-G-U-S-T has 6 letters!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_289",
            number = 851,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Exponent Trap",
            prompt = "Tap the LARGEST mathematical value! Watch powers of zero and fractions!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "2^5",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("ex_0", "1000^0", fontSizeScale = 1.9f, isCorrectTarget = false),
                InteractiveOption("ex_d", "1 / 0.1", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("ex_2", "2^5", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("ex_5", "5^2", fontSizeScale = 1.2f, isCorrectTarget = false)
            ),
            clue = "Remember: ANY nonzero number to the 0 power equals 1!",
            explanation = "2^5 = 32 beats 5^2 (25), 1/0.1 (10), and giant 1000^0 (which equals just 1)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_290",
            number = 852,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Knockout Bracket",
            prompt = "In a single-elimination tennis tournament with 64 players, how many total matches must be played to crown the single champion?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "63 matches",
            options = listOf("64 matches", "63 matches", "32 matches", "127 matches"),
            clue = "Every single match eliminates exactly ONE player—how many must be eliminated?",
            explanation = "Out of 64 players, 63 must lose once to leave 1 champion—so 63 matches total (32+16+8+4+2+1)!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_291",
            number = 853,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Noon Museum Mystery",
            prompt = "A clever gentleman walks straight past four museum guards in broad daylight without any disguise, inspects the crown jewels, and exits untouched without alarms. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "He bought a ticket as a normal visitor",
            options = listOf(
                "He crawled through air vents",
                "He bought a ticket as a normal visitor",
                "The guards fell asleep",
                "It was a wax museum"
            ),
            clue = "Notice the prompt never said he stole anything!",
            explanation = "He didn't break in or steal anything—he simply bought an admission ticket during museum hours!",
            rewardCoins = 25,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_292",
            number = 854,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Spot the True Prime",
            prompt = "Three of these odd numbers are secretly divisible! Tap the ONLY true PRIME number!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.GENIUS,
            answer = "37",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("prm1", "21", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("prm2", "51", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("prm3", "37", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("prm4", "91", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "Check factors: 51 = 3 x 17, and 91 = 7 x 13!",
            explanation = "21 (3x7), 51 (3x17), and 91 (7x13) are all composite—only 37 is prime!",
            rewardCoins = 35,
            iqGain = 9
        ),
        RiddleLevel(
            id = "lvl_293",
            number = 855,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Boomerang Gravity",
            prompt = "You throw a regular tennis ball as hard as you can, and without hitting a wall, net, tree, or string, it pauses in midair and drops right back into your hand. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "You threw it straight up into the sky",
            options = listOf(
                "A strong tailwind blew it back",
                "You threw it straight up into the sky",
                "You stood on a treadmill",
                "It was magnetized"
            ),
            clue = "What force pulls objects back down if you aim upward?",
            explanation = "Throw a ball straight up and gravity pauses it at the peak before pulling it right back to you!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_294",
            number = 856,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Metric Prefix Scale",
            prompt = "Tap these metric prefixes in order from SMALLEST multiplier to LARGEST multiplier!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "MILLI -> CENTI -> KILO -> MEGA -> GIGA",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("mp4", "MEGA", sortRank = 4),
                InteractiveOption("mp2", "CENTI", sortRank = 2),
                InteractiveOption("mp5", "GIGA", sortRank = 5),
                InteractiveOption("mp1", "MILLI", sortRank = 1),
                InteractiveOption("mp3", "KILO", sortRank = 3)
            ),
            clue = "10^-3 (Milli) < 10^-2 (Centi) < 10^3 (Kilo) < 10^6 (Mega) < 10^9 (Giga)!",
            explanation = "Milli (thousandth) < Centi (hundredth) < Kilo (thousand) < Mega (million) < Giga (billion)!",
            rewardCoins = 30,
            iqGain = 8
        ),
        RiddleLevel(
            id = "lvl_295",
            number = 857,
            chapter = ChapterId.MASTER_GENIUS,
            title = "The Rigged Hat",
            prompt = "A prisoner must draw 1 of 2 slips from a hat: one says FREE, one says GUILTY—but a guard secretly wrote GUILTY on BOTH slips! How does the prisoner still win freedom?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.GENIUS,
            answer = "Swallow one slip so the remaining GUILTY proves she picked FREE!",
            options = listOf(
                "Demand a third judge inspect the hat",
                "Swallow one slip so the remaining GUILTY proves she picked FREE!",
                "Refuse to draw until dawn",
                "Draw both slips simultaneously"
            ),
            clue = "If the guard won't admit cheating, what MUST the judges assume the hidden slip said if the other slip says GUILTY?",
            explanation = "By swallowing one slip immediately, the judges check the remaining slip ('GUILTY')—and must conclude she ate 'FREE'!",
            rewardCoins = 40,
            iqGain = 10
        ),
        RiddleLevel(
            id = "lvl_296",
            number = 858,
            chapter = ChapterId.MASTER_GENIUS,
            title = "Mastery Finale",
            prompt = "I cannot be memorized from a single textbook, yet the instant scattered clues click together in your mind, I flash like lightning. What 7-letter spark am I?",
            type = PuzzleType.WORD_RIDDLE,
            difficulty = Difficulty.GENIUS,
            answer = "INSIGHT",
            decoyLetters = "BRAINL",
            clue = "The 'Aha!' moment behind every solved riddle.",
            explanation = "INSIGHT is that sudden clear understanding when puzzle pieces lock into place!",
            rewardCoins = 60,
            iqGain = 15
        )
    )
}
