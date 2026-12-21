/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.dao;

import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.time.LocalDate;

/** Kontrak akses data pesanan. Service hanya mengenal interface ini. */
public interface PesananDao {

    /** Menyimpan pesanan baru dan mengembalikan pesanan dengan id yang sudah terisi. */
    Pesanan tambah(Pesanan pesanan);

    /** Mengembalikan null jika tidak ditemukan. */
    Pesanan cariId(int id);

    void ubahStatus(int id, StatusPesanan status);

    /** Jumlah pesanan yang masuk pada tanggal tertentu, dipakai untuk nomor urut pesanan. */
    int jumlahPadaTanggal(LocalDate tanggal);
}

