package com.pbo.tubes.bioskop.entity;

public class Studio {

    private Integer idStudio;
    private String namaStudio;
    private String tipeStudio;
    private int kapasitas;

    public Studio(String namaStudio, String tipeStudio, int kapasitas) {
        this.namaStudio = namaStudio;
        this.tipeStudio = tipeStudio;
        this.kapasitas = kapasitas;
    }

    public Integer getIdStudio() { return idStudio; }
    public void setIdStudio(Integer idStudio) { this.idStudio = idStudio; }

    public String getNamaStudio() { return namaStudio; }
    public void setNamaStudio(String namaStudio) { this.namaStudio = namaStudio; }

    public String getTipeStudio() { return tipeStudio; }
    public void setTipeStudio(String tipeStudio) { this.tipeStudio = tipeStudio; }

    public int getKapasitas() { return kapasitas; }
    public void setKapasitas(int kapasitas) { this.kapasitas = kapasitas; }

    public boolean cekKapasitas(int jumlahPenonton) {
        return jumlahPenonton <= kapasitas;
    }

    public String tampilkanInfoStudio() {
        return namaStudio + " (" + tipeStudio + ") - kapasitas " + kapasitas + " kursi";
    }
}
