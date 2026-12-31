# DOKUMEN PRODUKSI AUDIO — CERIA ISLAMI

**Versi Dokumen:** 1.0  
**Tanggal Audit:** 29 Desember 2026  
**Sumber Audit:** `app/src/main/assets/audio/DAFTAR_AUDIO_LENGKAP.md`, `AudioCatalog.kt`, `HijaiyahLetter.kt`, `AlphabetNumbersData.kt`, `ColorsIslamData.kt`, `GamesAndAwardsData.kt`, `CeriaViewModel.kt`, serta seluruh file layar (`app/src/main/java/com/example/ui/screens/`).  
**Status Kode Aplikasi:** Tidak ada kode aplikasi yang diubah dan tidak ada APK baru yang dibuat pada tahap ini.

---

## 1. Ringkasan Inventaris & Laporan Ketersediaan Audio

| Kelompok | Jenis Suara / Pelafal | Lokasi Folder | Total Inti | Sudah Tersedia | Masih Kosong | Catatan Verifikasi |
| --- | --- | --- | :---: | :---: | :---: | --- |
| **A. Guru Virtual (Bu Guru Salma)** | Perempuan Indonesia hangat & ceria (ElevenLabs / rekaman) | `res/raw/` & `assets/audio/salma/` | **31** | **1** | **30** | `res/raw/bu_guru_salma.mp3` khusus sapaan Beranda |
| **B. Materi Umum (Bahasa Indonesia)** | Perempuan Indonesia hangat & jelas (Bu Guru Salma) | `alphabet/`, `angka/`, `warna/`, `doa/*_id`, `islam/`, `berhitung/` | **103** | **0** | **103** | Sebagian angka memuat istilah Arab (disarankan cek pelafalan) |
| **C. Bahasa Inggris** | Penutur fasih `en-US` / `en-GB` | `assets/audio/english/` | **36** | **0** | **36** | Jangan gunakan suara Indonesia untuk kata Inggris |
| **D. Bacaan Islami & Hijaiyah** | **WAJIB pelafal manusia terverifikasi (ustazah/qari)** | `hijaiyah/`, `doa/*_ar`, `islam/ri1,ah*`, `wudu/` | **156** | **0** | **156** | **Tidak boleh digenerate sembarangan / wajib verifikasi tajwid & fikih** |
| **TOTAL INTI (Terpetakan di Aplikasi)** | — | — | **326** | **1** | **325** | **0,31% tersedia — 99,69% masih kosong** |
| **E. Rekomendasi Ekspansi (Belum Dipetakan Penuh)** | Suara Bu Guru Salma | `assets/audio/game/` & `salma/` | **17** | **0** | **17** | 11 intro game + 2 feedback + 4 sub-panduan Islam |
| **TOTAL KESELURUHAN (+ Ekspansi)** | — | — | **343** | **1** | **342** | — |

### File Audio yang Sudah Tersedia Saat Ini

| File | Format & Spesifikasi | Ukuran | Pemanggilan di Aplikasi | Status |
| --- | --- | :---: | --- | :---: |
| `app/src/main/res/raw/bu_guru_salma.mp3` | MP3, 44.1 kHz, Mono, 135 kbps, **18,36 detik** | 310.762 byte (304 KB) | `CeriaAudioManager.playSalmaGreeting()` (`R.raw.bu_guru_salma`) — **khusus sapaan Beranda** | ✅ **Tersedia** |

> **Transkrip `bu_guru_salma.mp3`:** *"Assalamualaikum anak-anak hebat! Apa kabar hari ini? Alhamdulillah. Ayo, kita belajar bersama Bu Guru Salma ya! Hari ini kita akan bermain sambil belajar huruf Hijaiyah. Siapkan semangat kalian. Wah, pintar sekali! Yuk kita lanjutkan!"*  
> **Folder lain saat ini masih kosong** (hanya berisi file `.gitkeep`).

---

## 2. Catatan Audit Penting (Temuan Kode vs Daftar Audio)

Temuan di bawah **hanya dicatat untuk dokumentasi** (kode tidak diubah sesuai instruksi). Harap diperhatikan sebelum proses rekaman dan saat tahap integrasi kode berikutnya:

### A. Audit Jumlah & Kebenaran Huruf Hijaiyah (`HijaiyahLetter.kt`)
1. **Jumlah entri di aplikasi = 30 huruf:** 28 huruf Hijaiyah standar + **Lam Alif (`لا`)** + **Hamzah (`ء`)**. Secara kaidah Arab klasik, huruf Hijaiyah berjumlah 28 (atau 29 bila menghitung Hamzah terpisah; Lam Alif adalah huruf gabung yang lazim diajarkan di buku Iqra/TK Indonesia).
2. **Catatan `alif` berharakat (`alif_fathah`, `alif_kasrah`, `alif_dhammah`):** Di dalam kode tertulis `أَ` (A), `إِ` (I), `أُ` (U). Secara ilmu tajwid, huruf Alif murni bersifat *sakinah* (mati/panjang) dan tidak menerima harakat — yang berharakat tersebut adalah **Hamzah**. Ustazah/qari perlu menegaskan cara baca yang tepat agar tidak rancu dengan `hamzah_fathah/kasrah/dhammah`.
3. **Catatan `lamalif` (`lamalif_kasrah`, `lamalif_dhammah`):** Di dalam kode tertulis `لَا` (Laa), `لِي` (Lii), `لُو` (Luu). Secara bentuk huruf, `لِي` adalah *Lam + Ya* dan `لُو` adalah *Lam + Waw*, bukan *Lam Alif*. **Wajib dikonsultasikan dengan ustazah/qari** sebelum direkam.
4. **Pembedaan `ha` (`ح`) dan `haa` (`ه`):** `ha` = Ha bersih dari tengah tenggorokan (*ha'*), `haa` = Ha besar dari pangkal tenggorokan (*ha'*). Jangan sampai tertukar nama filenya.

### B. Audit Kebenaran Materi Keislaman (`ColorsIslamData.kt`)
> **Prinsip wajib:** Jangan mengarang atau menebak bacaan ibadah. Setiap item di bawah **harus diperiksa dan direkam langsung** oleh ustaz/ustazah/qari yang berkompeten.

1. **`ri1` (Syahadat):** Pada kode, teks Arab yang tercantum baru **setengah kalimat** (`أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ` — Syahadat Tauhid), padahal deskripsinya menyebut dua kalimat syahadat (Allah & Nabi Muhammad utusan Allah). **Wajib dikonfirmasi:** gunakan dua kalimat syahadat lengkap saat rekaman manusia.
2. **`w9` (Setelah Wudu):** Teks `readingLatin` di kode terpotong hanya sampai `"Asyhadu allaa ilaaha illallaah"`. Saat rekaman, gunakan bacaan doa selesai wudu lengkap yang sahih & terverifikasi.
3. **`s2` (Berdiri & Al-Fatihah) dan `s7` (Tasyahud Akhir):** Teks Latin di kode disingkat dengan tanda `"..."`. **Jangan merekam bacaan terpotong.** Gunakan mushaf Al-Qur'an (untuk QS. Al-Fatihah) dan kitab fikih/tuntunan salat terverifikasi (untuk Tasyahud Akhir).
4. **`s6` (Duduk Antara Dua Sujud):** Teks di kode memuat potongan `"Rabbighfir lii warhamnii"`. Saat rekaman, ustazah/qari dapat membaca doa duduk antara dua sujud versi lengkap sesuai tuntunan yang dipegang sekolah/orang tua.
5. **`doa1`–`doa12`:** Semua doa harian wajib diverifikasi kembali harakat, *makhraj*, dan *mad* oleh ustazah/qari sebelum rekaman final. Khusus **`doa5`**: *Rabbi zidnii 'ilmaa* bersumber dari QS. Thaha: 114, sedangkan tambahan *warzuqnii fahmaa* adalah doa populer yang lazim diajarkan untuk anak TK (tetap diverifikasi pendamping).
6. **Angka bahasa Arab (`angka/1.mp3`–`20.mp3`):** Pastikan ejaan bacaan Arab (seperti *Itsnan*, *Tsalatsah*, *Arba'ah*, *Tsamaniyah*, *'Isyrun*) dicek agar pengucapannya benar.

### C. Audit Kesesuaian Nama File dengan Pemanggilan di Aplikasi (`AudioCatalog.kt` & Screens)

| Modul / Pemanggil | `itemId` / Argumen dari Layar | Path Utama `itemPath(...)` | Path Alternatif `knownSalmaPhrasePath(...)` | Status Kecocokan |
| --- | --- | --- | --- | --- |
| Beranda (`HomeScreen`) | `playSalmaGreeting()` | `res/raw/bu_guru_salma.mp3` | — | ✅ **Cocok langsung** |
| Maskot Rayyan/Aisyah (`CeriaViewModel`) | `alphabet` / `greeting_rayyan`, `greeting_aisyah` | `audio/salma/greeting_rayyan`, `audio/salma/greeting_aisyah` | `audio/salma/greeting_*` | ✅ **Cocok langsung** |
| Panduan Alphabet (`AlphabetScreen`) | `alphabet` / `alphabet_guide` | `audio/salma/guide_alphabet` | `audio/salma/guide_alphabet` | ✅ **Cocok langsung** |
| Huruf Alphabet (`AlphabetScreen`) | `alphabet` / `A`–`Z` | `audio/alphabet/a.mp3`–`z.mp3` | — | ✅ **Cocok langsung** |
| Panduan Angka (`NumbersScreen`) | `angka` / `angka_guide` | `audio/salma/guide_angka` | `audio/salma/guide_angka` | ✅ **Cocok langsung** |
| Angka 1–20 (`NumbersScreen`) | `angka` / `1`–`20` | `audio/angka/1.mp3`–`20.mp3` | — | ✅ **Cocok langsung** |
| Panduan Warna & Bentuk (`ColorsShapesScreen`) | `warna_bentuk` / `guide_warna`, `guide_bentuk` | `audio/warna/guide_warna` *(bila belum ada, jatuh ke fallback)* | **`audio/salma/guide_warna`**, **`audio/salma/guide_bentuk`** | ⚠️ **Beda prioritas folder** — simpan di `audio/salma/` (nanti `ColorsShapesScreen` tetap memutar via `knownSalmaPhrasePath`) |
| Kartu Warna & Bentuk (`ColorsShapesScreen`) | `warna_bentuk` / `c_<id>`, `s_<id>` | `audio/warna/c_*.mp3`, `audio/warna/s_*.mp3` | — | ✅ **Cocok langsung** |
| Panduan Islam (`IslamicBasicsScreen`) | `pendidikan_islam` / `islam_guide_<kategori>` | `audio/islam/islam_guide_<kategori>` | *Tidak cocok karena `$selectedCategory` dinamis* | ⚠️ **Perlu catatan:** simpan `guide_islam.mp3` di `salma/` (sesuai `GUIDE_ISLAM`) **atau** buat 4 file `islam_guide_*.mp3` di `islam/` |
| Materi Islam (`IslamicBasicsScreen`) | `pendidikan_islam` / `ri1`–`ri5`, `im1`–`im6`, `sw1`–`sw5`, `ah1`–`ah6` | `audio/islam/<id>.mp3` | — | ✅ **Cocok langsung** |
| Panduan Doa (`DailyPrayersScreen`) | `doa_harian` / `guide_doa` | `audio/doa/guide_doa_id` | **`audio/salma/guide_doa`** | ⚠️ **Beda prioritas folder** — tetap terputar dari `audio/salma/guide_doa.mp3` jika `guide_doa_id` tidak ada |
| Doa Harian (`DailyPrayersScreen`) | `doa_harian` / `doa1`–`doa12` (`ARABIC` / `INDONESIAN`) | `audio/doa/<id>_ar.mp3`, `audio/doa/<id>_id.mp3` | — | ✅ **Cocok langsung** |
| Panduan Wudu & Salat (`WuduSalatScreen`) | `wudu_salat` / `guide_wudu`, `guide_salat` | `audio/wudu/guide_wudu`, `audio/wudu/guide_salat` | **`audio/salma/guide_wudu`**, **`audio/salma/guide_salat`** | ⚠️ **Beda prioritas folder** — tetap terputar dari `audio/salma/` |
| Langkah Wudu & Salat (`WuduSalatScreen`) | `wudu_salat` / `w1`–`w9`, `s1`–`s8` | `audio/wudu/<id>.mp3` | — | ✅ **Cocok langsung** |
| Panduan & Feedback Akhlak (`AkhlakScreen`) | `onSpeak(guideMsg)` / `onSpeak(encouragement)` | — | **`audio/salma/guide_akhlak`** (untuk panduan); `encouragement` belum terpetakan ke `akhlak_ak*` | ⚠️ **`akhlak_ak1`–`ak10` di `AudioCatalog.itemPath` siap dipakai**, tetapi `AkhlakScreen` saat ini memanggil `onSpeak` (bukan `recordItemListen`) |
| Panduan Bahasa Inggris (`EnglishScreen`) | `bahasa_inggris` / `guide_english` | `audio/english/guide_english` | **`audio/salma/guide_english`** | ⚠️ **Beda prioritas folder** — tetap terputar dari `audio/salma/` |
| Kosakata Inggris (`EnglishScreen`) | `bahasa_inggris` / `en1`–`en36` | `audio/english/en1.mp3`–`en36.mp3` | — | ✅ **Cocok langsung** |
| Panduan Game (`GamesHubScreen`) | `AudioCatalog.GUIDE_GAMES` | `audio/salma/guide_games.mp3` | `audio/salma/guide_games.mp3` | ✅ **Cocok langsung** |
| Feedback Kuis & Game (`GamePlayScreen`, `GameSpecialModes`, `CeriaViewModel`) | `playGameAudio` / `playFeedback` | — | `praise_correct.mp3`, `praise_wudu_complete.mp3`, `try_again.mp3`, `try_again_soft.mp3` | ✅ **Cocok langsung** |
| Ringkasan Rapor (`ReportScreen`) | `AudioCatalog.GUIDE_REPORT` | `audio/salma/guide_report.mp3` | — | ✅ **Cocok langsung** |
| Berhitung (`CountingScreen`) | `onSpeak(problem.questionText)` | — | `guide_berhitung.mp3` *(bila dipanggil dengan teks panduan)* | ⚠️ **Catatan:** `CountingScreen` saat ini membaca `problem.questionText` ketika mengetuk kartu guru; file `berhitung/c1`–`c12` siap digunakan saat pemanggilan kode diperbarui nanti |

---

## 3. Panduan Pengaturan ElevenLabs (Konsistensi Suara)

Gunakan pengaturan yang sama agar seluruh suara **Bu Guru Salma** terdengar seperti **satu orang guru TK Indonesia yang hangat, ramah, sabar, dan ceria**:

- **Format Ekspor:** `MP3`, `44.1 kHz`, `Mono`, bitrate `128 kbps` (konsisten dengan `bu_guru_salma.mp3` yang sudah ada).
- **Model yang Disarankan:** `Eleven Multilingual v2` (untuk Bahasa Indonesia & Bahasa Inggris).
- **Gaya Suara Bu Guru Salma:** Perempuan dewasa muda Indonesia, lembut, bersahabat, tempo sedikit lambat & jelas untuk anak usia 4–6 tahun.
- **Saran Parameter:**
  - *Stability:* `0.55 – 0.65` (natural, tidak terlalu datar dan tidak berubah-ubah)
  - *Similarity Boost:* `0.75 – 0.85` (menjaga konsistensi karakter suara dengan `bu_guru_salma.mp3`)
  - *Style Exaggeration:* `0.15 – 0.30` (ekspresif hangat ala guru TK, tidak berlebihan)
  - *Speed:* `0.90 – 0.95` (tenang dan mudah diikuti anak)
- **Tips Tanda Baca ElevenLabs:** Gunakan koma (`,`), titik (`.`), dan tanda seru (`!`) secukupnya untuk memberi napas alami. Hindari singkatan seperti `TK` (tulis *Taman Kanak-kanak*), `1–20` (tulis *satu sampai dua puluh*), `A–Z` (tulis *A sampai Z*), atau `SAW` (tulis *shallallahu alaihi wasallam*).
- **Peringatan Penting:** **Jangan** gunakan ElevenLabs AI untuk **Hijaiyah, Doa Harian Arab, Syahadat, Asmaul Husna, dan Bacaan Salat** — bagian tersebut wajib memakai rekaman pelafal manusia terverifikasi agar *makhraj* dan tajwid benar.

---

## 4. Rencana Produksi Bertahap (Mudah Diproduksi di ElevenLabs)

| Tahap | Fokus Produksi | Jenis Suara | Jumlah File | Prioritas |
| :---: | --- | --- | :---: | :---: |
| **Tahap 1** | Sapaan maskot, instruksi 12 menu, pujian/motivasi, & pengantar 11 game | Bu Guru Salma (ElevenLabs `id-ID`) | **33 file baru** (1 sudah tersedia) | 🔥 **PRIORITAS UTAMA** |
| **Tahap 2** | Materi umum Bahasa Indonesia: Alphabet (26), Angka (20), Warna & Bentuk (18), Berhitung (12), Akhlak (10), Arti Doa (12), Pendidikan Islam non-Arab (15) | Bu Guru Salma (ElevenLabs `id-ID`) | **113 file** | Tinggi |
| **Tahap 3** | Kosakata Bahasa Inggris (36 file) | Penutur Bahasa Inggris (`en-US` / `en-GB`) | **36 file** | Sedang |
| **Tahap 4** | Hijaiyah (120), Doa Arab (12), Syahadat & Asmaul Husna (7), Wudu & Salat (17) | **Pelafal Manusia Terverifikasi (Ustazah/Qari)** | **156 file** | Kritis (Kebenaran Ibadah) |

---

## 5. TAHAP 1 (PRIORITAS UTAMA) — Naskah Lengkap Bu Guru Salma

### 5.1 Sapaan Utama & Maskot (`res/raw/` & `assets/audio/salma/`)

| No | Nama File & Lokasi | Bahasa | Status | Naskah Siap Rekam (ElevenLabs) |
| :---: | --- | :---: | :---: | --- |
| 1 | `app/src/main/res/raw/bu_guru_salma.mp3` | `id-ID` | ✅ | *(Sudah tersedia — 18,36 dtk, sapaan Beranda)* |
| 2 | `app/src/main/assets/audio/salma/greeting_rayyan.mp3` | `id-ID` | ⏳ | `Assalamu'alaikum! Aku Rayyan. Ayo kita belajar ceria bersama hari ini!` |
| 3 | `app/src/main/assets/audio/salma/greeting_aisyah.mp3` | `id-ID` | ⏳ | `Assalamu'alaikum! Aku Aisyah. Ayo kita belajar ceria bersama hari ini!` |

### 5.2 Instruksi 12 Menu Pembelajaran (`app/src/main/assets/audio/salma/`)

| No | Menu | Nama File | Bahasa | Status | Naskah Siap Rekam (ElevenLabs) |
| :---: | --- | --- | :---: | :---: | --- |
| 4 | 1. Hijaiyah | `guide_hijaiyah.mp3` | `id-ID` | ⏳ | `Yuk, kita belajar mengenal huruf Hijaiyah satu per satu dengan tenang ya! Ketuk huruf untuk mendengar bacaannya.` |
| 5 | 2. Alphabet ABC | `guide_alphabet.mp3` | `id-ID` | ⏳ | `Yuk, kenali huruf besar dan huruf kecil, dari A sampai Z! Ketuk kartu huruf untuk mendengar suaranya.` |
| 6 | 3. Angka 1–20 | `guide_angka.mp3` | `id-ID` | ⏳ | `Ayo belajar angka satu sampai dua puluh bersama! Kita hitung titik-titik berwarna dan kenali angka Arab serta Inggrisnya.` |
| 7 | 4. Berhitung | `guide_berhitung.mp3` | `id-ID` | ⏳ | `Hitung gambar di kotak kiri dan kanan perlahan ya! Pilih jawaban yang benar. Kamu pasti bisa!` |
| 8 | 5. Warna & Bentuk (Tab Warna) | `guide_warna.mp3` | `id-ID` | ⏳ | `Lihat warna-warna indah ciptaan Allah! Ketuk kartu untuk mendengar namanya, lalu tandai bila kamu sudah hafal.` |
| 9 | 5. Warna & Bentuk (Tab Bentuk) | `guide_bentuk.mp3` | `id-ID` | ⏳ | `Ayo kenali bentuk lingkaran, persegi, bintang, hingga bulan sabit di sekitarmu!` |
| 10 | 6. Pendidikan Islam (Umum) | `guide_islam.mp3` | `id-ID` | ⏳ | `Mari mengenal dasar-dasar agama Islam dengan penuh cinta dan rasa syukur kepada Allah!` |
| 11 | 7. Doa Harian | `guide_doa.mp3` | `id-ID` | ⏳ | `Jangan lupa membaca doa setiap hari ya! Ketuk tombol Dengar Arab, atau Latin dan Arti.` |
| 12 | 8. Wudu & Salat (Tab Wudu) | `guide_wudu.mp3` | `id-ID` | ⏳ | `Sebelum salat, kita berwudu dulu dengan tertib, dari langkah satu sampai sembilan ya!` |
| 13 | 8. Wudu & Salat (Tab Salat) | `guide_salat.mp3` | `id-ID` | ⏳ | `Ayo ikuti gerakan salat satu per satu dengan tenang, lembut, dan penuh kekhusyukan.` |
| 14 | 9. Akhlak Islami | `guide_akhlak.mp3` | `id-ID` | ⏳ | `Pilih sikap terbaik di setiap cerita agar menjadi anak Muslim yang disayang Allah dan orang tua!` |
| 15 | 10. Bahasa Inggris | `guide_english.mp3` | `id-ID` | ⏳ | `Ayo belajar bahasa Inggris bersama! Ketuk kartu untuk mendengar pengucapan yang jelas.` |
| 16 | 11. Game Edukasi | `guide_games.mp3` | `id-ID` | ⏳ | `Ayo pilih satu dari sebelas permainan edukasi seru untuk mengumpulkan bintang kebaikan!` |
| 17 | 12. Rapor Perkembangan | `guide_report.mp3` | `id-ID` | ⏳ | `Masya Allah, hebat sekali! Lihat perjalanan belajarmu terus bertambah. Tetap semangat mengaji dan belajar ya!` |

*(Opsional rekomendasi — 4 sub-panduan Pendidikan Islam bila dipisah per tab: `islam_guide_rukun_islam.mp3`, `islam_guide_rukun_iman.mp3`, `islam_guide_salat_wajib.mp3`, `islam_guide_asmaul_husna.mp3` di `assets/audio/islam/`.)*

### 5.3 Pujian & Motivasi (`app/src/main/assets/audio/salma/`)

| No | Nama File | Bahasa | Status | Naskah Siap Rekam (ElevenLabs) | Dipakai Pada |
| :---: | --- | :---: | :---: | --- | --- |
| 18 | `praise_correct.mp3` | `id-ID` | ⏳ | `Masya Allah, benar! Hebat sekali!` | Kuis Hijaiyah & seluruh game kuis |
| 19 | `praise_wudu_complete.mp3` | `id-ID` | ⏳ | `Masya Allah, urutan wudumu benar semua! Pintar sekali!` | Game Susun Urutan Wudu |
| 20 | `try_again.mp3` | `id-ID` | ⏳ | `Coba lagi ya, semangat! Kamu pasti bisa!` | Kuis Hijaiyah & permainan |
| 21 | `try_again_soft.mp3` | `id-ID` | ⏳ | `Belum tepat, tidak apa-apa. Yuk, coba lagi ya!` | Game kuis & susun wudu |
| 22 | `praise_counting_retry.mp3` *(ekspansi)* | `id-ID` | ⏳ | `Yuk, coba hitung sekali lagi pelan-pelan ya!` | Modul Berhitung |
| 23 | `akhlak_retry_soft.mp3` *(ekspansi)* | `id-ID` | ⏳ | `Hmm, yuk pilih sikap yang lebih baik ya!` | Modul Akhlak Islami |

### 5.4 Instruksi 11 Permainan Edukasi (`app/src/main/assets/audio/game/` — Rekomendasi Ekspansi)

> File-file ini siap diproduksi pada Tahap 1 agar setiap permainan memiliki pembuka suara Bu Guru Salma yang khas. (Penghubung pemanggilan kode dapat diaktifkan pada tahap pengembangan berikutnya.)

| No | Game | Nama File | Bahasa | Status | Naskah Siap Rekam (ElevenLabs) |
| :---: | --- | --- | :---: | :---: | --- |
| 24 | 1. Tebak Huruf Hijaiyah | `g_hijaiyah_intro.mp3` | `id-ID` | ⏳ | `Ayo dengarkan baik-baik, lalu pilih huruf Hijaiyah yang tepat ya!` |
| 25 | 2. Tebak Huruf ABC | `g_abc_intro.mp3` | `id-ID` | ⏳ | `Yuk, tebak huruf awal dari kata yang disebutkan!` |
| 26 | 3. Tebak Angka 1–20 | `g_angka_intro.mp3` | `id-ID` | ⏳ | `Ayo cari angka yang sesuai dengan namanya!` |
| 27 | 4. Hitung Gambar Ceria | `g_hitung_intro.mp3` | `id-ID` | ⏳ | `Hitung gambar di layar pelan-pelan, lalu pilih angkanya ya!` |
| 28 | 5. Tambah & Kurang | `g_math_intro.mp3` | `id-ID` | ⏳ | `Yuk berhitung tambah dan kurang bersama Rayyan!` |
| 29 | 6. Tebak Warna Indah | `g_warna_intro.mp3` | `id-ID` | ⏳ | `Dengarkan nama warnanya, lalu pilih lingkaran warna yang benar!` |
| 30 | 7. Tebak Bentuk | `g_bentuk_intro.mp3` | `id-ID` | ⏳ | `Lihat bentuk di layar baik-baik. Apa ya nama bentuk ini?` |
| 31 | 8. Tebak Doa Harian | `g_doa_intro.mp3` | `id-ID` | ⏳ | `Ayo tebak, kapan kita membaca doa yang ada di layar?` |
| 32 | 9. Susun Urutan Wudu | `g_wudu_intro.mp3` | `id-ID` | ⏳ | `Ketuk langkah wudu secara berurutan, dari nomor satu sampai selesai ya!` |
| 33 | 10. Kartu Memori Islami | `g_memori_intro.mp3` | `id-ID` | ⏳ | `Buka kartu dan temukan enam pasang huruf Hijaiyah yang kembar!` |
| 34 | 11. Pilih Akhlak Baik | `g_akhlak_intro.mp3` | `id-ID` | ⏳ | `Dengarkan ceritanya, lalu pilih sikap anak Muslim yang paling baik ya!` |

---

## 6. TAHAP 2 — Naskah Lengkap Materi Bahasa Indonesia (Bu Guru Salma)

### 6.1 Alphabet ABC (`app/src/main/assets/audio/alphabet/` — 26 File)

| File | Naskah Siap Rekam (`id-ID`) | File | Naskah Siap Rekam (`id-ID`) |
| --- | --- | --- | --- |
| `a.mp3` | `A. Apel. Juga awal kata Allah dan Alhamdulillah.` | `n.mp3` | `N. Nabi. Kita meneladani akhlak mulia Nabi.` |
| `b.mp3` | `B. Buku. Ucapkan Bismillah sebelum membaca.` | `o.mp3` | `O. Obat. Allah yang memberi kesembuhan.` |
| `c.mp3` | `C. Cahaya. Anak Muslim selalu ceria belajar.` | `p.mp3` | `P. Pohon. Pohon memberi udara sejuk untuk kita.` |
| `d.mp3` | `D. Doa. Yuk berdoa sebelum dan sesudah makan.` | `q.mp3` | `Q. Quran. Kitab suci umat Islam yang indah.` |
| `e.mp3` | `E. Emas. Berbuat baik seperti harta yang mulia.` | `r.mp3` | `R. Rumah. Rumah bersih membuat hati nyaman.` |
| `f.mp3` | `F. Fajar. Waktu salat Subuh saat fajar tiba.` | `s.mp3` | `S. Salam. Assalamu'alaikum, sapaan penuh doa.` |
| `g.mp3` | `G. Gajah. Hewan besar ciptaan Allah.` | `t.mp3` | `T. Tangan. Makan dan minum gunakan tangan kanan.` |
| `h.mp3` | `H. Hujan. Hujan adalah berkah dari langit.` | `u.mp3` | `U. Ustadzah. Guru ramah yang mengajari kita mengaji.` |
| `i.mp3` | `I. Ibu. Sayangilah ibu dan ayah setiap hari.` | `v.mp3` | `V. Vas bunga. Bunga warna-warni sangat cantik.` |
| `j.mp3` | `J. Jari. Jari tangan kita membantu berhitung.` | `w.mp3` | `W. Wudu. Berwudu sebelum melaksanakan salat.` |
| `k.mp3` | `K. Kurma. Buah manis sunnah Rasulullah.` | `x.mp3` | `X. Xilofon. Alat musik ketuk berbunyi ceria.` |
| `l.mp3` | `L. Lentera. Lentera menerangi rumah saat malam.` | `y.mp3` | `Y. Yatim. Anak baik suka berbagi dan menyayangi.` |
| `m.mp3` | `M. Masjid. Rumah Allah tempat kita beribadah.` | `z.mp3` | `Z. Zakat. Berbagi kepada teman yang membutuhkan.` |

### 6.2 Angka 1–20 (`app/src/main/assets/audio/angka/` — 20 File)

| File | Naskah Siap Rekam (`id-ID` + nama angka Arab) | File | Naskah Siap Rekam (`id-ID` + nama angka Arab) |
| --- | --- | --- | --- |
| `1.mp3` | `Satu. Dalam bahasa Arab, Wahid.` | `11.mp3` | `Sebelas. Dalam bahasa Arab, Ahada 'Asyar.` |
| `2.mp3` | `Dua. Dalam bahasa Arab, Itsnan.` | `12.mp3` | `Dua belas. Dalam bahasa Arab, Itsna 'Asyar.` |
| `3.mp3` | `Tiga. Dalam bahasa Arab, Tsalatsah.` | `13.mp3` | `Tiga belas. Dalam bahasa Arab, Tsalatsata 'Asyar.` |
| `4.mp3` | `Empat. Dalam bahasa Arab, Arba'ah.` | `14.mp3` | `Empat belas. Dalam bahasa Arab, Arba'ata 'Asyar.` |
| `5.mp3` | `Lima. Dalam bahasa Arab, Khamsah.` | `15.mp3` | `Lima belas. Dalam bahasa Arab, Khamsata 'Asyar.` |
| `6.mp3` | `Enam. Dalam bahasa Arab, Sittah.` | `16.mp3` | `Enam belas. Dalam bahasa Arab, Sittata 'Asyar.` |
| `7.mp3` | `Tujuh. Dalam bahasa Arab, Sab'ah.` | `17.mp3` | `Tujuh belas. Dalam bahasa Arab, Sab'ata 'Asyar.` |
| `8.mp3` | `Delapan. Dalam bahasa Arab, Tsamaniyah.` | `18.mp3` | `Delapan belas. Dalam bahasa Arab, Tsamaniyata 'Asyar.` |
| `9.mp3` | `Sembilan. Dalam bahasa Arab, Tis'ah.` | `19.mp3` | `Sembilan belas. Dalam bahasa Arab, Tis'ata 'Asyar.` |
| `10.mp3` | `Sepuluh. Dalam bahasa Arab, 'Asyarah.` | `20.mp3` | `Dua puluh. Dalam bahasa Arab, 'Isyrun.` |

### 6.3 Berhitung Gambar (`app/src/main/assets/audio/berhitung/` — 12 File)

| File | Naskah Siap Rekam (`id-ID`) | File | Naskah Siap Rekam (`id-ID`) |
| --- | --- | --- | --- |
| `c1.mp3` | `Satu bintang ditambah satu bintang, sama dengan berapa ya?` | `c7.mp3` | `Empat bintang dikurangi satu, sama dengan berapa ya?` |
| `c2.mp3` | `Dua daun ditambah satu daun, sama dengan berapa ya?` | `c8.mp3` | `Lima daun dikurangi dua daun, sama dengan berapa ya?` |
| `c3.mp3` | `Dua hati ditambah dua hati, sama dengan berapa ya?` | `c9.mp3` | `Empat bintang ditambah tiga bintang, sama dengan berapa ya?` |
| `c4.mp3` | `Tiga bunga ditambah dua bunga, sama dengan berapa ya?` | `c10.mp3` | `Lima buku ditambah tiga buku, sama dengan berapa ya?` |
| `c5.mp3` | `Empat buku ditambah dua buku, sama dengan berapa ya?` | `c11.mp3` | `Enam bunga dikurangi dua bunga, sama dengan berapa ya?` |
| `c6.mp3` | `Tiga tetes air dikurangi satu, sama dengan berapa ya?` | `c12.mp3` | `Lima hati ditambah empat hati, sama dengan berapa ya?` |

### 6.4 Warna dan Bentuk (`app/src/main/assets/audio/warna/` — 18 File)

**Warna (10 file):**

| File | Naskah Siap Rekam (`id-ID`) |
| --- | --- |
| `c_sage.mp3` | `Hijau sage. Dalam bahasa Inggris, sage green. Seperti daun zaitun yang teduh.` |
| `c_merah.mp3` | `Merah. Dalam bahasa Inggris, red. Seperti buah apel dan delima.` |
| `c_emas.mp3` | `Kuning emas. Dalam bahasa Inggris, gold. Seperti cahaya bintang malam.` |
| `c_biru.mp3` | `Biru. Dalam bahasa Inggris, blue. Seperti langit cerah pagi hari.` |
| `c_oranye.mp3` | `Oranye. Dalam bahasa Inggris, orange. Seperti jeruk segar dan senja.` |
| `c_ungu.mp3` | `Ungu. Dalam bahasa Inggris, purple. Seperti buah anggur yang manis.` |
| `c_merah_muda.mp3` | `Merah muda. Dalam bahasa Inggris, pink. Seperti bunga mawar yang cantik.` |
| `c_cokelat.mp3` | `Cokelat. Dalam bahasa Inggris, brown. Seperti kurma dan batang pohon.` |
| `c_putih.mp3` | `Putih. Dalam bahasa Inggris, white. Seperti awan bersih dan kapas.` |
| `c_hitam.mp3` | `Hitam. Dalam bahasa Inggris, black. Seperti malam berbintang.` |

**Bentuk (8 file):**

| File | Naskah Siap Rekam (`id-ID`) |
| --- | --- |
| `s_circle.mp3` | `Lingkaran. Bulat seperti bola dan bulan purnama.` |
| `s_square.mp3` | `Persegi. Empat sisi sama panjang seperti jendela.` |
| `s_rectangle.mp3` | `Persegi panjang. Bentuk seperti sajadah dan buku.` |
| `s_triangle.mp3` | `Segitiga. Punya tiga sudut seperti atap rumah.` |
| `s_star.mp3` | `Bintang. Bersinar indah di langit malam.` |
| `s_heart.mp3` | `Hati. Lambang kasih sayang keluarga.` |
| `s_oval.mp3` | `Oval. Lonjong seperti buah telur.` |
| `s_crescent.mp3` | `Bulan sabit. Simbol indah di atas kubah masjid.` |

### 6.5 Pendidikan Islam — Penjelasan Non-Arab (`app/src/main/assets/audio/islam/` — 15 File)

| File | Kategori | Naskah Siap Rekam (`id-ID`) |
| --- | --- | --- |
| `ri2.mp3` | Rukun Islam | `Salat. Melaksanakan salat wajib lima waktu setiap hari.` |
| `ri3.mp3` | Rukun Islam | `Zakat. Berbagi kebaikan kepada orang yang membutuhkan.` |
| `ri4.mp3` | Rukun Islam | `Puasa. Berpuasa di bulan Ramadan dengan penuh sabar.` |
| `ri5.mp3` | Rukun Islam | `Haji. Beribadah ke Baitullah Makkah bagi yang mampu.` |
| `im1.mp3` | Rukun Iman | `Iman kepada Allah. Percaya bahwa Allah Maha Pencipta seluruh alam.` |
| `im2.mp3` | Rukun Iman | `Iman kepada Malaikat. Percaya malaikat selalu taat menjalankan perintah Allah.` |
| `im3.mp3` | Rukun Iman | `Iman kepada Kitab Allah. Al-Qur'an adalah kitab petunjuk bagi umat Islam.` |
| `im4.mp3` | Rukun Iman | `Iman kepada Rasul. Nabi Muhammad shallallahu alaihi wasallam adalah teladan mulia bagi kita.` |
| `im5.mp3` | Rukun Iman | `Iman kepada Hari Akhir. Setiap amal baik kita kelak mendapat pahala dari Allah.` |
| `im6.mp3` | Rukun Iman | `Iman kepada Qada dan Qadar. Selalu bersyukur dan sabar atas ketetapan Allah.` |
| `sw1.mp3` | Salat Wajib | `Subuh, dua rakaat. Dilaksanakan di pagi hari saat fajar terbit.` |
| `sw2.mp3` | Salat Wajib | `Zuhur, empat rakaat. Dilaksanakan saat tengah hari.` |
| `sw3.mp3` | Salat Wajib | `Asar, empat rakaat. Dilaksanakan di waktu sore hari.` |
| `sw4.mp3` | Salat Wajib | `Magrib, tiga rakaat. Dilaksanakan saat matahari terbenam.` |
| `sw5.mp3` | Salat Wajib | `Isya, empat rakaat. Dilaksanakan pada malam hari sebelum tidur.` |

### 6.6 Doa Harian — Judul & Arti Bahasa Indonesia (`app/src/main/assets/audio/doa/*_id.mp3` — 12 File)

| File | Naskah Siap Rekam (`id-ID` — Arti Doa) |
| --- | --- |
| `doa1_id.mp3` | `Doa sebelum makan. Artinya: Ya Allah, berkahilah rezeki yang Engkau berikan kepada kami dan peliharalah kami dari siksa api neraka.` |
| `doa2_id.mp3` | `Doa sesudah makan. Artinya: Segala puji bagi Allah yang telah memberi kami makan dan minum serta menjadikan kami muslim.` |
| `doa3_id.mp3` | `Doa sebelum tidur. Artinya: Dengan nama-Mu ya Allah aku hidup, dan dengan nama-Mu aku mati.` |
| `doa4_id.mp3` | `Doa bangun tidur. Artinya: Segala puji bagi Allah yang menghidupkan kami kembali setelah mematikan kami, dan kepada-Nya kami kembali.` |
| `doa5_id.mp3` | `Doa sebelum belajar. Artinya: Ya Allah, tambahkanlah ilmuku dan berikanlah aku pemahaman yang baik.` |
| `doa6_id.mp3` | `Doa untuk orang tua. Artinya: Ya Allah, ampunilah dosaku dan dosa kedua orang tuaku. Sayangilah mereka seperti mereka menyayangiku waktu kecil.` |
| `doa7_id.mp3` | `Doa masuk kamar mandi. Artinya: Ya Allah, aku berlindung kepada-Mu dari godaan setan laki-laki dan perempuan.` |
| `doa8_id.mp3` | `Doa keluar kamar mandi. Artinya: Aku memohon ampun-Mu. Segala puji bagi Allah yang telah menghilangkan kotoran dariku dan menyehatkanku.` |
| `doa9_id.mp3` | `Doa keluar rumah. Artinya: Dengan nama Allah, aku berserah diri kepada Allah. Tiada daya dan kekuatan kecuali dengan pertolongan Allah.` |
| `doa10_id.mp3` | `Doa masuk masjid. Artinya: Ya Allah, bukakanlah untukku pintu-pintu rahmat-Mu.` |
| `doa11_id.mp3` | `Doa keluar masjid. Artinya: Ya Allah, sesungguhnya aku memohon karunia dari-Mu.` |
| `doa12_id.mp3` | `Doa kebaikan dunia dan akhirat. Artinya: Ya Tuhan kami, berilah kami kebaikan di dunia dan di akhirat, serta lindungilah kami dari siksa api neraka.` |

### 6.7 Akhlak Islami (`app/src/main/assets/audio/salma/akhlak_*.mp3` — 10 File)

| File | Judul | Naskah Penguatan Bu Guru Salma (`id-ID`) |
| --- | --- | --- |
| `akhlak_ak1.mp3` | Salam & Senyum | `Hebat! Senyum adalah sedekah yang mudah.` |
| `akhlak_ak2.mp3` | Hormat Orang Tua | `Masya Allah! Anak saleh senang membantu orang tua.` |
| `akhlak_ak3.mp3` | Berkata Jujur | `Pintar sekali! Kejujuran membuat semua orang percaya.` |
| `akhlak_ak4.mp3` | Tolong Menolong | `Hebat! Allah menyayangi anak yang suka menolong.` |
| `akhlak_ak5.mp3` | Kata Ajaib Maaf | `Bagus sekali! Meminta maaf tanda hati yang mulia.` |
| `akhlak_ak6.mp3` | Terima Kasih | `Masya Allah! Mengucapkan terima kasih membuat hati bahagia.` |
| `akhlak_ak7.mp3` | Berbagi Mainan | `Indah sekali! Berbagi membuat bermain makin seru.` |
| `akhlak_ak8.mp3` | Menjaga Kebersihan | `Keren! Allah menyukai keindahan dan kebersihan.` |
| `akhlak_ak9.mp3` | Menyayangi Hewan | `Masya Allah! Menyayangi hewan mendapat pahala kebaikan.` |
| `akhlak_ak10.mp3` | Berbicara Lembut | `Pintar! Bicara sopan membuat semua merasa nyaman.` |

---

## 7. TAHAP 3 — Bahasa Inggris (`app/src/main/assets/audio/english/` — 36 File)

> Gunakan penutur / suara **Bahasa Inggris (`en-US` atau `en-GB`) yang jelas & ramah anak**, dengan kecepatan sekitar `0.90x`. Aplikasi saat ini memanggil **kata Bahasa Inggrisnya saja** (`word.english`).

| Kategori | File | Kata (Ucapkan) | Contoh Kalimat (Opsional Rekaman Lanjut) |
| --- | --- | --- | --- |
| **Salam** | `en1.mp3` | `Hello` | `Hello, my friend!` |
| **Salam** | `en2.mp3` | `Good morning` | `Good morning, Mom!` |
| **Salam** | `en3.mp3` | `Thank you` | `Thank you for helping me.` |
| **Salam** | `en4.mp3` | `Sorry` | `I am sorry.` |
| **Salam** | `en5.mp3` | `Please` | `Please sit down.` |
| **Salam** | `en6.mp3` | `Goodbye` | `Goodbye, see you tomorrow!` |
| **Keluarga** | `en7.mp3` | `Mother` | `I love my mother.` |
| **Keluarga** | `en8.mp3` | `Father` | `My father is kind.` |
| **Keluarga** | `en9.mp3` | `Brother` | `My brother reads a book.` |
| **Keluarga** | `en10.mp3` | `Sister` | `My sister smiles sweetly.` |
| **Keluarga** | `en11.mp3` | `Grandmother` | `Grandmother tells a story.` |
| **Keluarga** | `en12.mp3` | `Family` | `I love my family.` |
| **Angka** | `en13.mp3` | `One` | `One bright star.` |
| **Angka** | `en14.mp3` | `Two` | `Two green leaves.` |
| **Angka** | `en15.mp3` | `Three` | `Three sweet dates.` |
| **Angka** | `en16.mp3` | `Four` | `Four little birds.` |
| **Angka** | `en17.mp3` | `Five` | `Five daily prayers.` |
| **Angka** | `en18.mp3` | `Ten` | `Ten fingers to count.` |
| **Warna** | `en19.mp3` | `Green` | `The leaf is green.` |
| **Warna** | `en20.mp3` | `Gold` | `The star is gold.` |
| **Warna** | `en21.mp3` | `Blue` | `The sky is blue.` |
| **Warna** | `en22.mp3` | `Red` | `The apple is red.` |
| **Warna** | `en23.mp3` | `Yellow` | `The sun is yellow.` |
| **Warna** | `en24.mp3` | `White` | `The cloud is white.` |
| **Buah** | `en25.mp3` | `Apple` | `I eat a sweet apple.` |
| **Buah** | `en26.mp3` | `Banana` | `Yellow banana is yummy.` |
| **Buah** | `en27.mp3` | `Date` | `We eat a date.` |
| **Buah** | `en28.mp3` | `Orange` | `Fresh orange juice.` |
| **Buah** | `en29.mp3` | `Mango` | `Mango is delicious.` |
| **Buah** | `en30.mp3` | `Grape` | `Purple sweet grapes.` |
| **Hewan** | `en31.mp3` | `Cat` | `The cat is cute.` |
| **Hewan** | `en32.mp3` | `Bird` | `The bird can fly.` |
| **Hewan** | `en33.mp3` | `Fish` | `Fish swim in water.` |
| **Hewan** | `en34.mp3` | `Camel` | `Camel lives in the desert.` |
| **Hewan** | `en35.mp3` | `Butterfly` | `Pretty colorful butterfly.` |
| **Hewan** | `en36.mp3` | `Rabbit` | `The rabbit hops happily.` |

---

## 8. TAHAP 4 — Bacaan Islami & Huruf Hijaiyah (**WAJIB PELAFAL MANUSIA TERVERIFIKASI**)

> **PENTING:** Seluruh file di bagian ini **WAJIB** direkam oleh **ustazah / qari** dengan pelafalan, *makhraj*, panjang-pendek (*mad*), dan tajwid yang benar. Jangan gunakan TTS maupun suara AI generik untuk bagian ibadah ini.

### 8.1 Huruf Hijaiyah (`app/src/main/assets/audio/hijaiyah/` — 30 Entri × 4 Bentuk = 120 File)

Pola nama file untuk setiap baris: `<id>.mp3`, `<id>_fathah.mp3`, `<id>_kasrah.mp3`, `<id>_dhammah.mp3`.

| No | ID | Huruf Asli (`<id>.mp3`) | Nama | Fathah (`_fathah`) | Kasrah (`_kasrah`) | Dhammah (`_dhammah`) | Catatan Verifikasi |
| :---: | --- | :---: | --- | :---: | :---: | :---: | --- |
| 1 | `alif` | ا (`ألف`) | Alif | أَ (A) | إِ (I) | أُ (U) | ⚠️ Harakat di atas sebenarnya **Hamzah**; konfirmasi ustazah |
| 2 | `ba` | ب (`باء`) | Ba | بَ (Ba) | بِ (Bi) | بُ (Bu) | — |
| 3 | `ta` | ت (`تاء`) | Ta | تَ (Ta) | تِ (Ti) | تُ (Tu) | — |
| 4 | `tsa` | ث (`ثاء`) | Tsa | ثَ (Tsa) | ثِ (Tsi) | ثُ (Tsu) | Ujung lidah sedikit di antara gigi depan |
| 5 | `jim` | ج (`جيم`) | Jim | جَ (Ja) | جِ (Ji) | جُ (Ju) | — |
| 6 | `ha` | ح (`حاء`) | Ha bersih | حَ (Ha) | حِ (Hi) | حُ (Hu) | ⚠️ Tengah tenggorokan (bedakan dengan `haa`) |
| 7 | `kha` | خ (`خاء`) | Kho | خَ (Kho) | خِ (Khi) | خُ (Khu) | — |
| 8 | `dal` | د (`دال`) | Dal | دَ (Da) | دِ (Di) | دُ (Du) | — |
| 9 | `dzal` | ذ (`ذال`) | Dzal | ذَ (Dza) | ذِ (Dzi) | ذُ (Dzu) | — |
| 10 | `ra` | ر (`راء`) | Ro | رَ (Ro) | رِ (Ri) | رُ (Ru) | Perhatikan *tafkhim/tarqiq* |
| 11 | `zai` | ز (`زاي`) | Zai | زَ (Za) | زِ (Zi) | زُ (Zu) | — |
| 12 | `sin` | س (`سين`) | Sin | سَ (Sa) | سِ (Si) | سُ (Su) | — |
| 13 | `syin` | ش (`شين`) | Syin | شَ (Sya) | شِ (Syi) | شُ (Syu) | — |
| 14 | `shad` | ص (`صاد`) | Shod | صَ (Sho) | صِ (Shi) | صُ (Shu) | Huruf tebal (*isti'la*) |
| 15 | `dhad` | ض (`ضاد`) | Dhod | ضَ (Dho) | ضِ (Dhi) | ضُ (Dhu) | Huruf tebal (*isti'la*) |
| 16 | `tha` | ط (`طاء`) | Tho | طَ (Tho) | طِ (Thi) | طُ (Thu) | Huruf tebal (*isti'la*) |
| 17 | `zha` | ظ (`ظاء`) | Zho | ظَ (Zho) | ظِ (Zhi) | ظُ (Zhu) | Huruf tebal (*isti'la*) |
| 18 | `ain` | ع (`عين`) | Ain | عَ ('A) | عِ ('I) | عُ ('U) | Tengah tenggorokan |
| 19 | `ghain` | غ (`غين`) | Ghain | غَ (Gho) | غِ (Ghi) | غُ (Ghu) | — |
| 20 | `fa` | ف (`فاء`) | Fa | فَ (Fa) | فِ (Fi) | فُ (Fu) | — |
| 21 | `qaf` | ق (`قاف`) | Qof | قَ (Qo) | قِ (Qi) | قُ (Qu) | Pangkal lidah belakang |
| 22 | `kaf` | ك (`كاف`) | Kaf | كَ (Ka) | كِ (Ki) | كُ (Ku) | — |
| 23 | `lam` | ل (`لام`) | Lam | لَ (La) | لِ (Li) | لُ (Lu) | — |
| 24 | `mim` | م (`ميم`) | Mim | مَ (Ma) | مِ (Mi) | مُ (Mu) | — |
| 25 | `nun` | ن (`نون`) | Nun | نَ (Na) | نِ (Ni) | نُ (Nu) | — |
| 26 | `waw` | و (`واو`) | Wau | وَ (Wa) | وِ (Wi) | وُ (Wu) | — |
| 27 | `haa` | ه (`هاء`) | Ha besar | هَ (Ha) | هِ (Hi) | هُ (Hu) | ⚠️ Pangkal tenggorokan (bedakan dengan `ha`) |
| 28 | `lamalif` | لا (`لام ألف`) | Lam Alif | لَا (Laa) | لِي (Lii) | لُو (Luu) | ⚠️ `لِي` & `لُو` adalah Lam+Ya/Waw; konfirmasi ustazah |
| 29 | `hamzah` | ء (`همزة`) | Hamzah | أَ (A) | إِ (I) | أُ (U) | Pangkal tenggorokan |
| 30 | `ya` | ي (`ياء`) | Ya | يَ (Ya) | يِ (Yi) | يُ (Yu) | — |

### 8.2 Doa Harian — Bacaan Arab (`app/src/main/assets/audio/doa/*_ar.mp3` — 12 File)

| File | Judul Doa | Teks Arab di Kode (Wajib Dicek Tajwid & Harakat oleh Ustazah/Qari) |
| --- | --- | --- |
| `doa1_ar.mp3` | Sebelum Makan | اللَّهُمَّ بَارِكْ لَنَا فِيمَا رَزَقْتَنَا وَقِنَا عَذَابَ النَّارِ |
| `doa2_ar.mp3` | Sesudah Makan | الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ |
| `doa3_ar.mp3` | Sebelum Tidur | بِسْمِكَ اللَّهُمَّ أَحْيَا وَبِسْمِكَ أَمُوتُ |
| `doa4_ar.mp3` | Bangun Tidur | الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ |
| `doa5_ar.mp3` | Sebelum Belajar | رَبِّ زِدْنِي عِلْمًا وَارْزُقْنِي فَهْمًا |
| `doa6_ar.mp3` | Untuk Orang Tua | رَبِّ اغْفِرْ لِي وَلِوَالِدَيَّ وَارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا |
| `doa7_ar.mp3` | Masuk Kamar Mandi | اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ |
| `doa8_ar.mp3` | Keluar Kamar Mandi | غُفْرَانَكَ الْحَمْدُ لِلَّهِ الَّذِي أَذْهَبَ عَنِّي الْأَذَى وَعَافَانِي |
| `doa9_ar.mp3` | Keluar Rumah | بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ |
| `doa10_ar.mp3` | Masuk Masjid | اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ |
| `doa11_ar.mp3` | Keluar Masjid | اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ |
| `doa12_ar.mp3` | Kebaikan Dunia Akhirat | رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ |

### 8.3 Syahadat & Asmaul Husna (`app/src/main/assets/audio/islam/` — 7 File)

| File | Materi | Teks Arab di Kode | Catatan Verifikasi |
| --- | --- | :---: | --- |
| `ri1.mp3` | Syahadat | أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ *(belum lengkap di kode)* | ⚠️ **Wajib dilengkapi dua kalimat syahadat** saat rekaman manusia |
| `ah1.mp3` | Ar-Rahman | الرَّحْمَنُ | Maha Pengasih — cek *tasydid & mad* |
| `ah2.mp3` | Ar-Rahim | الرَّحِيمُ | Maha Penyayang |
| `ah3.mp3` | Al-Malik | الْمَلِكُ | Maha Merajai |
| `ah4.mp3` | As-Salam | السَّلَامُ | Maha Memberi keselamatan |
| `ah5.mp3` | Al-Khaliq | الْخَالِقُ | Maha Pencipta |
| `ah6.mp3` | As-Sami' | السَّمِيعُ | Maha Mendengar |

### 8.4 Wudu & Salat (`app/src/main/assets/audio/wudu/` — 17 File)

**Langkah Wudu (`w1.mp3`–`w9.mp3`):**

| File | Langkah | Teks Penjelasan + Bacaan yang Direkam | Catatan Verifikasi |
| --- | --- | --- | --- |
| `w1.mp3` | 1. Niat & Basmalah | `Langkah satu, niat dan basmalah. Ucapkan Bismillah di dalam hati dan lisan sebelum mulai berwudu.` + bacaan *Bismillah* | — |
| `w2.mp3` | 2. Mencuci Kedua Tangan | `Langkah dua, mencuci kedua tangan. Cuci kedua telapak tangan hingga pergelangan sebanyak tiga kali.` | — |
| `w3.mp3` | 3. Berkumur-kumur | `Langkah tiga, berkumur-kumur. Bersihkan mulut dengan berkumur lembut sebanyak tiga kali.` | — |
| `w4.mp3` | 4. Membasuh Hidung | `Langkah empat, membasuh hidung. Hirup sedikit air lalu keluarkan perlahan sebanyak tiga kali.` | — |
| `w5.mp3` | 5. Membasuh Wajah | `Langkah lima, membasuh wajah. Basuh seluruh wajah dari dahi sampai dagu sebanyak tiga kali.` | — |
| `w6.mp3` | 6. Membasuh Kedua Lengan | `Langkah enam, membasuh kedua lengan. Basuh tangan kanan lalu kiri dari jari hingga siku tiga kali.` | — |
| `w7.mp3` | 7. Mengusap Sebagian Kepala | `Langkah tujuh, mengusap sebagian kepala. Usap kepala lembut dari depan ke belakang dengan tangan basah.` | — |
| `w8.mp3` | 8. Mengusap Kedua Telinga | `Langkah delapan, mengusap kedua telinga. Usap bagian dalam dan luar kedua telinga dengan lembut.` | — |
| `w9.mp3` | 9. Membasuh Kedua Kaki | `Langkah sembilan, membasuh kedua kaki. Basuh kaki kanan lalu kiri sampai mata kaki sebanyak tiga kali.` + doa selesai wudu | ⚠️ Teks doa di kode terpotong; gunakan bacaan lengkap terverifikasi |

**Gerakan Salat (`s1.mp3`–`s8.mp3`):**

| File | Gerakan | Penjelasan + Bacaan Terverifikasi | Catatan Verifikasi |
| --- | --- | --- | --- |
| `s1.mp3` | 1. Niat & Takbiratul Ihram | Penjelasan berdiri menghadap kiblat + lafaz *Allahu Akbar* | — |
| `s2.mp3` | 2. Berdiri & Al-Fatihah | Penjelasan posisi sedekap + bacaan Surah Al-Fatihah | ⚠️ Di kode disingkat `"..."`; **wajib rekam lengkap dari mushaf** |
| `s3.mp3` | 3. Rukuk | Penjelasan posisi rukuk + bacaan *Subhaana rabbiyal 'azhiim* (dan tambahan *wa bihamdih* sesuai panduan sekolah/keluarga) | Verifikasi ustazah |
| `s4.mp3` | 4. I'tidal | Penjelasan bangkit dari rukuk + *Sami'allaahu liman hamidah* | Verifikasi bacaan lanjutan (*Rabbanaa lakal hamd*) |
| `s5.mp3` | 5. Sujud | Penjelasan posisi sujud + *Subhaana rabbiyal a'laa* | Verifikasi ustazah |
| `s6.mp3` | 6. Duduk Antara Dua Sujud | Penjelasan duduk tenang + doa duduk antara dua sujud | ⚠️ Di kode hanya potongan awal; gunakan versi lengkap terverifikasi |
| `s7.mp3` | 7. Tasyahud Akhir | Penjelasan duduk tasyahud akhir + bacaan tasyahud lengkap | ⚠️ Di kode disingkat `"..."`; **wajib rekam lengkap terverifikasi** |
| `s8.mp3` | 8. Salam | Penjelasan menoleh kanan lalu kiri + *Assalamu'alaikum warahmatullah* | Verifikasi ustazah |

---

## 9. Checklist Penyerahan File Tahap 1 (Siap Upload)

Setelah membuat file **Tahap 1** di ElevenLabs, simpan persis dengan nama file berikut lalu unggah/salin ke folder terkait:

- [x] `app/src/main/res/raw/bu_guru_salma.mp3` *(sudah ada)*
- [ ] `app/src/main/assets/audio/salma/greeting_rayyan.mp3`
- [ ] `app/src/main/assets/audio/salma/greeting_aisyah.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_hijaiyah.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_alphabet.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_angka.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_berhitung.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_warna.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_bentuk.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_islam.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_doa.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_wudu.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_salat.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_akhlak.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_english.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_games.mp3`
- [ ] `app/src/main/assets/audio/salma/guide_report.mp3`
- [ ] `app/src/main/assets/audio/salma/praise_correct.mp3`
- [ ] `app/src/main/assets/audio/salma/praise_wudu_complete.mp3`
- [ ] `app/src/main/assets/audio/salma/try_again.mp3`
- [ ] `app/src/main/assets/audio/salma/try_again_soft.mp3`
- [ ] `app/src/main/assets/audio/game/g_hijaiyah_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_abc_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_angka_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_hitung_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_math_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_warna_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_bentuk_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_doa_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_wudu_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_memori_intro.mp3` *(ekspansi)*
- [ ] `app/src/main/assets/audio/game/g_akhlak_intro.mp3` *(ekspansi)*
