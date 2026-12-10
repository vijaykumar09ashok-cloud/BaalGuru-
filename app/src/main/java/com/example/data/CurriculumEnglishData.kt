package com.example.data

import com.example.model.ArtType
import com.example.model.ArticleQuizItem
import com.example.model.CvcWord
import com.example.model.OppositePair
import com.example.model.PhonicsCard
import com.example.model.RhymeItem
import com.example.model.RhymeStageType
import com.example.model.SpokenCategory
import com.example.model.SpokenLesson
import com.example.model.ThisThatItem

object CurriculumEnglishData {

    val spokenCategories: List<SpokenCategory> = listOf(
        SpokenCategory(
            id = "greetings",
            title = "Greetings & Magic Words",
            hindiTitle = "अभिवादन और जादुई शब्द",
            art = ArtType.SUN,
            lessons = listOf(
                SpokenLesson("g1", "सुबह उठकर सबको प्यार से कहो:", "Good morning, Mumma and Papa!", "गुड मॉर्निंग, मम्मा एंड पापा!", ArtType.SUN),
                SpokenLesson("g2", "जब कोई आपकी मदद करे तो बोलो:", "Thank you so much!", "थैंक यू सो मच!", ArtType.HEART),
                SpokenLesson("g3", "कुछ मांगते समय जादुई शब्द बोलो:", "Please give me water.", "प्लीज़ गिव मी वॉटर।", ArtType.JUG),
                SpokenLesson("g4", "गलती हो जाने पर प्यार से कहो:", "I am sorry, please forgive me.", "आई एम सॉरी, प्लीज़ फॉरगिव मी।", ArtType.FLOWER),
                SpokenLesson("g5", "रात को सोने से पहले बोलो:", "Good night, sweet dreams!", "गुड नाइट, स्वीट ड्रीम्स!", ArtType.MOON)
            )
        ),
        SpokenCategory(
            id = "self_intro",
            title = "Self Introduction (Q&A)",
            hindiTitle = "मेरा परिचय (सवाल-जवाब)",
            art = ArtType.STAR,
            lessons = listOf(
                SpokenLesson("s1", "कोई नाम पूछे (What is your name?) तो बोलो:", "My name is Aarav. I am a smart kid!", "माय नेम इज़ आरव। आई एम अ स्मार्ट किड!", ArtType.STAR),
                SpokenLesson("s2", "उम्र पूछे (How old are you?) तो बोलो:", "I am four years old.", "आई एम फोर ईयर्स ओल्ड।", ArtType.BALL),
                SpokenLesson("s3", "कक्षा पूछे (In which class do you study?) तो बोलो:", "I study in BaalGuru smart class.", "आई स्टडी इन बालगुरु स्मार्ट क्लास।", ArtType.BOOK),
                SpokenLesson("s4", "कहाँ रहते हो (Where do you live?) तो बोलो:", "I live in India with my family.", "आई लिव इन इंडिया विद माय फैमिली।", ArtType.HOUSE),
                SpokenLesson("s5", "कैसे हो (How are you?) तो मुस्कुराकर बोलो:", "I am fine, thank you!", "आई एम फाइन, थैंक यू!", ArtType.RAINBOW)
            )
        ),
        SpokenCategory(
            id = "at_home",
            title = "At Home Sentences",
            hindiTitle = "घर के रोज़ाना वाक्य",
            art = ArtType.HOUSE,
            lessons = listOf(
                SpokenLesson("h1", "जब भूख लगे तो मम्मी से बोलो:", "Mumma, I am hungry. Please give me food.", "मम्मा, आई एम हंगरी।", ArtType.APPLE),
                SpokenLesson("h2", "खेलने जाने से पहले पूछो:", "May I go out to play?", "मे आई गो आउट टू प्ले?", ArtType.BALL),
                SpokenLesson("h3", "हाथ धोते समय बोलो:", "I wash my hands before eating.", "आई वॉश माय हैंड्स बिफोर ईटिंग।", ArtType.HANDWASH),
                SpokenLesson("h4", "ब्रश करते समय कहो:", "I brush my teeth twice a day.", "आई ब्रश माय टीथ ट्वाइस अ डे।", ArtType.TOOTHBRUSH),
                SpokenLesson("h5", "खिलौने समेटते समय बोलो:", "I keep my toys neat and clean.", "आई कीप माय टॉयज़ नीट एंड क्लीन।", ArtType.HOUSE)
            )
        ),
        SpokenCategory(
            id = "at_school",
            title = "At School Sentences",
            hindiTitle = "स्कूल के स्मार्ट वाक्य",
            art = ArtType.SCHOOL_BUS,
            lessons = listOf(
                SpokenLesson("sc1", "क्लास के अंदर आने से पहले पूछो:", "May I come in, Teacher?", "मे आई कम इन, टीचर?", ArtType.BOOK),
                SpokenLesson("sc2", "पानी पीने की अनुमति के लिए बोलो:", "May I drink water, please?", "मे आई ड्रिंक वॉटर, प्लीज़?", ArtType.JUG),
                SpokenLesson("sc3", "वॉशरूम जाने के लिए पूछो:", "May I go to the washroom?", "मे आई गो टू द वॉशरूम?", ArtType.SCHOOL_BUS),
                SpokenLesson("sc4", "काम पूरा होने पर खुशी से बोलो:", "Teacher, I have finished my work!", "टीचर, आई हैव फिनिश्ड माय वर्क!", ArtType.STAR),
                SpokenLesson("sc5", "दोस्त से पेंसिल शेयर करते हुए बोलो:", "Let us share and learn together.", "लेट अस शेयर एंड लर्न टुगेदर।", ArtType.HEART)
            )
        ),
        SpokenCategory(
            id = "feelings",
            title = "Feelings & Actions",
            hindiTitle = "भावनाएँ और क्रियाएँ",
            art = ArtType.RAINBOW,
            lessons = listOf(
                SpokenLesson("f1", "जब आप बहुत खुश हों तो बोलो:", "I am feeling very happy today!", "आई एम फीलिंग वेरी हैप्पी टुडे!", ArtType.SUN),
                SpokenLesson("f2", "जब पानी पीने का मन हो तो कहो:", "I am thirsty. I want cold water.", "आई एम थर्स्टी।", ArtType.CLOUD_RAIN),
                SpokenLesson("f3", "जब नाचने और गाने का मन हो तो बोलो:", "I love to sing and dance!", "आई लव टू सिंग एंड डांस!", ArtType.XYLOPHONE),
                SpokenLesson("f4", "नींद आने पर प्यार से कहो:", "I am feeling sleepy now.", "आई एम फीलिंग स्लीपी नाउ।", ArtType.MOON),
                SpokenLesson("f5", "जब आप कुछ नया सीखें तो बोलो:", "I am proud of myself! Hurray!", "आई एम प्राउड ऑफ मायसेल्फ! हुर्रे!", ArtType.ROCKET)
            )
        )
    )

    val rhymes: List<RhymeItem> = listOf(
        // 5 English Rhymes
        RhymeItem(
            id = "twinkle",
            title = "Twinkle Twinkle Little Star",
            isHindi = false,
            stageType = RhymeStageType.TWINKLE_STARS,
            art = ArtType.STAR,
            lines = listOf(
                "Twinkle, twinkle, little star,",
                "How I wonder what you are!",
                "Up above the world so high,",
                "Like a diamond in the sky.",
                "Twinkle, twinkle, little star,",
                "How I wonder what you are!"
            )
        ),
        RhymeItem(
            id = "johny",
            title = "Johny Johny Yes Papa",
            isHindi = false,
            stageType = RhymeStageType.JOHNY_SUGAR,
            art = ArtType.ICECREAM,
            lines = listOf(
                "Johny, Johny, Yes Papa!",
                "Eating sugar? No Papa!",
                "Telling lies? No Papa!",
                "Open your mouth!",
                "Ha! Ha! Ha!"
            )
        ),
        RhymeItem(
            id = "wheels_bus",
            title = "Wheels on the Bus",
            isHindi = false,
            stageType = RhymeStageType.SCHOOL_BUS,
            art = ArtType.SCHOOL_BUS,
            lines = listOf(
                "The wheels on the bus go round and round,",
                "Round and round, round and round!",
                "The horn on the bus goes beep, beep, beep!",
                "The wipers on the bus go swish, swish, swish!",
                "The kids on the bus go up and down,",
                "All through the town!"
            )
        ),
        RhymeItem(
            id = "baa_baa",
            title = "Baa Baa Black Sheep",
            isHindi = false,
            stageType = RhymeStageType.BLACK_SHEEP,
            art = ArtType.SHEEP,
            lines = listOf(
                "Baa, baa, black sheep, have you any wool?",
                "Yes sir, yes sir, three bags full!",
                "One for the master, and one for the dame,",
                "And one for the little boy who lives down the lane!"
            )
        ),
        RhymeItem(
            id = "humpty",
            title = "Humpty Dumpty",
            isHindi = false,
            stageType = RhymeStageType.HUMPTY_WALL,
            art = ArtType.HUMPTY,
            lines = listOf(
                "Humpty Dumpty sat on a wall,",
                "Humpty Dumpty had a great fall!",
                "All the king's horses and all the king's men,",
                "Couldn't put Humpty together again!"
            )
        ),
        // 5 Hindi Rhymes
        RhymeItem(
            id = "machli",
            title = "मछली जल की रानी है",
            isHindi = true,
            stageType = RhymeStageType.SWIMMING_FISH,
            art = ArtType.FISH,
            lines = listOf(
                "मछली जल की रानी है,",
                "जीवन उसका पानी है।",
                "हाथ लगाओ तो डर जाएगी,",
                "बाहर निकालो तो मर जाएगी।",
                "पानी में डालो तो तैर जाएगी!"
            )
        ),
        RhymeItem(
            id = "chanda_mama",
            title = "चंदा मामा दूर के",
            isHindi = true,
            stageType = RhymeStageType.CHANDA_MAMA,
            art = ArtType.MOON,
            lines = listOf(
                "चंदा मामा दूर के,",
                "पुए पकाएं बूर के।",
                "आप खाएं थाली में,",
                "मुन्ने को दें प्याली में।",
                "प्याली गई टूट, मुन्ना गया रूठ,",
                "लाएंगे नई प्यालियां, बजा बजा के तालियां!"
            )
        ),
        RhymeItem(
            id = "lakdi_kathi",
            title = "लकड़ी की काठी",
            isHindi = true,
            stageType = RhymeStageType.WOODEN_HORSE,
            art = ArtType.HORSE,
            lines = listOf(
                "लकड़ी की काठी, काठी पे घोड़ा,",
                "घोड़े की दुम पे जो मारा हथौड़ा।",
                "दौड़ा दौड़ा दौड़ा घोड़ा दुम उठा के दौड़ा!",
                "घोड़ा पहुंचा चौक में, चौक में था नाई,",
                "घोड़े जी की नाई ने हजामत जो बनाई,",
                "टग बग टग बग घोड़ा दौड़ा!"
            )
        ),
        RhymeItem(
            id = "aloo_kachalu",
            title = "आलू कचालू बेटा",
            isHindi = true,
            stageType = RhymeStageType.ALOO_KACHALU,
            art = ArtType.POTATO,
            lines = listOf(
                "आलू कचालू बेटा कहाँ गए थे?",
                "बैंगन की टोकरी में सो रहे थे।",
                "बैंगन ने लात मारी रो रहे थे,",
                "मम्मी ने प्यार किया हंस रहे थे।",
                "पापा ने पैसे दिए नाच रहे थे!"
            )
        ),
        RhymeItem(
            id = "nani_morni",
            title = "नानी तेरी मोरनी को",
            isHindi = true,
            stageType = RhymeStageType.PEACOCK_TRAIN,
            art = ArtType.PEACOCK,
            lines = listOf(
                "नानी तेरी मोरनी को मोर ले गए,",
                "बाकी जो बचा था काले चोर ले गए।",
                "खाके पीके मोटे होके, चोर बैठे रेल में,",
                "चोरों वाला डब्बा कट के पहुंचा सीधे जेल में।",
                "अच्छी नानी प्यारी नानी, रूसा-रूसी छोड़ दे,",
                "जल्दी से एक पैसा दे दे, तू कंजूसी छोड़ दे!"
            )
        )
    )

    val phonicsAlphabet: List<PhonicsCard> = listOf(
        PhonicsCard("A", "a", "Apple", "æ - ऐ", "सेब", ArtType.APPLE),
        PhonicsCard("B", "b", "Ball", "b - ब", "गेंद", ArtType.BALL),
        PhonicsCard("C", "c", "Cat", "k - क", "बिल्ली", ArtType.CAT),
        PhonicsCard("D", "d", "Dog", "d - ड", "कुत्ता", ArtType.DOG),
        PhonicsCard("E", "e", "Elephant", "e - ए", "हाथी", ArtType.ELEPHANT),
        PhonicsCard("F", "f", "Fish", "f - फ", "मछली", ArtType.FISH),
        PhonicsCard("G", "g", "Grapes", "g - ग", "अंगूर", ArtType.GRAPES),
        PhonicsCard("H", "h", "House", "h - ह", "घर", ArtType.HOUSE),
        PhonicsCard("I", "i", "Ice Cream", "ɪ - इ", "आइसक्रीम", ArtType.ICECREAM),
        PhonicsCard("J", "j", "Jug", "dʒ - ज", "जग", ArtType.JUG),
        PhonicsCard("K", "k", "Kite", "k - क", "पतंग", ArtType.KITE),
        PhonicsCard("L", "l", "Lion", "l - ल", "शेर", ArtType.LION),
        PhonicsCard("M", "m", "Mango", "m - म", "आम", ArtType.MANGO),
        PhonicsCard("N", "n", "Nest", "n - न", "घोंसला", ArtType.NEST),
        PhonicsCard("O", "o", "Orange", "ɒ - ऑ", "संतरा", ArtType.ORANGE),
        PhonicsCard("P", "p", "Peacock", "p - प", "मोर", ArtType.PEACOCK),
        PhonicsCard("Q", "q", "Queen", "kw - क्व", "रानी", ArtType.QUEEN),
        PhonicsCard("R", "r", "Rocket", "r - र", "रॉकेट", ArtType.ROCKET),
        PhonicsCard("S", "s", "Sun", "s - स", "सूरज", ArtType.SUN),
        PhonicsCard("T", "t", "Tomato", "t - ट", "टमाटर", ArtType.TOMATO),
        PhonicsCard("U", "u", "Umbrella", "ʌ - अ", "छाता", ArtType.UMBRELLA),
        PhonicsCard("V", "v", "Van", "v - व", "वैन", ArtType.VAN),
        PhonicsCard("W", "w", "Watch", "w - व", "घड़ी", ArtType.WATCH),
        PhonicsCard("X", "x", "Xylophone", "ks - क्स", "ज़ाइलोफ़ोन", ArtType.XYLOPHONE),
        PhonicsCard("Y", "y", "Yacht", "j - य", "नाव", ArtType.YACHT),
        PhonicsCard("Z", "z", "Zebra", "z - ज़", "ज़ेबरा", ArtType.ZEBRA)
    )

    val cvcWords: List<CvcWord> = listOf(
        CvcWord("c", "a", "t", "cat", "बिल्ली", ArtType.CAT),
        CvcWord("b", "a", "t", "bat", "बल्ला", ArtType.BALL),
        CvcWord("p", "e", "n", "pen", "कलम", ArtType.BOOK),
        CvcWord("s", "u", "n", "sun", "सूरज", ArtType.SUN),
        CvcWord("d", "o", "g", "dog", "कुत्ता", ArtType.DOG),
        CvcWord("v", "a", "n", "van", "गाड़ी", ArtType.VAN),
        CvcWord("j", "u", "g", "jug", "जग", ArtType.JUG),
        CvcWord("b", "u", "s", "bus", "बस", ArtType.SCHOOL_BUS)
    )

    val vowels: List<Pair<String, ArtType>> = listOf(
        "A" to ArtType.APPLE,
        "E" to ArtType.ELEPHANT,
        "I" to ArtType.ICECREAM,
        "O" to ArtType.ORANGE,
        "U" to ArtType.UMBRELLA
    )

    val articleGameItems: List<ArticleQuizItem> = listOf(
        ArticleQuizItem("Apple", "an", ArtType.APPLE, "A एक स्वर (Vowel) है, इसलिए 'an' लगेगा!"),
        ArticleQuizItem("Ball", "a", ArtType.BALL, "B एक व्यंजन (Consonant) है, इसलिए 'a' लगेगा!"),
        ArticleQuizItem("Elephant", "an", ArtType.ELEPHANT, "E एक Vowel है — an Elephant!"),
        ArticleQuizItem("Mango", "a", ArtType.MANGO, "M एक Consonant है — a Mango!"),
        ArticleQuizItem("Ice Cream", "an", ArtType.ICECREAM, "I एक Vowel है — an Ice Cream!"),
        ArticleQuizItem("Umbrella", "an", ArtType.UMBRELLA, "U एक Vowel है — an Umbrella!"),
        ArticleQuizItem("Lion", "a", ArtType.LION, "L एक Consonant है — a Lion!"),
        ArticleQuizItem("Orange", "an", ArtType.ORANGE, "O एक Vowel है — an Orange!")
    )

    val thisThatItems: List<ThisThatItem> = listOf(
        ThisThatItem("This is an apple.", true, "Apple", "पास की चीज़ के लिए 'This' (यह) बोलते हैं!", ArtType.APPLE),
        ThisThatItem("That is the sun.", false, "Sun", "दूर की चीज़ के लिए 'That' (वह) बोलते हैं!", ArtType.SUN),
        ThisThatItem("This is my book.", true, "Book", "यह किताब मेरे हाथ के पास है — This!", ArtType.BOOK),
        ThisThatItem("That is a flying rocket.", false, "Rocket", "वह रॉकेट आकाश में दूर है — That!", ArtType.ROCKET),
        ThisThatItem("This is a red ball.", true, "Ball", "यह गेंद पास है — This!", ArtType.BALL),
        ThisThatItem("That is a glowing moon.", false, "Moon", "वह चाँद बहुत दूर है — That!", ArtType.MOON)
    )

    val opposites: List<OppositePair> = listOf(
        OppositePair("Big", "Small", "बड़ा", "छोटा", ArtType.ELEPHANT, ArtType.FISH),
        OppositePair("Hot", "Cold", "गरम", "ठंडा", ArtType.SUN, ArtType.ICECREAM),
        OppositePair("Day", "Night", "दिन", "रात", ArtType.SUN, ArtType.MOON),
        OppositePair("Fast", "Slow", "तेज़", "धीमा", ArtType.ROCKET, ArtType.SHEEP),
        OppositePair("Happy", "Rainy", "धूप", "बारिश", ArtType.RAINBOW, ArtType.CLOUD_RAIN)
    )
}
