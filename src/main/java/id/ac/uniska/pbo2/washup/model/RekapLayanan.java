/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.model;

/** Satu baris laporan ringkasan pendapatan per layanan (hasil GROUP BY). */
public record RekapLayanan(String namaLayanan, int jumlahPesanan, double totalBerat, long totalPendapatan) {
}

