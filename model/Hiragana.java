package model;

public class Hiragana {
    private JpWord word;

    public Hiragana(JpWord word) {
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
            return "Aturan Hiragana: Digunakan untuk partikel, akhiran kata kerja (okurigana), atau kata asli Jepang.";
        }
    }
}