package src.command;

import src.model.Book;
import src.state.AvailableState;
import src.state.BorrowedState;

public class BorrowCommand implements Command {
    private Book book; // buku yang akan dipinjam
    private boolean isSuccess; // status keberhasilan transaksi

    // Konstruktor menerima buku yang akan dipinjam
    public BorrowCommand(Book book) {
        this.book = book;
        this.isSuccess = false; // default
    }

    //method untuk meminjam buku
    @Override
    public void execute() { 
        if (book.getState() instanceof AvailableState) {
            book.setState(new BorrowedState());
            System.out.println("Berhasil meminjam buku: " + book.getTitle());
            this.isSuccess = true; // Transaksi sukses
        } else {
            System.out.println("Gagal meminjam! Buku '" + book.getTitle() + "' sedang tidak tersedia.");
            book.getState().handle();
            this.isSuccess = false; // Transaksi gagal
        }
    }

    @Override
    public String getLogDetails() { //menampilkan log detail transaksi
        String status = isSuccess ? "[SUKSES]" : "[GAGAL]";
        return status + " Peminjaman Buku: '" + book.getTitle() + "' (ID: " + book.getId() + ")";
    }
}