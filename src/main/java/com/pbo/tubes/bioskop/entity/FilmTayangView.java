package com.pbo.tubes.bioskop.entity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Class bantu: mengelompokkan satu Film dengan daftar JadwalTayang miliknya,
 * supaya mudah ditampilkan di halaman Pesan Tiket.
 */
public class FilmTayangView {
    private final Film film;
    private final List<JadwalTayang> jadwalList;

    public FilmTayangView(Film film, List<JadwalTayang> jadwalList) {
        this.film = film;
        this.jadwalList = jadwalList;
    }

    public Film getFilm() {
        return film;
    }

    public List<JadwalTayang> getJadwalList() {
        return jadwalList;
    }

    // Mengelompokkan jadwal berdasarkan Studio, untuk tampilan ala bioskop
    public List<StudioJadwalGroup> getJadwalPerStudio() {
        Map<String, List<JadwalTayang>> grouped = new LinkedHashMap<>();
        for (JadwalTayang j : jadwalList) {
            grouped.computeIfAbsent(j.getStudio().getNamaStudio(), k -> new ArrayList<>()).add(j);
        }
        List<StudioJadwalGroup> hasil = new ArrayList<>();
        for (List<JadwalTayang> daftarJadwal : grouped.values()) {
            Studio studio = daftarJadwal.get(0).getStudio();
            hasil.add(new StudioJadwalGroup(studio, daftarJadwal));
        }
        return hasil;
    }
}