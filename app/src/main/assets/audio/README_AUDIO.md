# Panduan Audio Alami & Rekaman Manusia — CERIA ISLAMI

Aplikasi **CERIA ISLAMI** kini menggunakan **mesin audio hybrid offline-first** (`HijaiyahAudioPlayer.kt` + `AudioCatalog.kt`):

1. **Prioritas 1 — Rekaman Lokal Offline (`app/src/main/assets/audio/`)**
   Begitu file audio (`.mp3`, `.m4a`, `.ogg`, atau `.wav`) diletakkan di lokasi yang sesuai, aplikasi **langsung memutar file tersebut secara offline** melalui `MediaPlayer` tanpa koneksi internet dan tanpa API key di dalam APK.
2. **Prioritas 2 — Pemilih Suara Perempuan Natural Terbaik di Perangkat**
   Jika file rekaman tertentu belum tersedia, aplikasi otomatis memilih suara perempuan Bahasa Indonesia / Arab / Inggris berkualitas tertinggi yang terpasang di perangkat (`QUALITY_HIGH` / `QUALITY_VERY_HIGH` / Neural / WaveNet).
3. **Prioritas 3 — Jeda Kalimat Alami**
   Kalimat Bu Guru Salma otomatis diberi jeda napas alami di antara tanda titik (`.`), seru (`!`), tanya (`?`), dan titik dua (`:`) dengan tempo mengajar TK yang hangat (`0.88x`) tanpa distorsi nada tinggi.

---

## Struktur Folder Audio Lokal

Simpan file audio Anda di dalam folder berikut:

- `salma/` — Sapaan, panduan, dan pujian **Bu Guru Salma**
  - `greeting_rayyan.mp3` — *"Assalamu'alaikum! Aku Rayyan. Ayo belajar bersama!"*
  - `greeting_aisyah.mp3` — *"Assalamu'alaikum! Aku Aisyah. Ayo belajar bersama!"*
  - `praise_correct.mp3` — *"MasyaAllah, benar! Hebat sekali!"*
  - `try_again.mp3` — *"Coba lagi ya, semangat!"*
  - `try_again_soft.mp3` — *"Belum tepat, yuk coba lagi ya!"*
  - `praise_wudu_complete.mp3` — *"MasyaAllah, urutan wudumu benar semua!"*
  - `guide_alphabet.mp3` — *"Yuk kenali huruf besar dan kecil A sampai Z!"*
  - `guide_angka.mp3` — *"Ayo belajar angka satu sampai dua puluh bersama!"*
- `hijaiyah/` — **Wajib rekaman pelafal manusia terverifikasi (ustazah/qari)**
  - `alif.mp3`, `alif_fathah.mp3`, `alif_kasrah.mp3`, `alif_dhammah.mp3`
  - `ba.mp3`, `ta.mp3`, `tsa.mp3`, ..., `lamalif.mp3`, `hamzah.mp3`, `ya.mp3`
- `doa/` — **Wajib rekaman pelafal manusia terverifikasi**
  - `doa1_ar.mp3` & `doa1_id.mp3` sampai `doa12_ar.mp3` & `doa12_id.mp3`
- `alphabet/` — `a.mp3` sampai `z.mp3`
- `angka/` — `1.mp3` sampai `20.mp3`
- `english/` — `en1.mp3` sampai `en36.mp3`
- `warna/` — `c_sage.mp3`, `s_circle.mp3`, dll.
- `wudu/` — `w1.mp3`–`w9.mp3`, `s1.mp3`–`s8.mp3`
- `islam/` — `ri1.mp3`–`ri5.mp3`, `im1.mp3`–`im6.mp3`, `sw1.mp3`–`sw5.mp3`, `ah1.mp3`–`ah6.mp3`

> **Penting:** Jangan memasukkan API key layanan suara langsung ke dalam kode Android/APK. Untuk membuat file audio **Bu Guru Salma** menggunakan layanan suara neural berkualitas tinggi (Google Cloud TTS `id-ID-Neural2-A`, Azure Speech `id-ID-GadisNeural`, atau ElevenLabs), jalankan skrip offline di `tools/generate_salma_audio.py` dari komputer Anda menggunakan environment variable rahasia. File MP3 yang dihasilkan cukup disimpan ke `app/src/main/assets/audio/` lalu build ulang APK (atau push ke GitHub Actions).
