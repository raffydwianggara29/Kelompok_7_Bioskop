package com.pbo.tubes.bioskop.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Pengganti database: menyimpan objek di memori (Map) dengan id auto-increment.
 * Data hilang saat aplikasi dimatikan.
 */
public class Penyimpanan<T> {

    private final Map<Integer, T> data = new LinkedHashMap<>();
    private final Function<T, Integer> ambilId;
    private final BiConsumer<T, Integer> setId;
    private int idBerikutnya = 1;

    public Penyimpanan(Function<T, Integer> ambilId, BiConsumer<T, Integer> setId) {
        this.ambilId = ambilId;
        this.setId = setId;
    }

    public synchronized List<T> semua() {
        return new ArrayList<>(data.values());
    }

    public synchronized T cari(int id) {
        return data.get(id);
    }

    /** Kalau objek belum punya id, diberi id baru. */
    public synchronized T simpan(T objek) {
        if (ambilId.apply(objek) == null) {
            setId.accept(objek, idBerikutnya++);
        }
        data.put(ambilId.apply(objek), objek);
        return objek;
    }

    public synchronized void hapus(int id) {
        data.remove(id);
    }

    public synchronized void hapusJika(Predicate<T> kondisi) {
        data.values().removeIf(kondisi);
    }
}
