package com.example.data.content

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Abc
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Numbers
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.data.local.GameScoreEntity
import com.example.data.local.ItemMasteryEntity
import com.example.ui.theme.TileAmberTint
import com.example.ui.theme.TileForestTint
import com.example.ui.theme.TileGoldTint
import com.example.ui.theme.TileLavenderTint
import com.example.ui.theme.TileMintTint
import com.example.ui.theme.TileOliveTint
import com.example.ui.theme.TilePeachTint
import com.example.ui.theme.TileRoseTint
import com.example.ui.theme.TileSageTint
import com.example.ui.theme.TileSandTint
import com.example.ui.theme.TileSkyTint
import com.example.ui.theme.TileTealTint

enum class GameKind {
    HIJAIYAH_QUIZ,
    ABC_QUIZ,
    NUMBER_QUIZ,
    COUNT_OBJECTS,
    SIMPLE_MATH,
    COLOR_MATCH,
    SHAPE_MATCH,
    PRAYER_QUIZ,
    WUDU_ORDER,
    MEMORY_CARDS,
    AKHLAK_CHOICE,
}

data class EduGameDefinition(
    val id: String,
    val number: Int,
    val kind: GameKind,
    val title: String,
    val subtitle: String,
    val category: String,
    val icon: ImageVector,
    val tileColor: Color,
    val iconTint: Color,
    val maxRounds: Int = 5,
)

data class AwardBadge(
    val id: String,
    val title: String,
    val requirement: String,
    val icon: ImageVector,
    val isUnlocked: Boolean,
    val accentHex: Long,
)

object GamesAndAwardsData {
    val games: List<EduGameDefinition> = listOf(
        EduGameDefinition("g_hijaiyah", 1, GameKind.HIJAIYAH_QUIZ, "Tebak Huruf Hijaiyah", "Pilih huruf Arab yang disebut", "Al-Qur’an", Icons.Rounded.MenuBook, TileSageTint, Color(0xFF425C47)),
        EduGameDefinition("g_abc", 2, GameKind.ABC_QUIZ, "Tebak Huruf ABC", "Cocokkan kata dengan huruf", "Bahasa", Icons.Rounded.Abc, TileGoldTint, Color(0xFFB37E20)),
        EduGameDefinition("g_angka", 3, GameKind.NUMBER_QUIZ, "Tebak Angka 1–20", "Temukan angka dari kata & Arab", "Logika", Icons.Rounded.Numbers, TileSkyTint, Color(0xFF426D7C)),
        EduGameDefinition("g_hitung", 4, GameKind.COUNT_OBJECTS, "Hitung Gambar Ceria", "Hitung bintang, daun & bunga", "Logika", Icons.Rounded.Extension, TileMintTint, Color(0xFF3E705D)),
        EduGameDefinition("g_math", 5, GameKind.SIMPLE_MATH, "Tambah & Kurang", "Berhitung ceria bersama Rayyan", "Logika", Icons.Rounded.Calculate, TileOliveTint, Color(0xFF576B3E)),
        EduGameDefinition("g_warna", 6, GameKind.COLOR_MATCH, "Tebak Warna Indah", "Pilih warna sesuai namanya", "Kreativitas", Icons.Rounded.Palette, TilePeachTint, Color(0xFFA86441)),
        EduGameDefinition("g_bentuk", 7, GameKind.SHAPE_MATCH, "Tebak Bentuk", "Kenali lingkaran, bintang & lainnya", "Kreativitas", Icons.Rounded.Category, TileLavenderTint, Color(0xFF6B588C)),
        EduGameDefinition("g_doa", 8, GameKind.PRAYER_QUIZ, "Tebak Doa Harian", "Kapan kita membaca doa ini?", "Ibadah", Icons.Rounded.AutoAwesome, TileAmberTint, Color(0xFFB37E20)),
        EduGameDefinition("g_wudu", 9, GameKind.WUDU_ORDER, "Susun Urutan Wudu", "Tap langkah wudu 1 sampai 4!", "Ibadah", Icons.Rounded.WaterDrop, TileTealTint, Color(0xFF347470), maxRounds = 1),
        EduGameDefinition("g_memori", 10, GameKind.MEMORY_CARDS, "Kartu Memori Islami", "Cocokkan 6 pasang kartu kembar", "Memori", Icons.Rounded.GridView, TileSandTint, Color(0xFF8C6A3D), maxRounds = 1),
        EduGameDefinition("g_akhlak", 11, GameKind.AKHLAK_CHOICE, "Pilih Akhlak Baik", "Tentukan sikap anak Muslim terpuji", "Karakter", Icons.Rounded.VolunteerActivism, TileRoseTint, Color(0xFFA65558)),
    )

    fun findGame(id: String): EduGameDefinition? = games.find { it.id == id }

    fun computeBadges(
        hijaiyahMastered: Int,
        itemMastery: List<ItemMasteryEntity>,
        gameScores: Map<String, GameScoreEntity>,
        totalStars: Int,
    ): List<AwardBadge> {
        val abcDone = itemMastery.count { it.moduleId == "alphabet" && it.isMastered }
        val angkaDone = itemMastery.count { it.moduleId == "angka" && it.isMastered }
        val doaDone = itemMastery.count { it.moduleId == "doa_harian" && it.isMastered }
        val akhlakDone = itemMastery.count { it.moduleId == "akhlak_islami" && it.isMastered }
        val gamesPlayed = gameScores.values.count { it.timesPlayed > 0 }

        return listOf(
            AwardBadge("b_first_star", "Bintang Pertama", "Raih minimal 1 bintang belajar", Icons.Rounded.AutoAwesome, totalStars >= 1, 0xFFD9A74A),
            AwardBadge("b_hijaiyah", "Sahabat Hijaiyah", "Lancar minimal 5 huruf Hijaiyah", Icons.Rounded.MenuBook, hijaiyahMastered >= 5, 0xFF5F7D65),
            AwardBadge("b_abc", "Jagoan ABC", "Kuasai minimal 5 huruf ABC", Icons.Rounded.Abc, abcDone >= 5, 0xFFC28E2E),
            AwardBadge("b_angka", "Ahli Angka", "Kuasai minimal 5 angka 1–20", Icons.Rounded.FormatListNumbered, angkaDone >= 5, 0xFF426D7C),
            AwardBadge("b_doa", "Penghafal Doa", "Hafal minimal 3 doa harian", Icons.Rounded.AutoAwesome, doaDone >= 3, 0xFFB37E20),
            AwardBadge("b_akhlak", "Anak Saleh", "Pelajari minimal 3 sikap akhlak", Icons.Rounded.Favorite, akhlakDone >= 3, 0xFFA65558),
            AwardBadge("b_gamer", "Juara Game Ceria", "Mainkan 3 jenis permainan edukasi", Icons.Rounded.Extension, gamesPlayed >= 3, 0xFF347470),
            AwardBadge("b_master", "Bintang Emas", "Kumpulkan minimal 25 bintang!", Icons.Rounded.VolunteerActivism, totalStars >= 25, 0xFFC28E2E),
        )
    }
}
