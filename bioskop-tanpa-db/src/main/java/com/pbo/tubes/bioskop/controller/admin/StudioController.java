package com.pbo.tubes.bioskop.controller.admin;

import com.pbo.tubes.bioskop.entity.Studio;
import com.pbo.tubes.bioskop.service.StudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudioController {
    @Autowired
    private StudioService studioService;


    // MENAMPILKAN DAFTAR SEMUA STUDIO
    @GetMapping("/admin/studio")
    public String halamanStudio(Model model) {
        model.addAttribute("daftarStudio", studioService.getAllStudio());

        return "admin/Studio/kelola-studio";
    }


    // MENAMPILKAN FORM TAMBAH STUDIO (halaman kosong)
    @GetMapping("/admin/studio/tambah")
    public String halamanTambahStudio(Model model) {
        model.addAttribute("mode", "tambah");

        return "admin/Studio/form-studio";
    }


    // MEMPROSES DATA FORM TAMBAH STUDIO (simpan ke database)
    @PostMapping("/admin/studio/tambah")
    public String tambahStudio(
            @RequestParam String namaStudio,
            @RequestParam String tipeStudio,
            @RequestParam int kapasitas) {

        studioService.tambahStudio(new Studio(namaStudio, tipeStudio, kapasitas));

        return "redirect:/admin/studio";
    }


    // MENAMPILKAN FORM EDIT STUDIO
    @GetMapping("/admin/studio/edit/{id}")
    public String halamanEditStudio(@PathVariable int id, Model model) {

        // Cari studio di database berdasarkan id yang ada di URL.
        Studio studio = studioService.getStudioById(id);

        if (studio == null) {
            return "redirect:/admin/studio";
        }

        model.addAttribute("mode", "edit");
        model.addAttribute("id", id);
        model.addAttribute("studio", studio);

        return "admin/Studio/form-studio";
    }


    // MEMPROSES DATA FORM EDIT STUDIO (update ke database)
    @PostMapping("/admin/studio/edit/{id}")
    public String updateStudio(
            @PathVariable int id,
            @RequestParam String namaStudio,
            @RequestParam String tipeStudio,
            @RequestParam int kapasitas) {

        studioService.updateStudio(id, new Studio(namaStudio, tipeStudio, kapasitas));

        return "redirect:/admin/studio";
    }


    // MENGHAPUS STUDIO
    @PostMapping("/admin/studio/hapus/{id}")
    public String hapusStudio(@PathVariable int id) {
        studioService.hapusStudio(id); // panggil service untuk hapus studio berdasarkan id.

        return "redirect:/admin/studio";
    }
}