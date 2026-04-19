package model;

public class Kanji {
    private JpWord word;

    public Kanji(JpWord word) {
        this.word = word;
    }

    public JpWord getWord() { return word; }

    @Override
    public String toString() {
        return word.toString();
    }

    // Nested Class untuk aturan
    public class Usage {
        public String getRule() {
            return "Aturan Kanji: Aksara inti makna. Digunakan untuk kata benda, akar kata kerja, dan kata sifat.";
        }
    }
}