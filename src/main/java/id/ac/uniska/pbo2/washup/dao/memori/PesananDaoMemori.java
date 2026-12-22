package id.ac.uniska.pbo2.washup.dao.memori;

import id.ac.uniska.pbo2.washup.dao.PesananDao;
import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Implementasi PesananDao yang menyimpan data di memori (dipakai unit test). */
public class PesananDaoMemori implements PesananDao {

    private final List<Pesanan> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public Pesanan tambah(Pesanan p) {
        idTerakhir++;
        Pesanan baru = new Pesanan(idTerakhir, p.nomor(), p.pelanggan(), p.layanan(), p.beratKg(),
                p.totalBiaya(), p.tanggalMasuk(), p.estimasiSelesai(), p.status());
        daftar.add(baru);
        return baru;
    }

    @Override
    public Pesanan cariId(int id) {
        for (Pesanan p : daftar) {
            if (p.id() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void ubahStatus(int id, StatusPesanan status) {
        for (int i = 0; i < daftar.size(); i++) {
            Pesanan p = daftar.get(i);
            if (p.id() == id) {
                daftar.set(i, new Pesanan(p.id(), p.nomor(), p.pelanggan(), p.layanan(), p.beratKg(),
                        p.totalBiaya(), p.tanggalMasuk(), p.estimasiSelesai(), status));
                return;
            }
        }
    }

    @Override
    public int jumlahPadaTanggal(LocalDate tanggal) {
        int jumlah = 0;
        for (Pesanan p : daftar) {
            if (p.tanggalMasuk().equals(tanggal)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /** Seluruh pesanan, dipakai test untuk memeriksa isi penyimpanan. */
    public List<Pesanan> semua() {
        return List.copyOf(daftar);
    }
}
