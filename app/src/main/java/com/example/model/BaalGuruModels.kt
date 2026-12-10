package com.example.model

enum class StudentClass(
    val label: String,
    val ageRange: String,
    val hindiLabel: String
) {
    NURSERY("Nursery", "3–4 yrs", "नर्सरी"),
    LKG("LKG", "4–5 yrs", "एल.के.जी."),
    UKG("UKG", "5–6 yrs", "यू.के.जी.")
}

enum class ChintuMood {
    IDLE,
    WAVING,
    SPEAKING,
    DANCING,
    CELEBRATING,
    LISTENING
}

enum class ArtType {
    APPLE,
    BALL,
    CAT,
    DOG,
    ELEPHANT,
    FISH,
    GRAPES,
    HOUSE,
    ICECREAM,
    JUG,
    KITE,
    LION,
    MANGO,
    NEST,
    ORANGE,
    PEACOCK,
    QUEEN,
    ROCKET,
    SUN,
    SCHOOL_BUS,
    UMBRELLA,
    VAN,
    WATCH,
    XYLOPHONE,
    YACHT,
    ZEBRA,
    LOTUS,
    RAINBOW,
    MOON,
    STAR,
    SHEEP,
    HUMPTY,
    HORSE,
    POTATO,
    BOOK,
    WATERMELON,
    CARROT,
    BANANA,
    TOMATO,
    ASTRONAUT,
    PLANET,
    UFO,
    PANDA,
    PENGUIN,
    BUTTERFLY,
    HEART,
    CLOUD_RAIN,
    FLOWER,
    TOOTHBRUSH,
    HANDWASH,
    EYE,
    EAR,
    NOSE,
    HAND
}

enum class AppScreen(val route: String) {
    HOME("home"),
    SPOKEN_ENGLISH("spoken_english"),
    RHYMES("rhymes"),
    PHONICS("phonics"),
    HINDI("hindi"),
    MATHS("maths"),
    GK_AND_SLATE("gk_and_slate"),
    DAILY_QUIZ("daily_quiz"),
    STICKER_BOOK("sticker_book")
}

data class SpokenCategory(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val art: ArtType,
    val lessons: List<SpokenLesson>
)

data class SpokenLesson(
    val id: String,
    val hindiExplain: String,
    val englishSentence: String,
    val phoneticHint: String,
    val art: ArtType
)

enum class RhymeStageType {
    TWINKLE_STARS,
    JOHNY_SUGAR,
    SCHOOL_BUS,
    BLACK_SHEEP,
    HUMPTY_WALL,
    SWIMMING_FISH,
    CHANDA_MAMA,
    WOODEN_HORSE,
    ALOO_KACHALU,
    PEACOCK_TRAIN
}

data class RhymeItem(
    val id: String,
    val title: String,
    val isHindi: Boolean,
    val stageType: RhymeStageType,
    val art: ArtType,
    val lines: List<String>
)

data class PhonicsCard(
    val upper: String,
    val lower: String,
    val word: String,
    val phonicsSound: String,
    val hindiHint: String,
    val art: ArtType
)

data class CvcWord(
    val c1: String,
    val vowel: String,
    val c2: String,
    val word: String,
    val hindiMeaning: String,
    val art: ArtType
)

data class OppositePair(
    val leftWord: String,
    val rightWord: String,
    val leftHindi: String,
    val rightHindi: String,
    val leftArt: ArtType,
    val rightArt: ArtType
)

data class ArticleQuizItem(
    val word: String,
    val correctArticle: String, // "a" or "an"
    val art: ArtType,
    val hindiHint: String
)

data class ThisThatItem(
    val sentence: String,
    val isNear: Boolean,
    val objectName: String,
    val hindiExplain: String,
    val art: ArtType
)

data class HindiVarna(
    val letter: String,
    val word: String,
    val englishMeaning: String,
    val isSwar: Boolean,
    val art: ArtType
)

data class HindiWordCard(
    val word: String,
    val parts: List<String>,
    val meaning: String,
    val art: ArtType
)

data class HindiMatraCard(
    val matraSymbol: String,
    val matraName: String,
    val baseLetter: String,
    val combinedLetter: String,
    val exampleWord: String,
    val meaning: String,
    val art: ArtType
)

data class GkCategory(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val art: ArtType,
    val items: List<GkItem>
)

data class GkItem(
    val name: String,
    val hindiName: String,
    val funFact: String,
    val art: ArtType
)

data class QuizQuestion(
    val id: String,
    val promptEn: String,
    val promptHi: String,
    val spokenPrompt: String,
    val isHindiSpeech: Boolean,
    val art: ArtType?,
    val options: List<QuizOption>,
    val correctIndex: Int
)

data class QuizOption(
    val label: String,
    val art: ArtType? = null
)

data class StickerItem(
    val id: String,
    val name: String,
    val category: String, // "Animal" or "Space"
    val costStars: Int,
    val art: ArtType
)
