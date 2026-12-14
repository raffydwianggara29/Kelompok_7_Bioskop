package com.pbo.tubes.bioskop.entity;

import java.util.List;

public class StudioJadwalGroup {

    private final Studio studio;
    private final List<JadwalTayang> jadwalList;

    // Konstruktor — menerima studio dan daftar jadwalnya sekaligus.
    public StudioJadwalGroup(Studio studio, List<JadwalTayang> jadwalList) {
        this.studio = studio;
        this.jadwalList = jadwalList;
    }

    // Getter — menampilkan nama & tipe studio
    public Studio getStudio() {
        return studio;
    }

    // Getter — loop daftar jam tayang per studio
    public List<JadwalTayang> getJadwalList() {
        return jadwalList;
    }
}