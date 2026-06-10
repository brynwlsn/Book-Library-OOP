package src.strategy;

import java.util.List;
import src.model.Book;
import java.util.ArrayList;

public class SearchByTittle implements SearchStrategy {

    //method untuk mencari buku berdasarkan judul
    @Override
    public List<Book> search(String keyword, List<Book> books) {
        //membuat list untuk menyimpan hasil pencarian
        List<Book> results = new ArrayList<>();

        //looping untuk mencari buku yang judulnya mengandung keyword
        for (Book book : books) {

            //jika judul buku mengandung keyword 
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                //tambahkan ke hasil pencarian
                results.add(book);
            }
        }

        //mengembalikan hasil pencarian
        return results;
    }
    
}
