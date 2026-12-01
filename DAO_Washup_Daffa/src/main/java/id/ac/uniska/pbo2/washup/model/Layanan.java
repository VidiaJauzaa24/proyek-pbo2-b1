package id.ac.uniska.pbo2.washup.model;

/** Data satu jenis layanan laundry. */
public record Layanan(int id, String nama, long hargaPerKg, int lamaHari) {

    public Layanan denganId(int idBaru) {
        return new Layanan(idBaru, nama, hargaPerKg, lamaHari);
    }
}
