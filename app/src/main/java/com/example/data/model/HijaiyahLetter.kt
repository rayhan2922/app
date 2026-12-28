package com.example.data.model

enum class HarakatType(val label: String, val symbol: String) {
    BASE("Asli", ""),
    FATHAH("Fathah (A)", "ـَ"),
    KASRAH("Kasrah (I)", "ـِ"),
    DHAMMAH("Dhammah (U)", "ـُ"),
}

data class HijaiyahLetter(
    val id: String,
    val order: Int,
    val arabic: String,
    val name: String,
    val fathahForm: String,
    val fathahSound: String,
    val kasrahForm: String,
    val kasrahSound: String,
    val dhammaForm: String,
    val dhammaSound: String,
    val makhrajTip: String,
    val exampleArabic: String,
    val exampleReading: String,
    val exampleMeaning: String,
    val groupLabel: String,
    val speechBaseAr: String,
    val speechBaseId: String,
) {
    fun displayGlyph(harakat: HarakatType): String = when (harakat) {
        HarakatType.BASE -> arabic
        HarakatType.FATHAH -> fathahForm
        HarakatType.KASRAH -> kasrahForm
        HarakatType.DHAMMAH -> dhammaForm
    }

    fun readingLabel(harakat: HarakatType): String = when (harakat) {
        HarakatType.BASE -> name
        HarakatType.FATHAH -> fathahSound
        HarakatType.KASRAH -> kasrahSound
        HarakatType.DHAMMAH -> dhammaSound
    }

    fun speechArabic(harakat: HarakatType): String = when (harakat) {
        HarakatType.BASE -> speechBaseAr
        HarakatType.FATHAH -> fathahForm
        HarakatType.KASRAH -> kasrahForm
        HarakatType.DHAMMAH -> dhammaForm
    }

    fun speechIndonesian(harakat: HarakatType): String = when (harakat) {
        HarakatType.BASE -> speechBaseId
        HarakatType.FATHAH -> fathahSound
        HarakatType.KASRAH -> kasrahSound
        HarakatType.DHAMMAH -> dhammaSound
    }
}

object HijaiyahData {
    val letters: List<HijaiyahLetter> = listOf(
        HijaiyahLetter("alif", 1, "ا", "Alif", "أَ", "A", "إِ", "I", "أُ", "U", "Keluar dari rongga mulut dengan ringan", "أَسَدٌ", "Asadun", "Singa", "Rongga Mulut", "ألف", "Alif"),
        HijaiyahLetter("ba", 2, "ب", "Ba", "بَ", "Ba", "بِ", "Bi", "بُ", "Bu", "Merapatkan dua bibir lalu dibuka lembut", "بَابٌ", "Baabun", "Pintu", "Dua Bibir", "باء", "Ba"),
        HijaiyahLetter("ta", 3, "ت", "Ta", "تَ", "Ta", "تِ", "Ti", "تُ", "Tu", "Ujung lidah menyentuh pangkal gigi atas", "تُمْرٌ", "Tamrun", "Kurma", "Ujung Lidah", "تاء", "Ta"),
        HijaiyahLetter("tsa", 4, "ث", "Tsa", "ثَ", "Tsa", "ثِ", "Tsi", "ثُ", "Tsu", "Ujung lidah sedikit di antara gigi depan", "ثَوْبٌ", "Tsaubun", "Baju", "Ujung Lidah", "ثاء", "Tsa"),
        HijaiyahLetter("jim", 5, "ج", "Jim", "جَ", "Ja", "جِ", "Ji", "جُ", "Ju", "Tengah lidah menyentuh langit-langit atas", "جَمَلٌ", "Jamalun", "Unta", "Tengah Lidah", "جيم", "Jim"),
        HijaiyahLetter("ha", 6, "ح", "Ha", "حَ", "Ha", "حِ", "Hi", "حُ", "Hu", "Tengah tenggorokan, berdesis lembut bersih", "حَلِيبٌ", "Haliibun", "Susu", "Tenggorokan", "حاء", "Ha bersih"),
        HijaiyahLetter("kha", 7, "خ", "Kho", "خَ", "Kho", "خِ", "Khi", "خُ", "Khu", "Atas tenggorokan dengan suara agak tebal", "خُبْزٌ", "Khubzun", "Roti", "Tenggorokan", "خاء", "Kho"),
        HijaiyahLetter("dal", 8, "د", "Dal", "دَ", "Da", "دِ", "Di", "دُ", "Du", "Ujung lidah bertemu pangkal gigi seri atas", "دِيكٌ", "Diikun", "Ayam Jantan", "Ujung Lidah", "دال", "Dal"),
        HijaiyahLetter("dzal", 9, "ذ", "Dzal", "ذَ", "Dza", "ذِ", "Dzi", "ذُ", "Dzu", "Ujung lidah di ujung gigi seri atas, lembut", "ذَهَبٌ", "Dzahabun", "Emas", "Ujung Lidah", "ذال", "Dzal"),
        HijaiyahLetter("ra", 10, "ر", "Ra", "رَ", "Ro", "رِ", "Ri", "رُ", "Ru", "Ujung lidah bergetar ringan di langit-langit", "رُمَّانٌ", "Rummaanun", "Delima", "Ujung Lidah", "راء", "Ro"),
        HijaiyahLetter("zai", 11, "ز", "Zai", "زَ", "Za", "زِ", "Zi", "زُ", "Zu", "Ujung lidah dekat gigi bawah dengan dengung", "زَهْرَةٌ", "Zahratun", "Bunga", "Ujung Lidah", "زاي", "Zai"),
        HijaiyahLetter("sin", 12, "س", "Sin", "سَ", "Sa", "سِ", "Si", "سُ", "Su", "Desis tipis halus di antara gigi depan", "سَمَكٌ", "Samakun", "Ikan", "Ujung Lidah", "سين", "Sin"),
        HijaiyahLetter("syin", 13, "ش", "Syin", "شَ", "Sya", "شِ", "Syi", "شُ", "Syu", "Udara menyebar lembut dari tengah lidah", "شَمْسٌ", "Syamsun", "Matahari", "Tengah Lidah", "شين", "Syin"),
        HijaiyahLetter("shad", 14, "ص", "Shod", "صَ", "Sho", "صِ", "Shi", "صُ", "Shu", "Desis tebal dengan lidah terangkat ke belakang", "صَبَاحٌ", "Shabaahun", "Pagi", "Huruf Tebal", "صاد", "Shod"),
        HijaiyahLetter("dhad", 15, "ض", "Dhod", "ضَ", "Dho", "ضِ", "Dhi", "ضُ", "Dhu", "Tepi lidah menempel lembut pada geraham atas", "ضِفْدَعٌ", "Dhifda'un", "Katak", "Huruf Tebal", "ضاد", "Dhod"),
        HijaiyahLetter("tha", 16, "ط", "Tho", "طَ", "Tho", "طِ", "Thi", "طُ", "Thu", "Ujung lidah kuat di pangkal gigi atas, tebal", "طَائِرٌ", "Thaa-irun", "Burung", "Huruf Tebal", "طاء", "Tho"),
        HijaiyahLetter("zha", 17, "ظ", "Zho", "ظَ", "Zho", "ظِ", "Zhi", "ظُ", "Zhu", "Ujung lidah di gigi atas dengan suara tebal", "ظِلٌّ", "Zhillun", "Bayangan", "Huruf Tebal", "ظاء", "Zho"),
        HijaiyahLetter("ain", 18, "ع", "Ain", "عَ", "'A", "عِ", "'I", "عُ", "'U", "Dari tengah tenggorokan, jernih dan mengalir", "عَسَلٌ", "'Asalun", "Madu", "Tenggorokan", "عين", "Ain"),
        HijaiyahLetter("ghain", 19, "غ", "Ghain", "غَ", "Gho", "غِ", "Ghi", "غُ", "Ghu", "Dari atas tenggorokan seperti bunyi 'gh' lembut", "غَزَالٌ", "Ghazaalun", "Rusa", "Tenggorokan", "غين", "Ghain"),
        HijaiyahLetter("fa", 20, "ف", "Fa", "فَ", "Fa", "فِ", "Fi", "فُ", "Fu", "Ujung gigi atas menyentuh bibir bawah lembut", "فِيلٌ", "Fiilun", "Gajah", "Dua Bibir", "فاء", "Fa"),
        HijaiyahLetter("qaf", 21, "ق", "Qof", "قَ", "Qo", "قِ", "Qi", "قُ", "Qu", "Pangkal lidah paling belakang, suara mantap", "قَمَرٌ", "Qamarun", "Bulan", "Huruf Tebal", "قاف", "Qof"),
        HijaiyahLetter("kaf", 22, "ك", "Kaf", "كَ", "Ka", "كِ", "Ki", "كُ", "Ku", "Pangkal lidah agak maju dari huruf Qof", "كِتَابٌ", "Kitaabun", "Buku", "Pangkal Lidah", "كاف", "Kaf"),
        HijaiyahLetter("lam", 23, "ل", "Lam", "لَ", "La", "لِ", "Li", "لُ", "Lu", "Tepi lidah menyentuh gusi atas dengan ringan", "لَبَنٌ", "Labanun", "Susu", "Ujung Lidah", "لام", "Lam"),
        HijaiyahLetter("mim", 24, "م", "Mim", "مَ", "Ma", "مِ", "Mi", "مُ", "Mu", "Rapatkan kedua bibir dengan lembut berdengung", "مَوْزٌ", "Mauzun", "Pisang", "Dua Bibir", "ميم", "Mim"),
        HijaiyahLetter("nun", 25, "ن", "Nun", "نَ", "Na", "نِ", "Ni", "نُ", "Nu", "Ujung lidah di gusi atas dengan dengung halus", "نَجْمٌ", "Najmun", "Bintang", "Ujung Lidah", "نون", "Nun"),
        HijaiyahLetter("waw", 26, "و", "Wau", "وَ", "Wa", "وِ", "Wi", "وُ", "Wu", "Memonyongkan kedua bibir membentuk huruf O", "وَرْدَةٌ", "Wardatun", "Mawar", "Dua Bibir", "واو", "Wau"),
        HijaiyahLetter("haa", 27, "ه", "Ha", "هَ", "Ha", "هِ", "Hi", "هُ", "Hu", "Dari pangkal tenggorokan paling bawah, lega", "هِلَالٌ", "Hilaalun", "Bulan Sabit", "Tenggorokan", "هاء", "Ha besar"),
        HijaiyahLetter("lamalif", 28, "لا", "Lam Alif", "لَا", "Laa", "لِي", "Lii", "لُو", "Luu", "Gabungan huruf Lam dan Alif, dibaca panjang", "لَابِسٌ", "Laabisun", "Memakai", "Huruf Gabung", "لام ألف", "Lam Alif"),
        HijaiyahLetter("hamzah", 29, "ء", "Hamzah", "أَ", "A", "إِ", "I", "أُ", "U", "Putus singkat jelas dari pangkal tenggorokan", "مَاءٌ", "Maa-un", "Air", "Tenggorokan", "همزة", "Hamzah"),
        HijaiyahLetter("ya", 30, "ي", "Ya", "يَ", "Ya", "يِ", "Yi", "يُ", "Yu", "Tengah lidah terangkat ringan tanpa menempel", "يَدٌ", "Yadun", "Tangan", "Tengah Lidah", "ياء", "Ya"),
    )
}
