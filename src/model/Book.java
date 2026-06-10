package src.model;

import src.state.BookState;
import src.state.AvailableState;

public abstract class Book {
    //Atribut umum yang biasanya ada di buku
    protected int id;
    protected String title;
    protected String author; 
    protected BookState state;  //Referensi ke state pattern

    //Constructor
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.state = new AvailableState(); //Default state
    }

    //Abstract method: Setiap tipe buku wajib mendefinisikan detailnya sendiri
    public abstract String getDetails();

    //Method konkrit: Bisa dipakai bersama oleh semua sub-class (setter)
    //mengubah status/state buku
    public void setState(BookState state){
        this.state = state;
    }

    //Getter
    public int getId(){
        return this.id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    public BookState getState(){
        return this.state;
    }

}
