package com.pbo.tubes.bioskop.entity;

public class Tiket {

    private Integer idTiket;
    private String namaPembeli;
    private String noKursi;
    private JadwalTayang jadwalTayang;

    public Integer getIdTiket() { return idTiket; }
    public void setIdTiket(Integer idTiket) { this.idTiket = idTiket; }

    public String getNamaPembeli() { return namaPembeli; }
    public void setNamaPembeli(String namaPembeli) { this.namaPembeli = namaPembeli; }

    public String getNoKursi() { return noKursi; }
    public void setNoKursi(String noKursi) { this.noKursi = noKursi; }

    public JadwalTayang getJadwalTayang() { return jadwalTayang; }
    public void pilihJamTayang(JadwalTayang jadwalTayang) { this.jadwalTayang = jadwalTayang; }
}
