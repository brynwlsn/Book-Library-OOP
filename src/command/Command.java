package src.command;

//kelas seluruh perintah dalam sistem diimplementasikan
public interface Command {
    
    //menggunakan method execute
    public void execute();

    public String getLogDetails();// untuk mencatat detail riwayat
}
