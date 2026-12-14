package com.pbo.tubes.bioskop.controller.kasir;

import com.pbo.tubes.bioskop.entity.FilmTayangView;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/pesan-tiket")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public String pesanTiket(Model model) {
        model.addAttribute("filmList", ticketService.getDaftarFilmTayang());
        return "pesan-tiket";
    }

    @PostMapping("/lanjut")
    public String lanjutKeKursi(@RequestParam String filmJadwal,
                                 @RequestParam String namaPembeli,
                                 RedirectAttributes redirectAttributes) {
        if (filmJadwal == null || !filmJadwal.contains("-")) {
            return "redirect:/pesan-tiket";
        }

        try {
            String[] bagian = filmJadwal.split("-");
            if (bagian.length < 2) return "redirect:/pesan-tiket";

            int filmIdx   = Integer.parseInt(bagian[0]);
            int jadwalIdx = Integer.parseInt(bagian[1]);

            redirectAttributes.addAttribute("filmIdx",    filmIdx);
            redirectAttributes.addAttribute("jadwalIdx",  jadwalIdx);
            redirectAttributes.addAttribute("namaPembeli", namaPembeli);
            return "redirect:/studio/kursi";

        } catch (NumberFormatException e) {
            return "redirect:/pesan-tiket";
        }
    }

    /**
     * Halaman konfirmasi tiket saja (tanpa FnB).
     * Tiket sudah disimpan di KursiController — endpoint ini tampilkan ringkasan + pilih metode bayar.
     * Menggunakan template konfirmasi-fnb.html (terpadu) dengan pesanan = null.
     */
    @GetMapping("/konfirmasi")
    public String konfirmasiTiket(@RequestParam int filmIdx,
                                   @RequestParam int jadwalIdx,
                                   @RequestParam String kursi,
                                   @RequestParam String namaPembeli,
                                   Model model) {

        FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
        if (filmView == null) return "redirect:/pesan-tiket";

        List<JadwalTayang> jadwalList = filmView.getJadwalList();
        if (jadwalIdx < 0 || jadwalIdx >= jadwalList.size()) return "redirect:/pesan-tiket";

        JadwalTayang jadwal = jadwalList.get(jadwalIdx);

        List<String> daftarKursi = Arrays.asList(kursi.split(","));
        int jumlahTiket = daftarKursi.size();
        int totalTiket  = filmView.getFilm().getHargaTiket() * jumlahTiket;

        model.addAttribute("filmView",    filmView);
        model.addAttribute("jadwal",      jadwal);
        model.addAttribute("filmIdx",     filmIdx);
        model.addAttribute("jadwalIdx",   jadwalIdx);
        model.addAttribute("kursi",       kursi);
        model.addAttribute("namaPembeli", namaPembeli);
        model.addAttribute("jumlahTiket", jumlahTiket);
        model.addAttribute("totalTiket",  totalTiket);
        // pesanan sengaja null — template konfirmasi-fnb.html akan deteksi case tiket saja
        return "konfirmasi-fnb";
    }

    /**
     * Proses bayar tiket saja — terima metode pembayaran lalu tampilkan struk.
     */
    @PostMapping("/konfirmasi/bayar")
    public String bayarTiket(@RequestParam String metodePembayaran,
                              @RequestParam int filmIdx,
                              @RequestParam int jadwalIdx,
                              @RequestParam String kursi,
                              @RequestParam String namaPembeli,
                              @RequestParam int jumlahTiket,
                              @RequestParam int totalTiket,
                              Model model) {

        FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
        if (filmView == null) return "redirect:/pesan-tiket";

        List<JadwalTayang> jadwalList = filmView.getJadwalList();
        if (jadwalIdx < 0 || jadwalIdx >= jadwalList.size()) return "redirect:/pesan-tiket";

        JadwalTayang jadwal = jadwalList.get(jadwalIdx);

        model.addAttribute("filmView",         filmView);
        model.addAttribute("jadwal",           jadwal);
        model.addAttribute("jumlahTiket",      jumlahTiket);
        model.addAttribute("totalTiket",       totalTiket);
        model.addAttribute("namaPembeli",      namaPembeli);
        model.addAttribute("metodePembayaran", metodePembayaran);
        // pesanan = null, selesai-fnb.html akan deteksi case tiket saja
        return "selesai-fnb";
    }
}
