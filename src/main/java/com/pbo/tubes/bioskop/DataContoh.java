package com.pbo.tubes.bioskop;

import com.pbo.tubes.bioskop.entity.Film;
import com.pbo.tubes.bioskop.entity.JadwalTayang;
import com.pbo.tubes.bioskop.entity.Makanan;
import com.pbo.tubes.bioskop.entity.Minuman;
import com.pbo.tubes.bioskop.entity.Studio;
import com.pbo.tubes.bioskop.service.FilmService;
import com.pbo.tubes.bioskop.service.FnBService;
import com.pbo.tubes.bioskop.service.JadwalTayangService;
import com.pbo.tubes.bioskop.service.StudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Mengisi data contoh saat aplikasi start (karena tidak ada database). Matikan di application.properties. */
@Component
public class DataContoh implements CommandLineRunner {

    @Value("${bioskop.data-contoh:true}")
    private boolean aktif;

    @Autowired private FilmService filmService;
    @Autowired private StudioService studioService;
    @Autowired private JadwalTayangService jadwalService;
    @Autowired private FnBService fnbService;

    @Override
    public void run(String... args) {
        if (!aktif) return;

        filmService.tambahFilm(new Film("Laskar Pelangi", 124, 2008, 40000, "Drama"));
        filmService.tambahFilm(new Film("Pengabdi Setan", 107, 2017, 45000, "Horror"));
        filmService.tambahFilm(new Film("Warkop DKI Reborn", 110, 2016, 40000, "Komedi"));

        studioService.tambahStudio(new Studio("Studio 1", "Regular", 48));
        studioService.tambahStudio(new Studio("Studio 2", "Premiere", 30));

        tambahJadwal("12:00", 1, 1);
        tambahJadwal("15:30", 1, 2);
        tambahJadwal("19:00", 2, 1);
        tambahJadwal("20:30", 3, 2);

        fnbService.tambahFnB(new Makanan("Popcorn Caramel", 35000, 30, "Large"));
        fnbService.tambahFnB(new Makanan("Nachos", 30000, 20, "Satu Porsi"));
        fnbService.tambahFnB(new Minuman("Cola", 20000, 40, "Medium"));
        fnbService.tambahFnB(new Minuman("Air Mineral", 10000, 50, "Botol"));
    }

    private void tambahJadwal(String jam, int idFilm, int idStudio) {
        JadwalTayang j = new JadwalTayang();
        j.setJamTayang(jam);
        j.pilihFilm(filmService.getFilmById(idFilm));
        j.pilihStudio(studioService.getStudioById(idStudio));
        jadwalService.tambahJadwal(j);
    }
}
