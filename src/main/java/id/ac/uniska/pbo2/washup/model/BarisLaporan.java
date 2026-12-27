/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.model;

import java.time.LocalDate;

/** Satu baris laporan pesanan (hasil JOIN pesanan, pelanggan, dan layanan). */
public record BarisLaporan(int idPesanan, String nomor, String namaPelanggan, String noHp,
        String namaLayanan, double beratKg, long totalBiaya, LocalDate tanggalMasuk,
        LocalDate estimasiSelesai, StatusPesanan status) {
}

