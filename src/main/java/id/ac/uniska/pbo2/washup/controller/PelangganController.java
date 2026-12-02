
package id.ac.uniska.pbo2.washup.controller;

import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.view.PanelPelanggan;
import java.util.List;

/**
 * Menghubungkan PanelPelanggan (view) dengan PelangganDao (model).
 * View tidak tahu cara data disimpan, dan DAO tidak tahu data ditampilkan di mana.
 */
public class PelangganController {

    private final PelangganDao dao;
    private final PanelPelanggan view;

    public PelangganController(PelangganDao dao, PanelPelanggan view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());

        muatData();
    }

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
    public void muatData() {
        String kata = view.getKataKunci();
        List<Pelanggan> data = kata.isEmpty()
                ? dao.semua()
                : dao.cari(kata);

        view.tampilkanData(data);
    }

    private void tambah() {
        Pelanggan isian = null;

        while (true) {
            isian = view.tampilkanDialog("Tambah Pelanggan", isian);

            if (isian == null) {
                return;
            }

            if (dao.cariNoHp(isian.noHp()) == null) {
                break;
            }

            view.tampilkanKesalahan(
                    "Nomor HP " + isian.noHp()
                    + " sudah dipakai pelanggan lain."
            );
        }

        dao.tambah(isian);
        muatData();
        view.tampilkanInfo(
                "Pelanggan \"" + isian.nama()
                + "\" berhasil ditambahkan."
        );
    }

    private void ubah() {
        Pelanggan lama = view.getPelangganTerpilih();

        if (lama == null) {
            return;
        }

        Pelanggan isian = lama;

        while (true) {
            isian = view.tampilkanDialog("Ubah Pelanggan", isian);

            if (isian == null) {
                return;
            }

            Pelanggan pemilikNoHp = dao.cariNoHp(isian.noHp());

            if (pemilikNoHp == null || pemilikNoHp.id() == lama.id()) {
                break;
            }

            view.tampilkanKesalahan(
                    "Nomor HP " + isian.noHp()
                    + " sudah dipakai pelanggan lain."
            );
        }

        dao.ubah(isian);
        muatData();
        view.tampilkanInfo(
                "Pelanggan \"" + isian.nama()
                + "\" berhasil diubah."
        );
    }

    private void hapus() {
        Pelanggan pelanggan = view.getPelangganTerpilih();

        if (pelanggan == null) {
            return;
        }

        if (view.konfirmasi(
                "Hapus pelanggan \"" + pelanggan.nama() + "\"?"
        )) {
            dao.hapus(pelanggan.id());
            muatData();
            view.tampilkanInfo(
                    "Pelanggan \"" + pelanggan.nama()
                    + "\" berhasil dihapus."
            );
        }
    }
}
