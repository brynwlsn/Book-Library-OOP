package src.strategy;

import src.model.Book;
import java.util.List;

public class SearchContext {
    // 1. Menyimpan referensi ke Interface Strategy
    private SearchStrategy strategy;

    // 2. Metode untuk mengganti strategi secara dinamis
    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    // 3. Menjalankan pencarian menggunakan strategi yang saat ini terpasang
    public List<Book> executeSearch(String keyword, List<Book> books) {
        if (strategy == null) {
            throw new IllegalStateException("Strategi pencarian belum ditentukan!");
        }
        return strategy.search(keyword, books);
    }
}