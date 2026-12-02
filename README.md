# Proyek PBO 2 Kelompok 1

\# WashUp: Aplikasi Laundry



Proyek Kelompok PBO 2, Kelompok B1, Teknik Informatika, UNISKA Banjarmasin.

Dosen pengampu: M. Edya Rosadi.



WashUp adalah aplikasi desktop untuk membantu pencatatan layanan laundry:

data pelanggan, data layanan, pesanan, dan pembayaran. Aktor aplikasi

adalah Kasir dan Pemilik.



\## Anggota



| No | Nama | NPM | Peran | Bagian yang dikerjakan (Checkpoint 2) |

|----|------|-----|-------|----------------------------------------|

| 1 | Vidia Jauzaa Shadidah | 2410010473 | Ketua | Kerangka proyek, model, class diagram, perakitan, dokumen |

| 2 | Azahari Faisal | 2410010565 | Anggota | View dan controller (halaman Pelanggan) |

| 3 | Daffa Surya Atmaja | 2410010334 | Anggota | DAO (interface dan versi memori) |

| 4 | Fahrizal Pratama | 2410010545 | Anggota | Rancangan database |



\## Teknologi

\- Java 21, Maven, Apache NetBeans

\- Java Swing dengan FlatLaf 3.5.4

\- Pola MVC dengan DAO (penyimpanan sementara di memori)



\## Status Proyek

Checkpoint 2 (Class Diagram dan Kerangka Proyek):

\- Class diagram domain dan class diagram lapisan (folder docs/diagram)

\- Kerangka proyek Maven dengan paket model, dao, dao.memori, controller, dan view

\- Halaman Pelanggan yang berjalan: lihat, cari, tambah, ubah, dan hapus

\- Rancangan database (database/washup.sql)



Data pada Checkpoint 2 disimpan di memori, jadi hilang saat aplikasi ditutup.

Penyimpanan ke database MySQL dikerjakan pada checkpoint berikutnya.



\## Cara Menjalankan

1\. Buka proyek di Apache NetBeans (JDK 21).

2\. Klik kanan proyek > Clean and Build.

3\. Klik kanan file AplikasiWashUp.java > Run File.



\## Struktur Folder

\- src/main/java/id/ac/uniska/pbo2/washup : kode program

&#x20; (model, dao, dao/memori, controller, view)

\- database : skema database (washup.sql)

\- docs : dokumen kebutuhan dan desain, draf, dan diagram



\## Deklarasi Penggunaan AI

Kelompok kami menggunakan AI (Claude) sebagai alat bantu pada proyek ini,

yaitu untuk memberi ide dan masukan, menjelaskan konsep (UML, MVC, DAO, Git),

menyusun pembagian tugas dan langkah kerja.

Seluruh hasilnya kami baca, jalankan, uji, dan sesuaikan sendiri. Keputusan

rancangan dan pembagian kerja ditentukan oleh kelompok.

