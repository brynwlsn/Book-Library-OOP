package src.decorator;

import src.model.Book;

public class RareBookDecorator extends BookDecorator{

    //Constructor
    public RareBookDecorator(Book book){
        super(book);
    }

    // Mengubah perilaku getDescription() untuk menandai buku langka
    @Override
    public String getDetails(){
        return super.getDetails() + "[Label: Buku Langka]";//ini tes doang
    }
}