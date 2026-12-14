# Kelompok 7 - Sistem Pemesanan Tiket Bioskop

Aplikasi Spring Boot (Java 21, Maven, Thymeleaf) tanpa database. Data disimpan di memori
dan hilang saat aplikasi dimatikan.

## Jalankan di laptop

```bash
./mvnw spring-boot:run
```

Buka http://localhost:8080

## Deploy

Proyek ini aplikasi Java server, jadi **tidak bisa di Vercel**. Gunakan Render
(memakai `Dockerfile` dan `render.yaml` di repo ini).
