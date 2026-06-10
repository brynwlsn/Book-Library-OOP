package src.model;

public class FictionBook extends Book{
    // Atribut spesifik untuk buku fiksi
    private String genre;
    
    //Constructor
    public FictionBook(int id, String title, String author, String genre) {
        super(id, title, author);
        this.genre = genre;
    }

    //Getter untuk genre
    public String getGenre(){
        return this.genre;
    }


    //Mengimplementasikan method abstrak dari kelas Book
    @Override
    public String getDetails(){
        return "[Fiksi - " + genre + "] " + title + " oleh " + author;
    }
}
