package src.core;

import src.model.Book;
import src.factory.BookFactory;
import src.command.CommandInvoker;
import src.command.BorrowCommand;
import src.command.ReturnCommand;
import src.strategy.SearchStrategy;
import java.util.List;

public class LibraryFacade {
    
    private LibraryDatabase db;
    private CommandInvoker invoker;

    // Tambahkan variabel untuk Auto-Increment
    private int nextBookId = 100; //mulai dari sini soalnya 101 dan 102 itu dummy

    // Konstruktor: Inisialisasi semua mesin di balik layar
    public LibraryFacade() {
        // Mengambil instance tunggal dari database
        this.db = LibraryDatabase.getInstance();
        // Menyiapkan eksekutor perintah (Command)
        this.invoker = new CommandInvoker();
    }

    // --- 1. FITUR BUKU (Menggunakan Factory & Singleton) ---

    public void tambahBuku(String tipe, String judul, String penulis, String infoTambahan) {
        int id = nextBookId++;
        
        Book bukuBaru = BookFactory.createBook(tipe, id, judul, penulis, infoTambahan);
        if (bukuBaru != null) {
            db.addBook(bukuBaru);
            System.out.println("Buku berhasil ditambahkan: " + bukuBaru.getDetails());
        } else {
            System.out.println("Gagal menambahkan buku. Tipe buku tidak valid.");
        }
    }

    public void tampilkanSemuaBuku() {
        List<Book> books = db.getBooks();
        if (books.isEmpty()) {
            System.out.println("Perpustakaan masih kosong.");
            return;
        }
        System.out.println("\n=== Daftar Semua Buku ===");
        for (Book b : books) {
            // Mencetak detail buku beserta status ketersediaannya (State Pattern)
            System.out.println("ID: " + b.getId() + " | " + b.getDetails() + " | Status: " + b.getState().getStatus());
        }
    }

    // --- 2. FITUR TRANSAKSI (Menggunakan Command & State) ---

    public void pinjamBuku(int bookId) {
        Book book = cariBukuBerdasarkanId(bookId);
        if (book != null) {
            // Membuat dan mengeksekusi perintah pinjam
            invoker.executeCommand(new BorrowCommand(book));
        } else {
            System.out.println("Transaksi Gagal: Buku dengan ID " + bookId + " tidak ditemukan.");
        }
    }

    public void kembalikanBuku(int bookId) {
        Book book = cariBukuBerdasarkanId(bookId);
        if (book != null) {
            // Membuat dan mengeksekusi perintah kembali
            invoker.executeCommand(new ReturnCommand(book));
        } else {
            System.out.println("Transaksi Gagal: Buku dengan ID " + bookId + " tidak ditemukan.");
        }
    }

    // --- 3. FITUR PENCARIAN (Menggunakan Strategy) ---

    public List<Book> cariBuku(String keyword, SearchStrategy strategy) {
        List<Book> semuaBuku = db.getBooks();
        
        return strategy.search(keyword, semuaBuku);
    }

    // --- HELPER METHOD ---

    private Book cariBukuBerdasarkanId(int id) {
        for (Book b : db.getBooks()) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    //--- TAMBAHAN: FITUR LIHAT RIWAYAT (Memakai CommandInvoker) ---
    public void lihatRiwayatTransaksi() {
        invoker.showHistory();
    }
}