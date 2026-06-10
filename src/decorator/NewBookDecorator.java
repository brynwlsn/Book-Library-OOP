package src.decorator;

import src.model.Book;

public class NewBookDecorator extends BookDecorator {
    //Constructor
    public NewBookDecorator(Book book){
        super(book);
    }

    // Mengubah perilaku getDescription() untuk menandai buku langka
    @Override
    public String getDetails(){
        return super.getDetails() + "[Label: Buku Baru]";//ini tes doang
    }
}
