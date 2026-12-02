CREATE DATABASE IF NOT EXISTS washup;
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

CREATE TABLE pembayaran (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    id_pesanan    INT    NOT NULL UNIQUE,
    jumlah_bayar  BIGINT NOT NULL,
    tanggal_bayar DATE   NOT NULL,
    FOREIGN KEY (id_pesanan) REFERENCES pesanan(id)
);
