package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.Film;
import com.pbo.tubes.bioskop.entity.FilmTayangView;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.entity.Tiket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TicketService {

    private final Penyimpanan<Tiket> penyimpanan = new Penyimpanan<>(Tiket::getIdTiket, Tiket::setIdTiket);

    @Autowired
    private JadwalTayangService jadwalTayangService;

    /** Film yang punya jadwal, lengkap dengan daftar jadwalnya. */
    public List<FilmTayangView> getDaftarFilmTayang() {
        Map<Integer, Film> film = new LinkedHashMap<>();
        Map<Integer, List<JadwalTayang>> jadwalPerFilm = new LinkedHashMap<>();

        for (JadwalTayang j : jadwalTayangService.getAllJadwal()) {
            Integer idFilm = j.getFilm().getIdFilm();
            film.putIfAbsent(idFilm, j.getFilm());
            jadwalPerFilm.computeIfAbsent(idFilm, k -> new ArrayList<>()).add(j);
        }

        List<FilmTayangView> hasil = new ArrayList<>();
        for (Integer idFilm : jadwalPerFilm.keySet()) {
            hasil.add(new FilmTayangView(film.get(idFilm), jadwalPerFilm.get(idFilm)));
        }
        return hasil;
    }

    public FilmTayangView getFilmTayangView(int filmIdx) {
        List<FilmTayangView> daftar = getDaftarFilmTayang();
        if (filmIdx < 0 || filmIdx >= daftar.size()) return null;
        return daftar.get(filmIdx);
    }

    /** Simpan tiket. Gagal (IllegalStateException) kalau ada kursi yang sudah terisi. */
    public synchronized List<Tiket> simpanTiket(String namaPembeli, JadwalTayang jadwal, List<String> daftarKursi) {
        List<String> terisi = getKursiTerisi(jadwal.getIdJadwal());
        for (String kursi : daftarKursi) {
            if (terisi.contains(kursi.trim())) {
                throw new IllegalStateException("Kursi " + kursi.trim() + " sudah dipesan. Silakan pilih kursi lain.");
            }
        }

        List<Tiket> hasil = new ArrayList<>();
        for (String kursi : daftarKursi) {
            Tiket t = new Tiket();
            t.setNamaPembeli(namaPembeli);
            t.setNoKursi(kursi.trim());
            t.pilihJamTayang(jadwal);
            hasil.add(penyimpanan.simpan(t));
        }
        return hasil;
    }

    public List<String> getKursiTerisi(Integer idJadwal) {
        return penyimpanan.semua().stream()
                .filter(t -> t.getJadwalTayang().getIdJadwal().equals(idJadwal))
                .map(Tiket::getNoKursi)
                .toList();
    }

    /** Tiket yang sudah tersimpan untuk jadwal, pembeli, dan kursi tertentu. */
    public List<Tiket> cariTiket(Integer idJadwal, String namaPembeli, List<String> daftarKursi) {
        return penyimpanan.semua().stream()
                .filter(t -> t.getJadwalTayang().getIdJadwal().equals(idJadwal))
                .filter(t -> t.getNamaPembeli().equals(namaPembeli))
                .filter(t -> daftarKursi.contains(t.getNoKursi()))
                .toList();
    }
}
