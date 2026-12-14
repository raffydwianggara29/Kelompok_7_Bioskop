package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.FnB;
import com.pbo.tubes.bioskop.entity.ItemPesananFnb;
import com.pbo.tubes.bioskop.entity.PesananFnb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PesananFnbService {

    @Autowired
    private FnBService fnbService;

    private final List<PesananFnb> daftarPesanan = new ArrayList<>();

    /** Cek stok semua item dulu; stok baru dikurangi kalau semuanya cukup. */
    public synchronized PesananFnb buatPesanan(String namaPembeli, Integer idTiket, List<ItemPesananFnb> daftarItem) {
        for (ItemPesananFnb item : daftarItem) {
            FnB fnb = fnbService.getFnBById(item.getFnb().getIdFnb());
            if (fnb == null) {
                throw new IllegalStateException("Menu tidak ditemukan");
            }
            if (fnb.getStok() < item.getJumlah()) {
                throw new IllegalStateException("Stok " + fnb.getNamaMenu() + " tidak cukup");
            }
        }
        for (ItemPesananFnb item : daftarItem) {
            FnB fnb = item.getFnb();
            fnb.setStok(fnb.getStok() - item.getJumlah());
        }

        PesananFnb pesanan = new PesananFnb(namaPembeli, idTiket, daftarItem);
        pesanan.setIdPesanan(daftarPesanan.size() + 1);
        daftarPesanan.add(pesanan);
        return pesanan;
    }

    public synchronized PesananFnb getPesananById(int id) {
        for (PesananFnb p : daftarPesanan) {
            if (p.getIdPesanan() == id) return p;
        }
        return null;
    }

    public synchronized PesananFnb pilihMetodePembayaran(int idPesanan, String metode) {
        PesananFnb pesanan = getPesananById(idPesanan);
        if (pesanan != null) {
            pesanan.setMetodePembayaran(metode);
        }
        return pesanan;
    }
}
