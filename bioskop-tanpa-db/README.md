# Bioskop (tanpa database)

Aplikasi pemesanan tiket bioskop (Spring Boot + Thymeleaf). Semua data disimpan **di memori**,
jadi tidak perlu MySQL. Data hilang saat aplikasi dimatikan; data contoh dimuat otomatis
saat start (matikan lewat `bioskop.data-contoh=false` di `application.properties`).

## Menjalankan di VSCode
1. Pasang JDK 21 dan extension **Extension Pack for Java** + **Spring Boot Extension Pack**.
2. Buka folder ini (`File > Open Folder`), tunggu VSCode selesai mengunduh dependensi Maven.
3. Buka `src/main/java/com/pbo/tubes/bioskop/BioskopApplication.java`, klik **Run** di atas `main`
   (atau pakai panel *Spring Boot Dashboard*).
4. Buka http://localhost:8080 (kasir) dan http://localhost:8080/admin/film (admin).

## Struktur kode
- `entity/`  : Film, Studio, JadwalTayang, Tiket, FnB (Makanan, Minuman), pesanan, transaksi
- `service/` : logika + penyimpanan di memori (`Penyimpanan.java` menggantikan database)
- `controller/admin`, `controller/kasir` : halaman web
- `DataContoh.java` : data awal
