package com.example.data

import com.example.model.ArtType
import com.example.model.GkCategory
import com.example.model.GkItem
import com.example.model.HindiMatraCard
import com.example.model.HindiVarna
import com.example.model.HindiWordCard
import com.example.model.QuizOption
import com.example.model.QuizQuestion
import com.example.model.StickerItem
import com.example.model.StudentClass

object CurriculumHindiGkData {

    // Complete 13 Swar (अ – अः)
    val hindiSwar: List<HindiVarna> = listOf(
        HindiVarna("अ", "अनार", "Pomegranate", true, ArtType.APPLE),
        HindiVarna("आ", "आम", "Mango", true, ArtType.MANGO),
        HindiVarna("इ", "इमली", "Tamarind", true, ArtType.FLOWER),
        HindiVarna("ई", "ईख", "Sugarcane", true, ArtType.CARROT),
        HindiVarna("उ", "उल्लू", "Owl", true, ArtType.PENGUIN),
        HindiVarna("ऊ", "ऊन", "Wool", true, ArtType.SHEEP),
        HindiVarna("ऋ", "ऋषि", "Sage", true, ArtType.SUN),
        HindiVarna("ए", "एड़ी", "Heel", true, ArtType.HAND),
        HindiVarna("ऐ", "ऐनक", "Spectacles", true, ArtType.EYE),
        HindiVarna("ओ", "ओखली", "Mortar", true, ArtType.JUG),
        HindiVarna("औ", "औरत", "Woman", true, ArtType.QUEEN),
        HindiVarna("अं", "अंगूर", "Grapes", true, ArtType.GRAPES),
        HindiVarna("अः", "प्रातः", "Morning", true, ArtType.SUN)
    )

    // Complete 36 Vyanjan (क – ज्ञ)
    val hindiVyanjan: List<HindiVarna> = listOf(
        HindiVarna("क", "कमल", "Lotus", false, ArtType.LOTUS),
        HindiVarna("ख", "खरगोश", "Rabbit", false, ArtType.CAT),
        HindiVarna("ग", "गमला", "Flower Pot", false, ArtType.FLOWER),
        HindiVarna("घ", "घर", "House", false, ArtType.HOUSE),
        HindiVarna("ङ", "खाली", "Empty", false, ArtType.STAR),
        HindiVarna("च", "चाँद", "Moon", false, ArtType.MOON),
        HindiVarna("छ", "छाता", "Umbrella", false, ArtType.UMBRELLA),
        HindiVarna("ज", "जहाज़", "Ship", false, ArtType.YACHT),
        HindiVarna("झ", "झंडा", "Flag", false, ArtType.KITE),
        HindiVarna("ञ", "खाली", "Empty", false, ArtType.STAR),
        HindiVarna("ट", "टमाटर", "Tomato", false, ArtType.TOMATO),
        HindiVarna("ठ", "ठेला", "Cart", false, ArtType.VAN),
        HindiVarna("ड", "डमरू", "Drum", false, ArtType.XYLOPHONE),
        HindiVarna("ढ", "ढोल", "Dhol", false, ArtType.BALL),
        HindiVarna("ण", "बाण", "Arrow", false, ArtType.ROCKET),
        HindiVarna("त", "तरबूज", "Watermelon", false, ArtType.WATERMELON),
        HindiVarna("थ", "थर्मस", "Thermos", false, ArtType.JUG),
        HindiVarna("द", "दवात", "Inkpot", false, ArtType.BOOK),
        HindiVarna("ध", "धनुष", "Rainbow Bow", false, ArtType.RAINBOW),
        HindiVarna("न", "नल", "Tap", false, ArtType.CLOUD_RAIN),
        HindiVarna("प", "पतंग", "Kite", false, ArtType.KITE),
        HindiVarna("फ", "फल", "Fruits", false, ArtType.APPLE),
        HindiVarna("ब", "बस", "Bus", false, ArtType.SCHOOL_BUS),
        HindiVarna("भ", "भालू", "Bear / Panda", false, ArtType.PANDA),
        HindiVarna("म", "मछली", "Fish", false, ArtType.FISH),
        HindiVarna("य", "यान", "Rocket Craft", false, ArtType.ROCKET),
        HindiVarna("र", "रथ", "Chariot", false, ArtType.HORSE),
        HindiVarna("ल", "लड्डू", "Sweet Laddu", false, ArtType.ORANGE),
        HindiVarna("व", "वन", "Forest", false, ArtType.FLOWER),
        HindiVarna("श", "शेर", "Lion", false, ArtType.LION),
        HindiVarna("ष", "षट्कोण", "Hexagon", false, ArtType.STAR),
        HindiVarna("स", "सूरज", "Sun", false, ArtType.SUN),
        HindiVarna("ह", "हाथी", "Elephant", false, ArtType.ELEPHANT),
        HindiVarna("क्ष", "क्षत्रिय", "Warrior", false, ArtType.QUEEN),
        HindiVarna("त्र", "त्रिशूल", "Trident", false, ArtType.STAR),
        HindiVarna("ज्ञ", "ज्ञानी", "Scholar", false, ArtType.BOOK)
    )

    val hindiWordsUkg: List<HindiWordCard> = listOf(
        HindiWordCard("घर", listOf("घ", "र"), "Home", ArtType.HOUSE),
        HindiWordCard("फल", listOf("फ", "ल"), "Fruit", ArtType.APPLE),
        HindiWordCard("बस", listOf("ब", "स"), "Bus", ArtType.SCHOOL_BUS),
        HindiWordCard("कमल", listOf("क", "म", "ल"), "Lotus", ArtType.LOTUS),
        HindiWordCard("कलम", listOf("क", "ल", "म"), "Pen", ArtType.BOOK),
        HindiWordCard("मटर", listOf("म", "ट", "र"), "Peas", ArtType.GRAPES),
        HindiWordCard("बत्तख", listOf("ब", "त्त", "ख"), "Duck / Bird", ArtType.PENGUIN),
        HindiWordCard("सड़क", listOf("स", "ड़", "क"), "Road", ArtType.VAN)
    )

    val hindiMatras: List<HindiMatraCard> = listOf(
        HindiMatraCard("ा", "आ की मात्रा (aa)", "क", "का", "काम / आम", "Work / Mango", ArtType.MANGO),
        HindiMatraCard("ि", "छोटी इ की मात्रा (i)", "क", "कि", "किताब", "Book", ArtType.BOOK),
        HindiMatraCard("ी", "बड़ी ई की मात्रा (ee)", "म", "मी", "मछली", "Fish", ArtType.FISH),
        HindiMatraCard("ु", "छोटे उ की मात्रा (u)", "ग", "गु", "गुलाब", "Rose", ArtType.FLOWER),
        HindiMatraCard("ू", "बड़े ऊ की मात्रा (oo)", "स", "सू", "सूरज", "Sun", ArtType.SUN)
    )

    val gkCategories: List<GkCategory> = listOf(
        GkCategory(
            id = "body",
            title = "Body Parts",
            hindiTitle = "शरीर के अंग",
            art = ArtType.EYE,
            items = listOf(
                GkItem("Eyes", "आँखें", "We see the colorful world with our eyes.", ArtType.EYE),
                GkItem("Hands", "हाथ", "We write, clap, and eat with our hands.", ArtType.HAND),
                GkItem("Ears", "कान", "We hear sweet music and rhymes with our ears.", ArtType.EAR),
                GkItem("Nose", "नाक", "We smell yummy food and flowers with our nose.", ArtType.NOSE)
            )
        ),
        GkCategory(
            id = "animals",
            title = "Animals",
            hindiTitle = "जानवर और पक्षी",
            art = ArtType.LION,
            items = listOf(
                GkItem("Lion", "शेर", "The lion is the king of the jungle!", ArtType.LION),
                GkItem("Elephant", "हाथी", "The elephant has a long trunk and big ears.", ArtType.ELEPHANT),
                GkItem("Peacock", "मोर", "The peacock is the national bird of India.", ArtType.PEACOCK),
                GkItem("Panda", "पांडा", "Cute black and white panda loves bamboo.", ArtType.PANDA),
                GkItem("Dog", "कुत्ता", "Dogs are loyal friends and say bow wow!", ArtType.DOG),
                GkItem("Cat", "बिल्ली", "Soft little kitty says meow meow!", ArtType.CAT)
            )
        ),
        GkCategory(
            id = "fruits",
            title = "Fruits",
            hindiTitle = "मीठे फल",
            art = ArtType.APPLE,
            items = listOf(
                GkItem("Apple", "सेब", "An apple a day keeps the doctor away!", ArtType.APPLE),
                GkItem("Mango", "आम", "Mango is the sweet king of fruits in India.", ArtType.MANGO),
                GkItem("Banana", "केला", "Yellow banana gives us instant energy.", ArtType.BANANA),
                GkItem("Watermelon", "तरबूज", "Juicy red watermelon keeps us cool in summer.", ArtType.WATERMELON),
                GkItem("Grapes", "अंगूर", "Grapes grow in cute sweet bunches.", ArtType.GRAPES),
                GkItem("Orange", "संतरा", "Oranges are rich in Vitamin C.", ArtType.ORANGE)
            )
        ),
        GkCategory(
            id = "vegetables",
            title = "Vegetables",
            hindiTitle = "हरी सब्ज़ियाँ",
            art = ArtType.CARROT,
            items = listOf(
                GkItem("Carrot", "गाजर", "Crunchy orange carrots make our eyes strong!", ArtType.CARROT),
                GkItem("Potato", "आलू", "Potato is everyone's favorite veggie!", ArtType.POTATO),
                GkItem("Tomato", "टमाटर", "Red juicy tomatoes make food yummy.", ArtType.TOMATO)
            )
        ),
        GkCategory(
            id = "vehicles",
            title = "Vehicles",
            hindiTitle = "यातायात के साधन",
            art = ArtType.SCHOOL_BUS,
            items = listOf(
                GkItem("School Bus", "स्कूल बस", "School bus takes children safely to school.", ArtType.SCHOOL_BUS),
                GkItem("Rocket", "रॉकेट", "Rocket zooms high into outer space!", ArtType.ROCKET),
                GkItem("Yacht", "नाव", "Boats and yachts sail across the blue water.", ArtType.YACHT),
                GkItem("Van", "वैन", "Vans travel swiftly on city roads.", ArtType.VAN)
            )
        ),
        GkCategory(
            id = "seasons",
            title = "Seasons",
            hindiTitle = "मौसम",
            art = ArtType.RAINBOW,
            items = listOf(
                GkItem("Summer", "गर्मी", "The sun shines bright and we eat mangoes!", ArtType.SUN),
                GkItem("Rainy", "बरसात", "Clouds bring raindrops, umbrellas, and rainbows!", ArtType.CLOUD_RAIN),
                GkItem("Winter", "सर्दी", "Cool winter days when we wear warm woollens.", ArtType.PENGUIN),
                GkItem("Spring", "वसंत", "Colorful flowers bloom and butterflies dance!", ArtType.BUTTERFLY)
            )
        ),
        GkCategory(
            id = "habits",
            title = "Good Habits",
            hindiTitle = "अच्छी आदतें",
            art = ArtType.TOOTHBRUSH,
            items = listOf(
                GkItem("Brush Teeth", "ब्रश करना", "Brush your teeth morning and night!", ArtType.TOOTHBRUSH),
                GkItem("Wash Hands", "हाथ धोना", "Always wash hands with soap before eating.", ArtType.HANDWASH),
                GkItem("Read Daily", "रोज़ पढ़ना", "Reading books makes us smart and wise.", ArtType.BOOK),
                GkItem("Be Kind", "प्यार से बोलना", "Always speak politely and share with friends.", ArtType.HEART)
            )
        )
    )

    val stickerCatalog: List<StickerItem> = listOf(
        StickerItem("sticker_lion", "Roaring Lion", "Animal", 0, ArtType.LION),
        StickerItem("sticker_panda", "Cute Panda", "Animal", 5, ArtType.PANDA),
        StickerItem("sticker_peacock", "Royal Peacock", "Animal", 8, ArtType.PEACOCK),
        StickerItem("sticker_elephant", "Baby Elephant", "Animal", 10, ArtType.ELEPHANT),
        StickerItem("sticker_penguin", "Happy Penguin", "Animal", 12, ArtType.PENGUIN),
        StickerItem("sticker_butterfly", "Magic Butterfly", "Animal", 15, ArtType.BUTTERFLY),
        StickerItem("sticker_rocket", "Turbo Rocket", "Space", 6, ArtType.ROCKET),
        StickerItem("sticker_astronaut", "Little Astronaut", "Space", 10, ArtType.ASTRONAUT),
        StickerItem("sticker_planet", "Ringed Saturn", "Space", 14, ArtType.PLANET),
        StickerItem("sticker_ufo", "Friendly UFO", "Space", 18, ArtType.UFO),
        StickerItem("sticker_moon", "Chanda Mama", "Space", 20, ArtType.MOON),
        StickerItem("sticker_star", "Golden Super Star", "Space", 25, ArtType.STAR)
    )

    fun quizQuestionsFor(studentClass: StudentClass): List<QuizQuestion> = when (studentClass) {
        StudentClass.NURSERY -> listOf(
            QuizQuestion(
                id = "nq1",
                promptEn = "Which picture starts with 'A'?",
                promptHi = "'A' से कौन सा फल शुरू होता है?",
                spokenPrompt = "Which picture starts with letter A?",
                isHindiSpeech = false,
                art = null,
                options = listOf(QuizOption("Apple", ArtType.APPLE), QuizOption("Ball", ArtType.BALL), QuizOption("Cat", ArtType.CAT)),
                correctIndex = 0
            ),
            QuizQuestion(
                id = "nq2",
                promptEn = "क से क्या होता है?",
                promptHi = "सही चित्र चुनिए!",
                spokenPrompt = "क से क्या होता है? कमल, आम या शेर?",
                isHindiSpeech = true,
                art = null,
                options = listOf(QuizOption("आम", ArtType.MANGO), QuizOption("कमल", ArtType.LOTUS), QuizOption("शेर", ArtType.LION)),
                correctIndex = 1
            ),
            QuizQuestion(
                id = "nq3",
                promptEn = "Which animal is the King of the Jungle?",
                promptHi = "जंगल का राजा कौन है?",
                spokenPrompt = "Which animal is the king of the jungle?",
                isHindiSpeech = false,
                art = null,
                options = listOf(QuizOption("Fish", ArtType.FISH), QuizOption("Sheep", ArtType.SHEEP), QuizOption("Lion", ArtType.LION)),
                correctIndex = 2
            ),
            QuizQuestion(
                id = "nq4",
                promptEn = "What do we say in the morning?",
                promptHi = "सुबह उठकर क्या बोलते हैं?",
                spokenPrompt = "What do we say in the morning?",
                isHindiSpeech = false,
                art = ArtType.SUN,
                options = listOf(QuizOption("Good Morning!"), QuizOption("Good Night!"), QuizOption("Sorry!")),
                correctIndex = 0
            ),
            QuizQuestion(
                id = "nq5",
                promptEn = "Which vehicle flies into space?",
                promptHi = "अंतरिक्ष में कौन उड़ता है?",
                spokenPrompt = "Which vehicle flies high into space?",
                isHindiSpeech = false,
                art = null,
                options = listOf(QuizOption("School Bus", ArtType.SCHOOL_BUS), QuizOption("Rocket", ArtType.ROCKET), QuizOption("Yacht", ArtType.YACHT)),
                correctIndex = 1
            )
        )

        StudentClass.LKG -> listOf(
            QuizQuestion(
                id = "lq1",
                promptEn = "Spell the CVC word for this picture!",
                promptHi = "इस चित्र का सही 3-अक्षर शब्द चुनें:",
                spokenPrompt = "Find the correct spelling for Cat!",
                isHindiSpeech = false,
                art = ArtType.CAT,
                options = listOf(QuizOption("c - a - t"), QuizOption("d - o - g"), QuizOption("s - u - n")),
                correctIndex = 0
            ),
            QuizQuestion(
                id = "lq2",
                promptEn = "Which number is BIGGER: 18 or 9?",
                promptHi = "कौन सी संख्या बड़ी है?",
                spokenPrompt = "Which number is bigger, eighteen or nine?",
                isHindiSpeech = false,
                art = ArtType.ELEPHANT,
                options = listOf(QuizOption("9"), QuizOption("18"), QuizOption("5")),
                correctIndex = 1
            ),
            QuizQuestion(
                id = "lq3",
                promptEn = "म से क्या होता है?",
                promptHi = "जल की रानी पहचानो!",
                spokenPrompt = "म से क्या होता है? मछली, पतंग या घर?",
                isHindiSpeech = true,
                art = null,
                options = listOf(QuizOption("पतंग", ArtType.KITE), QuizOption("घर", ArtType.HOUSE), QuizOption("मछली", ArtType.FISH)),
                correctIndex = 2
            ),
            QuizQuestion(
                id = "lq4",
                promptEn = "What is the small letter for 'G'?",
                promptHi = "'G' का छोटा अक्षर कौन सा है?",
                spokenPrompt = "Which is the small letter for capital G?",
                isHindiSpeech = false,
                art = ArtType.GRAPES,
                options = listOf(QuizOption("g"), QuizOption("q"), QuizOption("b")),
                correctIndex = 0
            ),
            QuizQuestion(
                id = "lq5",
                promptEn = "Which is the National Bird of India?",
                promptHi = "भारत का राष्ट्रीय पक्षी कौन है?",
                spokenPrompt = "Which is the national bird of India?",
                isHindiSpeech = false,
                art = null,
                options = listOf(QuizOption("Penguin", ArtType.PENGUIN), QuizOption("Peacock", ArtType.PEACOCK), QuizOption("Butterfly", ArtType.BUTTERFLY)),
                correctIndex = 1
            )
        )

        StudentClass.UKG -> listOf(
            QuizQuestion(
                id = "uq1",
                promptEn = "Choose A or An: ___ Elephant",
                promptHi = "सही Article चुनें: ___ Elephant",
                spokenPrompt = "Choose A or An for Elephant.",
                isHindiSpeech = false,
                art = ArtType.ELEPHANT,
                options = listOf(QuizOption("a Elephant"), QuizOption("an Elephant")),
                correctIndex = 1
            ),
            QuizQuestion(
                id = "uq2",
                promptEn = "What is 3 × 4 = ?",
                promptHi = "3 का पहाड़ा: 3 × 4 कितना होता है?",
                spokenPrompt = "Three fours are how much?",
                isHindiSpeech = false,
                art = ArtType.STAR,
                options = listOf(QuizOption("10"), QuizOption("12"), QuizOption("15")),
                correctIndex = 1
            ),
            QuizQuestion(
                id = "uq3",
                promptEn = "What is the Opposite of 'HOT'?",
                promptHi = "'Hot' (गरम) का उल्टा क्या है?",
                spokenPrompt = "What is the opposite of hot?",
                isHindiSpeech = false,
                art = ArtType.SUN,
                options = listOf(QuizOption("Cold", ArtType.ICECREAM), QuizOption("Big", ArtType.ELEPHANT), QuizOption("Fast", ArtType.ROCKET)),
                correctIndex = 0
            ),
            QuizQuestion(
                id = "uq4",
                promptEn = "क + म + ल = ?",
                promptHi = "तीन अक्षर जोड़कर सही शब्द चुनें:",
                spokenPrompt = "क, म, ल को जोड़ने पर क्या शब्द बनता है?",
                isHindiSpeech = true,
                art = ArtType.LOTUS,
                options = listOf(QuizOption("घर"), QuizOption("कमल"), QuizOption("बस")),
                correctIndex = 1
            ),
            QuizQuestion(
                id = "uq5",
                promptEn = "Picture Addition: 4 Apples + 3 Apples = ?",
                promptHi = "4 सेब + 3 सेब कुल कितने हुए?",
                spokenPrompt = "Four apples plus three apples equals how many?",
                isHindiSpeech = false,
                art = ArtType.APPLE,
                options = listOf(QuizOption("6"), QuizOption("7"), QuizOption("8")),
                correctIndex = 1
            )
        )
    }

    private val LEAF_FALLBACK = ArtType.FLOWER
}
