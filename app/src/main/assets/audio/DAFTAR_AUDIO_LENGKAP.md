# Daftar Kebutuhan Audio Lengkap — CERIA ISLAMI

Dokumen ini menjadi panduan resmi produksi rekaman audio offline untuk **seluruh 12 menu pembelajaran** di aplikasi **CERIA ISLAMI**.

> **Aturan Penting Kualitas Audio**
> 1. **`res/raw/bu_guru_salma.mp3`** khusus digunakan untuk **Sapaan Utama Bu Guru Salma di Beranda** (tidak dipakai ulang untuk materi lain).
> 2. **Hijaiyah, Doa Harian, Syahadat, Asmaul Husna, dan Bacaan Salat** **wajib** direkam oleh pelafal manusia yang fasih dan terverifikasi (ustazah/qari).
> 3. **Bahasa Inggris** wajib menggunakan pelafal Bahasa Inggris yang benar (`en-US` / `en-GB`).
> 4. **Sapaan, instruksi, penjelasan, dan motivasi** menggunakan suara perempuan Indonesia yang hangat & ceria (**Bu Guru Salma**).
> 5. Semua file diletakkan di `app/src/main/assets/audio/` (format `.mp3`, 44.1 kHz, mono, tanpa API key di aplikasi).

---

## Status Ringkas

| Status | Lokasi | Keterangan |
| --- | --- | --- |
| ✅ **Sudah Tersedia** | `app/src/main/res/raw/bu_guru_salma.mp3` | Rekaman ElevenLabs Bu Guru Salma (~18,4 detik, 304 KB, sapaan Beranda) |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/salma/` | Instruksi 12 menu, sapaan Rayyan & Aisyah, pujian, dan motivasi |
| ⏳ **Perlu Rekaman (Terverifikasi)** | `app/src/main/assets/audio/hijaiyah/` | 30 huruf × 4 bentuk (Asli, Fathah, Kasrah, Dhammah) = 120 file |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/alphabet/` | 26 huruf A–Z + kata |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/angka/` | 20 angka 1–20 (Indonesia, Arab, Inggris) |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/warna/` | 10 warna + 8 bentuk |
| ⏳ **Perlu Rekaman (Sebagian Terverifikasi)** | `app/src/main/assets/audio/islam/` | 22 materi Rukun Islam, Rukun Iman, Salat Wajib, Asmaul Husna |
| ⏳ **Perlu Rekaman (Terverifikasi)** | `app/src/main/assets/audio/doa/` | 12 doa × 2 bahasa (Arab & Latin/Arti) = 24 file |
| ⏳ **Perlu Rekaman (Terverifikasi)** | `app/src/main/assets/audio/wudu/` | 9 langkah wudu + 8 gerakan salat |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/salma/akhlak_*.mp3` | 10 cerita & penguatan akhlak |
| ⏳ **Perlu Rekaman (Bahasa Inggris)** | `app/src/main/assets/audio/english/` | 36 kosakata Bahasa Inggris |
| ⏳ **Perlu Rekaman** | `app/src/main/assets/audio/game/` | Instruksi & feedback permainan edukasi |

---

## 1. Sapaan, Panduan & Motivasi Bu Guru Salma (`salma/`)

| File | Status | Teks Rekaman (Bahasa Indonesia Hangat) |
| --- | --- | --- |
| `res/raw/bu_guru_salma.mp3` | ✅ | Sapaan utama Beranda (sudah terpasang & terverifikasi) |
| `assets/audio/salma/greeting_rayyan.mp3` | ⏳ | "Assalamu'alaikum! Aku Rayyan. Ayo belajar bersama!" |
| `assets/audio/salma/greeting_aisyah.mp3` | ⏳ | "Assalamu'alaikum! Aku Aisyah. Ayo belajar bersama!" |
| `assets/audio/salma/guide_hijaiyah.mp3` | ⏳ | "Yuk belajar mengenal huruf Hijaiyah satu per satu dengan tenang ya!" |
| `assets/audio/salma/guide_alphabet.mp3` | ⏳ | "Yuk kenali huruf besar dan kecil A sampai Z!" |
| `assets/audio/salma/guide_angka.mp3` | ⏳ | "Ayo belajar angka satu sampai dua puluh bersama!" |
| `assets/audio/salma/guide_berhitung.mp3` | ⏳ | "Hitung gambar di kotak kiri dan kanan perlahan ya! Kamu pasti bisa." |
| `assets/audio/salma/guide_warna.mp3` | ⏳ | "Lihat warna-warna indah ciptaan Allah! Ketuk kartu untuk mendengar namanya dan tandai bila sudah hafal." |
| `assets/audio/salma/guide_bentuk.mp3` | ⏳ | "Kenali bentuk lingkaran, bintang, hingga bulan sabit di sekitarmu!" |
| `assets/audio/salma/guide_islam.mp3` | ⏳ | "Mari mengenal dasar-dasar agama Islam dengan penuh cinta dan rasa syukur kepada Allah!" |
| `assets/audio/salma/guide_doa.mp3` | ⏳ | "Jangan lupa membaca doa setiap hari ya! Ketuk tombol Dengar Arab atau Latin dan Arti." |
| `assets/audio/salma/guide_wudu.mp3` | ⏳ | "Sebelum salat, kita berwudu dulu dengan tertib dari langkah 1 sampai 9 ya!" |
| `assets/audio/salma/guide_salat.mp3` | ⏳ | "Ayo ikuti gerakan salat satu per satu dengan tenang dan penuh kekhusyukan." |
| `assets/audio/salma/guide_akhlak.mp3` | ⏳ | "Pilih sikap terbaik di setiap cerita agar menjadi anak Muslim yang disayang Allah dan orang tua!" |
| `assets/audio/salma/guide_english.mp3` | ⏳ | "Ayo belajar bahasa Inggris! Ketuk kartu untuk mendengar pengucapan yang jelas." |
| `assets/audio/salma/guide_games.mp3` | ⏳ | "Ayo pilih satu dari sebelas permainan edukasi seru untuk mengumpulkan bintang kebaikan!" |
| `assets/audio/salma/guide_report.mp3` | ⏳ | "MasyaAllah, hebat sekali! Lihat progres belajarmu terus bertambah. Tetap semangat belajar ya!" |
| `assets/audio/salma/praise_correct.mp3` | ⏳ | "MasyaAllah, benar! Hebat sekali!" |
| `assets/audio/salma/praise_wudu_complete.mp3` | ⏳ | "MasyaAllah, urutan wudumu benar semua!" |
| `assets/audio/salma/try_again.mp3` | ⏳ | "Coba lagi ya, semangat!" |
| `assets/audio/salma/try_again_soft.mp3` | ⏳ | "Belum tepat, yuk coba lagi ya!" |

---

## 2. Huruf Hijaiyah (`hijaiyah/` — Wajib Pelafal Manusia Terverifikasi)

Untuk setiap ID huruf di bawah, sediakan **4 file**: `<id>.mp3`, `<id>_fathah.mp3`, `<id>_kasrah.mp3`, `<id>_dhammah.mp3`.

- `alif`: ا (Alif) — A / I / U
- `ba`: ب (Ba) — Ba / Bi / Bu
- `ta`: ت (Ta) — Ta / Ti / Tu
- `tsa`: ث (Tsa) — Tsa / Tsi / Tsu
- `jim`: ج (Jim) — Ja / Ji / Ju
- `ha`: ح (Ha bersih) — Ha / Hi / Hu
- `kha`: خ (Kho) — Kho / Khi / Khu
- `dal`: د (Dal) — Da / Di / Du
- `dzal`: ذ (Dzal) — Dza / Dzi / Dzu
- `ra`: ر (Ro) — Ro / Ri / Ru
- `zai`: ز (Zai) — Za / Zi / Zu
- `sin`: س (Sin) — Sa / Si / Su
- `syin`: ش (Syin) — Sya / Syi / Syu
- `shad`: ص (Shod) — Sho / Shi / Shu
- `dhad`: ض (Dhod) — Dho / Dhi / Dhu
- `tha`: ط (Tho) — Tho / Thi / Thu
- `zha`: ظ (Zho) — Zho / Zhi / Zhu
- `ain`: ع (Ain) — 'A / 'I / 'U
- `ghain`: غ (Ghain) — Gho / Ghi / Ghu
- `fa`: ف (Fa) — Fa / Fi / Fu
- `qaf`: ق (Qof) — Qo / Qi / Qu
- `kaf`: ك (Kaf) — Ka / Ki / Ku
- `lam`: ل (Lam) — La / Li / Lu
- `mim`: م (Mim) — Ma / Mi / Mu
- `nun`: ن (Nun) — Na / Ni / Nu
- `waw`: و (Wau) — Wa / Wi / Wu
- `haa`: ه (Ha besar) — Ha / Hi / Hu
- `lamalif`: لا (Lam Alif) — Laa / Lii / Luu
- `hamzah`: ء (Hamzah) — A / I / U
- `ya`: ي (Ya) — Ya / Yi / Yu

---

## 3. Alphabet ABC (`alphabet/`)

`a.mp3` s.d. `z.mp3` — format teks: `"<Huruf>. <Kata>."`
- `a`: A, Apel | `b`: B, Buku | `c`: C, Cahaya | `d`: D, Doa | `e`: E, Emas | `f`: F, Fajar
- `g`: G, Gajah | `h`: H, Hujan | `i`: I, Ibu | `j`: J, Jari | `k`: K, Kurma | `l`: L, Lentera
- `m`: M, Masjid | `n`: N, Nabi | `o`: O, Obat | `p`: P, Pohon | `q`: Q, Qur'an | `r`: R, Rumah
- `s`: S, Salam | `t`: T, Tangan | `u`: U, Ustadzah | `v`: V, Vas Bunga | `w`: W, Wudu
- `x`: X, Xilofon | `y`: Y, Yatim | `z`: Z, Zakat

---

## 4. Angka 1–20 (`angka/`)

`1.mp3` s.d. `20.mp3`:
- `1`: "Satu. Dalam bahasa Arab, Wahid."
- `2`: "Dua. Dalam bahasa Arab, Itsnan."
- `3`: "Tiga. Dalam bahasa Arab, Tsalatsah."
- `4`: "Empat. Dalam bahasa Arab, Arba'ah."
- `5`: "Lima. Dalam bahasa Arab, Khamsah."
- `6`: "Enam. Dalam bahasa Arab, Sittah."
- `7`: "Tujuh. Dalam bahasa Arab, Sab'ah."
- `8`: "Delapan. Dalam bahasa Arab, Tsamaniyah."
- `9`: "Sembilan. Dalam bahasa Arab, Tis'ah."
- `10`: "Sepuluh. Dalam bahasa Arab, 'Asyarah."
- `11`: "Sebelas. Dalam bahasa Arab, Ahada 'Asyar."
- `12`: "Dua Belas. Dalam bahasa Arab, Itsna 'Asyar."
- `13`: "Tiga Belas. Dalam bahasa Arab, Tsalatsata 'Asyar."
- `14`: "Empat Belas. Dalam bahasa Arab, Arba'ata 'Asyar."
- `15`: "Lima Belas. Dalam bahasa Arab, Khamsata 'Asyar."
- `16`: "Enam Belas. Dalam bahasa Arab, Sittata 'Asyar."
- `17`: "Tujuh Belas. Dalam bahasa Arab, Sab'ata 'Asyar."
- `18`: "Delapan Belas. Dalam bahasa Arab, Tsamaniyata 'Asyar."
- `19`: "Sembilan Belas. Dalam bahasa Arab, Tis'ata 'Asyar."
- `20`: "Dua Puluh. Dalam bahasa Arab, 'Isyrun."

---

## 5. Warna dan Bentuk (`warna/`)

**Warna (`c_*.mp3`):** `c_sage` (Hijau Sage), `c_merah` (Merah), `c_emas` (Kuning Emas), `c_biru` (Biru), `c_oranye` (Oranye), `c_ungu` (Ungu), `c_merah_muda` (Merah Muda), `c_cokelat` (Cokelat), `c_putih` (Putih), `c_hitam` (Hitam).
**Bentuk (`s_*.mp3`):** `s_circle` (Lingkaran), `s_square` (Persegi), `s_rectangle` (Persegi Panjang), `s_triangle` (Segitiga), `s_star` (Bintang), `s_heart` (Hati), `s_oval` (Oval), `s_crescent` (Bulan Sabit).

---

## 6. Pendidikan Islam (`islam/`)

- **Rukun Islam:** `ri1.mp3` (Syahadat — **wajib terverifikasi**), `ri2.mp3` (Salat), `ri3.mp3` (Zakat), `ri4.mp3` (Puasa), `ri5.mp3` (Haji).
- **Rukun Iman:** `im1.mp3`–`im6.mp3` (Allah, Malaikat, Kitab Allah, Rasul, Hari Akhir, Qada & Qadar).
- **Salat Wajib:** `sw1.mp3`–`sw5.mp3` (Subuh, Zuhur, Asar, Magrib, Isya).
- **Asmaul Husna (Wajib Terverifikasi):** `ah1.mp3` (Ar-Rahman), `ah2.mp3` (Ar-Rahim), `ah3.mp3` (Al-Malik), `ah4.mp3` (As-Salam), `ah5.mp3` (Al-Khaliq), `ah6.mp3` (As-Sami').

---

## 7. Doa Harian (`doa/` — Wajib Pelafal Manusia Terverifikasi)

Setiap doa memiliki 2 file: `<id>_ar.mp3` (bacaan Arab fasih) dan `<id>_id.mp3` (judul + arti Bahasa Indonesia).
- `doa1`: Doa Sebelum Makan
- `doa2`: Doa Sesudah Makan
- `doa3`: Doa Sebelum Tidur
- `doa4`: Doa Bangun Tidur
- `doa5`: Doa Sebelum Belajar
- `doa6`: Doa Untuk Orang Tua
- `doa7`: Doa Masuk Kamar Mandi
- `doa8`: Doa Keluar Kamar Mandi
- `doa9`: Doa Keluar Rumah
- `doa10`: Doa Masuk Masjid
- `doa11`: Doa Keluar Masjid
- `doa12`: Doa Kebaikan Dunia Akhirat

---

## 8. Wudu dan Salat (`wudu/` — Bacaan Wajib Terverifikasi)

- **Wudu:** `w1.mp3`–`w9.mp3` (Niat & Basmalah, Mencuci Tangan, Berkumur, Membasuh Hidung, Membasuh Wajah, Membasuh Lengan, Mengusap Kepala, Mengusap Telinga, Membasuh Kaki).
- **Salat:** `s1.mp3`–`s8.mp3` (Takbiratul Ihram, Berdiri & Al-Fatihah, Rukuk, I'tidal, Sujud, Duduk Antara Dua Sujud, Tasyahud Akhir, Salam).

---

## 9. Akhlak Islami (`salma/akhlak_*.mp3`)

`akhlak_ak1.mp3` s.d. `akhlak_ak10.mp3`:
Salam & Senyum, Hormat Orang Tua, Berkata Jujur, Tolong Menolong, Kata Ajaib Maaf, Terima Kasih, Berbagi Mainan, Menjaga Kebersihan, Menyayangi Hewan, Berbicara Lembut.

---

## 10. Bahasa Inggris (`english/` — Pelafalan Bahasa Inggris Benar)

36 kosakata (`en1.mp3`–`en36.mp3`):
- **Salam:** `en1` Hello, `en2` Good morning, `en3` Thank you, `en4` Sorry, `en5` Please, `en6` Goodbye.
- **Keluarga:** `en7` Mother, `en8` Father, `en9` Brother, `en10` Sister, `en11` Grandmother, `en12` Family.
- **Angka:** `en13` One, `en14` Two, `en15` Three, `en16` Four, `en17` Five, `en18` Ten.
- **Warna:** `en19` Green, `en20` Gold, `en21` Blue, `en22` Red, `en23` Yellow, `en24` White.
- **Buah:** `en25` Apple, `en26` Banana, `en27` Date, `en28` Orange, `en29` Mango, `en30` Grape.
- **Hewan:** `en31` Cat, `en32` Bird, `en33` Fish, `en34` Camel, `en35` Butterfly, `en36` Rabbit.

---

## 11. Permainan Edukasi & Rapor

- Seluruh 11 permainan memakai feedback bersama `praise_correct.mp3`, `praise_wudu_complete.mp3`, `try_again.mp3`, dan `try_again_soft.mp3` sehingga konsisten dengan suara **Bu Guru Salma**.
- Rapor menggunakan `guide_report.mp3` (atau bacaan ringkasan dinamis berdasarkan bintang, lencana, dan jumlah huruf Hijaiyah anak).
