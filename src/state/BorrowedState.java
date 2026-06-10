package src.state;

public class BorrowedState implements BookState{

    //state buku sedang dipinjam, mengimplementasi kelas BookState
    @Override
    public void handle(){
        System.out.println("Buku sedang dipinjam.");
    }

    @Override
    public String getStatus(){
        return "Dipinjam";
    }
}
