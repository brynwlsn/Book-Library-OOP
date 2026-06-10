package src.strategy;

import java.util.ArrayList;
import java.util.List;
import src.model.FictionBook;
import src.model.Book;
import src.model.NonFictionBook;

public class SearchByTopic implements SearchStrategy {
    
    @Override
    public List<Book> search(String keyword, List<Book> books) {
        //membuat list untuk menyimpan hasil pencarian
        List<Book> results = new ArrayList<>();

        //looping untuk mencari buku yang judulnya mengandung keyword
        for (Book book : books) {

            //memeriksa apakah buku tersebut adalah FictionBook 
            if (book instanceof FictionBook) {

                //melakukan casting ke FictionBook untuk mengakses metode getGenre()
                FictionBook fictionBook = (FictionBook) book;

                //memeriksa apakah genre buku mengandung keyword 
                if (fictionBook.getGenre().toLowerCase().contains(keyword.toLowerCase())) {
                    results.add(book); //menambahkan buku ke hasil pencarian jika cocok
                }

            //memeriksa apakah buku tersebut adalah NonFictionBook
            } else if (book instanceof NonFictionBook) {

                //melakukan casting ke NonFictionBook untuk mengakses metode getSubject()
                NonFictionBook nonFictionBook = (NonFictionBook) book;

                //memeriksa apakah subject buku mengandung keyword
                if (nonFictionBook.getSubject().toLowerCase().contains(keyword.toLowerCase())) {
                    results.add(book); //menambahkan buku ke hasil pencarian jika cocok
                }
                
            }
        }

        //mengembalikan hasil pencarian
        return results;
    }
}
