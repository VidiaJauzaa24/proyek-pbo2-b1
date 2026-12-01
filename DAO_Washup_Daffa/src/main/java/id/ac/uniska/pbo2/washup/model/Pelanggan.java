package id.ac.uniska.pbo2.washup.model;

/** Data satu pelanggan. Nilai id 0 berarti belum pernah disimpan. */
public record Pelanggan(int id, String nama, String noHp, String alamat) {

    /** Salinan pelanggan dengan id baru, dipakai setelah disimpan. */
    public Pelanggan denganId(int idBaru) {
        return new Pelanggan(idBaru, nama, noHp, alamat);
    }
}
