package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt4 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 4: TRICKY BRAIN TEASERS (301 - 325)
        // ==========================================
        RiddleLevel(
            id = "lvl_551",
            number = 301,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Red Paint Alert",
            prompt = "Don't trust the spelled color words! Tap the tile painted in RED ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "BLUE painted in Red",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t4_r1", "RED", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t4_r2", "CRIMSON", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t4_r3", "BLUE", visualTintHex = 0xFFEF4444, isCorrectTarget = true),
                InteractiveOption("t4_r4", "GOLD", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false)
            ),
            clue = "Look strictly at the brush color, not the word RED or CRIMSON!",
            explanation = "'BLUE' is printed in bright red ink while 'RED' wears blue!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_552",
            number = 302,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Peacock's Nest",
            prompt = "A colorful peacock wanders onto a neighbor's porch and lays a bright blue egg on the doormat. Who legally owns the egg?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Neither — peacocks are male and don't lay eggs!",
            options = listOf(
                "The neighbor whose porch it landed on",
                "The peacock's owner",
                "Neither — peacocks are male and don't lay eggs!",
                "They must split it in half"
            ),
            clue = "Think carefully about peacocks versus peahens!",
            explanation = "Peacocks are male peafowl—only peahens lay eggs!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_553",
            number = 303,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Fruit Spy Among Veggies",
            prompt = "Botanically speaking, three of these grow as roots or leaves—tap the ONE that is actually a seeded FRUIT!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "TOMATO",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t4_veg1", "CARROT", isCorrectTarget = false),
                InteractiveOption("t4_veg2", "SPINACH", isCorrectTarget = false),
                InteractiveOption("t4_veg3", "TOMATO", isCorrectTarget = true),
                InteractiveOption("t4_veg4", "RADISH", isCorrectTarget = false)
            ),
            clue = "Which one blooms from a flower and holds seeds inside?",
            explanation = "A TOMATO develops from a plant's flower with seeds inside, making it a botanical fruit!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_554",
            number = 304,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Zero-Leak Rain Hat",
            prompt = "A man strolls for twenty minutes through a heavy tropical downpour without an umbrella or hood—yet not a single hair on his head gets wet. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "He was completely bald",
            options = listOf(
                "He ran between raindrops",
                "He was completely bald",
                "Rain bounced off his glasses",
                "He held a newspaper over his shoes"
            ),
            clue = "Check the exact wording: 'not a single hair on his head'!",
            explanation = "He had zero hairs on his head to get wet because he was bald!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_555",
            number = 305,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Planet Scale Sprint",
            prompt = "Tap these cosmic neighbors in order from SMALLEST diameter to LARGEST diameter!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "MOON -> MARS -> EARTH -> SATURN -> JUPITER",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t4_sp4", "SATURN", sortRank = 4),
                InteractiveOption("t4_sp2", "MARS", sortRank = 2),
                InteractiveOption("t4_sp5", "JUPITER", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t4_sp1", "MOON", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t4_sp3", "EARTH", sortRank = 3)
            ),
            clue = "Earth's Moon is smaller than Mars, and Jupiter tops every planet in our solar system!",
            explanation = "Moon < Mars < Earth < Saturn < Jupiter!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_556",
            number = 306,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Heavy Match Question",
            prompt = "Which weighs more on an accurate digital kitchen scale: one full pound of fluffy duck feathers or one full pound of solid iron bolts?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "They weigh the exact same — one pound",
            options = listOf(
                "Solid iron bolts",
                "Fluffy duck feathers",
                "They weigh the exact same — one pound",
                "Whichever fills a larger box"
            ),
            clue = "Ignore density and volume—read the exact weights stated!",
            explanation = "One pound equals one pound regardless of whether it's feathers or iron!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_557",
            number = 307,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Huge-Font Trap Check",
            prompt = "Don't get fooled by giant font size! Tap the tile worth the GREATEST total mass!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "2 KILOGRAMS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t4_mv1", "900 GRAMS", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t4_mv2", "1.5 KG", fontSizeScale = 1.15f, isCorrectTarget = false),
                InteractiveOption("t4_mv3", "2 KILOGRAMS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t4_mv4", "500,000 MG", fontSizeScale = 1.3f, isCorrectTarget = false)
            ),
            clue = "Convert every label into grams: 1 kilogram = 1,000 grams!",
            explanation = "2 KILOGRAMS = 2,000 g, beating 1,500 g, 900 g, and 500 g!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_558",
            number = 308,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Glass Window Spill",
            prompt = "If a careless mover accidentally drops a hard bowling ball onto a brand-new glass coffee table from five feet up, what breaks first?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "The fall's silence — then the glass table!",
            options = listOf(
                "The bowling ball's core",
                "The floor tile underneath",
                "The fall's silence — then the glass table!",
                "Gravity's grip"
            ),
            clue = "No, really—check the practical outcome on glass vs. dense bowling resin!",
            explanation = "In a classic trick twist, the glass table shatters under the heavy ball (and the silence breaks first)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_559",
            number = 309,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Sharp Eyed Word Spot",
            prompt = "Look closely at the word buttons below and tap the real word 'PEAK' — watch out for look-alikes!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "PEAK",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t4_hw1", "PEKA", isCorrectTarget = false),
                InteractiveOption("t4_hw2", "P3AK", isCorrectTarget = false),
                InteractiveOption("t4_hw3", "PEAK", isCorrectTarget = true),
                InteractiveOption("t4_hw4", "DEAK", isCorrectTarget = false)
            ),
            clue = "Spot P-E-A-K cleanly without a '3' or 'D'!",
            explanation = "P-E-A-K is the exact spelling among the look-alike decoys PEKA, P3AK, and DEAK!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_560",
            number = 310,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Overtaken Runner",
            prompt = "In a frantic marathon sprint, you surge past the runner currently in LAST place. Wait—what place are you in now?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "Impossible — you can't overtake the person in last place!",
            options = listOf(
                "Second-to-last place",
                "Last place",
                "First place if you lapped them",
                "Impossible — you can't overtake the person in last place!"
            ),
            clue = "If you were behind the last-place runner, who would actually be last?",
            explanation = "Nobody can be behind the person in last place in a normal race position—so you can't pass them!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_561",
            number = 311,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Bus Driver's Eyes",
            prompt = "Imagine YOU are driving a yellow city bus with 18 passengers aboard. At Stop 1, 6 hop off and 4 board. At Stop 2, 3 hop off and 7 board. Quick—what color are the bus driver's eyes?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Your own eye color — YOU are driving the bus!",
            options = listOf(
                "Bright hazel",
                "16 passengers",
                "Your own eye color — YOU are driving the bus!",
                "Impossible to know without stopping"
            ),
            clue = "Re-read the very first three words of the story!",
            explanation = "Ignore the passenger math—the prompt says 'YOU are driving' the bus, so the driver has YOUR eyes!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_562",
            number = 312,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Amber Ink Trap",
            prompt = "Ignore every word's meaning—tap the tile painted in AMBER GOLD ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "VIOLET painted in Gold",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t4_am1", "GOLD", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t4_am2", "AMBER", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t4_am3", "YELLOW", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t4_am4", "VIOLET", visualTintHex = 0xFFF59E0B, isCorrectTarget = true)
            ),
            clue = "Don't tap GOLD, AMBER, or YELLOW—check which label actually looks warm amber-gold!",
            explanation = "'VIOLET' is tinted in amber gold while GOLD, AMBER, and YELLOW wear blue, red, and green!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_563",
            number = 313,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Silent Library Dinner",
            prompt = "A hungry traveler tries eating soup in zero gravity on a space station with a fork, spoon, chopstick, or straw. Wait—what makes soup tricky without gravity?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Liquid floats off an open spoon — a straw pouch works best!",
            options = listOf(
                "Spoons bend in orbit",
                "Liquid floats off an open spoon — a straw pouch works best!",
                "Soup freezes immediately inside cabins",
                "Forks sink into broth"
            ),
            clue = "Without gravity pulling liquid downward into a bowl, open spoons spill into floating blobs!",
            explanation = "Astronauts sip soups from sealed pouches with straws so liquid doesn't drift around the cabin!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_564",
            number = 314,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Breakfast Impostor",
            prompt = "Three of these are true berries by botany—even the big striped one! Tap the ONE food that is NOT a true berry!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "STRAWBERRY",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t4_br1", "BANANA", isCorrectTarget = false),
                InteractiveOption("t4_br2", "WATERMELON", isCorrectTarget = false),
                InteractiveOption("t4_br3", "STRAWBERRY", isCorrectTarget = true),
                InteractiveOption("t4_br4", "BLUEBERRY", isCorrectTarget = false)
            ),
            clue = "One of these wears its seeds on the OUTSIDE instead of inside a single ovary!",
            explanation = "Botanically, bananas, watermelons, and blueberries are true berries, while a STRAWBERRY is an aggregate accessory fruit!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_565",
            number = 315,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Calendar Order Dash",
            prompt = "Tap these calendar spans in order from SHORTEST duration to LONGEST duration!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "WEEK -> FORTNIGHT -> MONTH -> YEAR -> DECADE",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t4_tm4", "YEAR", sortRank = 4),
                InteractiveOption("t4_tm2", "FORTNIGHT", sortRank = 2),
                InteractiveOption("t4_tm5", "DECADE", fontSizeScale = 0.85f, sortRank = 5),
                InteractiveOption("t4_tm1", "WEEK", fontSizeScale = 1.3f, sortRank = 1),
                InteractiveOption("t4_tm3", "MONTH", sortRank = 3)
            ),
            clue = "A fortnight equals 14 nights (2 weeks)!",
            explanation = "Week (7d) < Fortnight (14d) < Month (~30d) < Year (365d) < Decade (10y)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_566",
            number = 316,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Dry Drop in Ocean",
            prompt = "A rescue swimmer dives ten meters straight down into the Pacific Ocean without any wetsuit. How could his wristwatch stay dry?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "He left the watch safely on the boat deck!",
            options = listOf(
                "He held his wrist above his ears",
                "He swam fast enough to dodge water",
                "He left the watch safely on the boat deck!",
                "Saltwater doesn't wet metal"
            ),
            clue = "Did anyone say he was WEARING the watch when he dove in?",
            explanation = "He simply took off his wristwatch before diving into the ocean!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_567",
            number = 317,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two Fathers, Two Sons",
            prompt = "Two fathers and two sons sit down together at a diner counter and each orders one cheeseburger. Yet the waiter rings up only 3 cheeseburgers. How?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "There are only 3 people: grandfather, father, and son",
            options = listOf(
                "One person ordered fries instead",
                "There are only 3 people: grandfather, father, and son",
                "Two people shared one burger",
                "The waiter miscounted the plates"
            ),
            clue = "The middle generation is BOTH a son and a father at the same time!",
            explanation = "Grandfather (father), Dad (father & son), and Boy (son) make two fathers and two sons out of 3 people!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_568",
            number = 318,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Longest Shadow Hour",
            prompt = "On a clear sunny afternoon outdoors, at which moment is your shadow shortest on flat pavement?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Solar noon when the sun is highest overhead",
            options = listOf(
                "Right at sunrise",
                "Solar noon when the sun is highest overhead",
                "Just before sunset",
                "Shadows stay the same length all day"
            ),
            clue = "Think of a spotlight shining straight down from above vs. sideways!",
            explanation = "When the sun reaches its highest point at solar noon, light shines almost straight down, shrinking your shadow!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_569",
            number = 319,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Alphabetical Word Spot",
            prompt = "Look carefully! Tap the ONE tile that spells 'TRAP' cleanly forwards with no typos!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "TRAP",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t4_tr1", "PART", isCorrectTarget = false),
                InteractiveOption("t4_tr2", "TARP", isCorrectTarget = false),
                InteractiveOption("t4_tr3", "PRAT", isCorrectTarget = false),
                InteractiveOption("t4_tr4", "TRAP", isCorrectTarget = true)
            ),
            clue = "Same four letters T-R-A-P in exact order!",
            explanation = "Only TRAP matches T-R-A-P in order—PART, TARP, and PRAT are scrambled!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_570",
            number = 320,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Wrong Way One-Way",
            prompt = "A taxi driver cruises smoothly the wrong way down a narrow one-way street right past two traffic police officers—and neither stops him. Why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "He was walking on the sidewalk, not driving his cab!",
            options = listOf(
                "Taxis have one-way exemptions",
                "He was walking on the sidewalk, not driving his cab!",
                "Both officers were off duty",
                "He drove in reverse gear"
            ),
            clue = "Being a 'taxi driver' is his job—was he inside a car?",
            explanation = "One-way traffic laws apply to vehicles; walking on foot down the sidewalk is completely legal!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_571",
            number = 321,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Largest Distance Trap",
            prompt = "Don't get fooled by tiny or huge text! Tap the tile showing the LONGEST real distance!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "1.5 KILOMETERS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t4_ds1", "900 METERS", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t4_ds2", "50,000 CM", fontSizeScale = 1.2f, isCorrectTarget = false),
                InteractiveOption("t4_ds3", "1.5 KILOMETERS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t4_ds4", "1,200 METERS", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "Convert every value to meters: 1 km = 1,000 m and 100 cm = 1 m!",
            explanation = "1.5 KILOMETERS = 1,500 meters, topping 1,200 m, 900 m, and 500 m (50,000 cm)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_572",
            number = 322,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Midnight Cabin Match",
            prompt = "You enter a freezing pitch-black mountain cabin with a single wooden match in your hand. On the table sit an oil lamp, a candle, and a wood stove. Which do you light FIRST?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "The match!",
            options = listOf(
                "The wood stove for heat",
                "The bright oil lamp",
                "The wax candle",
                "The match!"
            ),
            clue = "Nothing else can catch fire until something in your hand is burning!",
            explanation = "Before lighting the lamp, candle, or stove, you have to strike the match first!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_573",
            number = 323,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Flightless Bird Spot",
            prompt = "Three of these feathered creatures soar across skies. Tap the ONE bird built to sprint across land instead of flying!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "OSTRICH",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t4_bd1", "FALCON", isCorrectTarget = false),
                InteractiveOption("t4_bd2", "ALBATROSS", isCorrectTarget = false),
                InteractiveOption("t4_bd3", "OSTRICH", isCorrectTarget = true),
                InteractiveOption("t4_bd4", "HUMMINGBIRD", isCorrectTarget = false)
            ),
            clue = "World's tallest, fastest two-legged running bird!",
            explanation = "OSTRICHES cannot fly, whereas falcons, albatrosses, and hummingbirds all take flight!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_574",
            number = 324,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Rooster on the Ridge",
            prompt = "A noisy rooster perches right on the peak of a steep barn roof facing west—slopes tilt north and south equally. Which side does its egg roll down?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Neither side — roosters don't lay eggs!",
            options = listOf(
                "North slope because of sunlight",
                "South slope due to gravity",
                "Neither side — roosters don't lay eggs!",
                "Straight down the east gable"
            ),
            clue = "Hens lay breakfast eggs; what is a rooster?",
            explanation = "Roosters are male chickens and never lay eggs on any roof!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_575",
            number = 325,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Blue Paint Reflex",
            prompt = "Stay sharp! Tap ONLY the tile painted in BLUE ink — ignore what every word says!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "GREEN painted in Blue",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t4_bl1", "BLUE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t4_bl2", "NAVY", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t4_bl3", "GREEN", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("t4_bl4", "CYAN", visualTintHex = 0xFF10B981, isCorrectTarget = false)
            ),
            clue = "Look at the color of the text itself—GREEN is drawn in blue!",
            explanation = "'GREEN' wears blue paint while BLUE, NAVY, and CYAN wear red, amber, and emerald!",
            rewardCoins = 25,
            iqGain = 6
        )
    )
}
