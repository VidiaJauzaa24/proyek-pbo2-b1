package id.ac.uniska.pbo2.washup.model;

import java.time.LocalDate;

/** Data satu pesanan laundry. */
public record Pesanan(int id, String nomor, Pelanggan pelanggan, Layanan layanan,
        double beratKg, long totalBiaya, LocalDate tanggalMasuk,
        LocalDate estimasiSelesai, StatusPesanan status) {
}
