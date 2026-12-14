package com.pbo.tubes.bioskop.controller.admin;

import com.pbo.tubes.bioskop.entity.Film;
import com.pbo.tubes.bioskop.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Year;

@Controller("adminFilmController")
public class FilmController {

    @Autowired
    private FilmService filmService;

    // ===== Kelola Film (master data) =====

    @GetMapping("/admin/film")
    public String halamanFilm(Model model) {
        int tahunSekarang = Year.now().getValue();
        model.addAttribute("daftarFilm", filmService.getAllFilm());
        model.addAttribute("tahunSekarang", tahunSekarang);
        return "admin/Film/kelola-film";
    }

    @GetMapping("/admin/film/tambah")
    public String halamanTambahFilm(Model model) {
        model.addAttribute("mode", "tambah");
        return "admin/Film/form-film";
    }

    @PostMapping("/admin/film/tambah")
    public String tambahFilm(@RequestParam String judul,
                              @RequestParam int durasi,
                              @RequestParam int tahunTerbit,
                              @RequestParam int hargaTiket,
                              @RequestParam String kategori) {
        filmService.tambahFilm(new Film(judul, durasi, tahunTerbit, hargaTiket, kategori));
        return "redirect:/admin/film";
    }

    @GetMapping("/admin/film/edit/{id}")
    public String halamanEditFilm(@PathVariable int id, Model model) {
        Film film = filmService.getFilmById(id);
        if (film == null) {
            return "redirect:/admin/film";
        }
        model.addAttribute("mode", "edit");
        model.addAttribute("id", id);
        model.addAttribute("film", film);
        return "admin/Film/form-film";
    }

    @PostMapping("/admin/film/edit/{id}")
    public String updateFilm(@PathVariable int id,
                              @RequestParam String judul,
                              @RequestParam int durasi,
                              @RequestParam int tahunTerbit,
                              @RequestParam int hargaTiket,
                              @RequestParam String kategori) {
        filmService.updateFilm(id, new Film(judul, durasi, tahunTerbit, hargaTiket, kategori));
        return "redirect:/admin/film";
    }

    @PostMapping("/admin/film/hapus/{id}")
    public String hapusFilm(@PathVariable int id) {
        filmService.hapusFilm(id);
        return "redirect:/admin/film";
    }
}