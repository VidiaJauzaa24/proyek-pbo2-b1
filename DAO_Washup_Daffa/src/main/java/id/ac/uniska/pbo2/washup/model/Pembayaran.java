package id.ac.uniska.pbo2.washup.model;

import java.time.LocalDate;

/** Pembayaran tunai satu pesanan. */
public record Pembayaran(int id, Pesanan pesanan, long jumlahBayar, LocalDate tanggalBayar) {
}
