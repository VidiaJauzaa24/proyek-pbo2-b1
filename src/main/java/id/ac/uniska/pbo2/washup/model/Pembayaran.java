/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.model;

import java.time.LocalDate;

/** Pembayaran tunai satu pesanan. */
public record Pembayaran(int id, Pesanan pesanan, long jumlahBayar, LocalDate tanggalBayar) {
}

