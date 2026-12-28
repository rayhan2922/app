package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Abc
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Numbers
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.GoldRich
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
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

data class LearningModule(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val categoryLabel: String,
    val icon: ImageVector,
    val tileBackground: Color,
    val iconTint: Color,
    val totalItems: Int,
    val isReportModule: Boolean = false,
)

object LearningModulesCatalog {
    const val ID_HIJAIYAH = "hijaiyah"
    const val ID_ALPHABET = "alphabet"
    const val ID_ANGKA = "angka"
    const val ID_BERHITUNG = "berhitung"
    const val ID_WARNA_BENTUK = "warna_bentuk"
    const val ID_PENDIDIKAN_ISLAM = "pendidikan_islam"
    const val ID_DOA_HARIAN = "doa_harian"
    const val ID_WUDU_SALAT = "wudu_salat"
    const val ID_AKHLAK = "akhlak_islami"
    const val ID_ENGLISH = "bahasa_inggris"
    const val ID_GAME = "game_edukasi"
    const val ID_RAPOR = "rapor"

    val all: List<LearningModule> = listOf(
        LearningModule(ID_HIJAIYAH, 1, "Huruf Hijaiyah", "30 huruf, harakat & kuis", "Al-Qur’an", Icons.Rounded.MenuBook, TileSageTint, SageDark, 30),
        LearningModule(ID_ALPHABET, 2, "Alphabet ABC", "26 huruf A–Z & suara", "Bahasa", Icons.Rounded.Abc, TileGoldTint, GoldRich, 26),
        LearningModule(ID_ANGKA, 3, "Angka", "Angka 1–20 & Arab", "Logika", Icons.Rounded.Numbers, TileSkyTint, Color(0xFF426D7C), 20),
        LearningModule(ID_BERHITUNG, 4, "Berhitung", "Tambah & kurang gambar", "Logika", Icons.Rounded.Calculate, TileMintTint, Color(0xFF3E705D), 12),
        LearningModule(ID_WARNA_BENTUK, 5, "Warna dan Bentuk", "10 warna & 8 bentuk", "Kreativitas", Icons.Rounded.Palette, TilePeachTint, Color(0xFFA86441), 18),
        LearningModule(ID_PENDIDIKAN_ISLAM, 6, "Pendidikan Islam", "Rukun, salat & Asmaul Husna", "Islami", Icons.Rounded.Mosque, TileOliveTint, Color(0xFF576B3E), 22),
        LearningModule(ID_DOA_HARIAN, 7, "Doa Harian", "12 doa Arab, latin & arti", "Ibadah", Icons.Rounded.AutoAwesome, TileAmberTint, Color(0xFFB37E20), 12),
        LearningModule(ID_WUDU_SALAT, 8, "Wudu dan Salat", "Urutan wudu & gerakan salat", "Ibadah", Icons.Rounded.WaterDrop, TileTealTint, Color(0xFF347470), 17),
        LearningModule(ID_AKHLAK, 9, "Akhlak Islami", "10 adab mulia & latihan", "Karakter", Icons.Rounded.VolunteerActivism, TileRoseTint, Color(0xFFA65558), 10),
        LearningModule(ID_ENGLISH, 10, "Bahasa Inggris", "36 kata harian & suara", "Bahasa", Icons.Rounded.Translate, TileLavenderTint, Color(0xFF6B588C), 36),
        LearningModule(ID_GAME, 11, "Game Edukasi", "11 permainan interaktif", "Bermain", Icons.Rounded.SportsEsports, TileSandTint, Color(0xFF8C6A3D), 11),
        LearningModule(ID_RAPOR, 12, "Rapor Perkembangan Anak", "Progres, lencana & PIN ortu", "Orang Tua", Icons.Rounded.Assessment, TileForestTint, SagePrimary, 30, isReportModule = true),
    )

    fun findById(id: String): LearningModule? = all.find { it.id == id }
}
