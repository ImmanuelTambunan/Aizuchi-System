package model;

public class Katakana {
    private JpWord word;

    public Katakana(JpWord word) {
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
            return "Aturan Katakana: Digunakan untuk kosakata asing, kata serapan, atau penekanan onomatope.";
        }
    }
}