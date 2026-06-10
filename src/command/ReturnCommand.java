package src.command;

import src.model.Book;
import src.state.AvailableState;
import src.state.BorrowedState;

public class ReturnCommand implements Command {
    private Book book;// menyimpan informasi buku
    private boolean isSuccess;

    // Constructor
    public ReturnCommand(Book book) {
        this.book = book;
        this.isSuccess = false;
    }

    // Mengimplementasi method dari kelas Command

    @Override
    public void execute() {
        if (book.getState() instanceof BorrowedState) {
            book.setState(new AvailableState());// membuat kelas baru available state
            System.out.println("Berhasil mengembalikan buku: " + book.getTitle());
            this.isSuccess = true;

            // --- TRIGER OBSERVER PATTERN KAMU ---
            // Memanggil getInstance() lalu set pesan baru
            src.observer.NotificationService.getInstance().setMessage(
                    "Buku '" + book.getTitle() + "' (ID: " + book.getId()
                            + ") sekarang sudah TERSEDIA kembali untuk dipinjam!");

        } else {
            System.out.println("Gagal mengembalikan! Buku '" + book.getTitle() + "' tidak sedang dipinjam.");
            this.isSuccess = false;
        }
    }

    @Override
    public String getLogDetails() {
        String status = isSuccess ? "[SUKSES]" : "[GAGAL]";
        return status + " Pengembalian Buku: '" + book.getTitle() + "' (ID: " + book.getId() + ")";
    }
}