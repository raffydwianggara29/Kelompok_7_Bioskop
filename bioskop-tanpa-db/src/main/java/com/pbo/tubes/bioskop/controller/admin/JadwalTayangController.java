package com.pbo.tubes.bioskop.controller.admin;

import com.pbo.tubes.bioskop.entity.Film;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.entity.Studio;
import com.pbo.tubes.bioskop.service.FilmService;
import com.pbo.tubes.bioskop.service.JadwalTayangService;
import com.pbo.tubes.bioskop.service.StudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller("adminJadwalTayangController")
public class JadwalTayangController {

    @Autowired
    private JadwalTayangService jadwalTayangService;

    @Autowired
    private FilmService filmService;

    @Autowired
    private StudioService studioService;

    // ===== Atur Jadwal Tayang (master data) =====

    @GetMapping("/admin/jadwal")
    public String halamanJadwal(Model model) {
        model.addAttribute("daftarJadwal", jadwalTayangService.getAllJadwal());
        return "admin/Jadwal/kelola-jadwal";
    }

    @GetMapping("/admin/jadwal/tambah")
    public String halamanTambahJadwal(Model model) {
        model.addAttribute("mode", "tambah");
        model.addAttribute("daftarFilm", filmService.getAllFilm());
        model.addAttribute("daftarStudio", studioService.getAllStudio());
        return "admin/Jadwal/form-jadwal";
    }

    @PostMapping("/admin/jadwal/tambah")
    public String tambahJadwal(@RequestParam String jamTayang,
                                @RequestParam int filmId,
                                @RequestParam int studioId) {
        Film film = filmService.getFilmById(filmId);
        Studio studio = studioService.getStudioById(studioId);

        JadwalTayang jadwal = new JadwalTayang();
        jadwal.setJamTayang(jamTayang);
        jadwal.pilihFilm(film);
        jadwal.pilihStudio(studio);

        jadwalTayangService.tambahJadwal(jadwal);
        return "redirect:/admin/jadwal";
    }

    @GetMapping("/admin/jadwal/edit/{id}")
    public String halamanEditJadwal(@PathVariable int id, Model model) {
        JadwalTayang jadwal = jadwalTayangService.getJadwalById(id);
        if (jadwal == null) {
            return "redirect:/admin/jadwal";
        }
        model.addAttribute("mode", "edit");
        model.addAttribute("id", id);
        model.addAttribute("jadwal", jadwal);
        model.addAttribute("daftarFilm", filmService.getAllFilm());
        model.addAttribute("daftarStudio", studioService.getAllStudio());
        return "admin/Jadwal/form-jadwal";
    }

    @PostMapping("/admin/jadwal/edit/{id}")
    public String updateJadwal(@PathVariable int id,
                                @RequestParam String jamTayang,
                                @RequestParam int filmId,
                                @RequestParam int studioId) {
        Film film = filmService.getFilmById(filmId);
        Studio studio = studioService.getStudioById(studioId);

        JadwalTayang jadwalBaru = new JadwalTayang();
        jadwalBaru.setJamTayang(jamTayang);
        jadwalBaru.pilihFilm(film);
        jadwalBaru.pilihStudio(studio);

        jadwalTayangService.updateJadwal(id, jadwalBaru);
        return "redirect:/admin/jadwal";
    }

    @PostMapping("/admin/jadwal/hapus/{id}")
    public String hapusJadwal(@PathVariable int id) {
        jadwalTayangService.hapusJadwal(id);
        return "redirect:/admin/jadwal";
    }

    // ===== Cek Jadwal Tayang (by judul film) =====

    @GetMapping("/admin/jadwal/cek")
    public String cekJadwalTayang(@RequestParam(required = false) String judulFilm, Model model) {
        if (judulFilm != null && !judulFilm.isBlank()) {
            model.addAttribute("daftarJadwal", jadwalTayangService.getJadwalByJudulFilm(judulFilm));
            model.addAttribute("judulFilm", judulFilm);
        } else {
            model.addAttribute("daftarJadwal", jadwalTayangService.getAllJadwal());
        }
        return "admin/Jadwal/kelola-jadwal";
    }
}