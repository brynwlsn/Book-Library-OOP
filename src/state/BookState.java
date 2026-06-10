package src.state;

//merepresentasikan status sebuah buku
public interface BookState {

    //menjalankan perilaku state saat ini
    public void handle();

    //mengembalikan status buku
    public String getStatus();
}
