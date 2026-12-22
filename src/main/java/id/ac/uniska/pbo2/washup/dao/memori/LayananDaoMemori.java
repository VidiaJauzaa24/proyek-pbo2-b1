package id.ac.uniska.pbo2.washup.dao.memori;

import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.model.Layanan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Implementasi LayananDao yang menyimpan data di memori (dipakai unit test). */
public class LayananDaoMemori implements LayananDao {

    private final List<Layanan> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Layanan> semua() {
        return daftar.stream().sorted(Comparator.comparing(Layanan::nama)).toList();
    }

    @Override
    public List<Layanan> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        return daftar.stream()
                .filter(l -> l.nama().toLowerCase().contains(kata))
                .sorted(Comparator.comparing(Layanan::nama))
                .toList();
    }

    @Override
    public Layanan cariId(int id) {
        for (Layanan l : daftar) {
            if (l.id() == id) {
                return l;
            }
        }
        return null;
    }

    @Override
    public Layanan cariNama(String nama) {
        for (Layanan l : daftar) {
            if (l.nama().equalsIgnoreCase(nama)) {
                return l;
            }
        }
        return null;
    }

    @Override
    public Layanan tambah(Layanan layanan) {
        idTerakhir++;
        Layanan baru = layanan.denganId(idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Layanan layanan) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == layanan.id()) {
                daftar.set(i, layanan);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(l -> l.id() == id);
    }
}
