package com.example.data.content

data class AlphabetItem(
    val letter: String,
    val lowercase: String,
    val word: String,
    val islamicHint: String,
    val phonetic: String,
    val accentHex: Long,
)

data class NumberItem(
    val value: Int,
    val wordId: String,
    val arabicNumeral: String,
    val wordAr: String,
    val wordEn: String,
    val accentHex: Long,
)

enum class CountingObjectKind(val label: String, val accentHex: Long) {
    STAR("bintang", 0xFFD9A74A),
    HEART("hati", 0xFFBD5B4C),
    LEAF("daun", 0xFF5F7D65),
    FLOWER("bunga", 0xFFA66B8A),
    DROP("tetes air", 0xFF3E788A),
    BOOK("buku", 0xFF5E6F9E),
}

enum class MathOp(val symbol: String) {
    ADD("+"),
    SUB("−"),
}

data class CountingProblem(
    val id: String,
    val firstCount: Int,
    val secondCount: Int,
    val op: MathOp,
    val objectKind: CountingObjectKind,
    val questionText: String,
) {
    val answer: Int = when (op) {
        MathOp.ADD -> firstCount + secondCount
        MathOp.SUB -> (firstCount - secondCount).coerceAtLeast(0)
    }

    val choices: List<Int>
        get() {
            val base = mutableSetOf(answer)
            listOf(answer - 2, answer - 1, answer + 1, answer + 2, answer + 3).forEach { c ->
                if (c in 1..15 && base.size < 4) base.add(c)
            }
            var next = 1
            while (base.size < 4) {
                base.add(next++)
            }
            return base.sorted()
        }
}

object AlphabetNumbersData {
    val alphabet: List<AlphabetItem> = listOf(
        AlphabetItem("A", "a", "Apel", "Juga awal kata Allah & Alhamdulillah", "A", 0xFFBD5B4C),
        AlphabetItem("B", "b", "Buku", "Ucapkan Bismillah sebelum membaca", "Be", 0xFF5F7D65),
        AlphabetItem("C", "c", "Cahaya", "Anak Muslim selalu ceria belajar", "Ce", 0xFFC28E2E),
        AlphabetItem("D", "d", "Doa", "Yuk berdoa sebelum dan sesudah makan", "De", 0xFF426D7C),
        AlphabetItem("E", "e", "Emas", "Berbuat baik seperti harta yang mulia", "E", 0xFFB37E20),
        AlphabetItem("F", "f", "Fajar", "Waktu salat Subuh saat fajar tiba", "Ef", 0xFF5F7D65),
        AlphabetItem("G", "g", "Gajah", "Hewan besar ciptaan Allah", "Ge", 0xFF6B705C),
        AlphabetItem("H", "h", "Hujan", "Hujan adalah berkah dari langit", "Ha", 0xFF3E788A),
        AlphabetItem("I", "i", "Ibu", "Sayangilah ibu dan ayah setiap hari", "I", 0xFFA65558),
        AlphabetItem("J", "j", "Jari", "Jari tangan kita membantu berhitung", "Je", 0xFF576B3E),
        AlphabetItem("K", "k", "Kurma", "Buah manis sunnah Rasulullah", "Ka", 0xFF8C6239),
        AlphabetItem("L", "l", "Lentera", "Lentera menerangi rumah saat malam", "El", 0xFFC28E2E),
        AlphabetItem("M", "m", "Masjid", "Rumah Allah tempat kita beribadah", "Em", 0xFF425C47),
        AlphabetItem("N", "n", "Nabi", "Kita meneladani akhlak mulia Nabi", "En", 0xFF5F7D65),
        AlphabetItem("O", "o", "Obat", "Allah yang memberi kesembuhan", "O", 0xFF426D7C),
        AlphabetItem("P", "p", "Pohon", "Pohon memberi udara sejuk untuk kita", "Pe", 0xFF3E705D),
        AlphabetItem("Q", "q", "Qur’an", "Kitab suci umat Islam yang indah", "Ki", 0xFF5F7D65),
        AlphabetItem("R", "r", "Rumah", "Rumah bersih membuat hati nyaman", "Er", 0xFFA86441),
        AlphabetItem("S", "s", "Salam", "Assalamu’alaikum sapaan penuh doa", "Es", 0xFFC28E2E),
        AlphabetItem("T", "t", "Tangan", "Makan dan minum gunakan tangan kanan", "Te", 0xFF576B3E),
        AlphabetItem("U", "u", "Ustadzah", "Guru ramah yang mengajari kita mengaji", "U", 0xFF6B588C),
        AlphabetItem("V", "v", "Vas Bunga", "Bunga warna-warni sangat cantik", "Ve", 0xFFA65558),
        AlphabetItem("W", "w", "Wudu", "Berwudu sebelum melaksanakan salat", "We", 0xFF347470),
        AlphabetItem("X", "x", "Xilofon", "Alat musik ketuk berbunyi ceria", "Eks", 0xFF7D6352),
        AlphabetItem("Y", "y", "Yatim", "Anak baik suka berbagi dan menyayangi", "Ye", 0xFF5F7D65),
        AlphabetItem("Z", "z", "Zakat", "Berbagi kepada teman yang membutuhkan", "Zet", 0xFFC28E2E),
    )

    val numbers: List<NumberItem> = listOf(
        NumberItem(1, "Satu", "١", "Wahid", "One", 0xFF5F7D65),
        NumberItem(2, "Dua", "٢", "Itsnan", "Two", 0xFFC28E2E),
        NumberItem(3, "Tiga", "٣", "Tsalatsah", "Three", 0xFF426D7C),
        NumberItem(4, "Empat", "٤", "Arba’ah", "Four", 0xFFA86441),
        NumberItem(5, "Lima", "٥", "Khamsah", "Five", 0xFF3E705D),
        NumberItem(6, "Enam", "٦", "Sittah", "Six", 0xFF6B588C),
        NumberItem(7, "Tujuh", "٧", "Sab’ah", "Seven", 0xFFB37E20),
        NumberItem(8, "Delapan", "٨", "Tsamaniyah", "Eight", 0xFF347470),
        NumberItem(9, "Sembilan", "٩", "Tis’ah", "Nine", 0xFFA65558),
        NumberItem(10, "Sepuluh", "١٠", "‘Asyarah", "Ten", 0xFF5F7D65),
        NumberItem(11, "Sebelas", "١١", "Ahada ‘Asyar", "Eleven", 0xFF426D7C),
        NumberItem(12, "Dua Belas", "١٢", "Itsna ‘Asyar", "Twelve", 0xFFC28E2E),
        NumberItem(13, "Tiga Belas", "١٣", "Tsalatsata ‘Asyar", "Thirteen", 0xFF576B3E),
        NumberItem(14, "Empat Belas", "١٤", "Arba’ata ‘Asyar", "Fourteen", 0xFF8C6239),
        NumberItem(15, "Lima Belas", "١٥", "Khamsata ‘Asyar", "Fifteen", 0xFF3E705D),
        NumberItem(16, "Enam Belas", "١٦", "Sittata ‘Asyar", "Sixteen", 0xFF6B588C),
        NumberItem(17, "Tujuh Belas", "١٧", "Sab’ata ‘Asyar", "Seventeen", 0xFFB37E20),
        NumberItem(18, "Delapan Belas", "١٨", "Tsamaniyata ‘Asyar", "Eighteen", 0xFF347470),
        NumberItem(19, "Sembilan Belas", "١٩", "Tis’ata ‘Asyar", "Nineteen", 0xFFA65558),
        NumberItem(20, "Dua Puluh", "٢٠", "‘Isyrun", "Twenty", 0xFF425C47),
    )

    val countingProblems: List<CountingProblem> = listOf(
        CountingProblem("c1", 1, 1, MathOp.ADD, CountingObjectKind.STAR, "1 bintang ditambah 1 bintang = ?"),
        CountingProblem("c2", 2, 1, MathOp.ADD, CountingObjectKind.LEAF, "2 daun ditambah 1 daun = ?"),
        CountingProblem("c3", 2, 2, MathOp.ADD, CountingObjectKind.HEART, "2 hati ditambah 2 hati = ?"),
        CountingProblem("c4", 3, 2, MathOp.ADD, CountingObjectKind.FLOWER, "3 bunga ditambah 2 bunga = ?"),
        CountingProblem("c5", 4, 2, MathOp.ADD, CountingObjectKind.BOOK, "4 buku ditambah 2 buku = ?"),
        CountingProblem("c6", 3, 1, MathOp.SUB, CountingObjectKind.DROP, "3 tetes air dikurangi 1 = ?"),
        CountingProblem("c7", 4, 1, MathOp.SUB, CountingObjectKind.STAR, "4 bintang dikurangi 1 = ?"),
        CountingProblem("c8", 5, 2, MathOp.SUB, CountingObjectKind.LEAF, "5 daun dikurangi 2 daun = ?"),
        CountingProblem("c9", 4, 3, MathOp.ADD, CountingObjectKind.STAR, "4 bintang ditambah 3 bintang = ?"),
        CountingProblem("c10", 5, 3, MathOp.ADD, CountingObjectKind.BOOK, "5 buku ditambah 3 buku = ?"),
        CountingProblem("c11", 6, 2, MathOp.SUB, CountingObjectKind.FLOWER, "6 bunga dikurangi 2 bunga = ?"),
        CountingProblem("c12", 5, 4, MathOp.ADD, CountingObjectKind.HEART, "5 hati ditambah 4 hati = ?"),
    )
}
