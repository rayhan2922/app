#!/usr/bin/env python3
"""
Skrip pembuat audio offline untuk suara Bu Guru Salma (CERIA ISLAMI).

PENTING:
- Jangan pernah menulis API key langsung di kode Android/APK maupun di file ini.
- Set API key melalui environment variable sebelum menjalankan skrip:
  * Google Cloud TTS (id-ID-Neural2-A / suara perempuan Indonesia natural):
      export GOOGLE_TTS_API_KEY="kunci_anda"
      python3 tools/generate_salma_audio.py --provider google
  * Azure AI Speech (id-ID-GadisNeural / mendukung gaya ceria & ramah):
      export AZURE_SPEECH_KEY="kunci_anda"
      export AZURE_SPEECH_REGION="southeastasia"
      python3 tools/generate_salma_audio.py --provider azure
  * ElevenLabs (voice ID custom perempuan Indonesia hangat):
      export ELEVENLABS_API_KEY="kunci_anda"
      export ELEVENLABS_VOICE_ID="voice_id_pilihan_anda"
      python3 tools/generate_salma_audio.py --provider elevenlabs

File MP3 disimpan ke app/src/main/assets/audio/ sehingga APK bekerja 100% offline.
Untuk huruf Hijaiyah dan doa harian, utamakan rekaman pelafal manusia terverifikasi!
"""

import argparse
import base64
import json
import os
import pathlib
import sys
import urllib.request

ROOT = pathlib.Path(__file__).resolve().parent.parent
AUDIO_DIR = ROOT / "app" / "src" / "main" / "assets" / "audio"

SALMA_CLIPS = {
    "salma/greeting_rayyan.mp3": "Assalamu'alaikum! Aku Rayyan. Ayo belajar ceria bersama hari ini!",
    "salma/greeting_aisyah.mp3": "Assalamu'alaikum! Aku Aisyah. Ayo belajar ceria bersama hari ini!",
    "salma/praise_correct.mp3": "Masya Allah, benar! Hebat sekali!",
    "salma/try_again.mp3": "Coba lagi ya, semangat! Kamu pasti bisa.",
    "salma/try_again_soft.mp3": "Belum tepat sayang, yuk coba sekali lagi ya!",
    "salma/praise_wudu_complete.mp3": "Masya Allah, urutan wudumu benar semua! Pintar sekali.",
    "salma/guide_alphabet.mp3": "Yuk kenali huruf besar dan kecil A sampai Z! Ketuk kartu huruf untuk mendengar suaranya.",
    "salma/guide_angka.mp3": "Ayo belajar angka satu sampai dua puluh bersama! Hitung titik-titiknya perlahan ya.",
}

ALPHABET_WORDS = {
    "a": "A, untuk Apel.", "b": "B, untuk Buku.", "c": "C, untuk Cahaya.", "d": "D, untuk Doa.",
    "e": "E, untuk Emas.", "f": "F, untuk Fajar.", "g": "G, untuk Gajah.", "h": "H, untuk Hujan.",
    "i": "I, untuk Ibu.", "j": "J, untuk Jari.", "k": "K, untuk Kurma.", "l": "L, untuk Lentera.",
    "m": "M, untuk Masjid.", "n": "N, untuk Nabi.", "o": "O, untuk Obat.", "p": "P, untuk Pohon.",
    "q": "Q, untuk Quran.", "r": "R, untuk Rumah.", "s": "S, untuk Salam.", "t": "T, untuk Tangan.",
    "u": "U, untuk Ustadzah.", "v": "V, untuk Vas Bunga.", "w": "W, untuk Wudu.", "x": "X, untuk Xilofon.",
    "y": "Y, untuk Yatim.", "z": "Z, untuk Zakat.",
}

NUMBER_WORDS = {
    "1": "Satu", "2": "Dua", "3": "Tiga", "4": "Empat", "5": "Lima",
    "6": "Enam", "7": "Tujuh", "8": "Delapan", "9": "Sembilan", "10": "Sepuluh",
    "11": "Sebelas", "12": "Dua belas", "13": "Tiga belas", "14": "Empat belas", "15": "Lima belas",
    "16": "Enam belas", "17": "Tujuh belas", "18": "Delapan belas", "19": "Sembilan belas", "20": "Dua puluh",
}


def build_ssml_google(text: str) -> str:
    escaped = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
    paused = (
        escaped.replace(". ", '. <break time="340ms"/>')
        .replace("! ", '! <break time="380ms"/>')
        .replace("? ", '? <break time="400ms"/>')
    )
    return f'<speak><prosody rate="92%" pitch="+1st">{paused}</prosody></speak>'


def synthesize_google(text: str, out_path: pathlib.Path, api_key: str) -> None:
    url = f"https://texttospeech.googleapis.com/v1/text:synthesize?key={api_key}"
    payload = {
        "input": {"ssml": build_ssml_google(text)},
        "voice": {"languageCode": "id-ID", "name": "id-ID-Neural2-A", "ssmlGender": "FEMALE"},
        "audioConfig": {"audioEncoding": "MP3", "speakingRate": 0.92, "pitch": 1.0},
    }
    req = urllib.request.Request(
        url,
        data=json.dumps(payload).encode("utf-8"),
        headers={"Content-Type": "application/json"},
        method="POST",
    )
    with urllib.request.urlopen(req, timeout=30) as resp:
        data = json.loads(resp.read().decode("utf-8"))
    out_path.write_bytes(base64.b64decode(data["audioContent"]))


def synthesize_azure(text: str, out_path: pathlib.Path, key: str, region: str) -> None:
    url = f"https://{region}.tts.speech.microsoft.com/cognitiveservices/v1"
    escaped = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
    ssml = (
        '<speak version="1.0" xmlns="http://www.w3.org/2001/10/synthesis" '
        'xmlns:mstts="https://www.w3.org/2001/mstts" xml:lang="id-ID">'
        '<voice name="id-ID-GadisNeural">'
        '<prosody rate="-6%" pitch="+2%">'
        f"{escaped}"
        "</prosody></voice></speak>"
    )
    req = urllib.request.Request(
        url,
        data=ssml.encode("utf-8"),
        headers={
            "Ocp-Apim-Subscription-Key": key,
            "Content-Type": "application/ssml+xml",
            "X-Microsoft-OutputFormat": "audio-24khz-48kbitrate-mono-mp3",
        },
        method="POST",
    )
    with urllib.request.urlopen(req, timeout=30) as resp:
        out_path.write_bytes(resp.read())


def synthesize_elevenlabs(text: str, out_path: pathlib.Path, api_key: str, voice_id: str) -> None:
    url = f"https://api.elevenlabs.io/v1/text-to-speech/{voice_id}"
    payload = {
        "text": text,
        "model_id": "eleven_multilingual_v2",
        "voice_settings": {
            "stability": 0.55,
            "similarity_boost": 0.78,
            "style": 0.35,
            "use_speaker_boost": True,
        },
    }
    req = urllib.request.Request(
        url,
        data=json.dumps(payload).encode("utf-8"),
        headers={
            "xi-api-key": api_key,
            "Content-Type": "application/json",
            "Accept": "audio/mpeg",
        },
        method="POST",
    )
    with urllib.request.urlopen(req, timeout=30) as resp:
        out_path.write_bytes(resp.read())


def main() -> int:
    parser = argparse.ArgumentParser(description="Generate offline Bu Guru Salma MP3 audio assets.")
    parser.add_argument("--provider", choices=["google", "azure", "elevenlabs"], required=True)
    parser.add_argument("--include-alphabet", action="store_true")
    parser.add_argument("--include-numbers", action="store_true")
    args = parser.parse_args()

    clips = dict(SALMA_CLIPS)
    if args.include_alphabet:
        for k, v in ALPHABET_WORDS.items():
            clips[f"alphabet/{k}.mp3"] = v
    if args.include_numbers:
        for k, v in NUMBER_WORDS.items():
            clips[f"angka/{k}.mp3"] = v

    for rel_path, text in clips.items():
        out_path = AUDIO_DIR / rel_path
        out_path.parent.mkdir(parents=True, exist_ok=True)
        print(f"Membuat {rel_path} ...")
        if args.provider == "google":
            key = os.environ.get("GOOGLE_TTS_API_KEY", "").strip()
            if not key:
                print("ERROR: Set GOOGLE_TTS_API_KEY di environment variable.", file=sys.stderr)
                return 1
            synthesize_google(text, out_path, key)
        elif args.provider == "azure":
            key = os.environ.get("AZURE_SPEECH_KEY", "").strip()
            region = os.environ.get("AZURE_SPEECH_REGION", "southeastasia").strip()
            if not key:
                print("ERROR: Set AZURE_SPEECH_KEY di environment variable.", file=sys.stderr)
                return 1
            synthesize_azure(text, out_path, key, region)
        else:
            key = os.environ.get("ELEVENLABS_API_KEY", "").strip()
            voice_id = os.environ.get("ELEVENLABS_VOICE_ID", "").strip()
            if not key or not voice_id:
                print("ERROR: Set ELEVENLABS_API_KEY dan ELEVENLABS_VOICE_ID.", file=sys.stderr)
                return 1
            synthesize_elevenlabs(text, out_path, key, voice_id)

    print(f"Selesai! {len(clips)} file audio tersimpan di {AUDIO_DIR}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
