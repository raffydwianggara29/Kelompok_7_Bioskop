package com.pbo.tubes.bioskop.entity;

import java.util.Date;

/** Catatan transaksi akhir: jumlah tiket, total biaya (tiket + FnB), dan metode bayar. */
public class DetailTransaksi {

    private Integer idTransaksi;
    private String namaPembeli;
    private int totalTiket;
    private int totalBiaya;
    private String metodePembayaran;
    private Date tanggalTransaksi;

    public DetailTransaksi(String namaPembeli, int totalTiket, int totalBiaya,
                           String metodePembayaran, Date tanggalTransaksi) {
        this.namaPembeli = namaPembeli;
        this.totalTiket = totalTiket;
        this.totalBiaya = totalBiaya;
        this.metodePembayaran = metodePembayaran;
        this.tanggalTransaksi = tanggalTransaksi;
    }

    public Integer getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(Integer idTransaksi) { this.idTransaksi = idTransaksi; }

    public String getNamaPembeli() { return namaPembeli; }
    public int getTotalTiket() { return totalTiket; }
    public int getTotalBiaya() { return totalBiaya; }
    public String getMetodePembayaran() { return metodePembayaran; }
    public Date getTanggalTransaksi() { return tanggalTransaksi; }
}
