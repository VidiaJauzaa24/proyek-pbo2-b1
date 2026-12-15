/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.dao;

import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.model.FilterStatus;
import id.ac.uniska.pbo2.washup.model.RekapLayanan;
import java.time.LocalDate;
import java.util.List;

/** Kontrak untuk kueri laporan yang menggabungkan beberapa tabel. */
public interface LaporanDao {

    /** Pesanan yang belum diambil, diurutkan dari yang paling lama masuk. */
    List<BarisLaporan> pesananAktif();

    /** Laporan daftar pesanan berdasarkan tanggal masuk dan status. */
    List<BarisLaporan> pesanan(LocalDate dari, LocalDate sampai, FilterStatus status);

    /** Laporan ringkasan pendapatan per layanan dari pesanan yang sudah dibayar pada rentang tanggal bayar. */
    List<RekapLayanan> rekapPendapatan(LocalDate dari, LocalDate sampai);
}
