package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.JadwalTayang;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JadwalTayangService {

    private final Penyimpanan<JadwalTayang> penyimpanan =
            new Penyimpanan<>(JadwalTayang::getIdJadwal, JadwalTayang::setIdJadwal);

    public List<JadwalTayang> getAllJadwal() {
        return penyimpanan.semua();
    }

    public JadwalTayang getJadwalById(int id) {
        return penyimpanan.cari(id);
    }

    public void tambahJadwal(JadwalTayang jadwal) {
        penyimpanan.simpan(jadwal);
    }

    public void updateJadwal(int id, JadwalTayang jadwalBaru) {
        JadwalTayang jadwal = penyimpanan.cari(id);
        if (jadwal == null) return;
        jadwal.setJamTayang(jadwalBaru.getJamTayang());
        jadwal.pilihFilm(jadwalBaru.getFilm());
        jadwal.pilihStudio(jadwalBaru.getStudio());
    }

    public void hapusJadwal(int id) {
        penyimpanan.hapus(id);
    }

    public void hapusJadwalByFilm(int idFilm) {
        penyimpanan.hapusJika(j -> j.getFilm().getIdFilm() == idFilm);
    }

    public void hapusJadwalByStudio(int idStudio) {
        penyimpanan.hapusJika(j -> j.getStudio().getIdStudio() == idStudio);
    }

    public List<JadwalTayang> getJadwalByJudulFilm(String judulFilm) {
        return penyimpanan.semua().stream()
                .filter(j -> j.getFilm().getJudul().equalsIgnoreCase(judulFilm))
                .toList();
    }
}
