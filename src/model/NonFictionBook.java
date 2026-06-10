package src.model;

public class NonFictionBook extends Book{
    // Atribut spesifik untuk buku non-fiksi
    private String subject;

    //Constructor
    public NonFictionBook(int id, String tittle, String author, String subject){
        super(id, tittle, author);
        this.subject = subject;
    }

    //Getter
    public String getSubject(){
        return this.subject;
    }

    //Mengimplementasikan method abstrak dari kelas Book
    @Override
    public String getDetails(){
        return "[Non-Fiksi - " + subject + "] " + title + " oleh " + author;
    }
}
