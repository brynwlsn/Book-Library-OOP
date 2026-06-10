package src.model;

import java.util.Date;

//merepresentasikan riwayat transaksi perpustakaan
public class Transaction {
    private int transactionId;//id transaksi
    private Date date;//tanggal transaksi
    private String type; //jenis transaksi

    public Transaction(int transactionId, Date date, String type){
        this.transactionId = transactionId;
        this.date = date;
        this.type = type;
    }

    //getter untuk atribut transactionId
    public int getTransactionId(){
        return transactionId;
    }

    //getter untuk atribut date
    public Date getDate(){
        return date;
    }

    //getter untuk atribut type
    public String getType(){
        return type;
    }
}
