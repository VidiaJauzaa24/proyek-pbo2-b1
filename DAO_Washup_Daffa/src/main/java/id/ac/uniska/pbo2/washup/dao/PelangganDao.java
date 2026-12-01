package id.ac.uniska.pbo2.washup.dao;

import id.ac.uniska.pbo2.washup.model.Pelanggan;
import java.util.List;

/** Kontrak akses data pelanggan. Controller hanya mengenal interface ini. */
public interface PelangganDao {

    List<Pelanggan> semua();

    /** Pelanggan yang nama, nomor HP, atau alamatnya mengandung kata kunci. */
    List<Pelanggan> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Pelanggan cariId(int id);

    /** Mengembalikan null jika tidak ditemukan. */
    Pelanggan cariNoHp(String noHp);

    /** Menyimpan pelanggan baru dan mengembalikan pelanggan dengan id yang sudah terisi. */
    Pelanggan tambah(Pelanggan pelanggan);

    void ubah(Pelanggan pelanggan);

    void hapus(int id);
}
