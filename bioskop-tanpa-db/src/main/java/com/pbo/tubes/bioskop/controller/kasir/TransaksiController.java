package com.pbo.tubes.bioskop.controller.kasir;

import com.pbo.tubes.bioskop.entity.DetailTransaksi;
import com.pbo.tubes.bioskop.entity.FilmTayangView;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.entity.PesananFnb;
import com.pbo.tubes.bioskop.entity.Tiket;
import com.pbo.tubes.bioskop.service.PesananFnbService;
import com.pbo.tubes.bioskop.service.TicketService;
import com.pbo.tubes.bioskop.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    @Autowired
    private PesananFnbService pesananFnbService;

    @Autowired
    private TicketService ticketService;

    @PostMapping("/transaksi/checkout")
    public String prosesCheckout(
            @RequestParam(required = false) Integer filmIdx,
            @RequestParam(required = false) Integer jadwalIdx,
            @RequestParam(required = false) String kursi,
            @RequestParam String namaPembeli,
            @RequestParam(required = false) Integer jumlahTiket,
            @RequestParam(required = false) Integer totalTiket,
            @RequestParam(required = false) Integer idPesananFnb,
            @RequestParam String metodePembayaran,
            Model model) {

        PesananFnb pesananFnb = null;
        if (idPesananFnb != null) {
            pesananFnb = pesananFnbService.pilihMetodePembayaran(idPesananFnb, metodePembayaran);
        }

        int jumlahTiketFinal = 0;
        int totalTiketFinal = 0;

        if (kursi != null && !kursi.isBlank() && filmIdx != null && jadwalIdx != null) {
            FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);

            if (filmView != null) {
                List<JadwalTayang> jadwalList = filmView.getJadwalList();

                if (jadwalIdx >= 0 && jadwalIdx < jadwalList.size()) {
                    JadwalTayang jadwal = jadwalList.get(jadwalIdx);
                    List<String> kursiTerpilih = Arrays.asList(kursi.split(","));

                    // Tiket sudah disimpan saat pilih kursi; di sini hanya diambil lagi.
                    List<Tiket> daftarTiket = new ArrayList<>(
                            ticketService.cariTiket(jadwal.getIdJadwal(), namaPembeli, kursiTerpilih));

                    jumlahTiketFinal = daftarTiket.size();
                    // Total dihitung ulang di server, tidak percaya angka dari form
                    totalTiketFinal = filmView.getFilm().getHargaTiket() * jumlahTiketFinal;

                    model.addAttribute("filmView", filmView);
                    model.addAttribute("jadwal", jadwal);
                    model.addAttribute("daftarTiket", daftarTiket);
                    model.addAttribute("jumlahTiket", jumlahTiketFinal);
                    model.addAttribute("totalTiket", totalTiketFinal);
                }
            }
        }

        if (jumlahTiketFinal > 0 || pesananFnb != null) {
            DetailTransaksi transaksi = transaksiService.prosesTransaksiAkhir(
                    namaPembeli, jumlahTiketFinal, totalTiketFinal, pesananFnb, metodePembayaran);
            model.addAttribute("transaksi", transaksi);
        }

        if (pesananFnb != null) {
            model.addAttribute("pesanan", pesananFnb);
        }

        model.addAttribute("namaPembeli", namaPembeli);
        model.addAttribute("metodePembayaran", metodePembayaran);

        return "selesai-fnb";
    }
}
