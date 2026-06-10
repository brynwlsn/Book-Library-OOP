package src.factory;

import src.model.Book;
import src.model.FictionBook;
import src.model.NonFictionBook;

public class BookFactory {
    // Method static untuk membuat objek buku tanpa perlu instantiate factory
    public static Book createBook(String type, int id, String title, String author, String additionalInfo){
        if (type==null) {
            return null;
        }

        //Jika bukunya buku fiksi
        if (type.equals("Fiksi")) {
            return new FictionBook(id, title, author, additionalInfo); //add info itu genre
        } else if (type.equals("NonFiksi")) {//jika bukunya buku nonfiksi
            return new NonFictionBook(id, title, author, additionalInfo);//add info itu subject
        }

        return null;//Mengembalikan null jika tipe tidak dikenal
    }
}
