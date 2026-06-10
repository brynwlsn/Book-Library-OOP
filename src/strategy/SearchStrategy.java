package src.strategy;

import java.util.List;
import src.model.Book;

public interface SearchStrategy { 
    
    //untuk mencari buku berdasarkan keyword yang diberikan
    public List<Book> search(String keyword, List<Book> books);
}