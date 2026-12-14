package com.pbo.tubes.bioskop.service;

import com.pbo.tubes.bioskop.entity.DetailTransaksi;
import com.pbo.tubes.bioskop.entity.PesananFnb;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TransaksiService {

    private final Penyimpanan<DetailTransaksi> penyimpanan =
            new Penyimpanan<>(DetailTransaksi::getIdTransaksi, DetailTransaksi::setIdTransaksi);

    /** Catat transaksi akhir. totalBiaya = total tiket + total FnB (kalau ada). */
    public DetailTransaksi prosesTransaksiAkhir(String namaPembeli, int jumlahTiket, int totalTiket,
                                                PesananFnb pesananFnb, String metodePembayaran) {
        int totalFnb = (pesananFnb != null) ? pesananFnb.hitungTotal() : 0;
        DetailTransaksi transaksi = new DetailTransaksi(
                namaPembeli, jumlahTiket, totalTiket + totalFnb, metodePembayaran, new Date());
        return penyimpanan.simpan(transaksi);
    }

    public List<DetailTransaksi> getAllTransaksi() {
        return penyimpanan.semua();
    }
}
