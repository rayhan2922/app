package com.example.data.content

data class ColorItem(
    val id: String,
    val nameId: String,
    val nameEn: String,
    val colorHex: Long,
    val example: String,
    val isLightColor: Boolean = false,
)

enum class ShapeKind {
    CIRCLE,
    SQUARE,
    RECTANGLE,
    TRIANGLE,
    STAR,
    HEART,
    OVAL,
    CRESCENT,
}

data class ShapeItem(
    val id: String,
    val kind: ShapeKind,
    val nameId: String,
    val nameEn: String,
    val example: String,
    val colorHex: Long,
)

data class IslamicFactItem(
    val id: String,
    val category: String,
    val order: Int,
    val title: String,
    val arabic: String? = null,
    val description: String,
)

data class DailyPrayerItem(
    val id: String,
    val title: String,
    val occasion: String,
    val arabic: String,
    val latin: String,
    val meaning: String,
)

data class StepGuideItem(
    val id: String,
    val category: String,
    val order: Int,
    val title: String,
    val subtitle: String,
    val readingLatin: String? = null,
    val readingMeaning: String? = null,
)

data class AkhlakItem(
    val id: String,
    val title: String,
    val virtue: String,
    val scenarioQuestion: String,
    val goodChoice: String,
    val badChoice: String,
    val encouragement: String,
)

data class EnglishVocabItem(
    val id: String,
    val category: String,
    val english: String,
    val indonesian: String,
    val phoneticHint: String,
    val exampleSentence: String,
    val accentHex: Long,
)

object ColorsIslamData {
    val colors: List<ColorItem> = listOf(
        ColorItem("sage", "Hijau Sage", "Sage Green", 0xFF5F7D65, "Seperti daun zaitun yang teduh"),
        ColorItem("merah", "Merah", "Red", 0xFFCC584C, "Seperti buah apel dan delima"),
        ColorItem("emas", "Kuning Emas", "Gold", 0xFFD9A74A, "Seperti cahaya bintang malam"),
        ColorItem("biru", "Biru", "Blue", 0xFF4C86A8, "Seperti langit cerah pagi hari"),
        ColorItem("oranye", "Oranye", "Orange", 0xFFE0853E, "Seperti jeruk segar dan senja"),
        ColorItem("ungu", "Ungu", "Purple", 0xFF7D63A1, "Seperti buah anggur yang manis"),
        ColorItem("merah_muda", "Merah Muda", "Pink", 0xFFD97D96, "Seperti bunga mawar yang cantik"),
        ColorItem("cokelat", "Cokelat", "Brown", 0xFF8C6239, "Seperti kurma dan batang pohon"),
        ColorItem("putih", "Putih", "White", 0xFFFFFFFF, "Seperti awan bersih dan kapas", isLightColor = true),
        ColorItem("hitam", "Hitam", "Black", 0xFF282E2A, "Seperti malam berbintang"),
    )

    val shapes: List<ShapeItem> = listOf(
        ShapeItem("circle", ShapeKind.CIRCLE, "Lingkaran", "Circle", "Bulat seperti bola dan bulan purnama", 0xFFD9A74A),
        ShapeItem("square", ShapeKind.SQUARE, "Persegi", "Square", "Empat sisi sama panjang seperti jendela", 0xFF5F7D65),
        ShapeItem("rectangle", ShapeKind.RECTANGLE, "Persegi Panjang", "Rectangle", "Bentuk seperti sajadah dan buku", 0xFF4C86A8),
        ShapeItem("triangle", ShapeKind.TRIANGLE, "Segitiga", "Triangle", "Punya tiga sudut seperti atap rumah", 0xFFCC584C),
        ShapeItem("star", ShapeKind.STAR, "Bintang", "Star", "Bersinar indah di langit malam", 0xFFC28E2E),
        ShapeItem("heart", ShapeKind.HEART, "Hati", "Heart", "Lambang kasih sayang keluarga", 0xFFD97D96),
        ShapeItem("oval", ShapeKind.OVAL, "Oval", "Oval", "Lonjong seperti buah telur", 0xFF7D63A1),
        ShapeItem("crescent", ShapeKind.CRESCENT, "Bulan Sabit", "Crescent", "Simbol indah di atas kubah masjid", 0xFF425C47),
    )

    val islamicCategories = listOf("Rukun Islam", "Rukun Iman", "Salat Wajib", "Asmaul Husna")

    val islamicFacts: List<IslamicFactItem> = listOf(
        // Rukun Islam (5)
        IslamicFactItem("ri1", "Rukun Islam", 1, "Syahadat", "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ", "Bersaksi tiada Tuhan selain Allah dan Nabi Muhammad utusan Allah."),
        IslamicFactItem("ri2", "Rukun Islam", 2, "Salat", null, "Melaksanakan salat wajib 5 waktu setiap hari."),
        IslamicFactItem("ri3", "Rukun Islam", 3, "Zakat", null, "Berbagi kebaikan kepada orang yang membutuhkan."),
        IslamicFactItem("ri4", "Rukun Islam", 4, "Puasa", null, "Berpuasa di bulan Ramadan dengan penuh sabar."),
        IslamicFactItem("ri5", "Rukun Islam", 5, "Haji", null, "Beribadah ke Baitullah Makkah bagi yang mampu."),

        // Rukun Iman (6)
        IslamicFactItem("im1", "Rukun Iman", 1, "Iman kepada Allah", null, "Percaya bahwa Allah Maha Pencipta seluruh alam."),
        IslamicFactItem("im2", "Rukun Iman", 2, "Iman kepada Malaikat", null, "Percaya malaikat selalu taat menjalankan perintah Allah."),
        IslamicFactItem("im3", "Rukun Iman", 3, "Iman kepada Kitab Allah", null, "Al-Qur’an adalah kitab petunjuk bagi umat Islam."),
        IslamicFactItem("im4", "Rukun Iman", 4, "Iman kepada Rasul", null, "Nabi Muhammad SAW adalah teladan mulia bagi kita."),
        IslamicFactItem("im5", "Rukun Iman", 5, "Iman kepada Hari Akhir", null, "Setiap amal baik kita kelak mendapat pahala dari Allah."),
        IslamicFactItem("im6", "Rukun Iman", 6, "Iman kepada Qada & Qadar", null, "Selalu bersyukur dan sabar atas ketetapan Allah."),

        // Salat Wajib (5)
        IslamicFactItem("sw1", "Salat Wajib", 1, "Subuh (2 Rakaat)", null, "Dilaksanakan di pagi hari saat fajar terbit."),
        IslamicFactItem("sw2", "Salat Wajib", 2, "Zuhur (4 Rakaat)", null, "Dilaksanakan saat tengah hari."),
        IslamicFactItem("sw3", "Salat Wajib", 3, "Asar (4 Rakaat)", null, "Dilaksanakan di waktu sore hari."),
        IslamicFactItem("sw4", "Salat Wajib", 4, "Magrib (3 Rakaat)", null, "Dilaksanakan saat matahari terbenam."),
        IslamicFactItem("sw5", "Salat Wajib", 5, "Isya (4 Rakaat)", null, "Dilaksanakan pada malam hari sebelum tidur."),

        // Asmaul Husna Pilihan Anak (6)
        IslamicFactItem("ah1", "Asmaul Husna", 1, "Ar-Rahman", "الرَّحْمَنُ", "Allah Maha Pengasih kepada semua makhluk."),
        IslamicFactItem("ah2", "Asmaul Husna", 2, "Ar-Rahim", "الرَّحِيمُ", "Allah Maha Penyayang yang penuh kelembutan."),
        IslamicFactItem("ah3", "Asmaul Husna", 3, "Al-Malik", "الْمَلِكُ", "Allah Maha Merajai langit dan bumi."),
        IslamicFactItem("ah4", "Asmaul Husna", 4, "As-Salam", "السَّلَامُ", "Allah Maha Memberi keselamatan dan kedamaian."),
        IslamicFactItem("ah5", "Asmaul Husna", 5, "Al-Khaliq", "الْخَالِقُ", "Allah Maha Pencipta seluruh alam semesta."),
        IslamicFactItem("ah6", "Asmaul Husna", 6, "As-Sami’", "السَّمِيعُ", "Allah Maha Mendengar setiap doa kita."),
    )

    val dailyPrayers: List<DailyPrayerItem> = listOf(
        DailyPrayerItem(
            "doa1", "Doa Sebelum Makan", "Saat akan makan & minum",
            "اللَّهُمَّ بَارِكْ لَنَا فِيمَا رَزَقْتَنَا وَقِنَا عَذَابَ النَّارِ",
            "Allahumma baarik lanaa fiimaa razaqtanaa wa qinaa ‘adzaaban naar.",
            "Ya Allah, berkahilah rezeki yang Engkau berikan kepada kami dan peliharalah kami dari siksa api neraka.",
        ),
        DailyPrayerItem(
            "doa2", "Doa Sesudah Makan", "Setelah selesai makan",
            "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ",
            "Alhamdulillahilladzii ath-‘amanaa wa saqaanaa wa ja’alanaa muslimiin.",
            "Segala puji bagi Allah yang telah memberi kami makan dan minum serta menjadikan kami muslim.",
        ),
        DailyPrayerItem(
            "doa3", "Doa Sebelum Tidur", "Malam hari saat akan tidur",
            "بِسْمِكَ اللَّهُمَّ أَحْيَا وَبِسْمِكَ أَمُوتُ",
            "Bismika Allahumma ahyaa wa bismika amuut.",
            "Dengan nama-Mu ya Allah aku hidup dan dengan nama-Mu aku mati.",
        ),
        DailyPrayerItem(
            "doa4", "Doa Bangun Tidur", "Saat membuka mata di pagi hari",
            "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            "Alhamdulillahilladzii ahyaanaa ba’da maa amaatanaa wa ilaihin nusyuur.",
            "Segala puji bagi Allah yang menghidupkan kami kembali setelah mematikan kami, dan kepada-Nya kami kembali.",
        ),
        DailyPrayerItem(
            "doa5", "Doa Sebelum Belajar", "Sebelum mulai mengaji & belajar",
            "رَبِّ زِدْنِي عِلْمًا وَارْزُقْنِي فَهْمًا",
            "Rabbi zidnii ‘ilmaa warzuqnii fahmaa.",
            "Ya Allah, tambahkanlah ilmuku dan berikanlah aku pemahaman yang baik.",
        ),
        DailyPrayerItem(
            "doa6", "Doa Untuk Orang Tua", "Setiap selesai salat & kapan saja",
            "رَبِّ اغْفِرْ لِي وَلِوَالِدَيَّ وَارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            "Rabbighfir lii wa liwaalidayya warhamhumaa kamaa rabbayaanii shaghiiraa.",
            "Ya Allah, ampunilah dosaku dan dosa kedua orang tuaku, sayangilah mereka seperti mereka menyayangiku waktu kecil.",
        ),
        DailyPrayerItem(
            "doa7", "Doa Masuk Kamar Mandi", "Sebelum melangkahkan kaki kiri",
            "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ",
            "Allahumma innii a’uudzu bika minal khubutsi wal khabaa-its.",
            "Ya Allah, aku berlindung kepada-Mu dari godaan setan laki-laki dan perempuan.",
        ),
        DailyPrayerItem(
            "doa8", "Doa Keluar Kamar Mandi", "Saat melangkahkan kaki kanan keluar",
            "غُفْرَانَكَ الْحَمْدُ لِلَّهِ الَّذِي أَذْهَبَ عَنِّي الْأَذَى وَعَافَانِي",
            "Ghufraanaka. Alhamdulillahilladzii adzhaba ‘annil adzaa wa ‘aafaanii.",
            "Aku memohon ampun-Mu. Segala puji bagi Allah yang telah menghilangkan kotoran dariku dan menyehatkanku.",
        ),
        DailyPrayerItem(
            "doa9", "Doa Keluar Rumah", "Saat akan berangkat bermain atau sekolah",
            "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            "Bismillaahi tawakkaltu ‘alallaahi wa laa haula wa laa quwwata illaa billaah.",
            "Dengan nama Allah, aku berserah diri kepada Allah. Tiada daya dan kekuatan kecuali dengan pertolongan Allah.",
        ),
        DailyPrayerItem(
            "doa10", "Doa Masuk Masjid", "Melangkah dengan kaki kanan",
            "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ",
            "Allahummaftah lii abwaaba rahmatik.",
            "Ya Allah, bukakanlah untukku pintu-pintu rahmat-Mu.",
        ),
        DailyPrayerItem(
            "doa11", "Doa Keluar Masjid", "Melangkah dengan kaki kiri",
            "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ",
            "Allahumma innii as-aluka min fadhlik.",
            "Ya Allah, sesungguhnya aku memohon karunia dari-Mu.",
        ),
        DailyPrayerItem(
            "doa12", "Doa Kebaikan Dunia Akhirat", "Doa sapu jagat pilihan",
            "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            "Rabbanaa aatinaa fid-dunyaa hasanatan wa fil aakhirati hasanatan wa qinaa ‘adzaaban naar.",
            "Ya Tuhan kami, berilah kami kebaikan di dunia dan di akhirat, serta lindungilah kami dari siksa api neraka.",
        ),
    )

    val wuduSteps: List<StepGuideItem> = listOf(
        StepGuideItem("w1", "wudu", 1, "Niat & Basmalah", "Ucapkan Bismillah di dalam hati dan lisan sebelum mulai berwudu.", "Bismillaahir-rahmaanir-rahiim", "Dengan nama Allah Yang Maha Pengasih lagi Maha Penyayang"),
        StepGuideItem("w2", "wudu", 2, "Mencuci Kedua Tangan", "Cuci kedua telapak tangan hingga pergelangan sebanyak 3 kali."),
        StepGuideItem("w3", "wudu", 3, "Berkumur-kumur", "Bersihkan mulut dengan berkumur lembut sebanyak 3 kali."),
        StepGuideItem("w4", "wudu", 4, "Membasuh Hidung", "Hirup sedikit air lalu keluarkan perlahan sebanyak 3 kali."),
        StepGuideItem("w5", "wudu", 5, "Membasuh Wajah", "Basuh seluruh wajah dari dahi sampai dagu sebanyak 3 kali."),
        StepGuideItem("w6", "wudu", 6, "Membasuh Kedua Lengan", "Basuh tangan kanan lalu kiri dari jari hingga siku 3 kali."),
        StepGuideItem("w7", "wudu", 7, "Mengusap Sebagian Kepala", "Usap kepala lembut dari depan ke belakang dengan tangan basah."),
        StepGuideItem("w8", "wudu", 8, "Mengusap Kedua Telinga", "Usap bagian dalam dan luar kedua telinga dengan lembut."),
        StepGuideItem("w9", "wudu", 9, "Membasuh Kedua Kaki", "Basuh kaki kanan lalu kiri sampai mata kaki sebanyak 3 kali.", "Asyhadu allaa ilaaha illallaah", "Bersyukur selesai berwudu dan siap salat"),
    )

    val salatSteps: List<StepGuideItem> = listOf(
        StepGuideItem("s1", "salat", 1, "Niat & Takbiratul Ihram", "Berdiri tegak menghadap kiblat, angkat kedua tangan sejajar telinga.", "Allahu Akbar", "Allah Maha Besar"),
        StepGuideItem("s2", "salat", 2, "Berdiri & Membaca Al-Fatihah", "Tangan kanan bersedekap di atas tangan kiri di dada.", "Bismillaahir-rahmaanir-rahiim...", "Membaca Surah Al-Fatihah dengan tenang"),
        StepGuideItem("s3", "salat", 3, "Rukuk", "Membungkukkan badan lurus, telapak tangan memegang lutut.", "Subhaana rabbiyal ‘azhiim", "Maha Suci Tuhanku Yang Maha Agung (3x)"),
        StepGuideItem("s4", "salat", 4, "I’tidal", "Bangun tegak kembali dari rukuk dengan tenang.", "Sami’allaahu liman hamidah", "Allah mendengar orang yang memuji-Nya"),
        StepGuideItem("s5", "salat", 5, "Sujud", "Dahi, hidung, kedua telapak tangan, lutut, dan jari kaki menempel lantai.", "Subhaana rabbiyal a’laa", "Maha Suci Tuhanku Yang Maha Tinggi (3x)"),
        StepGuideItem("s6", "salat", 6, "Duduk Antara Dua Sujud", "Duduk tenang sebentar sambil memohon kebaikan kepada Allah.", "Rabbighfir lii warhamnii", "Ya Allah ampunilah aku dan sayangilah aku"),
        StepGuideItem("s7", "salat", 7, "Tasyahud Akhir", "Duduk tenang membaca doa selawat kepada Nabi Muhammad SAW.", "At-tahiyyaatul mubaarakaat...", "Segala kehormatan dan berkah milik Allah"),
        StepGuideItem("s8", "salat", 8, "Salam", "Menoleh ke kanan lalu ke kiri mengucapkan salam penuh damai.", "Assalamu’alaikum warahmatullah", "Semoga keselamatan dan rahmat Allah tercurah"),
    )

    val akhlakItems: List<AkhlakItem> = listOf(
        AkhlakItem("ak1", "Salam & Senyum", "Sapa dengan ramah", "Saat bertemu teman di pagi hari, apa yang sebaiknya kamu lakukan?", "Tersenyum dan ucapkan Assalamu’alaikum", "Memalingkan wajah dan diam saja", "Hebat! Senyum adalah sedekah yang mudah."),
        AkhlakItem("ak2", "Hormat Orang Tua", "Bicara lembut pada ayah & bunda", "Saat bunda meminta tolong merapikan mainan, sikap yang baik adalah...", "Segera membantu dengan wajah ceria", "Cemberut dan menolak membantu", "MasyaAllah! Anak saleh senang membantu orang tua."),
        AkhlakItem("ak3", "Berkata Jujur", "Selalu menyampaikan kebenaran", "Jika kamu tidak sengaja menjatuhkan gelas, apa yang harus dilakukan?", "Jujur mengakui dan meminta maaf", "Berbohong dan menyalahkan adik", "Pintar sekali! Kejujuran membuat semua orang percaya."),
        AkhlakItem("ak4", "Tolong Menolong", "Ringan tangan membantu teman", "Temanmu kesulitan mengambil pensil yang jatuh. Kamu sebaiknya...", "Membantu mengambilkannya dengan sopan", "Membiarkan saja dan tertawa", "Hebat! Allah menyayangi anak yang suka menolong."),
        AkhlakItem("ak5", "Kata Ajaib Maaf", "Rendah hati meminta maaf", "Saat tanpa sengaja menyenggol teman, apa kata ajaib yang diucapkan?", "Maaf ya, aku tidak sengaja", "Langsung berlari pergi", "Bagus sekali! Meminta maaf tanda hati yang mulia."),
        AkhlakItem("ak6", "Terima Kasih", "Menghargai kebaikan orang lain", "Ayah membelikan buku cerita baru. Kamu sebaiknya berkata...", "Terima kasih, Jazakallahu khairan Ayah", "Merebutnya tanpa berkata apa-apa", "MasyaAllah! Mengucapkan terima kasih bikin hati bahagia."),
        AkhlakItem("ak7", "Berbagi Mainan", "Murah hati kepada sesama", "Adik ingin ikut bermain balok warna milikmu. Apa sikap terbaik?", "Mengajak bermain bersama dan berbagi", "Menyembunyikan semua mainannya", "Indah sekali! Berbagi membuat bermain makin seru."),
        AkhlakItem("ak8", "Menjaga Kebersihan", "Kebersihan sebagian dari iman", "Setelah makan kue, ke mana bungkus plastiknya dibuang?", "Ke tempat sampah dengan rapi", "Dibuang sembarangan di lantai", "Keren! Allah menyukai keindahan dan kebersihan."),
        AkhlakItem("ak9", "Menyayangi Hewan", "Lemah lembut pada makhluk Allah", "Ada kucing kecil di depan rumah. Sikap anak Muslim yang baik adalah...", "Menyayangi atau memberi makan lembut", "Menakut-nakuti atau mengejarnya", "MasyaAllah! Menyayangi hewan mendapat pahala kebaikan."),
        AkhlakItem("ak10", "Berbicara Lembut", "Menjaga lisan dari kata kasar", "Saat ingin meminta air minum kepada bunda, ucapkanlah...", "Bunda, tolong ambilkan air ya", "Berteriak keras menyuruh bunda", "Pintar! Bicara sopan membuat semua merasa nyaman."),
    )

    val englishCategories = listOf("Salam", "Keluarga", "Angka", "Warna", "Buah", "Hewan")

    val englishVocab: List<EnglishVocabItem> = listOf(
        // Salam (6)
        EnglishVocabItem("en1", "Salam", "Hello", "Halo", "he-lo", "Hello, my friend!", 0xFF5F7D65),
        EnglishVocabItem("en2", "Salam", "Good morning", "Selamat pagi", "gud mor-ning", "Good morning, Mom!", 0xFFC28E2E),
        EnglishVocabItem("en3", "Salam", "Thank you", "Terima kasih", "teng-kyu", "Thank you for helping me.", 0xFF426D7C),
        EnglishVocabItem("en4", "Salam", "Sorry", "Maaf", "so-ri", "I am sorry.", 0xFFA65558),
        EnglishVocabItem("en5", "Salam", "Please", "Tolong / Silakan", "pliis", "Please sit down.", 0xFF6B588C),
        EnglishVocabItem("en6", "Salam", "Goodbye", "Selamat tinggal", "gud-bai", "Goodbye, see you tomorrow!", 0xFF3E705D),

        // Keluarga (6)
        EnglishVocabItem("en7", "Keluarga", "Mother", "Ibu", "ma-dher", "I love my mother.", 0xFFA65558),
        EnglishVocabItem("en8", "Keluarga", "Father", "Ayah", "fa-dher", "My father is kind.", 0xFF425C47),
        EnglishVocabItem("en9", "Keluarga", "Brother", "Saudara laki-laki", "bra-dher", "My brother reads a book.", 0xFF426D7C),
        EnglishVocabItem("en10", "Keluarga", "Sister", "Saudara perempuan", "sis-ter", "My sister smiles sweetly.", 0xFFD97D96),
        EnglishVocabItem("en11", "Keluarga", "Grandmother", "Nenek", "gren-ma-dher", "Grandmother tells a story.", 0xFF6B588C),
        EnglishVocabItem("en12", "Keluarga", "Family", "Keluarga", "fe-mi-li", "I love my family.", 0xFFC28E2E),

        // Angka (6)
        EnglishVocabItem("en13", "Angka", "One", "Satu", "wan", "One bright star.", 0xFF5F7D65),
        EnglishVocabItem("en14", "Angka", "Two", "Dua", "tu", "Two green leaves.", 0xFF3E705D),
        EnglishVocabItem("en15", "Angka", "Three", "Tiga", "thrii", "Three sweet dates.", 0xFFC28E2E),
        EnglishVocabItem("en16", "Angka", "Four", "Empat", "for", "Four little birds.", 0xFF426D7C),
        EnglishVocabItem("en17", "Angka", "Five", "Lima", "faiv", "Five daily prayers.", 0xFF576B3E),
        EnglishVocabItem("en18", "Angka", "Ten", "Sepuluh", "ten", "Ten fingers to count.", 0xFFA86441),

        // Warna (6)
        EnglishVocabItem("en19", "Warna", "Green", "Hijau", "griin", "The leaf is green.", 0xFF5F7D65),
        EnglishVocabItem("en20", "Warna", "Gold", "Emas", "gold", "The star is gold.", 0xFFD9A74A),
        EnglishVocabItem("en21", "Warna", "Blue", "Biru", "blu", "The sky is blue.", 0xFF4C86A8),
        EnglishVocabItem("en22", "Warna", "Red", "Merah", "red", "The apple is red.", 0xFFCC584C),
        EnglishVocabItem("en23", "Warna", "Yellow", "Kuning", "ye-lo", "The sun is yellow.", 0xFFC28E2E),
        EnglishVocabItem("en24", "Warna", "White", "Putih", "wait", "The cloud is white.", 0xFF77857A),

        // Buah (6)
        EnglishVocabItem("en25", "Buah", "Apple", "Apel", "e-pel", "I eat a sweet apple.", 0xFFCC584C),
        EnglishVocabItem("en26", "Buah", "Banana", "Pisang", "be-na-na", "Yellow banana is yummy.", 0xFFC28E2E),
        EnglishVocabItem("en27", "Buah", "Date", "Kurma", "deit", "We eat a date.", 0xFF8C6239),
        EnglishVocabItem("en28", "Buah", "Orange", "Jeruk", "o-renj", "Fresh orange juice.", 0xFFE0853E),
        EnglishVocabItem("en29", "Buah", "Mango", "Mangga", "meng-go", "Mango is delicious.", 0xFFB37E20),
        EnglishVocabItem("en30", "Buah", "Grape", "Anggur", "greip", "Purple sweet grapes.", 0xFF7D63A1),

        // Hewan (6)
        EnglishVocabItem("en31", "Hewan", "Cat", "Kucing", "ket", "The cat is cute.", 0xFFA86441),
        EnglishVocabItem("en32", "Hewan", "Bird", "Burung", "berd", "The bird can fly.", 0xFF4C86A8),
        EnglishVocabItem("en33", "Hewan", "Fish", "Ikan", "fish", "Fish swim in water.", 0xFF347470),
        EnglishVocabItem("en34", "Hewan", "Camel", "Unta", "ke-mel", "Camel lives in the desert.", 0xFFB37E20),
        EnglishVocabItem("en35", "Hewan", "Butterfly", "Kupu-kupu", "ba-ter-flai", "Pretty colorful butterfly.", 0xFFD97D96),
        EnglishVocabItem("en36", "Hewan", "Rabbit", "Kelinci", "re-bit", "The rabbit hops happily.", 0xFF6B588C),
    )
}
