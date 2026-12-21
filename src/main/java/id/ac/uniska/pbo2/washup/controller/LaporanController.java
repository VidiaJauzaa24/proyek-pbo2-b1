package id.ac.uniska.pbo2.washup.controller;

import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.LaporanDao;
import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.model.RekapLayanan;
import id.ac.uniska.pbo2.washup.util.EksporCsv;
import id.ac.uniska.pbo2.washup.util.Format;
import id.ac.uniska.pbo2.washup.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Menghubungkan PanelLaporan (view) dengan LaporanDao (model).
 * Setiap aksi dibungkus jalankan() karena database dapat gagal.
 */
public class LaporanController {

    private final LaporanDao dao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;

        LocalDate hariIni = LocalDate.now();
        view.setRentang(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));

        view.getTampilkanButton().addActionListener(e -> jalankan(this::tampilkan));
        view.getEksporButton().addActionListener(e -> jalankan(this::ekspor));
        view.getCetakButton().addActionListener(e -> jalankan(this::cetak));
    }

    /** Dipanggil setiap tab Laporan dibuka supaya datanya terbaru. */
    public void segarkan() {
        jalankan(this::tampilkan);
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

    private void tampilkan() {
        LocalDate[] rentang = bacaRentang();
        if (rentang == null) {
            return;
        }
        List<BarisLaporan> pesanan = dao.pesanan(rentang[0], rentang[1], view.getStatus());
        List<RekapLayanan> rekap = dao.rekapPendapatan(rentang[0], rentang[1]);
        view.tampilkanLaporan(pesanan, rekap);

        long totalBiaya = pesanan.stream().mapToLong(BarisLaporan::totalBiaya).sum();
        long pendapatan = rekap.stream().mapToLong(RekapLayanan::totalPendapatan).sum();
        view.tampilkanRingkasan(pesanan.size() + " pesanan masuk pada periode ini, total biaya "
                + Format.rupiah(totalBiaya) + ". Pendapatan dari pesanan yang dibayar pada periode ini: "
                + Format.rupiah(pendapatan) + ".");
    }

    /** Membaca dan memeriksa rentang tanggal. Mengembalikan null (dan menampilkan pesan) jika salah. */
    private LocalDate[] bacaRentang() {
        try {
            LocalDate dari = Format.parseTanggal(view.getDari());
            LocalDate sampai = Format.parseTanggal(view.getSampai());
            if (dari.isAfter(sampai)) {
                view.tampilkanKesalahan("Tanggal awal tidak boleh setelah tanggal akhir.");
                return null;
            }
            return new LocalDate[]{dari, sampai};
        } catch (DateTimeParseException e) {
            view.tampilkanKesalahan("Tanggal harus berformat dd/mm/yyyy, contoh 15/12/2026.");
            return null;
        }
    }

    private void ekspor() {
        if (view.getModelAktif().getRowCount() == 0) {
            view.tampilkanKesalahan("Tidak ada data untuk diekspor. Tampilkan laporan terlebih dahulu.");
            return;
        }
        String namaAwal = view.getJudulAktif().toLowerCase().replace(' ', '-') + ".csv";
        Path file = view.pilihFileCsv(namaAwal);
        if (file == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getModelAktif(), file);
            view.tampilkanInfo("Laporan disimpan di " + file);
        } catch (IOException e) {
            view.tampilkanKesalahan("File tidak dapat disimpan: " + e.getMessage());
        }
    }

    private void cetak() {
        try {
            String judul = "WashUp - " + view.getJudulAktif() + " (" + view.getDari()
                    + " sampai " + view.getSampai() + ")";
            if (view.cetak(judul)) {
                view.tampilkanInfo("Laporan dikirim ke printer.");
            }
        } catch (PrinterException e) {
            view.tampilkanKesalahan("Laporan tidak dapat dicetak: " + e.getMessage());
        }
    }
}
