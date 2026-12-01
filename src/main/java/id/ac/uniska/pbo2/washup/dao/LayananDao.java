package id.ac.uniska.pbo2.washup.dao;

import id.ac.uniska.pbo2.washup.model.Layanan;
import java.util.List;

/** Kontrak akses data layanan laundry. */
public interface LayananDao {

    List<Layanan> semua();

    /** Layanan yang namanya mengandung kata kunci. */
    List<Layanan> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Layanan cariId(int id);

    /** Mengembalikan null jika tidak ditemukan. */
    Layanan cariNama(String nama);

    /** Menyimpan layanan baru dan mengembalikan layanan dengan id yang sudah terisi. */
    Layanan tambah(Layanan layanan);

    void ubah(Layanan layanan);

    void hapus(int id);
}
