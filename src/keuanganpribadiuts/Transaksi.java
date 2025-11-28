package keuanganpribadiuts;

import java.io.Serializable;

/**
 * Model untuk satu transaksi keuangan.
 * Menerapkan konsep Encapsulation (field private + getter/setter).
 */
public class Transaksi implements Serializable {

    // ENUM untuk tipe transaksi
    public enum JenisTransaksi {
        PEMASUKAN, PENGELUARAN
    }

    private String tanggal;
    private String deskripsi;
    private double jumlah;
    private JenisTransaksi jenis;

    public Transaksi(String tanggal, String deskripsi, double jumlah, JenisTransaksi jenis) {
        this.tanggal = tanggal;
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
        this.jenis = jenis;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public JenisTransaksi getJenis() {
        return jenis;
    }

    public void setJenis(JenisTransaksi jenis) {
        this.jenis = jenis;
    }
}
