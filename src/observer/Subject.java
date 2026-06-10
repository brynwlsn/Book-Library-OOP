package src.observer;


public interface Subject {

    //method untuk menambahkan observer ke dalam list observer
    public void attach(Observer observer);

    //method untuk menghapus observer dari list observer
    public void detach(Observer observer);

    //method untuk mengirim notifikasi ke semua observer yang terdaftar
    public void notifyObservers();

} 
