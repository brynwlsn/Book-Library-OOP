package src.state;

public class LostState implements BookState{
    //state yang menunjukkan buku hilang

    @Override
    public void handle(){
        System.out.println("Buku dilaporkan hilang.");
    }

    @Override
    public String getStatus(){
        return "Hilang";
    }
}
