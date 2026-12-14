package com.pbo.tubes.bioskop.controller.kasir;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pbo.tubes.bioskop.entity.FnB;
import com.pbo.tubes.bioskop.entity.FilmTayangView;
import com.pbo.tubes.bioskop.entity.ItemPesananFnb;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.entity.PesananFnb;
import com.pbo.tubes.bioskop.service.FnBService;
import com.pbo.tubes.bioskop.service.PesananFnbService;
import com.pbo.tubes.bioskop.service.TicketService;

@Controller
public class PesanFnbController {

    @Autowired
    private FnBService fnbService;

    @Autowired
    private PesananFnbService pesananFnbService;

    @Autowired
    private TicketService ticketService;

    /**
     * Halaman pilih FnB.
     * idTiket, filmIdx, jadwalIdx, jumlahTiket, totalTiket → dari alur pesan tiket
     */
    @GetMapping("/pesan-fnb")
    public String halamanPesanFnb(
            @RequestParam(required = false) Integer idTiket,
            @RequestParam(required = false) String namaPembeli,
            @RequestParam(required = false) Integer filmIdx,
            @RequestParam(required = false) Integer jadwalIdx,
            @RequestParam(required = false) Integer jumlahTiket,
            @RequestParam(required = false) Integer totalTiket,
            @RequestParam(required = false) String kursi,
            Model model) {

        model.addAttribute("daftarMenu", fnbService.getAllFnB());
        model.addAttribute("idTiket", idTiket);
        model.addAttribute("namaPembeli", namaPembeli);
        model.addAttribute("filmIdx", filmIdx);
        model.addAttribute("jadwalIdx", jadwalIdx);
        model.addAttribute("jumlahTiket", jumlahTiket);
        model.addAttribute("totalTiket", totalTiket);
        model.addAttribute("kursi", kursi);
        return "pesan-fnb";
    }

    /**
     * Proses form FnB — simpan pesanan, redirect ke konfirmasi gabungan
     */
    @PostMapping("/pesan-fnb")
    public String prosesPesanFnb(
            @RequestParam(required = false) String namaPembeli,
            @RequestParam(required = false) Integer idTiket,
            @RequestParam(required = false) Integer filmIdx,
            @RequestParam(required = false) Integer jadwalIdx,
            @RequestParam(required = false) Integer jumlahTiket,
            @RequestParam(required = false) Integer totalTiket,
            @RequestParam(required = false) String kursi,
            @RequestParam Map<String, String> formData,
            Model model) {

        List<ItemPesananFnb> daftarItem = new ArrayList<>();

        for (String key : formData.keySet()) {
            if (key.startsWith("jumlah_")) {
                int idFnb = Integer.parseInt(key.replace("jumlah_", ""));
                int jumlah = Integer.parseInt(formData.get(key));
                if (jumlah > 0) {
                    FnB fnb = fnbService.getFnBById(idFnb);
                    if (fnb != null) {
                        daftarItem.add(new ItemPesananFnb(fnb, jumlah));
                    }
                }
            }
        }

        if (daftarItem.isEmpty()) {
            model.addAttribute("error", "Pilih minimal satu menu.");
            model.addAttribute("daftarMenu", fnbService.getAllFnB());
            model.addAttribute("idTiket", idTiket);
            model.addAttribute("namaPembeli", namaPembeli);
            model.addAttribute("filmIdx", filmIdx);
            model.addAttribute("jadwalIdx", jadwalIdx);
            model.addAttribute("jumlahTiket", jumlahTiket);
            model.addAttribute("totalTiket", totalTiket);
            return "pesan-fnb";
        }

        try {
            PesananFnb pesanan = pesananFnbService.buatPesanan(namaPembeli, idTiket, daftarItem);

            // Kalau dari alur tiket, redirect ke konfirmasi gabungan
            if (filmIdx != null && jadwalIdx != null) {
                String redirectUrl = "redirect:/pesan-fnb/konfirmasi/" + pesanan.getIdPesanan()
                        + "?filmIdx=" + filmIdx
                        + "&jadwalIdx=" + jadwalIdx
                        + "&jumlahTiket=" + (jumlahTiket != null ? jumlahTiket : 1)
                        + "&totalTiket=" + (totalTiket != null ? totalTiket : 0)
                        + "&kursi=" + (kursi != null ? kursi : "");
                return redirectUrl;
            }

            return "redirect:/pesan-fnb/konfirmasi/" + pesanan.getIdPesanan();

        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("daftarMenu", fnbService.getAllFnB());
            model.addAttribute("idTiket", idTiket);
            model.addAttribute("namaPembeli", namaPembeli);
            model.addAttribute("filmIdx", filmIdx);
            model.addAttribute("jadwalIdx", jadwalIdx);
            model.addAttribute("jumlahTiket", jumlahTiket);
            model.addAttribute("totalTiket", totalTiket);
            model.addAttribute("kursi", kursi);
            return "pesan-fnb";
        }
    }

    /**
     * Halaman konfirmasi FnB (+ tiket jika dari alur tiket)
     */
    @GetMapping("/pesan-fnb/konfirmasi/{id}")
    public String konfirmasiPesanan(
            @PathVariable int id,
            @RequestParam(required = false) Integer filmIdx,
            @RequestParam(required = false) Integer jadwalIdx,
            @RequestParam(required = false) Integer jumlahTiket,
            @RequestParam(required = false) Integer totalTiket,
            @RequestParam(required = false) String kursi,
            Model model) {

        PesananFnb pesanan = pesananFnbService.getPesananById(id);
        if (pesanan == null)
            return "redirect:/pesan-fnb";

        model.addAttribute("pesanan", pesanan);

        // Kalau ada data tiket, enrich tampilan dengan info film & jadwal
        if (filmIdx != null && jadwalIdx != null) {
            FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
            if (filmView != null) {
                List<JadwalTayang> jadwalList = filmView.getJadwalList();
                if (jadwalIdx >= 0 && jadwalIdx < jadwalList.size()) {
                    model.addAttribute("filmView", filmView);
                    model.addAttribute("jadwal", jadwalList.get(jadwalIdx));
                }
            }
            // Pass filmIdx & jadwalIdx ke model agar hidden input di template bisa render
            model.addAttribute("filmIdx", filmIdx);
            model.addAttribute("jadwalIdx", jadwalIdx);
            model.addAttribute("jumlahTiket", jumlahTiket != null ? jumlahTiket : 0);
            model.addAttribute("totalTiket", totalTiket != null ? totalTiket : 0);
            model.addAttribute("kursi", kursi);
        }

        return "konfirmasi-fnb";
    }

    @PostMapping("/pesan-fnb/konfirmasi/{id}/bayar")
    public String bayarPesanan(
            @PathVariable int id,
            @RequestParam String metodePembayaran,
            @RequestParam(required = false) Integer filmIdx,
            @RequestParam(required = false) Integer jadwalIdx,
            @RequestParam(required = false) Integer jumlahTiket,
            @RequestParam(required = false) Integer totalTiket,
            Model model) {

        PesananFnb pesanan = pesananFnbService.pilihMetodePembayaran(id, metodePembayaran);
        if (pesanan == null)
            return "redirect:/pesan-fnb";

        model.addAttribute("pesanan", pesanan);

        if (filmIdx != null && jadwalIdx != null) {
            FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
            if (filmView != null) {
                List<JadwalTayang> jadwalList = filmView.getJadwalList();
                if (jadwalIdx >= 0 && jadwalIdx < jadwalList.size()) {
                    model.addAttribute("filmView", filmView);
                    model.addAttribute("jadwal", jadwalList.get(jadwalIdx));
                }
            }
            model.addAttribute("jumlahTiket", jumlahTiket != null ? jumlahTiket : 0);
            model.addAttribute("totalTiket", totalTiket != null ? totalTiket : 0);
        }

        return "selesai-fnb";
    }
}