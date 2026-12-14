package com.pbo.tubes.bioskop.controller.kasir;

import com.pbo.tubes.bioskop.entity.FilmTayangView;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.service.StudioService;
import com.pbo.tubes.bioskop.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class KursiController {

    @Autowired
    private StudioService studioService;

    @Autowired
    private TicketService ticketService;

    @GetMapping("/studio/kursi")
    public String pilihKursi(@RequestParam int filmIdx,
            @RequestParam int jadwalIdx,
            @RequestParam(required = false) String namaPembeli,
            Model model) {

        FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
        if (filmView == null)
            return "redirect:/pesan-tiket";

        List<JadwalTayang> jadwalList = filmView.getJadwalList();
        if (jadwalIdx < 0 || jadwalIdx >= jadwalList.size())
            return "redirect:/pesan-tiket";

        JadwalTayang jadwal = jadwalList.get(jadwalIdx);

        // Ambil kursi sesuai kapasitas studio yang sebenarnya
        int kapasitas = jadwal.getStudio().getKapasitas();
        List<String> semuaKursi = studioService.getKodeKursiByKapasitas(kapasitas);
        List<String> kursiTerisi = ticketService.getKursiTerisi(jadwal.getIdJadwal());

        // Hitung jumlah kolom untuk grid CSS (max 10 per baris, atau akar kapasitas)
        int kolom = studioService.getJumlahKolom(kapasitas);

        model.addAttribute("filmIdx",    filmIdx);
        model.addAttribute("jadwalIdx",  jadwalIdx);
        model.addAttribute("namaPembeli", namaPembeli);
        model.addAttribute("filmView",   filmView);
        model.addAttribute("jadwal",     jadwal);
        model.addAttribute("semuaKursi", semuaKursi);
        model.addAttribute("kursiTerisi", kursiTerisi);
        model.addAttribute("kapasitas", kapasitas);
        model.addAttribute("kolom", kolom);
        return "kursi";
    }

    @PostMapping("/studio/kursi")
    public String prosesKursi(@RequestParam int filmIdx,
            @RequestParam int jadwalIdx,
            @RequestParam String namaPembeli,
            @RequestParam(name = "kursi", required = false) List<String> kursiTerpilih,
            @RequestParam(defaultValue = "false") boolean pesanFnb,
            RedirectAttributes redirectAttributes) {

        if (kursiTerpilih == null || kursiTerpilih.isEmpty()) {
            redirectAttributes.addAttribute("filmIdx",    filmIdx);
            redirectAttributes.addAttribute("jadwalIdx",  jadwalIdx);
            redirectAttributes.addAttribute("namaPembeli", namaPembeli);
            return "redirect:/studio/kursi";
        }

        // Simpan tiket dulu sebelum cabang
        FilmTayangView filmView = ticketService.getFilmTayangView(filmIdx);
        if (filmView == null)
            return "redirect:/pesan-tiket";

        List<JadwalTayang> jadwalList = filmView.getJadwalList();
        if (jadwalIdx < 0 || jadwalIdx >= jadwalList.size())
            return "redirect:/pesan-tiket";

        JadwalTayang jadwal = jadwalList.get(jadwalIdx);

        // simpanTiket menolak kursi yang sudah terisi
        try {
            ticketService.simpanTiket(namaPembeli, jadwal, kursiTerpilih);
        } catch (IllegalStateException e) {
            redirectAttributes.addAttribute("filmIdx", filmIdx);
            redirectAttributes.addAttribute("jadwalIdx", jadwalIdx);
            redirectAttributes.addAttribute("namaPembeli", namaPembeli);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/studio/kursi";
        }
        int hargaTiket = filmView.getFilm().getHargaTiket();

        if (pesanFnb) {
            // Lempar ke halaman pesan FnB, bawa data tiket sebagai query param
            String kursiParam = String.join(",", kursiTerpilih);

            redirectAttributes.addAttribute("kursi", kursiParam);
            redirectAttributes.addAttribute("namaPembeli", namaPembeli);
            redirectAttributes.addAttribute("filmIdx", filmIdx);
            redirectAttributes.addAttribute("jadwalIdx", jadwalIdx);
            redirectAttributes.addAttribute("jumlahTiket", kursiTerpilih.size());
            redirectAttributes.addAttribute("totalTiket", hargaTiket * kursiTerpilih.size());
            return "redirect:/pesan-fnb";

        } else {
            // Langsung ke konfirmasi tiket saja (dengan metode pembayaran)
            String kursiParam = String.join(",", kursiTerpilih);
            redirectAttributes.addAttribute("filmIdx", filmIdx);
            redirectAttributes.addAttribute("jadwalIdx", jadwalIdx);
            redirectAttributes.addAttribute("kursi", kursiParam);
            redirectAttributes.addAttribute("namaPembeli", namaPembeli);
            return "redirect:/pesan-tiket/konfirmasi";
        }
    }
}