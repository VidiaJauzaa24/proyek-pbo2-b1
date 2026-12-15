/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.service;

/** Pelanggaran aturan bisnis pesanan. Pesannya ditulis untuk pengguna, bukan untuk programmer. */
public class AturanPesananException extends Exception {

    public AturanPesananException(String pesan) {
        super(pesan);
    }
}

