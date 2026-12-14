package com.pbo.tubes.bioskop.entity;

public class Makanan extends FnB {

    private String porsiMakanan;

    public Makanan(String namaMenu, int hargaMenu, int stok, String porsiMakanan) {
        super(namaMenu, hargaMenu, stok);
        this.porsiMakanan = porsiMakanan;
    }

    public String getPorsiMakanan() { return porsiMakanan; }
    public void setPorsiMakanan(String porsiMakanan) { this.porsiMakanan = porsiMakanan; }
}
