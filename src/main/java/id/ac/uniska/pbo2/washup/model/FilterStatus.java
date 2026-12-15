/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.model;

/** Pilihan penyaring status pada laporan: semua status atau salah satu status pesanan. */
public enum FilterStatus {
    SEMUA("Semua status", null),
    DITERIMA("Diterima", StatusPesanan.DITERIMA),
    DIPROSES("Diproses", StatusPesanan.DIPROSES),
    SELESAI("Selesai", StatusPesanan.SELESAI),
    DIAMBIL("Diambil", StatusPesanan.DIAMBIL);

    private final String label;
    private final StatusPesanan status;

    FilterStatus(String label, StatusPesanan status) {
        this.label = label;
        this.status = status;
    }

    /** Status pesanan yang dipilih, atau null untuk Semua status. */
    public StatusPesanan status() {
        return status;
    }

    @Override
    public String toString() {
        return label;
    }
}

