# WashUp: Aplikasi Laundry

Proyek Kelompok PBO 2, Kelompok B1, Teknik Informatika, UNISKA Banjarmasin.
Dosen pengampu: M. Edya Rosadi.

WashUp adalah aplikasi desktop untuk membantu pencatatan layanan laundry:
data pelanggan, data layanan, pesanan, dan pembayaran. Aktor aplikasi
adalah Kasir dan Pemilik.

## Anggota

|No|Nama|NPM|Peran|
|-|-|-|-|
|1|Vidia Jauzaa Shadidah|2410010473|Ketua|
|2|Azahari Faisal|2410010565|Anggota|
|3|Daffa Surya Atmaja|2410010334|Anggota|
|4|Fahrizal Pratama|2410010545|Anggota|

## Teknologi

* JDK 21
* Apache NetBeans
* Laragon (MySQL 8) dan HeidiSQL

## Fitur Saat Ini
- Data master Pelanggan dan Layanan: tampil, cari, tambah, ubah, dan hapus.
- Pesanan: mencatat pesanan (total biaya dan estimasi selesai dihitung otomatis),
  memajukan status, serta pengambilan dengan pembayaran tunai dan kembalian.
- Laporan daftar pesanan (penyaring tanggal dan status) dan laporan pendapatan
  per layanan, dapat diekspor ke CSV atau dicetak.
- Data tersimpan di database MySQL melalui DAO JDBC (PreparedStatement). Aturan
  bisnis ada di PesananService dan diuji dengan JUnit.

## Cara Menjalankan

1. Buka Laragon, klik \*\*Start All\*\* sampai MySQL aktif.
2. Buka HeidiSQL dari Laragon, pilih \*\*File > Load SQL file\*\*, pilih
3. database/washup.sql, tekan \*\*F9\*\*, lalu \*\*F5\*\*. Skrip ini membuat database
4. washup beserta data contoh.
5. Salin config.example.properties menjadi config.properties di folder yang sama,
6. lalu sesuaikan db.user dan db.password dengan MySQL di komputer Anda.
7. File config.properties tidak diunggah ke GitHub.
8. Buka proyek di Apache NetBeans (JDK 21), klik kanan proyek > Clean and Build.
9. Jalankan kelas AplikasiWashUp.

## Deklarasi Penggunaan AI

Kelompok kami menggunakan AI (Claude) sebagai alat bantu pada proyek ini,
yaitu untuk memberi ide dan masukan, menjelaskan konsep (UML, MVC, DAO, Git),
menyusun pembagian tugas dan langkah kerja.
Seluruh hasilnya kami baca, jalankan, uji, dan sesuaikan sendiri. Keputusan
rancangan dan pembagian kerja ditentukan oleh kelompok.

## Menjalankan Unit Test
Di Apache NetBeans, klik kanan proyek lalu pilih **Test**. Test memakai DAO di
memori sehingga tidak membutuhkan MySQL.

