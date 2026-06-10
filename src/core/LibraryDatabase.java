package src.core;

import java.util.*;
import src.model.Book;

//Singleton
public class LibraryDatabase {
    //Atribut statis tunggal untuk menyimpan satu-satunya instance kelas ini
    private static LibraryDatabase instance;

    //Tempat penyimpanan data internal (Simulasi Database)
    private List<Book> books;

    //Private Constructor agar tidak bisa di- "new" dari luar
    private LibraryDatabase() {
        books = new ArrayList<>();
    }

    //Global access point untuk mengambil instance database
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }

    // Metode manipulasi data buku
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Sistem: Berhasil menambahkan '" + book.getDetails() + "' ke Perpustakaan.");
    }

    public void removeBook(Book book) {
        books.remove(book);
        System.out.println("Sistem: Berhasil menghapus '" + book.getTitle() + "' dari Perpustakaan.");
    }

    public List<Book> getBooks() {
        return books;
    }
}
