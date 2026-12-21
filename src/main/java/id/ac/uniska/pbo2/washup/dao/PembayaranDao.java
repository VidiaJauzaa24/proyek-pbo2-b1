/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.dao;

import id.ac.uniska.pbo2.washup.model.Pembayaran;

/** Kontrak akses data pembayaran. */
public interface PembayaranDao {

    /**
     * Menyimpan pembayaran dan mengubah status pesanannya menjadi Diambil dalam satu
     * transaksi: keduanya berhasil, atau tidak ada yang berubah. Mengembalikan
     * pembayaran dengan id yang sudah terisi.
     */
    Pembayaran catat(Pembayaran pembayaran);
}
