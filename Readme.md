# 🎌 Aizuchi-System
> **Mini Projek 4: Sistem Klasifikasi Alfabet Jepang Modern**
**"Your Smart Companion for Decoding Japanese Scripts"**

## 📖 Deskripsi
Belajar Bahasa Jepang bisa sangat membingungkan bagi pemula karena adanya tiga sistem penulisan yang berbeda. Seringkali pembelajar bertanya: "Kapan saya harus memakai Katakana?" atau "Apa fungsi Hiragana di kalimat ini?".

Aizuchi-System hadir sebagai asisten digital yang mampu mengklasifikasikan kata berdasarkan karakteristiknya. Menggunakan pendekatan Object-Oriented Programming (OOP) tingkat lanjut, sistem ini tidak hanya menyimpan kata, tetapi juga memberikan edukasi mengenai aturan penggunaannya secara otomatis.

## 🛠️ Implementasi Materi OOP
🛠️ Pemanfaatan Teknologi Java Modern
Proyek ini mengintegrasikan tiga pilar utama Java untuk efisiensi kode:

Java Records (JpWord): Menyederhanakan penyimpanan metadata kata. Dengan Record, kita mendapatkan fungsionalitas toString() dan constructor secara otomatis tanpa menulis kode yang panjang.

Generics (VocabularyBox<T>): Menciptakan wadah yang fleksibel. Satu class VocabularyBox bisa digunakan untuk Hiragana, Katakana, maupun Kanji tanpa perlu menulis class baru berulang kali, namun tetap menjaga keamanan tipe data.

Nested Constructs (Inner Class Usage): Memungkinkan setiap model huruf (Hiragana/Katakana/Kanji) membawa "buku panduan" kecil di dalamnya. Aturan linguistik dibungkus rapat di dalam class induknya agar kode tetap terorganisir.

## 📂 Struktur Folder
Aizuchi-System/
├── Drive1.java          # Entry Point & Demonstrasi Sistem
├── Makefile             # Otomasi Compile & Run
└── model/               # Paket Logika Bahasa
    ├── JpWord.java      # Data Storage (Record)
    ├── VocabularyBox.java # Universal Container (Generics)
    ├── Hiragana.java    # Model Huruf & Aturan Penggunaan
    ├── Katakana.java    # Model Huruf & Aturan Penggunaan
    └── Kanji.java       # Model Huruf & Aturan Penggunaan

## 💻 Contoh Input
```text
1. Deteksi Katakana (Kata Serapan)
Input: カメラ

Romaji: Kamera

Arti: Kamera

## Ekspektasi Output:
HASIL DETEKSI: Katakana
------------------------------------------------
Detail Kata : [カメラ] - Kamera (Kamera)
Aturan      : Aturan Katakana: Digunakan untuk kosakata asing, kata serapan, atau penekanan onomatope.
------------------------------------------------

2. Deteksi Hiragana (Kata Asli/Partikel)
Input: ありがとう

Romaji: Arigatou

Arti: Terima Kasih

## Ekspektasi Output: HASIL DETEKSI: Hiragana
------------------------------------------------
Detail Kata : [ありがとう] - Arigatou (Terima Kasih)
Aturan      : Aturan Hiragana: Digunakan untuk partikel, akhiran kata kerja (okurigana), atau kata asli Jepang.
------------------------------------------------

3. Deteksi Kanji (Makna Inti)
Input: 私

Romaji: Watashi

Arti: Saya

## Ekspektasi Output: HASIL DETEKSI: Kanji
------------------------------------------------
Detail Kata : [私] - Watashi (Saya)
Aturan      : Aturan Kanji: Aksara inti makna. Digunakan untuk kata benda, akar kata kerja, dan kata sifat.
------------------------------------------------