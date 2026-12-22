package id.ac.uniska.pbo2.washup.dao.memori;

import id.ac.uniska.pbo2.washup.dao.PembayaranDao;
import id.ac.uniska.pbo2.washup.model.Pembayaran;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PembayaranDao di memori. Seperti versi MySQL, mencatat pembayaran
 * sekaligus mengubah status pesanan menjadi Diambil.
 */
public class PembayaranDaoMemori implements PembayaranDao {

    private final PesananDaoMemori pesananDao;
    private final List<Pembayaran> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    public PembayaranDaoMemori(PesananDaoMemori pesananDao) {
        this.pesananDao = pesananDao;
    }

    @Override
    public Pembayaran catat(Pembayaran p) {
        idTerakhir++;
        Pembayaran baru = new Pembayaran(idTerakhir, p.pesanan(), p.jumlahBayar(), p.tanggalBayar());
        daftar.add(baru);
        pesananDao.ubahStatus(p.pesanan().id(), StatusPesanan.DIAMBIL);
        return baru;
    }

    /** Seluruh pembayaran, dipakai test untuk memeriksa isi penyimpanan. */
    public List<Pembayaran> semua() {
        return List.copyOf(daftar);
    }
}
