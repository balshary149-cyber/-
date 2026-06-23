package com.example.model

data class ArabicLetter(
    val letter: String,
    val name: String,
    val word: String,
    val emoji: String,
    val colorHex: String,
    // Shapes
    val isolated: String,
    val initial: String,
    val medial: String,
    val final: String,
    // Short Vowels
    val withFatha: String,
    val withDamma: String,
    val withKasra: String,
    val soundFatha: String,
    val soundDamma: String,
    val soundKasra: String,
    // Helpful guide drawing points (0.0 to 100.0)
    val tracingPoints: List<Pair<Float, Float>> = emptyList()
)

object ArabicAlphabet {
    val list = listOf(
        ArabicLetter(
            letter = "أ",
            name = "أَلِف",
            word = "أَسَد",
            emoji = "🦁",
            colorHex = "#FF4F5D", // Warm red
            isolated = "أ", initial = "أَـ", medial = "ـأَـ", final = "ـأَ",
            withFatha = "أَ", withDamma = "أُ", withKasra = "إِ",
            soundFatha = "أَ (أَسَد)", soundDamma = "أُ (أُمّ)", soundKasra = "إِ (إِبْرِيق)",
            tracingPoints = listOf(Pair(50f, 15f), Pair(50f, 85f), Pair(50f, 35f))
        ),
        ArabicLetter(
            letter = "ب",
            name = "بَاء",
            word = "بَطَّة",
            emoji = "🦆",
            colorHex = "#FFB300", // Honey yellow
            isolated = "ب", initial = "بَـ", medial = "ـبَـ", final = "ـبَ",
            withFatha = "بَ", withDamma = "بُ", withKasra = "بِ",
            soundFatha = "بَ (بَطَّة)", soundDamma = "بُ (بُرْتُقَال)", soundKasra = "بِ (بِنْت)",
            tracingPoints = listOf(Pair(15f, 50f), Pair(15f, 65f), Pair(85f, 65f), Pair(85f, 50f), Pair(50f, 80f))
        ),
        ArabicLetter(
            letter = "ت",
            name = "تَاء",
            word = "تُفَّاحَة",
            emoji = "🍎",
            colorHex = "#4CAF50", // Fresh green
            isolated = "ت", initial = "تَـ", medial = "ـتَـ", final = "ـتَ",
            withFatha = "تَ", withDamma = "تُ", withKasra = "تِ",
            soundFatha = "تَ (تَمْر)", soundDamma = "تُ (تُفَّاح)", soundKasra = "تِ (تِمْسَاح)",
            tracingPoints = listOf(Pair(15f, 50f), Pair(15f, 65f), Pair(85f, 65f), Pair(85f, 50f), Pair(40f, 35f), Pair(60f, 35f))
        ),
        ArabicLetter(
            letter = "ث",
            name = "ثَاء",
            word = "ثَعْلَب",
            emoji = "🦊",
            colorHex = "#FF9800", // Vibrant orange
            isolated = "ث", initial = "ثَـ", medial = "ـثَـ", final = "ـثَ",
            withFatha = "ثَ", withDamma = "ثُ", withKasra = "ثِ",
            soundFatha = "ثَ (ثَعْلَب)", soundDamma = "ثُ (ثُعْبَان)", soundKasra = "ثِ (ثِيَاب)",
            tracingPoints = listOf(Pair(15f, 50f), Pair(15f, 65f), Pair(85f, 65f), Pair(85f, 50f), Pair(40f, 35f), Pair(60f, 35f), Pair(50f, 25f))
        ),
        ArabicLetter(
            letter = "ج",
            name = "جِيم",
            word = "جَمَل",
            emoji = "🐪",
            colorHex = "#9C27B0", // Soft purple
            isolated = "ج", initial = "جَـ", medial = "ـجَـ", final = "ـجَ",
            withFatha = "جَ", withDamma = "جُ", withKasra = "جِ",
            soundFatha = "جَ (جَمَل)", soundDamma = "جُ (جُبْن)", soundKasra = "جِ (جِدَار)",
            tracingPoints = listOf(Pair(75f, 30f), Pair(25f, 30f), Pair(45f, 65f), Pair(65f, 80f), Pair(45f, 90f), Pair(50f, 55f))
        ),
        ArabicLetter(
            letter = "ح",
            name = "حَاء",
            word = "حُوت",
            emoji = "🐳",
            colorHex = "#03A9F4", // Light blue
            isolated = "ح", initial = "حَـ", medial = "ـحَـ", final = "ـحَ",
            withFatha = "حَ", withDamma = "حُ", withKasra = "حِ",
            soundFatha = "حَ (حَمَامَة)", soundDamma = "حُ (حُوت)", soundKasra = "حِ (حِمَار)",
            tracingPoints = listOf(Pair(75f, 30f), Pair(25f, 30f), Pair(45f, 65f), Pair(65f, 80f), Pair(45f, 90f))
        ),
        ArabicLetter(
            letter = "خ",
            name = "خَاء",
            word = "خَرُوف",
            emoji = "🐑",
            colorHex = "#8BC34A", // Soft green
            isolated = "خ", initial = "خَـ", medial = "ـخَـ", final = "ـخَ",
            withFatha = "خَ", withDamma = "خُ", withKasra = "خِ",
            soundFatha = "خَ (خَرُوف)", soundDamma = "خُ (خُبْز)", soundKasra = "خِ (خِيَار)",
            tracingPoints = listOf(Pair(75f, 30f), Pair(25f, 30f), Pair(45f, 65f), Pair(65f, 80f), Pair(50f, 15f))
        ),
        ArabicLetter(
            letter = "د",
            name = "دَال",
            word = "دِيك",
            emoji = " Rooster 🐓",
            colorHex = "#E91E63", // Pink red
            isolated = "د", initial = "دَـ", medial = "ـدَـ", final = "ـدَ",
            withFatha = "دَ", withDamma = "دُ", withKasra = "دِ",
            soundFatha = "دَ (دَجَاجَة)", soundDamma = "دُ (دُبّ)", soundKasra = "دِ (دِيك)",
            tracingPoints = listOf(Pair(70f, 30f), Pair(35f, 55f), Pair(75f, 75f))
        ),
        ArabicLetter(
            letter = "ذ",
            name = "ذَال",
            word = "ذِئْب",
            emoji = "🐺",
            colorHex = "#FF5722", // Deep orange
            isolated = "ذ", initial = "ذَـ", medial = "ـذَـ", final = "ـذَ",
            withFatha = "ذَ", withDamma = "ذُ", withKasra = "ذِ",
            soundFatha = "ذَ (ذَهَب)", soundDamma = "ذُ (ذُبَاب)", soundKasra = "ذِ (ذِئْب)",
            tracingPoints = listOf(Pair(70f, 30f), Pair(35f, 55f), Pair(75f, 75f), Pair(55f, 15f))
        ),
        ArabicLetter(
            letter = "ر",
            name = "رَاء",
            word = "رُمَّان",
            emoji = " Pomegranate 🍎",
            colorHex = "#F44336", // Slate Red
            isolated = "ر", initial = "رَـ", medial = "ـرَـ", final = "ـرَ",
            withFatha = "رَ", withDamma = "رُ", withKasra = "رِ",
            soundFatha = "رَ (رَجُل)", soundDamma = "رُ (رُمَّان)", soundKasra = "رِ (رِيشَة)",
            tracingPoints = listOf(Pair(35f, 30f), Pair(43f, 50f), Pair(65f, 75f), Pair(80f, 85f))
        ),
        ArabicLetter(
            letter = "ز",
            name = "زَاي",
            word = "زَرَافَة",
            emoji = "🦒",
            colorHex = "#009688", // Teal
            isolated = "ز", initial = "زَـ", medial = "ـزَـ", final = "ـزَ",
            withFatha = "زَ", withDamma = "زُ", withKasra = "زِ",
            soundFatha = "زَ (زَرَافَة)", soundDamma = "زُ (زُهُور)", soundKasra = "زِ (زِرّ)",
            tracingPoints = listOf(Pair(35f, 30f), Pair(43f, 50f), Pair(65f, 75f), Pair(80f, 85f), Pair(55f, 15f))
        ),
        ArabicLetter(
            letter = "س",
            name = "سِين",
            word = "سَمَكَة",
            emoji = "🐟",
            colorHex = "#2196F3", // Ocean Blue
            isolated = "س", initial = "سَـ", medial = "ـسَـ", final = "ـسَ",
            withFatha = "سَ", withDamma = "سُ", withKasra = "سِ",
            soundFatha = "سَ (سَمَكَة)", soundDamma = "سُ (سُلَحْفَاة)", soundKasra = "سِ (سِكِّين)",
            tracingPoints = listOf(Pair(20f, 40f), Pair(30f, 55f), Pair(40f, 40f), Pair(50f, 55f), Pair(60f, 40f), Pair(75f, 75f), Pair(50f, 85f))
        ),
        ArabicLetter(
            letter = "ش",
            name = "شِين",
            word = "شَمْس",
            emoji = "☀️",
            colorHex = "#FFC107", // Sunny Amber
            isolated = "ش", initial = "شَـ", medial = "ـشَـ", final = "ـشَ",
            withFatha = "شَ", withDamma = "شُ", withKasra = "شِ",
            soundFatha = "شَ (شَمْس)", soundDamma = "شُ (شُرْطِيّ)", soundKasra = "شِ (شِهَاب)",
            tracingPoints = listOf(Pair(20f, 40f), Pair(35f, 40f), Pair(50f, 40f), Pair(32f, 20f), Pair(42f, 20f), Pair(52f, 20f))
        ),
        ArabicLetter(
            letter = "ص",
            name = "صَاد",
            word = "صَارُوخ",
            emoji = "🚀",
            colorHex = "#607D8B", // Slate Grey
            isolated = "ص", initial = "صَـ", medial = "ـصَـ", final = "ـصَ",
            withFatha = "صَ", withDamma = "صُ", withKasra = "صِ",
            soundFatha = "صَ (صَقْر)", soundDamma = "صُ (صُنْدُوق)", soundKasra = "صِ (صِيَانَة)",
            tracingPoints = listOf(Pair(55f, 50f), Pair(25f, 45f), Pair(25f, 65f), Pair(55f, 65f), Pair(75f, 45f), Pair(85f, 80f), Pair(55f, 80f))
        ),
        ArabicLetter(
            letter = "ض",
            name = "ضَاد",
            word = "ضِفْدَع",
            emoji = "🐸",
            colorHex = "#3F51B5", // Royal Indigo
            isolated = "ض", initial = "ضَـ", medial = "ـضَـ", final = "ـضَ",
            withFatha = "ضَ", withDamma = "ضُ", withKasra = "ضِ",
            soundFatha = "ضَ (ضَبْع)", soundDamma = "ضُ (ضُوء)", soundKasra = "ضِ (ضِفْدَع)",
            tracingPoints = listOf(Pair(55f, 50f), Pair(25f, 45f), Pair(55f, 65f), Pair(80f, 80f), Pair(45f, 15f))
        ),
        ArabicLetter(
            letter = "ط",
            name = "طَائِر",
            emoji = "🐦",
            word = "طَائِر",
            colorHex = "#795548", // Wood Brown
            isolated = "ط", initial = "طَـ", medial = "ـطَـ", final = "ـطَ",
            withFatha = "طَ", withDamma = "طُ", withKasra = "طِ",
            soundFatha = "طَ (طَبِيب)", soundDamma = "طُ (طُيُور)", soundKasra = "طِ (طِفْل)",
            tracingPoints = listOf(Pair(50f, 65f), Pair(20f, 60f), Pair(50f, 50f), Pair(70f, 60f), Pair(50f, 15f), Pair(50f, 65f))
        ),
        ArabicLetter(
            letter = "ظ",
            name = "ظَرْف",
            emoji = "✉️",
            word = "ظَرْف",
            colorHex = "#9E9E9E", // Pure Silver / Warm Grey
            isolated = "ظ", initial = "ظَـ", medial = "ـظَـ", final = "ـظَ",
            withFatha = "ظَ", withDamma = "ظُ", withKasra = "ظِ",
            soundFatha = "ظَ (ظَبْي)", soundDamma = "ظُ (ظُفْر)", soundKasra = "ظِ (ظِلّ)",
            tracingPoints = listOf(Pair(50f, 65f), Pair(20f, 60f), Pair(50f, 15f), Pair(65f, 15f))
        ),
        ArabicLetter(
            letter = "ع",
            name = "عَيْن",
            word = "عِنَب",
            emoji = "🍇",
            colorHex = "#9C27B0", // Grape Purple
            isolated = "ع", initial = "عَـ", medial = "ـعَـ", final = "ـعَ",
            withFatha = "عَ", withDamma = "عُ", withKasra = "عِ",
            soundFatha = "عَ (عَيْن)", soundDamma = "عُ (عُشّ)", soundKasra = "عِ (عِنَب)",
            tracingPoints = listOf(Pair(70f, 30f), Pair(45f, 40f), Pair(70f, 50f), Pair(35f, 75f), Pair(65f, 90f))
        ),
        ArabicLetter(
            letter = "غ",
            name = "غَيْن",
            word = "غَزَال",
            emoji = "🦌",
            colorHex = "#E040FB", // Light Violet
            isolated = "غ", initial = "غَـ", medial = "ـغَـ", final = "ـغَ",
            withFatha = "غَ", withDamma = "غُ", withKasra = "غِ",
            soundFatha = "غَ (غَزَال)", soundDamma = "غُ (غُرَاب)", soundKasra = "غِ (غِطَاء)",
            tracingPoints = listOf(Pair(70f, 30f), Pair(45f, 40f), Pair(70f, 50f), Pair(35f, 75f), Pair(55f, 15f))
        ),
        ArabicLetter(
            letter = "ف",
            name = "فَاء",
            word = "فِيل",
            emoji = "🐘",
            colorHex = "#00BCD4", // Sky Teal
            isolated = "ف", initial = "فَـ", medial = "ـفَـ", final = "ـفَ",
            withFatha = "فَ", withDamma = "فُ", withKasra = "فِ",
            soundFatha = "فَ (فَرَاشَة)", soundDamma = "فُ (فُنْدُق)", soundKasra = "فِ (فِيل)",
            tracingPoints = listOf(Pair(30f, 40f), Pair(45f, 30f), Pair(45f, 45f), Pair(30f, 45f), Pair(30f, 65f), Pair(85f, 65f), Pair(40f, 15f))
        ),
        ArabicLetter(
            letter = "ق",
            name = "قَاف",
            word = "قَلَم",
            emoji = "✏️",
            colorHex = "#673AB7", // Deep Indigo
            isolated = "ق", initial = "قَـ", medial = "ـقَـ", final = "ـقَ",
            withFatha = "قَ", withDamma = "قُ", withKasra = "قِ",
            soundFatha = "قَ (قَمَر)", soundDamma = "قُ (قُبَّعَة)", soundKasra = "قِ (قِطّ)",
            tracingPoints = listOf(Pair(35f, 40f), Pair(50f, 30f), Pair(50f, 45f), Pair(35f, 65f), Pair(75f, 75f), Pair(42f, 15f), Pair(55f, 15f))
        ),
        ArabicLetter(
            letter = "ك",
            name = "كَاف",
            word = "كَلْب",
            emoji = "🐶",
            colorHex = "#8D6E63", // Soft Brown
            isolated = "ك", initial = "كَـ", medial = "ـكَـ", final = "ـكَ",
            withFatha = "كَ", withDamma = "كُ", withKasra = "كِ",
            soundFatha = "كَ (كَلْب)", soundDamma = "كُ (كُرَة)", soundKasra = "كِ (كِتَاب)",
            tracingPoints = listOf(Pair(75f, 25f), Pair(35f, 25f), Pair(35f, 75f), Pair(80f, 75f), Pair(55f, 50f))
        ),
        ArabicLetter(
            letter = "ل",
            name = "لاَم",
            word = "لَيْمُون",
            emoji = "🍋",
            colorHex = "#CDDC39", // Lime Green
            isolated = "ل", initial = "لَـ", medial = "ـلَـ", final = "ـلَ",
            withFatha = "لَ", withDamma = "لُ", withKasra = "لِ",
            soundFatha = "لَ (لَحْم)", soundDamma = "لُ (لُعْبَة)", soundKasra = "لِ (لِسَان)",
            tracingPoints = listOf(Pair(70f, 15f), Pair(70f, 65f), Pair(30f, 75f), Pair(30f, 55f))
        ),
        ArabicLetter(
            letter = "م",
            name = "مِيم",
            word = "مَوْز",
            emoji = "🍌",
            colorHex = "#FFEB3B", // Vibrant Yellow
            isolated = "م", initial = "مَـ", medial = "ـمَـ", final = "ـمَ",
            withFatha = "مَ", withDamma = "مُ", withKasra = "مِ",
            soundFatha = "مَ (مَوْز)", soundDamma = "مُ (مُعَلِّم)", soundKasra = "مِ (مِقَصّ)",
            tracingPoints = listOf(Pair(70f, 45f), Pair(45f, 35f), Pair(45f, 55f), Pair(70f, 55f), Pair(70f, 85f))
        ),
        ArabicLetter(
            letter = "ن",
            name = "نُون",
            word = "نَمِر",
            emoji = "🐯",
            colorHex = "#FF5722", // Deep Tangerine
            isolated = "ن", initial = "نَـ", medial = "ـنَـ", final = "ـنَ",
            withFatha = "نَ", withDamma = "نُ", withKasra = "نِ",
            soundFatha = "نَ (نَحْلَة)", soundDamma = "نُ (نُجُوم)", soundKasra = "نِ (نِسْر)",
            tracingPoints = listOf(Pair(25f, 40f), Pair(25f, 75f), Pair(75f, 75f), Pair(75f, 40f), Pair(50f, 25f))
        ),
        ArabicLetter(
            letter = "هـ",
            name = "هَاء",
            word = "هَرَم",
            emoji = "🔺",
            colorHex = "#00E676", // Bright Green
            isolated = "هـ", initial = "هَـ", medial = "ـهَـ", final = "ـهَ",
            withFatha = "هَ", withDamma = "هُ", withKasra = "هِ",
            soundFatha = "هَ (هَدِيَّة)", soundDamma = "هُ (هُدْهُد)", soundKasra = "هِ (هِلَال)",
            tracingPoints = listOf(Pair(70f, 50f), Pair(40f, 35f), Pair(40f, 65f), Pair(55f, 50f), Pair(70f, 50f))
        ),
        ArabicLetter(
            letter = "و",
            name = "وَاو",
            word = "وَرْدَة",
            emoji = "🌹",
            colorHex = "#E91E63", // Deep Rose Pink
            isolated = "و", initial = "وَـ", medial = "ـوَـ", final = "ـوَ",
            withFatha = "وَ", withDamma = "وُ", withKasra = "وِ",
            soundFatha = "وَ (وَرْدَة)", soundDamma = "وُ (وُضُوء)", soundKasra = "وِ (وِشَاح)",
            tracingPoints = listOf(Pair(55f, 40f), Pair(35f, 40f), Pair(35f, 55f), Pair(55f, 55f), Pair(70f, 80f))
        ),
        ArabicLetter(
            letter = "ي",
            name = "يَاء",
            word = "يَد",
            emoji = "🖐️",
            colorHex = "#00B0FF", // Cheerful sky blue
            isolated = "ي", initial = "يَـ", medial = "ـيَـ", final = "ـيَ",
            withFatha = "يَ", withDamma = "يُ", withKasra = "يِ",
            soundFatha = "يَ (يَد)", soundDamma = "يُ (يُوسُفِيّ)", soundKasra = "يِ (يَنَايِر)",
            tracingPoints = listOf(Pair(75f, 40f), Pair(50f, 30f), Pair(35f, 45f), Pair(50f, 65f), Pair(75f, 65f), Pair(45f, 85f), Pair(55f, 85f))
        )
    )
}
