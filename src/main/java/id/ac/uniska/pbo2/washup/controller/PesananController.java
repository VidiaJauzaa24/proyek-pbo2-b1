package id.ac.uniska.pbo2.washup.controller;

import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.LaporanDao;
import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import id.ac.uniska.pbo2.washup.service.AturanPesananException;
import id.ac.uniska.pbo2.washup.service.PesananService;
import id.ac.uniska.pbo2.washup.util.Format;
import id.ac.uniska.pbo2.washup.view.PanelPesanan;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Menghubungkan PanelPesanan (view) dengan PesananService. Controller hanya memeriksa
 * format isian; aturan bisnis diperiksa service. Setiap aksi dibungkus jalankan().
 */
public class PesananController {

    private final PesananService service;
    private final PelangganDao pelangganDao;
    private final LayananDao layananDao;
    private final LaporanDao laporanDao;
    private final PanelPesanan view;

    public PesananController(PesananService service, PelangganDao pelangganDao,
            LayananDao layananDao, LaporanDao laporanDao, PanelPesanan view) {
        this.service = service;
        this.pelangganDao = pelangganDao;
        this.layananDao = layananDao;
        this.laporanDao = laporanDao;
        this.view = view;

        view.setTanggal(Format.tanggal(LocalDate.now()));
        view.getSimpanButton().addActionListener(e -> jalankan(this::simpan));
        view.getStatusButton().addActionListener(e -> jalankan(this::perbaruiStatus));
        view.getBayarButton().addActionListener(e -> jalankan(this::bayar));
    }

    /** Dipanggil setiap tab Pesanan dibuka supaya pilihan dan daftar pesanan terbaru. */
    public void segarkan() {
        jalankan(this::muatData);
    }

    /** Menjalankan aksi dan mengubah kegagalan database menjadi pesan untuk pengguna. */
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    private void muatData() {
        view.tampilkanPilihan(pelangganDao.semua(), layananDao.semua());
        view.tampilkanPesananAktif(laporanDao.pesananAktif());
    }

    private void simpan() {
        Pelanggan pelanggan = view.getPelangganTerpilih();
        Layanan layanan = view.getLayananTerpilih();
        if (pelanggan == null || layanan == null) {
            view.tampilkanPeringatan("Pilih pelanggan dan layanan terlebih dahulu.");
            return;
        }
        LocalDate tanggal;
        try {
            tanggal = Format.parseTanggal(view.getTanggal());
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan("Tanggal harus berformat dd/mm/yyyy, contoh 15/12/2026.");
            return;
        }
        double berat;
        try {
            berat = Double.parseDouble(view.getBerat().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            view.tampilkanPeringatan("Berat harus berupa angka, contoh 3,5.");
            return;
        }

        try {
            Pesanan pesanan = service.buatPesanan(pelanggan.id(), layanan.id(), berat, tanggal);
            view.kosongkanIsian();
            muatData();
            view.tampilkanInfo("Pesanan " + pesanan.nomor() + " untuk " + pelanggan.nama()
                    + " dicatat. Total " + Format.rupiah(pesanan.totalBiaya())
                    + ", estimasi selesai " + Format.tanggal(pesanan.estimasiSelesai()) + ".");
        } catch (AturanPesananException e) {
            view.tampilkanPeringatan(e.getMessage());
        }
    }

    private void perbaruiStatus() {
        BarisLaporan baris = view.getPesananTerpilih();
        if (baris == null) {
            return;
        }
        StatusPesanan berikut = PesananService.berikutnya(baris.status());
        if (berikut == null) {
            view.tampilkanPeringatan("Pesanan " + baris.nomor() + " sudah diambil.");
            return;
        }
        try {
            service.perbaruiStatus(baris.idPesanan(), berikut);
            muatData();
            view.tampilkanInfo("Status pesanan " + baris.nomor() + " menjadi " + Format.namaStatus(berikut) + ".");
        } catch (AturanPesananException e) {
            view.tampilkanPeringatan(e.getMessage());
        }
    }

    private void bayar() {
        BarisLaporan baris = view.getPesananTerpilih();
        if (baris == null) {
            return;
        }
        long jumlah;
        try {
            jumlah = Long.parseLong(view.getJumlahBayar().trim().replace(".", ""));
        } catch (NumberFormatException e) {
            view.tampilkanPeringatan("Jumlah bayar harus berupa angka bulat, contoh 50000.");
            return;
        }
        try {
            long kembalian = service.bayarDanAmbil(baris.idPesanan(), jumlah, LocalDate.now());
            view.kosongkanIsian();
            muatData();
            view.tampilkanBerhasil("Pesanan " + baris.nomor() + " diambil. Kembalian " + Format.rupiah(kembalian) + ".");
        } catch (AturanPesananException e) {
            view.tampilkanPeringatan(e.getMessage());
        }
    }
}
