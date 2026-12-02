package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt3 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 3: TRICKY BRAIN TEASERS (281 - 300)
        // ==========================================
        RiddleLevel(
            id = "lvl_417",
            number = 281,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Black Sea Plunge",
            prompt = "If you toss a crisp white linen handkerchief straight into the middle of the Black Sea, what does it immediately become?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Wet",
            options = listOf("Black", "Dissolved", "Wet", "Frozen"),
            clue = "Don't let the sea's dramatic name paint the fabric!",
            explanation = "Regardless of the sea's name, dropping cloth into water simply makes it wet!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_418",
            number = 282,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Emerald Ink Check",
            prompt = "Tap the tile whose INK COLOR is GREEN — ignore what every card spells!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ORANGE painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t3_g1", "GREEN", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t3_g2", "BLUE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t3_g3", "ORANGE", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("t3_g4", "MINT", visualTintHex = 0xFF2563EB, isCorrectTarget = false)
            ),
            clue = "Look strictly at the paint color, NOT the word 'GREEN' or 'MINT'!",
            explanation = "'ORANGE' is written in bright emerald green ink!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_419",
            number = 283,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "The Two Barbers",
            prompt = "A tiny town has only two barbershops. Barber A has an awful, choppy haircut in a messy shop. Barber B has a neat haircut in a spotless shop. Why should you pick Barber A?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "They cut each other's hair — so Barber A gave that great cut!",
            options = listOf(
                "Barber A charges half price",
                "Barber B uses dull scissors",
                "They cut each other's hair — so Barber A gave that great cut!",
                "Messy floors mean faster service"
            ),
            clue = "With only two barbers in town, neither one cuts his own hair!",
            explanation = "Since barbers cut each other's hair, Barber A's awesome work is walking around on Barber B's head!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_420",
            number = 284,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Velocity Sprint",
            prompt = "Tap these real-world travelers in order from SLOWEST speed to FASTEST speed!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SNAIL -> BICYCLE -> CHEETAH -> SOUND -> LIGHT",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t3_v4", "SOUND", sortRank = 4),
                InteractiveOption("t3_v2", "BICYCLE", sortRank = 2),
                InteractiveOption("t3_v5", "LIGHT", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t3_v1", "SNAIL", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t3_v3", "CHEETAH", sortRank = 3)
            ),
            clue = "Remember lightning reaches your eyes long before thunder's sound reaches your ears!",
            explanation = "Snail < Bicycle < Cheetah (~110 km/h) < Sound (~1,235 km/h) < Light!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_421",
            number = 285,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ocean Alphabet",
            prompt = "Which single letter of the English alphabet holds the most salty water?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The letter 'C'",
            options = listOf("The letter 'W'", "The letter 'C'", "The letter 'O'", "The letter 'U'"),
            clue = "Say each letter's name out loud!",
            explanation = "The letter 'C' sounds just like the vast blue 'sea'!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_422",
            number = 286,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Swimmer Impostor",
            prompt = "Three of these animals are warm-blooded mammals. Tap the ONE cold-blooded reptile!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "CROCODILE",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t3_sw1", "DOLPHIN", isCorrectTarget = false),
                InteractiveOption("t3_sw2", "WHALE", isCorrectTarget = false),
                InteractiveOption("t3_sw3", "CROCODILE", isCorrectTarget = true),
                InteractiveOption("t3_sw4", "SEAL", isCorrectTarget = false)
            ),
            clue = "Which scaly swimmer lays leathery eggs on riverbanks?",
            explanation = "Crocodiles are reptiles—dolphins, whales, and seals are all mammals!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_423",
            number = 287,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Center of Paris",
            prompt = "What famous landmark sits directly in the exact center of PARIS?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "The letter 'R'",
            options = listOf("The Eiffel Tower", "The Louvre", "The letter 'R'", "The Seine River"),
            clue = "Look closely at the five capitalized letters P-A-R-I-S!",
            explanation = "PA[R]IS — the middle letter of the word PARIS is 'R'!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_424",
            number = 288,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ignore the Bait Banner",
            prompt = "DO NOT tap 'FREE COINS' or 'SKIP LEVEL'! Tap the real desert animal below!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "CAMEL",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t3_bn1", "FREE COINS", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t3_bn2", "SKIP LEVEL", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t3_bn3", "CAMEL", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("t3_bn4", "MEGA BONUS", visualTintHex = 0xFFEF4444, isCorrectTarget = false)
            ),
            clue = "Look for a real hump-backed desert traveler instead of reward buttons!",
            explanation = "CAMEL is the genuine animal while the rest are sneaky reward decoys!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_425",
            number = 289,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Laundry Line Math",
            prompt = "One cotton shirt takes 4 hours to dry completely on a sunny clothesline. How long will 4 identical shirts take to dry side by side?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "4 hours",
            options = listOf("16 hours", "8 hours", "4 hours", "1 hour"),
            clue = "Sunlight shines on all 4 shirts at the exact same time!",
            explanation = "All 4 shirts dry in parallel under the same sun—so still 4 hours!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_426",
            number = 290,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Weight Unit Illusion",
            prompt = "Tap the HEAVIEST real-world mass! Beware giant numbers in tiny units!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "2 KG",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t3_wt1", "500,000 MG", fontSizeScale = 1.9f, isCorrectTarget = false),
                InteractiveOption("t3_wt2", "1,200 G", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("t3_wt3", "2 KG", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t3_wt4", "950 G", fontSizeScale = 1.25f, isCorrectTarget = false)
            ),
            clue = "1 KG = 1,000 G = 1,000,000 MG!",
            explanation = "2 KG (2,000 g) outweighs 1,200 g, 950 g, and 500,000 mg (just 500 g)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_427",
            number = 291,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Painter Crew Shortcut",
            prompt = "If 4 house painters take 4 hours to paint 4 identical walls, how long does it take 1 painter to paint 1 wall?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "4 hours",
            options = listOf("1 hour", "4 hours", "16 hours", "2 hours"),
            clue = "Each painter is already handling 1 wall on their own!",
            explanation = "4 painters -> 4 walls in 4 hours means 1 painter finishes 1 wall in 4 hours!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_428",
            number = 292,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Read the Word CYAN",
            prompt = "Tap the card that SPELLS the word CYAN — ignore every flashy color!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "CYAN",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t3_cy1", "TEAL", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t3_cy2", "CYAN", visualTintHex = 0xFFEF4444, isCorrectTarget = true),
                InteractiveOption("t3_cy3", "AQUA", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t3_cy4", "BLUE", visualTintHex = 0xFFF59E0B, isCorrectTarget = false)
            ),
            clue = "Find the exact spelling C-Y-A-N even though it wears red paint!",
            explanation = "CYAN is spelled cleanly in red ink while blue ink hides on TEAL!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_429",
            number = 293,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "One-Cup Refill",
            prompt = "How many times can you pour a full cup of cold milk into a completely empty 1-cup mug?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Only once — after that it isn't empty!",
            options = listOf(
                "As many times as you like",
                "Only once — after that it isn't empty!",
                "Zero times",
                "Twice if chilled"
            ),
            clue = "Once milk fills the mug, can you pour into an 'empty' mug again?",
            explanation = "After the first pour, the mug holds milk—it's no longer empty!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_430",
            number = 294,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Writing Hierarchy",
            prompt = "Tap these writing building blocks in order from SMALLEST unit to LARGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "LETTER -> WORD -> SENTENCE -> PARAGRAPH -> CHAPTER",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t3_wr4", "PARAGRAPH", sortRank = 4),
                InteractiveOption("t3_wr2", "WORD", sortRank = 2),
                InteractiveOption("t3_wr5", "CHAPTER", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t3_wr1", "LETTER", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t3_wr3", "SENTENCE", sortRank = 3)
            ),
            clue = "Letters make words, words make sentences, all the way up to chapters!",
            explanation = "Letter < Word < Sentence < Paragraph < Chapter!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_431",
            number = 295,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Flamingo Balance Secret",
            prompt = "Why do tall pink flamingos famously stand balancing on just ONE leg in shallow lakes?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Because if they lifted BOTH legs, they'd fall right into the water!",
            options = listOf(
                "To steer away from wind",
                "Because if they lifted BOTH legs, they'd fall right into the water!",
                "To count fish bubbles",
                "One leg is always shorter"
            ),
            clue = "Think of gravity when zero feet touch the lakebed!",
            explanation = "Lifting one leg saves heat—lifting BOTH would be a splashdown!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_432",
            number = 296,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Sink or Float",
            prompt = "Three of these naturally float on fresh water. Tap the ONE heavy item that sinks straight to the bottom!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "IRON ANCHOR",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t3_fl1", "CORK", isCorrectTarget = false),
                InteractiveOption("t3_fl2", "ICE CUBE", isCorrectTarget = false),
                InteractiveOption("t3_fl3", "IRON ANCHOR", isCorrectTarget = true),
                InteractiveOption("t3_fl4", "PINE LOG", isCorrectTarget = false)
            ),
            clue = "Which item is specifically built to hold ships down on the seafloor?",
            explanation = "Cork, ice cubes, and pine logs float—only a solid iron anchor sinks!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_433",
            number = 297,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "All-South Cabin",
            prompt = "An explorer builds a square cabin where ALL four walls face straight SOUTH. A curious bear walks right past the window. What color is the bear?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "White — the cabin is at the North Pole!",
            options = listOf(
                "Brown grizzly",
                "Black bear",
                "White — the cabin is at the North Pole!",
                "Spotted panda"
            ),
            clue = "Where is the ONLY spot on Earth where every direction points South?",
            explanation = "At the North Pole every direction is South—so the bear must be a white polar bear!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_434",
            number = 298,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Highway Velocity Trap",
            prompt = "Tap the FASTEST true speed! Watch out for huge numbers with tiny units!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "120 KM/H",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t3_sp1", "5,000 CM/MIN", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("t3_sp2", "10 M/S", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("t3_sp3", "120 KM/H", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t3_sp4", "500 M/MIN", fontSizeScale = 1.3f, isCorrectTarget = false)
            ),
            clue = "Convert to km/h: 10 m/s = 36 km/h, and 500 m/min = 30 km/h!",
            explanation = "120 KM/H easily outpaces 10 m/s (36 km/h), 500 m/min (30 km/h), and 5,000 cm/min (3 km/h)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_435",
            number = 299,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two Plus Ten Mystery",
            prompt = "Without using broken math, in what everyday situation is 10 + 4 completely equal to 2?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "On a 12-hour wall clock (10:00 + 4 hours = 2:00)",
            options = listOf(
                "When subtracting tax",
                "On a 12-hour wall clock (10:00 + 4 hours = 2:00)",
                "On an upside-down ruler",
                "Never in real life"
            ),
            clue = "Count 4 hours past 10 o'clock in the morning!",
            explanation = "Ten o'clock plus 4 hours lands squarely at 2 o'clock on any 12-hour clock!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_436",
            number = 300,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spotlight the Continent",
            prompt = "Ignore the fake warning cards! Tap the ONLY real Earth continent below!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "ANTARCTICA",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t3_cn1", "GAME OVER", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t3_cn2", "SYSTEM BUG", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t3_cn3", "ANTARCTICA", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("t3_cn4", "REBOOT NOW", isCorrectTarget = false)
            ),
            clue = "Tap the icy southern landmass instead of fake alert banners!",
            explanation = "ANTARCTICA is Earth's southernmost continent—all others are playful UI decoys!",
            rewardCoins = 30,
            iqGain = 7
        )
    )
}
