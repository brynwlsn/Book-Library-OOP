package src.decorator;

import src.model.Book;
import src.state.BookState;

//harus mengimplementasikan semua behavior dari kelas Book sekaligus menyimpan referensi ke objek Book asli yang sedang ia bungkus (wrap).
public abstract class BookDecorator extends Book {

    //menyimpan referensi objek Book yang asli
    protected Book decoratedBook;

    //Constructor: menerima objek Book yang akan didekorasi
    public BookDecorator(Book book){
        // Memanggil konstruktor super (Book) menggunakan data dari objek asli
        super(book.getId(), book.getTitle(), book.getAuthor());
        this.decoratedBook = book;
    }

    //Mendelegasikan semua method bawaan Book ke objek asli
    @Override
    public String getDetails(){
        return decoratedBook.getDetails();
    }

    @Override
    public void setState(BookState state){
        decoratedBook.setState(state);
    }

    @Override
    public BookState getState(){
        return decoratedBook.getState();
    }
}