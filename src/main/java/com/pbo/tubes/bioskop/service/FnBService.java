package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.FnB;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FnBService {

    private final Penyimpanan<FnB> penyimpanan = new Penyimpanan<>(FnB::getIdFnb, FnB::setIdFnb);

    public List<FnB> getAllFnB() {
        return penyimpanan.semua();
    }

    public FnB getFnBById(int id) {
        return penyimpanan.cari(id);
    }

    public void tambahFnB(FnB fnb) {
        penyimpanan.simpan(fnb);
    }

    /** Objek FnB disimpan langsung di memori, jadi perubahan lewat setter sudah tersimpan. */
    public void updateFnB(FnB fnb) {
        penyimpanan.simpan(fnb);
    }

    public void hapusFnB(int id) {
        penyimpanan.hapus(id);
    }
}
