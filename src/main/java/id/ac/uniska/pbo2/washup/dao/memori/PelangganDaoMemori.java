package id.ac.uniska.pbo2.washup.dao.memori;

import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Implementasi PelangganDao yang menyimpan data di memori. Data hilang saat aplikasi ditutup. */
public class PelangganDaoMemori implements PelangganDao {

    private final List<Pelanggan> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    /** DAO berisi beberapa pelanggan contoh. */
    public static PelangganDaoMemori denganContoh() {
        PelangganDaoMemori dao = new PelangganDaoMemori();
        dao.tambah(new Pelanggan(0, "Siti Rahma", "081250010001", "Jl. A. Yani Km 5, Banjarmasin"));
        dao.tambah(new Pelanggan(0, "Budi Santoso", "081250010002", "Jl. Sutoyo S No. 12, Banjarmasin"));
        dao.tambah(new Pelanggan(0, "Rina Marlina", "081250010003", "Jl. Pramuka No. 7, Banjarmasin"));
        dao.tambah(new Pelanggan(0, "Ahmad Fauzi", "081250010004",
                "Jl. Lambung Mangkurat No. 3, Banjarmasin"));
        return dao;
    }

    @Override
    public List<Pelanggan> semua() {
        return daftar.stream().sorted(Comparator.comparing(Pelanggan::nama)).toList();
    }

    @Override
    public List<Pelanggan> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        return daftar.stream()
                .filter(p -> p.nama().toLowerCase().contains(kata)
                        || p.noHp().toLowerCase().contains(kata)
                        || p.alamat().toLowerCase().contains(kata))
                .sorted(Comparator.comparing(Pelanggan::nama))
                .toList();
    }

    @Override
    public Pelanggan cariId(int id) {
        for (Pelanggan p : daftar) {
            if (p.id() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public Pelanggan cariNoHp(String noHp) {
        for (Pelanggan p : daftar) {
            if (p.noHp().equals(noHp)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public Pelanggan tambah(Pelanggan pelanggan) {
        idTerakhir++;
        Pelanggan baru = pelanggan.denganId(idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Pelanggan pelanggan) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == pelanggan.id()) {
                daftar.set(i, pelanggan);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(p -> p.id() == id);
    }
}
