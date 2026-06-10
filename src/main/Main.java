package src.main;

import src.core.LibraryFacade;
import src.strategy.SearchStrategy;
import src.model.Book;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        LibraryFacade facade = new LibraryFacade();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        // Dummy Data
        facade.tambahBuku("Fiksi", "Laskar Pelangi", "Andrea Hirata", "Drama");
        facade.tambahBuku("NonFiksi", "Clean Code", "Robert C. Martin", "Software");
        facade.tambahBuku("NonFiksi", "Clean Code", "Windah Basudara", "Software");
        facade.tambahBuku("Fiksi", "Kingdom", "Leigh Bardugo", "Fantasy");
        facade.tambahBuku("Fiksi", "Shadow and Bone", "Leigh Bardugo", "Fantasy");
        // Member
        src.observer.NotificationService ns = src.observer.NotificationService.getInstance();
        ns.attach(new src.model.Member(1, "Bryan"));
        ns.attach(new src.model.Member(2, "Berto"));
        ns.attach(new src.model.Member(3, "Abram"));
        
        System.out.println("==================================================");
        System.out.println("   SELAMAT DATANG DI SISTEM MANAJEMEN PERPUSTAKAAN");
        System.out.println("==================================================");

        //Alur Login
        while (isRunning) {
            System.out.println("\n=== PILIH PERAN (LOGIN) ===");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("0. Keluar Aplikasi");
            System.out.print("Pilih (0-2): ");
            String peran = scanner.nextLine();

            switch (peran) {
                case "1":
                    menuAdmin(facade, scanner);
                    break;
                case "2":
                    menuCustomer(facade, scanner);
                    break;
                case "0":
                    System.out.println("\nTerima kasih telah menggunakan sistem kami. Sampai jumpa!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        scanner.close();
    }

    // =========================================================================
    // MENU ADMIN
    // =========================================================================
    private static void menuAdmin(LibraryFacade facade, Scanner scanner) {
        boolean adminSesi = true;
        while (adminSesi) {
            System.out.println("\n--- MENU ADMIN ---");
            System.out.println("1. Tambah Buku Baru");
            System.out.println("2. Tampilkan Semua Buku (Perpustakaan)");
            System.out.println("3. Lihat Riwayat Transaksi (Command Pattern)"); // MENU BARU
            System.out.println("0. Logout (Kembali ke Pilih Peran)");
            System.out.print("Pilih menu: ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    System.out.println("\n-- Tambah Buku --");
                    System.out.print("Tipe (Fiksi/NonFiksi): ");
                    String tipe = scanner.nextLine();

                    System.out.print("Judul Buku: ");
                    String judul = scanner.nextLine();

                    System.out.print("Penulis: ");
                    String penulis = scanner.nextLine();

                    // Logika Dinamis: Jika Fiksi tanya Genre, jika NonFiksi tanya Subjek
                    String info = "";
                    if (tipe.equalsIgnoreCase("Fiksi")) {
                        System.out.print("Genre: ");
                        info = scanner.nextLine();
                    } else if (tipe.equalsIgnoreCase("NonFiksi")) {
                        System.out.print("Subjek: ");
                        info = scanner.nextLine();
                    } else {
                        // Jaga-jaga jika admin salah ketik
                        System.out.print("Info Tambahan: ");
                        info = scanner.nextLine();
                    }

                    // Memanggil facade tanpa ID manual (ID diurus oleh Facade)
                    facade.tambahBuku(tipe, judul, penulis, info);
                    break;

                case "2":
                    facade.tampilkanSemuaBuku();
                    break;

                case "3":
                    // Menggunakan CommandInvoker yang ada di Facade
                    facade.lihatRiwayatTransaksi();
                    break;

                case "0":
                    adminSesi = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // =========================================================================
    // MENU CUSTOMER
    // =========================================================================
    private static void menuCustomer(LibraryFacade facade, Scanner scanner) {
        boolean customerSesi = true;

        while (customerSesi) {
            System.out.println("\n--- MENU CUSTOMER ---");
            System.out.println("1. Lihat Semua Buku");
            System.out.println("2. Cari Buku & Pinjam");
            System.out.println("3. Kembalikan Buku");
            System.out.println("0. Logout (Kembali ke Pilih Peran)");
            System.out.print("Pilih menu: ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    facade.tampilkanSemuaBuku();
                    break;

                case "2":
                    System.out.println("\n-- Cari Buku --");
                    System.out.println("Pilih kriteria pencarian:");
                    System.out.println("1. Judul");
                    System.out.println("2. Penulis (Author)");
                    System.out.println("3. Topik (Genre/Subjek)");
                    System.out.println("4. Tipe Buku (Fiksi/NonFiksi)"); // MENU BARU
                    System.out.print("Pilih (1-4): ");
                    String kriteria = scanner.nextLine();

                    System.out.print("Masukkan kata kunci: ");
                    String keyword = scanner.nextLine();

                    SearchStrategy selectedStrategy = null;

                    switch (kriteria) {
                        case "1":
                            selectedStrategy = (kw, books) -> books.stream()
                                    .filter(b -> b.getTitle().toLowerCase().contains(kw.toLowerCase()))
                                    .collect(Collectors.toList());
                            break;
                        case "2":
                            selectedStrategy = (kw, books) -> books.stream()
                                    .filter(b -> b.getAuthor().toLowerCase().contains(kw.toLowerCase()))
                                    .collect(Collectors.toList());
                            break;
                        case "3":
                            selectedStrategy = (kw, books) -> books.stream()
                                    .filter(b -> b.getDetails().toLowerCase().contains(kw.toLowerCase()))
                                    .collect(Collectors.toList());
                            break;
                        case "4": // MENGGUNAKAN KELAS STRATEGY BARU
                            selectedStrategy = new src.strategy.SearchByType();
                            break;
                        default:
                            System.out.println("Kriteria tidak valid! Pencarian dibatalkan.");
                            continue;
                    }

                    // Eksekusi pencarian
                    List<Book> hasil = facade.cariBuku(keyword, selectedStrategy);

                    if (hasil.isEmpty()) {
                        System.out.println("Buku tidak ditemukan.");
                    } else {
                        System.out.println("\n=== Hasil Pencarian ===");
                        for (Book b : hasil) {
                            System.out.println("ID: " + b.getId() + " | " + b.getDetails() + " | Status: "
                                    + b.getState().getStatus());
                        }

                        System.out.print("\nMasukkan ID buku yang ingin dipinjam (Ketik 0 untuk batal): ");
                        try {
                            int idPinjam = Integer.parseInt(scanner.nextLine());
                            if (idPinjam != 0) {
                                facade.pinjamBuku(idPinjam);
                            } else {
                                System.out.println("Peminjaman dibatalkan.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Masukan harus berupa angka!");
                        }
                    }
                    break;

                case "3":
                    try {
                        System.out.println("\n-- Kembalikan Buku --");
                        System.out.print("Masukkan ID Buku yang dikembalikan: ");
                        int idKembali = Integer.parseInt(scanner.nextLine());
                        facade.kembalikanBuku(idKembali);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: ID Buku harus berupa angka!");
                    }
                    break;

                case "0":
                    customerSesi = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}