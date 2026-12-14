package com.pbo.tubes.bioskop.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pbo.tubes.bioskop.entity.FnB;
import com.pbo.tubes.bioskop.entity.Makanan;
import com.pbo.tubes.bioskop.entity.Minuman;
import com.pbo.tubes.bioskop.service.FnBService;

@Controller
@RequestMapping("/admin")
public class FnBController {

    @Autowired
    private FnBService fnbService;

    // ===== Kelola FnB =====

    @GetMapping("/fnb")
    public String halamanFnB(Model model) {
        model.addAttribute("daftarFnb", fnbService.getAllFnB());
        return "admin/Fnb/kelola-fnb";
    }

    @GetMapping("/fnb/tambah")
    public String halamanTambahFnB(Model model) {
        model.addAttribute("mode", "tambah");
        return "admin/Fnb/fnb-form";
    }

    @PostMapping("/fnb/tambah")
    public String tambahFnB(@RequestParam String namaMenu,
                             @RequestParam int hargaMenu,
                             @RequestParam int stok,
                             @RequestParam String kategori,
                             @RequestParam(required = false) String detailKategori) {

        FnB itemBaru;
        if (kategori.equalsIgnoreCase("Makanan")) {
            String porsi = (detailKategori == null || detailKategori.isBlank()) ? "Satu Porsi" : detailKategori;
            itemBaru = new Makanan(namaMenu, hargaMenu, stok, porsi);
        } else {
            String ukuran = (detailKategori == null || detailKategori.isBlank()) ? "Standard" : detailKategori;
            itemBaru = new Minuman(namaMenu, hargaMenu, stok, ukuran);
        }

        fnbService.tambahFnB(itemBaru);
        return "redirect:/admin/fnb";
    }

    @GetMapping("/fnb/edit/{id}")
    public String halamanEditFnB(@PathVariable int id, Model model) {
        FnB fnb = fnbService.getFnBById(id);
        if (fnb == null) return "redirect:/admin/fnb";

        model.addAttribute("mode", "edit");
        model.addAttribute("id", id);
        model.addAttribute("fnb", fnb);
        return "admin/Fnb/fnb-form";
    }

    @PostMapping("/fnb/edit/{id}")
    public String updateFnB(@PathVariable int id,
                             @RequestParam String namaMenu,
                             @RequestParam int hargaMenu,
                             @RequestParam int stok,
                             @RequestParam String kategori,
                             @RequestParam(required = false) String detailKategori) {

        // Ambil dari DB dulu — jangan buat objek baru
        FnB existing = fnbService.getFnBById(id);
        if (existing == null) return "redirect:/admin/fnb";

        existing.setNamaMenu(namaMenu);
        existing.setHargaMenu(hargaMenu);
        existing.setStok(stok);

        // Update field khusus sesuai tipe subclass
        if (existing instanceof Makanan makanan && detailKategori != null && !detailKategori.isBlank()) {
            makanan.setPorsiMakanan(detailKategori);
        } else if (existing instanceof Minuman minuman && detailKategori != null && !detailKategori.isBlank()) {
            minuman.setUkuranCup(detailKategori);
        }

        fnbService.updateFnB(existing);
        return "redirect:/admin/fnb";
    }

    @PostMapping("/fnb/hapus/{id}")
    public String hapusFnB(@PathVariable int id) {
        fnbService.hapusFnB(id);
        return "redirect:/admin/fnb";
    }
}
