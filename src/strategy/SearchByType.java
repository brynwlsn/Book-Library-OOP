package src.strategy;

import src.model.Book;
import src.model.FictionBook;
import src.model.NonFictionBook;
import java.util.List;
import java.util.stream.Collectors;

public class SearchByType implements SearchStrategy {

    @Override
    public List<Book> search(String keyword, List<Book> books) {
        // Membersihkan input (mengubah "Non Fiksi" atau "non-fiksi" menjadi "nonfiksi")
        String cleanKeyword = keyword.toLowerCase().replaceAll("[\\s-]", "");

        return books.stream()
                .filter(b -> {
                    String type = "";
                    if (b instanceof FictionBook) {
                        type = "fiksi";
                    } else if (b instanceof NonFictionBook) {
                        type = "nonfiksi";
                    }

                    // PERBAIKAN DI SINI: Gunakan equals() agar tidak rancu antara fiksi dan
                    // nonfiksi
                    return type.equals(cleanKeyword);
                })
                .collect(Collectors.toList());
    }
}