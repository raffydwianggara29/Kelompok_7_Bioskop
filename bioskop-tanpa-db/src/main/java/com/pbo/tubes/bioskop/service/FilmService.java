package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.Film;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final Penyimpanan<Film> penyimpanan = new Penyimpanan<>(Film::getIdFilm, Film::setIdFilm);

    @Autowired
    private JadwalTayangService jadwalTayangService;

    public List<Film> getAllFilm() {
        return penyimpanan.semua();
    }

    public Film getFilmById(int id) {
        return penyimpanan.cari(id);
    }

    public void tambahFilm(Film film) {
        penyimpanan.simpan(film);
    }

    public void updateFilm(int id, Film filmBaru) {
        Film film = penyimpanan.cari(id);
        if (film == null) return;
        film.setJudul(filmBaru.getJudul());
        film.setDurasi(filmBaru.getDurasi());
        film.setTahunTerbit(filmBaru.getTahunTerbit());
        film.setHargaTiket(filmBaru.getHargaTiket());
        film.setKategori(filmBaru.getKategori());
    }

    /** Menghapus film sekaligus jadwal tayangnya (di versi database ini ditolak oleh foreign key). */
    public void hapusFilm(int id) {
        jadwalTayangService.hapusJadwalByFilm(id);
        penyimpanan.hapus(id);
    }
}
