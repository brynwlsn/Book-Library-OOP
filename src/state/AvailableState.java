package src.state;

public class AvailableState implements BookState {
    
    //Mengimplementasikan method abstrak dari kelas BookState
    
    @Override
    public void handle(){
        System.out.println("Buku tersedia untuk dipinjam.");
    }

    @Override
    public String getStatus(){
        return "Tersedia";
    }
}
