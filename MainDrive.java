import model.*;
import java.util.Scanner;

public class MainDrive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        
        // Menggunakan Generics untuk menyiapkan wadah data
        VocabularyBox<Hiragana> hiraBox = new VocabularyBox<>("Hiragana");
        VocabularyBox<Katakana> kataBox = new VocabularyBox<>("Katakana");
        VocabularyBox<Kanji> kanjiBox = new VocabularyBox<>("Kanji");

        System.out.println("================================================");
        System.out.println("       AIZUCHI-SYSTEM: AUTO DETECTOR 🎌        ");
        System.out.println("================================================\n");

        // Proses Input Interaktif
        System.out.print("Masukkan kata Jepang (Input) : ");
        String input = sc.nextLine();
        System.out.print("Masukkan Romaji              : ");
        String romaji = sc.nextLine();
        System.out.print("Masukkan Arti Kata           : ");
        String arti = sc.nextLine();

        // Menggunakan Record untuk menyimpan data awal
        JpWord newWord = new JpWord(input, romaji, arti);

        System.out.println("\n--- Menganalisis Karakter... ---");

        // Logika Deteksi Berdasarkan Karakter Pertama (Unicode)
        if (input.isEmpty()) {
            System.out.println("Input tidak boleh kosong!");
            return;
        }

        char firstChar = input.charAt(0);
        
        if (isHiragana(firstChar)) {
            Hiragana h = new Hiragana(newWord);
            hiraBox.addEntry(h);
            // Mengakses Nested Class (Usage) untuk mengambil aturan
            displayResult(hiraBox, h, h.new Usage().getRule());
        } else if (isKatakana(firstChar)) {
            Katakana k = new Katakana(newWord);
            kataBox.addEntry(k);
            displayResult(kataBox, k, k.new Usage().getRule());
        } else if (isKanji(firstChar)) {
            Kanji kj = new Kanji(newWord);
            kanjiBox.addEntry(kj);
            displayResult(kanjiBox, kj, kj.new Usage().getRule());
        } else {
            System.out.println("Sistem: Maaf, karakter '" + firstChar + "' tidak terdeteksi dalam database Jepang.");
        }
        
        System.out.println("\n[SISTEM] Sesi belajar selesai. Ganbatte! 💪");
    }

    // --- HELPER LOGIC (Unicode Detection) ---
    
    private static boolean isHiragana(char c) {
        return c >= '\u3040' && c <= '\u309F';
    }

    private static boolean isKatakana(char c) {
        return c >= '\u30A0' && c <= '\u30FF';
    }

    private static boolean isKanji(char c) {
        return (c >= '\u4E00' && c <= '\u9FAF');
    }

    // Method Generic untuk menampilkan hasil
    private static void displayResult(VocabularyBox<?> box, Object item, String rule) {
        System.out.println("HASIL DETEKSI: " + box.getCategoryName());
        System.out.println("------------------------------------------------");
        System.out.println("Detail Kata : " + item.toString());
        System.out.println("Aturan      : " + rule);
        System.out.println("------------------------------------------------");
    }
}