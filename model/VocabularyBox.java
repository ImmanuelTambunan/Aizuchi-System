package model;

import java.util.ArrayList;
import java.util.List;

public class VocabularyBox<T> {
    private List<T> items = new ArrayList<>();
    private String categoryName;

    public VocabularyBox(String categoryName) {
        this.categoryName = categoryName;
    }

    public void addEntry(T item) {
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }

    public String getCategoryName() {
        return categoryName;
    }
}