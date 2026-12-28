package com.example.ui.navigation

object Routes {
    const val HOME = "home"
    const val HIJAIYAH = "hijaiyah"
    const val ALPHABET = "alphabet"
    const val ANGKA = "angka"
    const val BERHITUNG = "berhitung"
    const val WARNA_BENTUK = "warna_bentuk"
    const val PENDIDIKAN_ISLAM = "pendidikan_islam"
    const val DOA_HARIAN = "doa_harian"
    const val WUDU_SALAT = "wudu_salat"
    const val AKHLAK = "akhlak_islami"
    const val ENGLISH = "bahasa_inggris"
    const val GAMES_HUB = "games_hub"
    const val GAME_ARG = "gameId"
    const val GAME_PLAY = "game_play/{$GAME_ARG}"
    const val REPORT = "report"
    const val PROFILE = "profile"
    const val PARENT_DASHBOARD = "parent_dashboard"

    fun gamePlay(gameId: String): String = "game_play/$gameId"
}
