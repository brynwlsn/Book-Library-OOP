package src.decorator;

import src.model.Book;

public class FineDecorator extends BookDecorator {
    
    private double fineAmount;

    // Konstruktor menerima objek buku dan jumlah dendanya
    public FineDecorator(Book book, double fineAmount) {
        super(book);
        this.fineAmount = fineAmount;
    }

    // Menambahkan informasi denda pada detail buku
    @Override
    public String getDetails() {
        return super.getDetails() + " [Denda Aktif: Rp" + fineAmount + "]";
    }

    // Method khusus untuk mengambil nilai denda jika dibutuhkan sistem transaksi
    public double getFineAmount() {
        return fineAmount;
    }
}