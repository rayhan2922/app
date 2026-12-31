package com.example.audio

import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahLetter
import java.util.Locale

/**
 * Central mapping between all 12 learning modules / Bu Guru Salma phrases and bundled offline
 * audio files under `app/src/main/res/raw/` and `app/src/main/assets/audio/`.
 *
 * IMPORTANT: `res/raw/bu_guru_salma.mp3` is reserved strictly for Bu Guru Salma's main greeting.
 * Every module instruction, learning item, praise, and report summary has its own unique key so
 * the greeting recording is never reused for unrelated lessons.
 */
object AudioCatalog {
    val supportedExtensions = listOf("mp3", "m4a", "ogg", "wav")

    // Canonical key mapped exclusively to res/raw/bu_guru_salma.mp3
    const val SALMA_GREETING_KEY = "raw/bu_guru_salma"

    // Unique Bu Guru Salma greeting, instruction, praise & motivation keys
    const val GREETING_RAYYAN = "audio/salma/greeting_rayyan"
    const val GREETING_AISYAH = "audio/salma/greeting_aisyah"
    const val GUIDE_HIJAIYAH = "audio/salma/guide_hijaiyah"
    const val GUIDE_ALPHABET = "audio/salma/guide_alphabet"
    const val GUIDE_ANGKA = "audio/salma/guide_angka"
    const val GUIDE_BERHITUNG = "audio/salma/guide_berhitung"
    const val GUIDE_WARNA = "audio/salma/guide_warna"
    const val GUIDE_BENTUK = "audio/salma/guide_bentuk"
    const val GUIDE_ISLAM = "audio/salma/guide_islam"
    const val GUIDE_DOA = "audio/salma/guide_doa"
    const val GUIDE_WUDU = "audio/salma/guide_wudu"
    const val GUIDE_SALAT = "audio/salma/guide_salat"
    const val GUIDE_AKHLAK = "audio/salma/guide_akhlak"
    const val GUIDE_ENGLISH = "audio/salma/guide_english"
    const val GUIDE_GAMES = "audio/salma/guide_games"
    const val GUIDE_REPORT = "audio/salma/guide_report"
    const val PRAISE_CORRECT = "audio/salma/praise_correct"
    const val PRAISE_WUDU_COMPLETE = "audio/salma/praise_wudu_complete"
    const val TRY_AGAIN = "audio/salma/try_again"
    const val TRY_AGAIN_SOFT = "audio/salma/try_again_soft"
    const val PRAISE_COUNTING_RETRY = "audio/salma/praise_counting_retry"
    const val AKHLAK_RETRY_SOFT = "audio/salma/akhlak_retry_soft"

    private val salmaRawResourceMap: Map<String, String> = mapOf(
        SALMA_GREETING_KEY to "bu_guru_salma",
        GREETING_RAYYAN to "greeting_rayyan",
        GREETING_AISYAH to "greeting_aisyah",
        GUIDE_HIJAIYAH to "guide_hijaiyah",
        GUIDE_ALPHABET to "guide_alphabet",
        GUIDE_ANGKA to "guide_angka",
        GUIDE_BERHITUNG to "guide_berhitung",
        GUIDE_WARNA to "guide_warna",
        GUIDE_BENTUK to "guide_bentuk",
        GUIDE_ISLAM to "guide_islam",
        GUIDE_DOA to "guide_doa",
        GUIDE_WUDU to "guide_wudu",
        GUIDE_SALAT to "guide_salat",
        GUIDE_AKHLAK to "guide_akhlak",
        GUIDE_ENGLISH to "guide_english",
        GUIDE_GAMES to "guide_games",
        GUIDE_REPORT to "guide_report",
        PRAISE_CORRECT to "praise_correct",
        PRAISE_WUDU_COMPLETE to "praise_wudu_complete",
        TRY_AGAIN to "try_again",
        TRY_AGAIN_SOFT to "try_again_soft",
        PRAISE_COUNTING_RETRY to "praise_counting_retry",
        AKHLAK_RETRY_SOFT to "akhlak_retry_soft",
        "audio/game/g_hijaiyah_intro" to "g_hijaiyah_intro",
        "audio/game/g_abc_intro" to "g_abc_intro",
        "audio/game/g_angka_intro" to "g_angka_intro",
        "audio/game/g_hitung_intro" to "g_hitung_intro",
        "audio/game/g_math_intro" to "g_math_intro",
        "audio/game/g_warna_intro" to "g_warna_intro",
        "audio/game/g_bentuk_intro" to "g_bentuk_intro",
        "audio/game/g_doa_intro" to "g_doa_intro",
        "audio/game/g_wudu_intro" to "g_wudu_intro",
        "audio/game/g_memori_intro" to "g_memori_intro",
        "audio/game/g_akhlak_intro" to "g_akhlak_intro",
    )

    fun gameIntroKey(gameId: String): String? {
        val candidate = "audio/game/${gameId}_intro"
        return if (salmaRawResourceMap.containsKey(candidate)) candidate else null
    }

    /**
     * Resolves a canonical audio key (or explicit `raw/<name>` / item path) to its Android
     * `res/raw/` filename without extension. Never maps unrelated lessons to `bu_guru_salma`.
     */
    fun rawResourceNameForKey(key: String?): String? {
        if (key.isNullOrBlank()) return null
        salmaRawResourceMap[key]?.let { return it }
        val tail = key.substringAfterLast('/')
        return if (tail != "bu_guru_salma" && salmaRawResourceMap.containsValue(tail)) {
            tail
        } else {
            null
        }
    }

    fun hijaiyahPath(letter: HijaiyahLetter, harakat: HarakatType): String {
        val base = "audio/hijaiyah/${letter.id}"
        return when (harakat) {
            HarakatType.BASE -> base
            HarakatType.FATHAH -> "${base}_fathah"
            HarakatType.KASRAH -> "${base}_kasrah"
            HarakatType.DHAMMAH -> "${base}_dhammah"
        }
    }

    fun itemPath(moduleId: String, itemId: String, lang: SpeechLang): String? {
        val cleanId = itemId.lowercase(Locale.US).replace(Regex("[^a-z0-9_]"), "_")
        return when (moduleId) {
            "hijaiyah" -> "audio/hijaiyah/$cleanId"
            "alphabet" -> when {
                cleanId == "alphabet_guide" -> GUIDE_ALPHABET
                cleanId.length == 1 -> "audio/alphabet/$cleanId"
                else -> "audio/salma/$cleanId"
            }
            "angka" -> if (cleanId == "angka_guide") GUIDE_ANGKA else "audio/angka/$cleanId"
            "berhitung" -> if (cleanId == "berhitung_guide") GUIDE_BERHITUNG else "audio/berhitung/$cleanId"
            "doa_harian" -> if (lang == SpeechLang.ARABIC) "audio/doa/${cleanId}_ar" else "audio/doa/${cleanId}_id"
            "bahasa_inggris" -> "audio/english/$cleanId"
            "warna_bentuk" -> "audio/warna/$cleanId"
            "wudu_salat" -> "audio/wudu/$cleanId"
            "pendidikan_islam" -> "audio/islam/$cleanId"
            "akhlak_islami" -> "audio/salma/akhlak_$cleanId"
            "game" -> "audio/game/$cleanId"
            "rapor" -> GUIDE_REPORT
            else -> null
        }
    }

    /**
     * Strict phrase-to-recording lookup for distinct Bu Guru Salma praise/motivation clips.
     * Deliberately excludes the main greeting (`bu_guru_salma.mp3`) from generic phrases so
     * unrelated module lines never accidentally trigger the 18-second greeting recording.
     */
    fun knownSalmaPhrasePath(rawText: String): String? {
        val lower = rawText.lowercase(Locale.forLanguageTag("id-ID")).trim()
        return when {
            lower.contains("aku aisyah") -> GREETING_AISYAH
            lower.contains("aku rayyan") -> GREETING_RAYYAN
            lower.contains("coba hitung sekali lagi") -> PRAISE_COUNTING_RETRY
            lower.contains("pilih sikap yang lebih baik") -> AKHLAK_RETRY_SOFT
            lower.contains("coba lagi ya, semangat") -> TRY_AGAIN
            lower.contains("masyaallah, benar") || lower.contains("masyaallah benar") -> PRAISE_CORRECT
            lower.contains("urutan wudumu benar semua") -> PRAISE_WUDU_COMPLETE
            lower.contains("belum tepat") || lower.contains("yuk coba lagi") -> TRY_AGAIN_SOFT
            lower.contains("belajar mengenal huruf hijaiyah") -> GUIDE_HIJAIYAH
            lower.contains("ayo belajar angka satu sampai dua puluh") -> GUIDE_ANGKA
            lower.contains("yuk kenali huruf besar dan kecil") -> GUIDE_ALPHABET
            lower.contains("hitung gambar di kotak kiri dan kanan") -> GUIDE_BERHITUNG
            lower.contains("warna-warna indah ciptaan allah") -> GUIDE_WARNA
            lower.contains("kenali bentuk lingkaran, bintang") -> GUIDE_BENTUK
            lower.contains("mari mengenal") && lower.contains("rasa syukur kepada allah") -> GUIDE_ISLAM
            lower.contains("jangan lupa membaca doa setiap hari") -> GUIDE_DOA
            lower.contains("sebelum salat, kita berwudu dulu") -> GUIDE_WUDU
            lower.contains("ikuti gerakan salat satu per satu") -> GUIDE_SALAT
            lower.contains("pilih sikap terbaik di setiap cerita") -> GUIDE_AKHLAK
            lower.contains("let’s learn english") || lower.contains("let's learn english") -> GUIDE_ENGLISH
            lower.contains("pilih 1 dari 11 permainan edukasi") -> GUIDE_GAMES
            lower.contains("progres belajarmu") || lower.contains("perjalanan belajarmu") -> GUIDE_REPORT
            else -> null
        }
    }

    /**
     * Cleans symbols and abbreviations so offline fallback voices pronounce Indonesian naturally
     * and clearly for 4–6 year old learners.
     */
    fun normalizeForSpeech(rawText: String, lang: SpeechLang): String {
        if (lang != SpeechLang.INDONESIAN) {
            return rawText.trim().replace(Regex("\\s+"), " ")
        }
        return rawText
            .replace("A–Z", "A sampai Z")
            .replace("A-Z", "A sampai Z")
            .replace("1–20", "satu sampai dua puluh")
            .replace("1-20", "satu sampai dua puluh")
            .replace("4–6", "empat sampai enam")
            .replace("SAW", "shallallahu alaihi wasallam")
            .replace("TK", "Taman Kanak-kanak")
            .replace("Assalamu’alaikum", "Assalamu alaikum")
            .replace("Assalamu'alaikum", "Assalamu alaikum")
            .replace("MasyaAllah", "Masya Allah")
            .replace("Qur’an", "Quran")
            .replace("Qur'an", "Quran")
            .replace("•", ",")
            .replace("—", ", ")
            .replace("...", ", ")
            .replace("…", ", ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    /**
     * Splits multi-sentence text into natural chunks with breathing pauses so Bu Guru Salma's
     * fallback voice speaks calmly and warmly without rushing through lessons.
     */
    fun splitIntoExpressiveChunks(text: String, lang: SpeechLang): List<SpeechChunk> {
        val normalized = normalizeForSpeech(text, lang)
        if (normalized.isBlank()) return emptyList()

        if (lang != SpeechLang.INDONESIAN && normalized.length < 48) {
            return listOf(SpeechChunk(normalized, pauseAfterMs = 0L))
        }

        val chunks = mutableListOf<SpeechChunk>()
        val buffer = StringBuilder()

        fun flush(pauseMs: Long) {
            val part = buffer.toString().trim().trimEnd(',', ';', ':')
            if (part.isNotEmpty()) {
                chunks.add(SpeechChunk(part, pauseAfterMs = pauseMs))
            }
            buffer.clear()
        }

        for (ch in normalized) {
            buffer.append(ch)
            when (ch) {
                '.' -> flush(pauseMs = 340L)
                '!' -> flush(pauseMs = 380L)
                '?' -> flush(pauseMs = 420L)
                ':' -> if (buffer.length > 10) flush(pauseMs = 200L)
                ';' -> flush(pauseMs = 220L)
            }
        }
        flush(pauseMs = 0L)

        return if (chunks.isEmpty()) listOf(SpeechChunk(normalized, 0L)) else chunks
    }
}
