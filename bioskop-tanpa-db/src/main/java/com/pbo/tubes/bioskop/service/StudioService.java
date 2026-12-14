package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.Studio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudioService {

    private final Penyimpanan<Studio> penyimpanan = new Penyimpanan<>(Studio::getIdStudio, Studio::setIdStudio);

    @Autowired
    private JadwalTayangService jadwalTayangService;

    // ===== CRUD (Kelola Studio) =====
    public List<Studio> getAllStudio() {
        return penyimpanan.semua();
    }

    public Studio getStudioById(int id) {
        return penyimpanan.cari(id);
    }

    public void tambahStudio(Studio studio) {
        penyimpanan.simpan(studio);
    }

    public void updateStudio(int id, Studio studioBaru) {
        Studio studio = penyimpanan.cari(id);
        if (studio == null) return;
        studio.setNamaStudio(studioBaru.getNamaStudio());
        studio.setTipeStudio(studioBaru.getTipeStudio());
        studio.setKapasitas(studioBaru.getKapasitas());
    }

    /** Menghapus studio sekaligus jadwal tayang di studio itu. */
    public void hapusStudio(int id) {
        jadwalTayangService.hapusJadwalByStudio(id);
        penyimpanan.hapus(id);
    }

    // ===== Kursi =====

    /** Contoh: kapasitas 48 -> A1-A8 ... F1-F8; kapasitas 30 -> A1-A10, B1-B10, C1-C10. */
    public List<String> getKodeKursiByKapasitas(int kapasitas) {
        int kolom = getJumlahKolom(kapasitas);
        int baris = (int) Math.ceil((double) kapasitas / kolom);

        List<String> hasil = new ArrayList<>();
        for (int r = 0; r < baris; r++) {
            char hurufBaris = (char) ('A' + r);
            for (int c = 1; c <= kolom; c++) {
                if (r * kolom + c > kapasitas) break;
                hasil.add(hurufBaris + String.valueOf(c));
            }
        }
        return hasil;
    }

    /** Kolom terbesar (maks 10) yang membagi habis kapasitas; kalau tidak ada, pakai akar kapasitas. */
    public int getJumlahKolom(int kapasitas) {
        if (kapasitas <= 0) return 8;
        for (int k = 10; k >= 4; k--) {
            if (kapasitas % k == 0) return k;
        }
        int k = (int) Math.round(Math.sqrt(kapasitas));
        return Math.max(4, Math.min(10, k));
    }
}
