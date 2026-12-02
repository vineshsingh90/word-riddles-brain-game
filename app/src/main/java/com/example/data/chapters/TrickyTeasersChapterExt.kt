package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA: TRICKY BRAIN TEASERS (241 - 260)
        // ==========================================
        RiddleLevel(
            id = "lvl_217",
            number = 241,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spotted Secret",
            prompt = "Which side of a spotted leopard naturally has the most spots?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The outside",
            options = listOf("The left side", "The right side", "The outside", "Around the tail"),
            clue = "Compare inside vs outside!",
            explanation = "A leopard's spots are all on its fur coat—the outside!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_218",
            number = 242,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Word Over Paint",
            prompt = "Tap the tile that spells PURPLE — ignore every ink color!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "PURPLE",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("ext_p1", "GREEN", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("ext_p2", "PURPLE", visualTintHex = 0xFFEF4444, isCorrectTarget = true),
                InteractiveOption("ext_p3", "ORANGE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("ext_p4", "BLUE", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "Read the letters P-U-R-P-L-E—even if painted bright red!",
            explanation = "'PURPLE' is written in red ink while GREEN and ORANGE wear purple ink!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_219",
            number = 243,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Five Shaves a Day",
            prompt = "A man shaves five times every single day, yet he still wears a thick, neatly trimmed beard. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "He is a barber",
            options = listOf("Magic razor", "He is a barber", "He shaves his arms", "Fast hair growth"),
            clue = "Who else's chin is he shaving?",
            explanation = "He is a barber—he shaves five customers a day while keeping his own beard!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_220",
            number = 244,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Metric Scale Sprint",
            prompt = "Tap these distances in order from SHORTEST to LONGEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "MILLIMETER -> CENTIMETER -> METER -> KILOMETER -> LIGHTYEAR",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("dst_4", "KILOMETER", sortRank = 4),
                InteractiveOption("dst_2", "CENTIMETER", sortRank = 2),
                InteractiveOption("dst_5", "LIGHTYEAR", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("dst_1", "MILLIMETER", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("dst_3", "METER", sortRank = 3)
            ),
            clue = "Milli = 1/1000m, Centi = 1/100m, Kilo = 1000m, Lightyear = trillions of km!",
            explanation = "Millimeter < Centimeter < Meter < Kilometer < Lightyear!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_221",
            number = 245,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Ark Headcount",
            prompt = "How many animals of each species did Moses lead onto the wooden Ark?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Zero — Noah built the Ark!",
            options = listOf("Two of each", "Seven pairs", "Zero — Noah built the Ark!", "Fourteen"),
            clue = "Check the captain's name in the question!",
            explanation = "Moses didn't bring any animals on the Ark—that was Noah!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_222",
            number = 246,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Night Flyer Impostor",
            prompt = "Three of these night flyers are birds with feathers. Tap the ONE mammal!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "BAT",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("nf1", "OWL", isCorrectTarget = false),
                InteractiveOption("nf2", "FALCON", isCorrectTarget = false),
                InteractiveOption("nf3", "BAT", isCorrectTarget = true),
                InteractiveOption("nf4", "SPARROW", isCorrectTarget = false)
            ),
            clue = "Which flyer uses echolocation and has fur instead of feathers?",
            explanation = "A bat is the only flying mammal—owls, falcons, and sparrows are birds!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_223",
            number = 247,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Pasture Appetite",
            prompt = "On average, why do white sheep eat so much more grass each year than black sheep?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "There are far more white sheep",
            options = listOf(
                "Black wool blocks sunlight",
                "White sheep run faster",
                "There are far more white sheep",
                "Black sheep prefer clover"
            ),
            clue = "Think about the total population across farms!",
            explanation = "White sheep eat more grass simply because there are way more white sheep in the world!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_224",
            number = 248,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Storm Among Baits",
            prompt = "DO NOT tap 'DOUBLE XP!' or 'CLAIM GIFT!' Tap the real weather word!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "THUNDER",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("bw1", "DOUBLE XP!", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("bw2", "CLAIM GIFT!", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("bw3", "THUNDER", isCorrectTarget = true),
                InteractiveOption("bw4", "FREE REWARD", isCorrectTarget = false)
            ),
            clue = "Ignore every game reward decoy and tap the stormy word!",
            explanation = "THUNDER is the only weather phenomenon—never click shiny fake reward banners!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_225",
            number = 249,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Sleepy Month",
            prompt = "In which month of the year do people around the world naturally get the least total hours of sleep?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "February — it has fewer days",
            options = listOf("July — bright mornings", "December — late parties", "February — it has fewer days", "January — cold nights"),
            clue = "Count the nights in every month!",
            explanation = "February has only 28 (or 29) nights—so people sleep fewer total hours that month!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_226",
            number = 250,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Duration Illusion",
            prompt = "Tap the LONGEST true length of time — don't be tricked by giant numbers!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "1 HOUR",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("tm1", "99 SEC", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("tm2", "15 MIN", fontSizeScale = 1.35f, isCorrectTarget = false),
                InteractiveOption("tm3", "1 HOUR", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("tm4", "55 SEC", fontSizeScale = 1.2f, isCorrectTarget = false)
            ),
            clue = "Compare units, not just the leading digits!",
            explanation = "1 HOUR equals 60 minutes (3,600 seconds)—far longer than 99 seconds or 15 minutes!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_227",
            number = 251,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "House Geography",
            prompt = "If a red house stands on the left corner and a yellow house stands on the right corner, where is the White House?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "In Washington, D.C.",
            options = listOf("Between them", "Across the street", "In Washington, D.C.", "Behind the garden"),
            clue = "Capital letters: 'White House' is a famous proper noun!",
            explanation = "The White House is in Washington, D.C.—not on your street corner!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_228",
            number = 252,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Continent Impostor",
            prompt = "Three of these are European countries. Tap the ONE entire continent!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "AFRICA",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("geo1", "ITALY", isCorrectTarget = false),
                InteractiveOption("geo2", "FRANCE", isCorrectTarget = false),
                InteractiveOption("geo3", "AFRICA", isCorrectTarget = true),
                InteractiveOption("geo4", "SPAIN", isCorrectTarget = false)
            ),
            clue = "Which card contains over 50 countries inside it?",
            explanation = "Africa is a continent, while Italy, France, and Spain are individual nations!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_229",
            number = 253,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Untouchable Elbow",
            prompt = "What part of your own body can you easily hold in your left hand, yet NEVER hold in your right hand?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Your right elbow",
            options = listOf("Your left ear", "Your right elbow", "Your nose", "Your left knee"),
            clue = "Try grabbing your own arm just below the shoulder!",
            explanation = "Your left hand grabs your right elbow effortlessly, but your right hand cannot grab its own elbow!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_230",
            number = 254,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Blue Paint Focus",
            prompt = "Tap the card whose INK COLOR is BLUE — don't get fooled by what the cards say!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "SILVER painted in Blue",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("bp1", "BLUE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("bp2", "GREEN", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("bp3", "SILVER", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("bp4", "RED", visualTintHex = 0xFFEF4444, isCorrectTarget = false)
            ),
            clue = "Look only at the color of the text—ignore 'BLUE'!",
            explanation = "'SILVER' is painted bright blue while 'BLUE' is painted green!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_231",
            number = 255,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Birthday Count",
            prompt = "Statistically, how many actual birthdays does an ordinary person who lives to age 80 have?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Just 1 — the day you were born",
            options = listOf("80 birthdays", "79 birthdays", "Just 1 — the day you were born", "20 birthdays"),
            clue = "What is the difference between a birthday and a birthday *anniversary*?",
            explanation = "You are only born once—so you have 1 true birth-day and celebrate 79 anniversaries of it!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_232",
            number = 256,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Solar System Tour",
            prompt = "Tap these planets in order from CLOSEST to the Sun to FARTHEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "MERCURY -> VENUS -> EARTH -> MARS -> NEPTUNE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("pl4", "MARS", sortRank = 4),
                InteractiveOption("pl2", "VENUS", sortRank = 2),
                InteractiveOption("pl5", "NEPTUNE", sortRank = 5),
                InteractiveOption("pl1", "MERCURY", sortRank = 1),
                InteractiveOption("pl3", "EARTH", sortRank = 3)
            ),
            clue = "Mercury orbits closest, Earth is 3rd, and Neptune is the icy outer giant!",
            explanation = "Mercury (1st) -> Venus (2nd) -> Earth (3rd) -> Mars (4th) -> Neptune (8th)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_233",
            number = 257,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Inside-Out Snack",
            prompt = "At a picnic you throw away the outside and cook the inside. Then you eat the outside and throw away the inside. What food is it?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Corn on the cob",
            options = listOf("Baked potato", "Corn on the cob", "Watermelon", "Hard-boiled egg"),
            clue = "First peel off the green husks, boil it, then nibble the yellow kernels off the core!",
            explanation = "You husk the outside leaves, cook the ear, eat the outer kernels, and toss the inner cob!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_234",
            number = 258,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Avoid the VIP Trap",
            prompt = "Ignore the fake upgrade buttons! Tap the ONLY real gemstone below!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "EMERALD",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("vip1", "UNLOCK ALL", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("vip2", "VIP PASS", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("vip3", "EMERALD", visualTintHex = 0xFF10B981, isCorrectTarget = true),
                InteractiveOption("vip4", "BUY COINS", isCorrectTarget = false)
            ),
            clue = "Look for a precious green jewel instead of menu labels.",
            explanation = "EMERALD is the real gemstone—all other cards are classic fake UI prompts!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_235",
            number = 259,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Wet Coat Paradox",
            prompt = "What kind of coat should ALWAYS be put on while it is still wet?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "A coat of paint",
            options = listOf("A wool trench coat", "A raincoat", "A coat of paint", "A fur parka"),
            clue = "Not something you wear—something you brush onto a wall!",
            explanation = "A coat of paint goes onto walls wet and dries smooth afterward!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_236",
            number = 260,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Unit Size Illusion",
            prompt = "Tap the LARGEST real-world distance! Don't let huge numbers in tiny units fool you!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "1 KM",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("ds_cm", "999 CM", fontSizeScale = 1.85f, isCorrectTarget = false),
                InteractiveOption("ds_m", "50 M", fontSizeScale = 1.4f, isCorrectTarget = false),
                InteractiveOption("ds_km", "1 KM", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("ds_mm", "800 MM", fontSizeScale = 1.2f, isCorrectTarget = false)
            ),
            clue = "Convert them all to meters: 999 cm is under 10 meters!",
            explanation = "1 KM = 1,000 meters—far bigger than 50 m, 999 cm (9.99 m), or 800 mm (0.8 m)!",
            rewardCoins = 30,
            iqGain = 7
        )
    )
}
