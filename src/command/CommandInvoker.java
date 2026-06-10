package src.command;

import java.util.ArrayList;
import java.util.List;

public class CommandInvoker {
    // Menyimpan riwayat semua perintah (transaksi) yang dijalankan
    private List<Command> commandHistory;

    public CommandInvoker() {
        this.commandHistory = new ArrayList<>();
    }

    // Mengeksekusi perintah sekaligus mencatatnya di riwayat
    public void executeCommand(Command command) {
        command.execute();
        commandHistory.add(command);
    }

    // Method tambahan untuk melihat riwayat (opsional, bisa dipanggil dari CLI)
    // ... (kode sebelumnya) ...

    public void showHistory() {
        System.out.println("\n=== Riwayat Transaksi (Command History) ===");
        if (commandHistory.isEmpty()) {
            System.out.println("Belum ada transaksi peminjaman atau pengembalian.");
        } else {
            // Looping untuk menampilkan jejak eksekusi Command
            for (int i = 0; i < commandHistory.size(); i++) {
                Command cmd = commandHistory.get(i);
                // Mengambil nama kelas (BorrowCommand atau ReturnCommand)
                String tipeCommand = cmd.getClass().getSimpleName();
                System.out.println((i + 1) + ". " + tipeCommand + " berhasil dieksekusi.");
            }
            System.out.println("Total transaksi: " + commandHistory.size());
        }
    }
}