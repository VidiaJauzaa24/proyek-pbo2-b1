package id.ac.uniska.pbo2.washup.controller;

import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.view.PanelLayanan;
import java.util.List;

/**
 * Menghubungkan PanelLayanan (view) dengan LayananDao (model).
 * Setiap aksi dibungkus jalankan() karena database dapat gagal.
 */
public class LayananController {

    private final LayananDao dao;
    private final PanelLayanan view;

    public LayananController(LayananDao dao, PanelLayanan view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));
        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));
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

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
    public void muatData() {
        String kata = view.getKataKunci();
        List<Layanan> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Layanan isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Layanan", isian);
            if (isian == null) {
                return; // dibatalkan pengguna
            }
            if (dao.cariNama(isian.nama()) == null) {
                break;
            }
            // Dialog dibuka lagi dengan isian sebelumnya agar pengguna tidak mengetik ulang
            view.tampilkanKesalahan("Nama layanan " + isian.nama() + " sudah dipakai layanan lain.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Layanan \"" + isian.nama() + "\" berhasil ditambahkan.");
    }

    private void ubah() {
        Layanan lama = view.getLayananTerpilih();
        if (lama == null) {
            return;
        }
        Layanan isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Layanan", isian);
            if (isian == null) {
                return;
            }
            Layanan pemilikNama = dao.cariNama(isian.nama());
            if (pemilikNama == null || pemilikNama.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("Nama layanan " + isian.nama() + " sudah dipakai layanan lain.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Layanan \"" + isian.nama() + "\" berhasil diubah.");
    }

    private void hapus() {
        Layanan layanan = view.getLayananTerpilih();
        if (layanan == null) {
            return;
        }
        if (view.konfirmasi("Hapus layanan \"" + layanan.nama() + "\"?")) {
            dao.hapus(layanan.id());
            muatData();
            view.tampilkanInfo("Layanan \"" + layanan.nama() + "\" berhasil dihapus.");
        }
    }
}