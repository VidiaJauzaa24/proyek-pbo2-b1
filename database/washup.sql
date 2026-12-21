-- Basis data WashUp (aplikasi laundry), Kelompok B1 PBO 2.
-- Perhatian: skrip ini menghapus dan membuat ulang database washup.
DROP DATABASE IF EXISTS washup;
CREATE DATABASE washup CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE washup;

CREATE TABLE pengguna (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(30)  NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    peran         ENUM('KASIR','PEMILIK') NOT NULL
);

CREATE TABLE pelanggan (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nama   VARCHAR(100) NOT NULL,
    no_hp  VARCHAR(15)  NOT NULL UNIQUE,
    alamat VARCHAR(200) NOT NULL
);

CREATE TABLE layanan (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    nama         VARCHAR(50) NOT NULL UNIQUE,
    harga_per_kg BIGINT      NOT NULL,
    lama_hari    INT         NOT NULL
);

CREATE TABLE pesanan (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    nomor            VARCHAR(20)  NOT NULL UNIQUE,
    id_pelanggan     INT          NOT NULL,
    id_layanan       INT          NOT NULL,
    berat_kg         DECIMAL(6,2) NOT NULL,
    total_biaya      BIGINT       NOT NULL,
    tanggal_masuk    DATE         NOT NULL,
    estimasi_selesai DATE         NOT NULL,
    status           ENUM('DITERIMA','DIPROSES','SELESAI','DIAMBIL') NOT NULL DEFAULT 'DITERIMA',
    FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id),
    FOREIGN KEY (id_layanan)   REFERENCES layanan(id)
);

-- id_pesanan UNIQUE: satu pesanan hanya punya satu pembayaran (multiplicity 0..1)
CREATE TABLE pembayaran (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    id_pesanan    INT    NOT NULL UNIQUE,
    jumlah_bayar  BIGINT NOT NULL,
    tanggal_bayar DATE   NOT NULL,
    FOREIGN KEY (id_pesanan) REFERENCES pesanan(id)
);

-- Data contoh tabel master pertama: pelanggan (6 baris)
INSERT INTO pelanggan (nama, no_hp, alamat) VALUES
    ('Siti Rahma',    '081250010001', 'Jl. A. Yani Km 5, Banjarmasin'),
    ('Budi Santoso',  '081250010002', 'Jl. Sutoyo S No. 12, Banjarmasin'),
    ('Rina Marlina',  '081250010003', 'Jl. Pramuka No. 7, Banjarmasin'),
    ('Ahmad Fauzi',   '081250010004', 'Jl. Lambung Mangkurat No. 3, Banjarmasin'),
    ('Dewi Lestari',  '081250010005', 'Jl. Veteran No. 21, Banjarmasin'),
    ('Rizky Pratama', '081250010006', 'Jl. Kuripan No. 9, Banjarmasin');

-- Data contoh tabel master kedua: layanan (5 baris)
INSERT INTO layanan (nama, harga_per_kg, lama_hari) VALUES
    ('Cuci Kering',  6000,  2),
    ('Cuci Setrika', 8000,  3),
    ('Setrika Saja', 5000,  1),
    ('Cuci Express', 12000, 1),
    ('Cuci Selimut', 15000, 4);

-- Tiga pesanan contoh. Pelanggan 1, 2, 3 dan layanan 1, 2, 4 sudah dipakai pesanan,
-- sehingga penghapusannya ditolak oleh foreign key (dipakai untuk uji dan video).
INSERT INTO pesanan (nomor, id_pelanggan, id_layanan, berat_kg, total_biaya,
                     tanggal_masuk, estimasi_selesai, status) VALUES
    ('WU-20261201-001', 1, 2, 3.50, 28000, '2026-12-01', '2026-12-04', 'DIAMBIL'),
    ('WU-20261203-001', 2, 1, 5.00, 30000, '2026-12-03', '2026-12-05', 'SELESAI'),
    ('WU-20261207-001', 3, 4, 2.00, 24000, '2026-12-07', '2026-12-08', 'DIPROSES');

INSERT INTO pembayaran (id_pesanan, jumlah_bayar, tanggal_bayar) VALUES
    (1, 28000, '2026-12-04');

-- Data contoh tambahan Checkpoint 4 (untuk laporan)
INSERT INTO pesanan (nomor, id_pelanggan, id_layanan, berat_kg, total_biaya,
                     tanggal_masuk, estimasi_selesai, status) VALUES
    ('WU-20261208-001', 4, 1, 4.00, 24000, '2026-12-08', '2026-12-10', 'DIAMBIL'),
    ('WU-20261209-001', 5, 2, 6.00, 48000, '2026-12-09', '2026-12-12', 'DIAMBIL'),
    ('WU-20261210-001', 6, 3, 3.00, 15000, '2026-12-10', '2026-12-11', 'DIAMBIL'),
    ('WU-20261210-002', 1, 5, 2.50, 37500, '2026-12-10', '2026-12-14', 'DIPROSES'),
    ('WU-20261211-001', 3, 2, 4.50, 36000, '2026-12-11', '2026-12-14', 'DITERIMA'),
    ('WU-20261212-001', 2, 4, 1.50, 18000, '2026-12-12', '2026-12-13', 'SELESAI');

-- Pesanan nomor 4, 5, dan 6 sudah diambil dan dibayar
INSERT INTO pembayaran (id_pesanan, jumlah_bayar, tanggal_bayar) VALUES
    (4, 25000, '2026-12-10'),
    (5, 50000, '2026-12-12'),
    (6, 15000, '2026-12-11');
