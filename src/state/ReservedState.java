package src.state;

//state yang menunjukkan buku dibooking
public class ReservedState implements BookState{
    

    //Mengimplementasikan method abstrak dari kelas Book
    
    @Override
    public void handle(){
        System.out.println("Buku Sudah dibooking.");
    }

    @Override
    public String getStatus(){
        return "Dibooking";
    }
}
