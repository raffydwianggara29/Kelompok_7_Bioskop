package com.pbo.tubes.bioskop.entity;

import java.util.List;

public class PesananFnb {
    private int idPesanan;
    private String namaPembeli;
    private Integer idTiket; // nullable -> null kalau pesan FnB berdiri sendiri
    private List<ItemPesananFnb> daftarItem;
    private int totalHarga;
    private String metodePembayaran;

    public PesananFnb() {
    }

    public PesananFnb(String namaPembeli, Integer idTiket, List<ItemPesananFnb> daftarItem) {
        this.namaPembeli = namaPembeli;
        this.idTiket = idTiket;
        this.daftarItem = daftarItem;
        this.totalHarga = hitungTotal();
    }

    public int hitungTotal() {
        int total = 0;
        for (ItemPesananFnb item : daftarItem) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getNamaPembeli() {
        return namaPembeli;
    }

    public void setNamaPembeli(String namaPembeli) {
        this.namaPembeli = namaPembeli;
    }

    public Integer getIdTiket() {
        return idTiket;
    }

    public void setIdTiket(Integer idTiket) {
        this.idTiket = idTiket;
    }

    public List<ItemPesananFnb> getDaftarItem() {
        return daftarItem;
    }

    public void setDaftarItem(List<ItemPesananFnb> daftarItem) {
        this.daftarItem = daftarItem;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(int totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }
}