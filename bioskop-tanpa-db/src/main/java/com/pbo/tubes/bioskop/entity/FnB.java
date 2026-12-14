package com.pbo.tubes.bioskop.entity;

/** Induk menu FnB. Subclass: Makanan dan Minuman. */
public class FnB {

    private Integer idFnb;
    private String namaMenu;
    private int hargaMenu;
    private int stok;

    public FnB(String namaMenu, int hargaMenu, int stok) {
        this.namaMenu = namaMenu;
        this.hargaMenu = hargaMenu;
        this.stok = stok;
    }

    public Integer getIdFnb() { return idFnb; }
    public void setIdFnb(Integer idFnb) { this.idFnb = idFnb; }

    public String getNamaMenu() { return namaMenu; }
    public void setNamaMenu(String namaMenu) { this.namaMenu = namaMenu; }

    public int getHargaMenu() { return hargaMenu; }
    public void setHargaMenu(int hargaMenu) { this.hargaMenu = hargaMenu; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getKategori() {
        if (this instanceof Makanan) return "Makanan";
        if (this instanceof Minuman) return "Minuman";
        return "-";
    }

    public String getDetailKategori() {
        if (this instanceof Makanan m) return m.getPorsiMakanan();
        if (this instanceof Minuman m) return m.getUkuranCup();
        return "-";
    }

    public String tampilkanInfo() {
        return namaMenu + " (" + getKategori() + ") - Rp " + hargaMenu;
    }

    public boolean isStokMenipis() {
        return stok < 10;
    }
}
