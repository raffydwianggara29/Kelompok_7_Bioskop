package com.pbo.tubes.bioskop.entity;

public class ItemPesananFnb {
    private FnB fnb;
    private int jumlah;
    private int subtotal;

    public ItemPesananFnb() {
    }

    public ItemPesananFnb(FnB fnb, int jumlah) {
        this.fnb = fnb;
        this.jumlah = jumlah;
        this.subtotal = fnb.getHargaMenu() * jumlah;
    }

    public FnB getFnb() {
        return fnb;
    }

    public void setFnb(FnB fnb) {
        this.fnb = fnb;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public int getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(int subtotal) {
        this.subtotal = subtotal;
    }
}