package model;

public record JpWord(String text, String romaji, String arti) {
    @Override
    public String toString() {
        return String.format("[%s] - %s (%s)", text, romaji, arti);
    }
}