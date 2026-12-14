package com.pbo.tubes.bioskop.entity;

public class Minuman extends FnB {

    private String ukuranCup;

    public Minuman(String namaMenu, int hargaMenu, int stok, String ukuranCup) {
        super(namaMenu, hargaMenu, stok);
        this.ukuranCup = ukuranCup;
    }

    public String getUkuranCup() { return ukuranCup; }
    public void setUkuranCup(String ukuranCup) { this.ukuranCup = ukuranCup; }
}
