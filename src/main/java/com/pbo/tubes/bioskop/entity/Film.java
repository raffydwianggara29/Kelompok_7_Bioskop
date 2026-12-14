package com.pbo.tubes.bioskop.entity;

public class Film {

    private Integer idFilm;
    private String judul;
    private int durasi;
    private int tahunTerbit;
    private int hargaTiket;
    private String kategori;

    public Film(String judul, int durasi, int tahunTerbit, int hargaTiket, String kategori) {
        this.judul = judul;
        this.durasi = durasi;
        this.tahunTerbit = tahunTerbit;
        this.hargaTiket = hargaTiket;
        this.kategori = kategori;
    }

    public Integer getIdFilm() { return idFilm; }
    public void setIdFilm(Integer idFilm) { this.idFilm = idFilm; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public int getDurasi() { return durasi; }
    public void setDurasi(int durasi) { this.durasi = durasi; }

    public int getTahunTerbit() { return tahunTerbit; }
    public void setTahunTerbit(int tahunTerbit) { this.tahunTerbit = tahunTerbit; }

    public int getHargaTiket() { return hargaTiket; }
    public void setHargaTiket(int hargaTiket) { this.hargaTiket = hargaTiket; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String tampilkanInfo() {
        return judul + " (" + kategori + ") - " + durasi + " menit";
    }

    public boolean isFilmTayang(int tahunSekarang) {
        return tahunSekarang >= tahunTerbit;
    }
}
