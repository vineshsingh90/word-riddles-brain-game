package com.example.data.chapters

import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel

object TrickyTeasersChapterExt7 {
    val levels: List<RiddleLevel> = listOf(
        // ==========================================
        // CHAPTER 2 EXTRA 7: TRICKY BRAIN TEASERS (376 - 400)
        // ==========================================
        RiddleLevel(
            id = "lvl_826",
            number = 376,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Silent Newspaper Headline",
            prompt = "A man reads in the morning newspaper that a ship just sank with 200 souls aboard—and NOT A SINGLE person survived. Wait: if zero single people died, how could everyone survive? No, read again: 'Not a single person died' — why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Everyone aboard was MARRIED!",
            options = listOf(
                "They wore inflatable vests",
                "Everyone aboard was MARRIED!",
                "It was a model toy boat",
                "A helicopter rescued the crew"
            ),
            clue = "Play on the double meaning of the word 'SINGLE'!",
            explanation = "'Not a SINGLE person' meant zero unmarried people—every passenger was happily married!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_827",
            number = 377,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Amber Gold Ink Spot",
            prompt = "Watch the ink tint, NOT the word! Tap the tile drawn in AMBER GOLD ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "FOREST painted in Gold",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t7_am1", "GOLD", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t7_am2", "AMBER", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t7_am3", "HONEY", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t7_am4", "FOREST", visualTintHex = 0xFFF59E0B, isCorrectTarget = true)
            ),
            clue = "GOLD, AMBER, and HONEY wear green, purple, and blue—inspect FOREST!",
            explanation = "'FOREST' is painted in warm amber gold while every golden word uses decoy ink!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_828",
            number = 378,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Spot the Exact Word II",
            prompt = "Tap the ONE clean spelling of 'THINK' without falling for look-alike traps!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "THINK",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t7_tk1", "TH1NK", isCorrectTarget = false),
                InteractiveOption("t7_tk2", "THNIK", isCorrectTarget = false),
                InteractiveOption("t7_tk3", "THINK", isCorrectTarget = true),
                InteractiveOption("t7_tk4", "TINKH", isCorrectTarget = false)
            ),
            clue = "No digit '1' and no swapped N-I!",
            explanation = "T-H-I-N-K is the exact match among TH1NK, THNIK, and TINKH!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_829",
            number = 379,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Midnight Rain Forecast",
            prompt = "At 12:00 midnight on a rainy Monday, a weather forecaster guarantees: 'In exactly 96 hours we will see warm, bright, direct sunshine!' Why should you doubt that promise?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "96 hours = 4 whole days, so it will be midnight again!",
            options = listOf(
                "Rain clouds last at least 5 days",
                "96 hours = 4 whole days, so it will be midnight again!",
                "Tuesdays are always cloudy",
                "Moonlight blocks sunshine"
            ),
            clue = "Divide 96 hours by 24 hours per day!",
            explanation = "96 hours is 4 x 24 hours—landing squarely at midnight on Friday night, when the sun is on the far side of Earth!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_830",
            number = 380,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Musical Dynamic Order",
            prompt = "Tap these classic music volume marks from QUIETEST whisper to LOUDEST blast!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "PIANISSIMO -> PIANO -> MEZZO FORTE -> FORTISSIMO",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t7_dy3", "MEZZO FORTE", sortRank = 3),
                InteractiveOption("t7_dy1", "PIANISSIMO", fontSizeScale = 0.85f, sortRank = 1),
                InteractiveOption("t7_dy4", "FORTISSIMO", fontSizeScale = 1.3f, sortRank = 4),
                InteractiveOption("t7_dy2", "PIANO", sortRank = 2)
            ),
            clue = "Piano = soft (pp = very soft!), Forte = loud (ff = very loud!)!",
            explanation = "Pianissimo (pp) < Piano (p) < Mezzo Forte (mf) < Fortissimo (ff)!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_831",
            number = 381,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Peanut Botanical Surprise",
            prompt = "Three of these crunchy snacks grow on trees as true culinary nuts or seeds. Tap the ONE that actually grows underground as a podded LEGUME (like peas)!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "PEANUT",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t7_nt1", "WALNUT", isCorrectTarget = false),
                InteractiveOption("t7_nt2", "HAZELNUT", isCorrectTarget = false),
                InteractiveOption("t7_nt3", "PEANUT", isCorrectTarget = true),
                InteractiveOption("t7_nt4", "PECAN", isCorrectTarget = false)
            ),
            clue = "Despite its name, it's closer to chickpeas and beans than walnuts!",
            explanation = "PEANUTS are underground legumes—while walnuts, hazelnuts, and pecans grow on trees!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_832",
            number = 382,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Upside-Down Polar Bear",
            prompt = "Why do wild polar bears in the Arctic NEVER eat wild penguins?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "They live at opposite poles — Arctic vs. Antarctic!",
            options = listOf(
                "Penguins swim faster than bears",
                "They live at opposite poles — Arctic vs. Antarctic!",
                "Bear fur is too bright on snow",
                "Penguins taste too salty"
            ),
            clue = "Check a world globe for North Pole vs. South Pole!",
            explanation = "Polar bears roam the northern Arctic while wild penguins live down in the Southern Hemisphere!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_833",
            number = 383,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Currency Value Trap",
            prompt = "Ignore giant font size! Tap the stack holding the MOST US cents!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "3 QUARTERS",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t7_cs1", "12 NICKELS", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t7_cs2", "7 DIMES", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("t7_cs3", "3 QUARTERS", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t7_cs4", "65 PENNIES", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "Convert to cents: 3 x 25 = 75¢!",
            explanation = "3 QUARTERS (75¢) beats 7 dimes (70¢), 65 pennies (65¢), and 12 nickels (60¢)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_834",
            number = 384,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Two-Word Elevator Stop",
            prompt = "A man lives on the 18th floor of an apartment tower. Every rainy morning he rides the elevator down to Lobby 1; returning on rainy days he rides straight to 18, but on sunny days he exits at Floor 10 and walks the rest! Why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "He is short and only reaches the 18th-floor button when carrying an umbrella!",
            options = listOf(
                "Sunny days require exercise",
                "He is short and only reaches the 18th-floor button when carrying an umbrella!",
                "Floor 10 smells like fresh coffee",
                "Sunlight jams the upper cables"
            ),
            clue = "What extra long stick do people carry ONLY on rainy days?",
            explanation = "He can reach up to button 10 with his fingers, and only reaches button 18 by poking it with his umbrella!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_835",
            number = 385,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Blue Ink Discipline II",
            prompt = "Ignore every word spelled out—tap the tile painted in BLUE ink!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "CRIMSON painted in Blue",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t7_bl1", "BLUE", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t7_bl2", "COBALT", visualTintHex = 0xFFF59E0B, isCorrectTarget = false),
                InteractiveOption("t7_bl3", "CRIMSON", visualTintHex = 0xFF2563EB, isCorrectTarget = true),
                InteractiveOption("t7_bl4", "AZURE", visualTintHex = 0xFFEF4444, isCorrectTarget = false)
            ),
            clue = "BLUE, COBALT, and AZURE wear green, amber, and red—check CRIMSON!",
            explanation = "'CRIMSON' is drawn in bright cobalt blue while all blue-named tiles wear decoy colors!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_836",
            number = 386,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Four-Wheel Spare Trip",
            prompt = "A delivery van drives smoothly 20,000 kilometers across country roads using 5 identical tires (4 rolling + 1 spare rotated evenly so every tire shares equal wear). How many km did EACH tire roll?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "16,000 km per tire",
            options = listOf("20,000 km per tire", "16,000 km per tire", "15,000 km per tire", "4,000 km per tire"),
            clue = "Total tire-kilometers needed = 4 wheels x 20,000 km = 80,000 tire-km, split evenly across 5 tires!",
            explanation = "80,000 total tire-kilometers ÷ 5 rotating tires = 16,000 km worn by each tire!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_837",
            number = 387,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Speed Unit Ladder",
            prompt = "Tap these internet bandwidth speeds from SLOWEST trickle to FASTEST lightning!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "100 KB/S -> 10 MB/S -> 1 GB/S -> 10 GB/S",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t7_bw3", "1 GB/S", sortRank = 3),
                InteractiveOption("t7_bw1", "100 KB/S", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("t7_bw4", "10 GB/S", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("t7_bw2", "10 MB/S", sortRank = 2)
            ),
            clue = "KB/s < MB/s < GB/s!",
            explanation = "100 KB/s < 10 MB/s < 1 GB/s < 10 GB/s!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_838",
            number = 388,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Missing Letter Keyboard",
            prompt = "Look down at the top letter row of a standard QWERTY computer keyboard—wait, which ONE of these words CAN be typed using ONLY the top row of letters?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.TRICKY,
            answer = "TYPEWRITER",
            options = listOf("KEYBOARD", "TYPEWRITER", "LAPTOP", "PRINTER"),
            clue = "Top row keys are Q-W-E-R-T-Y-U-I-O-P!",
            explanation = "Every single letter of T-Y-P-E-W-R-I-T-E-R sits right on the top QWERTYUIOP row!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_839",
            number = 389,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Continent Impostor",
            prompt = "Three of these are countries located inside Europe. Tap the ONE country that sits in SOUTH AMERICA!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "URUGUAY",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t7_cn1", "PORTUGAL", isCorrectTarget = false),
                InteractiveOption("t7_cn2", "AUSTRIA", isCorrectTarget = false),
                InteractiveOption("t7_cn3", "URUGUAY", isCorrectTarget = true),
                InteractiveOption("t7_cn4", "BELGIUM", isCorrectTarget = false)
            ),
            clue = "Bordered by Brazil and Argentina on the Atlantic coast!",
            explanation = "URUGUAY sits in South America, whereas Portugal, Austria, and Belgium are European nations!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_840",
            number = 390,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Double-Page Mirror",
            prompt = "A curious reader opens a printed book flat on a desk and notices the left page number plus right page number equals 125. Which two page numbers is she staring at?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "Pages 62 and 63",
            options = listOf("Pages 61 and 64", "Pages 62 and 63", "Pages 60 and 65", "Pages 50 and 75"),
            clue = "Facing pages in a book are always two consecutive whole numbers!",
            explanation = "62 + 63 = 125—facing left/right pages (even on left, odd on right in standard books)!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_841",
            number = 391,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Angle Value Trap",
            prompt = "Ignore misleading text scale! Tap the LARGEST angle measure!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "1/2 TURN",
            interactiveMechanic = InteractiveMechanic.LARGEST_VALUE_TRAP,
            interactiveOptions = listOf(
                InteractiveOption("t7_ag1", "90 DEGREES", fontSizeScale = 1.45f, isCorrectTarget = false),
                InteractiveOption("t7_ag2", "RIGHT ANGLE", fontSizeScale = 1.25f, isCorrectTarget = false),
                InteractiveOption("t7_ag3", "1/2 TURN", fontSizeScale = 0.8f, isCorrectTarget = true),
                InteractiveOption("t7_ag4", "135 DEGREES", fontSizeScale = 1.15f, isCorrectTarget = false)
            ),
            clue = "A full circle turn = 360°, so 1/2 turn = 180°!",
            explanation = "1/2 TURN = 180°, beating 135° and 90° (right angle)!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_842",
            number = 392,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Exact Word Hunt",
            prompt = "Spot and tap the cleanly spelled word 'SOLVE' — ignore subtle letter swaps!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SOLVE",
            interactiveMechanic = InteractiveMechanic.HIDDEN_WORD_TAP,
            interactiveOptions = listOf(
                InteractiveOption("t7_sv1", "SOVLE", isCorrectTarget = false),
                InteractiveOption("t7_sv2", "S0LVE", isCorrectTarget = false),
                InteractiveOption("t7_sv3", "SOLVE", isCorrectTarget = true),
                InteractiveOption("t7_sv4", "SLOVE", isCorrectTarget = false)
            ),
            clue = "Check S-O-L-V-E with a real letter O!",
            explanation = "S-O-L-V-E is the exact spelling among SOVLE, S0LVE, and SLOVE!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_843",
            number = 393,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Fastest Finger Spelling",
            prompt = "If a hungry dog runs inside a circle chasing its own tail, which paw touches the ground last—no wait: if you race down a hill and cross the finish line AFTER passing the person in 2nd place, what place do you finish in?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "2nd place!",
            options = listOf("1st place", "2nd place!", "3rd place", "Last place"),
            clue = "You took the 2nd-place runner's spot—you didn't pass 1st place!",
            explanation = "Overtaking the 2nd-place runner puts YOU into 2nd place while 1st place remains ahead!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_844",
            number = 394,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Emerald Ink Reflex",
            prompt = "Tap ONLY the tile whose INK COLOR is GREEN — ignore every color name!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.MEDIUM,
            answer = "WHITE painted in Green",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t7_em1", "GREEN", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t7_em2", "SAGE", visualTintHex = 0xFF8B5CF6, isCorrectTarget = false),
                InteractiveOption("t7_em3", "PINE", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t7_em4", "WHITE", visualTintHex = 0xFF10B981, isCorrectTarget = true)
            ),
            clue = "Look closely at the font tint on WHITE!",
            explanation = "'WHITE' is drawn in green ink while GREEN, SAGE, and PINE are red, purple, and blue!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_845",
            number = 395,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Backward Car Cruise",
            prompt = "A camper drives an entire kilometer down a flat desert highway at 40 km/h—and not a SINGLE wheel on the car rotates forward or backward! How on earth is the car moving?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.MEDIUM,
            answer = "It's riding on top of a flatbed tow truck (or car ferry)!",
            options = listOf(
                "Frictionless desert ice",
                "It's riding on top of a flatbed tow truck (or car ferry)!",
                "The parking brake locked backwards",
                "Wind lifted all four tires"
            ),
            clue = "What carries an entire car cleanly down the highway with motionless wheels?",
            explanation = "Loaded securely onto a flatbed tow truck or car carrier, the car travels 1 km without spinning a single tire!",
            rewardCoins = 25,
            iqGain = 6
        ),
        RiddleLevel(
            id = "lvl_846",
            number = 396,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Paper Fold Thickness",
            prompt = "Tap these objects in order from THINNEST thickness to THICKEST!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.EASY,
            answer = "SHEET OF PAPER -> CREDIT CARD -> COIN -> BRICK",
            interactiveMechanic = InteractiveMechanic.TAP_SEQUENCE,
            interactiveOptions = listOf(
                InteractiveOption("t7_tkc3", "COIN", sortRank = 3),
                InteractiveOption("t7_tkc1", "SHEET OF PAPER", fontSizeScale = 1.25f, sortRank = 1),
                InteractiveOption("t7_tkc4", "BRICK", fontSizeScale = 0.85f, sortRank = 4),
                InteractiveOption("t7_tkc2", "CREDIT CARD", sortRank = 2)
            ),
            clue = "~0.1 mm -> ~0.76 mm -> ~1.75 mm -> ~55 mm!",
            explanation = "Sheet of Paper < Credit Card < Coin < Brick!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_847",
            number = 397,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "No-Wing Flyer",
            prompt = "Three of these objects naturally fly or glide using living wings. Tap the ONE gliding creature that has NO feathers and NO true wings—just stretched skin flaps!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "FLYING SQUIRREL",
            interactiveMechanic = InteractiveMechanic.ODD_ONE_OUT,
            interactiveOptions = listOf(
                InteractiveOption("t7_fl1", "EAGLE", isCorrectTarget = false),
                InteractiveOption("t7_fl2", "MONARCH BUTTERFLY", isCorrectTarget = false),
                InteractiveOption("t7_fl3", "FLYING SQUIRREL", isCorrectTarget = true),
                InteractiveOption("t7_fl4", "BUMBLEBEE", isCorrectTarget = false)
            ),
            clue = "One glides between oak trees using a furry skin parachute (patagium)!",
            explanation = "A FLYING SQUIRREL glides with skin flaps between limbs rather than flapping powered wings!",
            rewardCoins = 30,
            iqGain = 7
        ),
        RiddleLevel(
            id = "lvl_848",
            number = 398,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Dry Umbrella Walk",
            prompt = "A hiker walks out of a grocery store carrying a folded umbrella, steps right into heavy rain for ten minutes with NO hat or hood, and returns indoors dry-haired. Why?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "She opened the umbrella before stepping into the rain!",
            options = listOf(
                "She walked backward",
                "She opened the umbrella before stepping into the rain!",
                "Rain bounced off her shoes",
                "She wore sunscreen"
            ),
            clue = "Just because she exited the store holding it folded doesn't mean she kept it closed outside!",
            explanation = "Nothing stopped her from popping her umbrella open outside the door!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_849",
            number = 399,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Silent Three-Door Walk",
            prompt = "A castle guard stands before 3 doors: Door 1 hides roaring lions starved for 3 years; Door 2 hides live raging fire; Door 3 hides armed bandits. Which door is SAFEST to walk through?",
            type = PuzzleType.TRICKY_QUIZ,
            difficulty = Difficulty.EASY,
            answer = "Door 1 — lions starved for 3 whole years are long dead!",
            options = listOf(
                "Door 2 with a wet coat",
                "Door 3 at midnight",
                "Door 1 — lions starved for 3 whole years are long dead!",
                "Climb the castle chimney"
            ),
            clue = "Can any lion survive three full years without eating?",
            explanation = "Lions that haven't eaten in 3 years couldn't survive—Door 1 is completely safe!",
            rewardCoins = 20,
            iqGain = 5
        ),
        RiddleLevel(
            id = "lvl_850",
            number = 400,
            chapter = ChapterId.TRICKY_TEASERS,
            title = "Chapter 2 Finale Ink Check",
            prompt = "Level 400 Reflex Finale: tap ONLY the tile whose INK COLOR is PURPLE!",
            type = PuzzleType.BRAIN_INTERACTIVE,
            difficulty = Difficulty.TRICKY,
            answer = "SILVER painted in Purple",
            interactiveMechanic = InteractiveMechanic.STROOP_COLOR,
            interactiveOptions = listOf(
                InteractiveOption("t7_fn1", "PURPLE", visualTintHex = 0xFFEF4444, isCorrectTarget = false),
                InteractiveOption("t7_fn2", "VIOLET", visualTintHex = 0xFF10B981, isCorrectTarget = false),
                InteractiveOption("t7_fn3", "PLUM", visualTintHex = 0xFF2563EB, isCorrectTarget = false),
                InteractiveOption("t7_fn4", "SILVER", visualTintHex = 0xFF8B5CF6, isCorrectTarget = true)
            ),
            clue = "PURPLE, VIOLET, and PLUM wear red, green, and blue—inspect SILVER!",
            explanation = "'SILVER' wears royal purple ink while all purple-named cards wear decoy tints!",
            rewardCoins = 30,
            iqGain = 7
        )
    )
}
