package com.pbo.tubes.bioskop.entity;

/** Jam tayang sebuah Film di sebuah Studio. */
public class JadwalTayang {

    private Integer idJadwal;
    private String jamTayang;
    private Film film;
    private Studio studio;

    public Integer getIdJadwal() { return idJadwal; }
    public void setIdJadwal(Integer idJadwal) { this.idJadwal = idJadwal; }

    public String getJamTayang() { return jamTayang; }
    public void setJamTayang(String jamTayang) { this.jamTayang = jamTayang; }

    public Film getFilm() { return film; }
    public void pilihFilm(Film film) { this.film = film; }

    public Studio getStudio() { return studio; }
    public void pilihStudio(Studio studio) { this.studio = studio; }
}
