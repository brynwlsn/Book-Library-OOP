package src.observer;
import java.util.ArrayList;
import java.util.List;

public class NotificationService implements Subject {
    //instance statis tunggal
    private static NotificationService instance;

    private String message;
    private List<Observer> observers;

    //constructor
    private NotificationService() {
        this.observers = new ArrayList<>();
    }

    //method global access untuk mengambil instance
    public static synchronized NotificationService getInstance() {
        if (instance == null) {
            instance = new NotificationService();
        }
        return instance;
    }

    //method untuk menambahkan observer ke list
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }


    //method untuk menghapus observer dari list
    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }


    //method untuk mengirim notifikasi ke semua observer
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }


    //method tambahan untuk mengubah pesan
    public void setMessage(String message) {
        this.message = message;
        notifyObservers();//otomatis mengirim pesan
    }
    
}
