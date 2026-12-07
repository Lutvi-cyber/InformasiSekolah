# Sistem Informasi SMA Suzuran

Aplikasi JavaFX untuk mengelola siswa, guru, jadwal pelajaran, dan pengumuman.

## Struktur MVC
- `model/`: data, aturan bisnis (`Sekolah`, `RentangJam`), penyimpanan file
- `view/`: tampilan JavaFX tanpa logika bisnis; gaya di `resources/gaya.css`
- `controller/`: menangani event dan menghubungkan view dengan model

## Prasyarat
JDK 17 atau lebih baru, Maven 3.8+

## Menjalankan
    mvn clean javafx:run

## Pengujian
    mvn test

Di NetBeans: klik kanan proyek, pilih Test.
