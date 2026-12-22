package id.ac.uniska.pbo2.washup.service;

import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.dao.PembayaranDao;
import id.ac.uniska.pbo2.washup.dao.PesananDao;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.model.Pembayaran;
import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import id.ac.uniska.pbo2.washup.util.Format;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Aturan bisnis pesanan laundry: mencatat pesanan, memperbarui status, serta
 * pengambilan dengan pembayaran. Kelas ini tidak mengenal Swing maupun JDBC.
 */
public class PesananService {

    public static final double BERAT_MINIMAL = 1.0;
    public static final double BERAT_MAKSIMAL = 9999.99;

    private static final Logger LOG = Logger.getLogger(PesananService.class.getName());

    private final PelangganDao pelangganDao;
    private final LayananDao layananDao;
    private final PesananDao pesananDao;
    private final PembayaranDao pembayaranDao;

    public PesananService(PelangganDao pelangganDao, LayananDao layananDao,
            PesananDao pesananDao, PembayaranDao pembayaranDao) {
        this.pelangganDao = pelangganDao;
        this.layananDao = layananDao;
        this.pesananDao = pesananDao;
        this.pembayaranDao = pembayaranDao;
    }

    /** Mencatat pesanan baru dengan status Diterima. */
    public Pesanan buatPesanan(int pelangganId, int layananId, double beratKg, LocalDate tanggalMasuk)
            throws AturanPesananException {
        Pelanggan pelanggan = pelangganDao.cariId(pelangganId);
        if (pelanggan == null) {
            throw new AturanPesananException("Pelanggan tidak ditemukan.");
        }
        Layanan layanan = layananDao.cariId(layananId);
        if (layanan == null) {
            throw new AturanPesananException("Layanan tidak ditemukan.");
        }
        double berat = Math.round(beratKg * 100.0) / 100.0;
        if (berat < BERAT_MINIMAL) {
            throw new AturanPesananException("Berat cucian minimal 1 kg.");
        }
        if (berat > BERAT_MAKSIMAL) {
            throw new AturanPesananException("Berat cucian maksimal 9.999,99 kg.");
        }

        long total = hitungTotal(berat, layanan.hargaPerKg());
        LocalDate estimasi = tanggalMasuk.plusDays(layanan.lamaHari());
        String nomor = buatNomor(tanggalMasuk, pesananDao.jumlahPadaTanggal(tanggalMasuk) + 1);

        Pesanan baru = pesananDao.tambah(new Pesanan(0, nomor, pelanggan, layanan, berat, total,
                tanggalMasuk, estimasi, StatusPesanan.DITERIMA));
        LOG.log(Level.INFO, "Pesanan {0} dicatat untuk {1}", new Object[]{baru.nomor(), pelanggan.nama()});
        return baru;
    }

    /** Total biaya = berat x harga per kg, dibulatkan ke rupiah terdekat. */
    public static long hitungTotal(double beratKg, long hargaPerKg) {
        return Math.round(beratKg * hargaPerKg);
    }

    /** Nomor pesanan berformat WU-yyyyMMdd-NNN, misalnya WU-20261215-001. */
    public static String buatNomor(LocalDate tanggal, int urutan) {
        return "WU-" + tanggal.format(DateTimeFormatter.BASIC_ISO_DATE) + "-" + String.format("%03d", urutan);
    }

    /** Status berikutnya (Diterima, Diproses, Selesai, Diambil); null jika sudah Diambil. */
    public static StatusPesanan berikutnya(StatusPesanan status) {
        StatusPesanan[] semua = StatusPesanan.values();
        int indeks = status.ordinal() + 1;
        return indeks < semua.length ? semua[indeks] : null;
    }

    /** Memperbarui status pesanan. Statusnya harus tepat satu langkah ke depan. */
    public Pesanan perbaruiStatus(int pesananId, StatusPesanan statusBaru) throws AturanPesananException {
        Pesanan pesanan = cariPesanan(pesananId);
        if (pesanan.status() == StatusPesanan.DIAMBIL) {
            throw new AturanPesananException("Pesanan " + pesanan.nomor()
                    + " sudah diambil, statusnya tidak dapat diubah.");
        }
        if (statusBaru == StatusPesanan.DIAMBIL) {
            throw new AturanPesananException("Status Diambil dicatat lewat pengambilan dan pembayaran.");
        }
        StatusPesanan seharusnya = berikutnya(pesanan.status());
        if (statusBaru != seharusnya) {
            throw new AturanPesananException("Status harus berurutan. Pesanan " + pesanan.nomor()
                    + " berstatus " + Format.namaStatus(pesanan.status())
                    + ", status berikutnya " + Format.namaStatus(seharusnya) + ".");
        }
        pesananDao.ubahStatus(pesanan.id(), statusBaru);
        LOG.log(Level.INFO, "Status {0} menjadi {1}", new Object[]{pesanan.nomor(), statusBaru});
        return new Pesanan(pesanan.id(), pesanan.nomor(), pesanan.pelanggan(), pesanan.layanan(),
                pesanan.beratKg(), pesanan.totalBiaya(), pesanan.tanggalMasuk(),
                pesanan.estimasiSelesai(), statusBaru);
    }

    /**
     * Mencatat pengambilan dan pembayaran tunai. Pembayaran disimpan dan status menjadi
     * Diambil dalam satu transaksi. Mengembalikan kembalian.
     */
    public long bayarDanAmbil(int pesananId, long jumlahBayar, LocalDate tanggalBayar)
            throws AturanPesananException {
        Pesanan pesanan = cariPesanan(pesananId);
        if (pesanan.status() == StatusPesanan.DIAMBIL) {
            throw new AturanPesananException("Pesanan " + pesanan.nomor() + " sudah diambil dan dibayar.");
        }
        if (pesanan.status() != StatusPesanan.SELESAI) {
            throw new AturanPesananException("Pesanan " + pesanan.nomor() + " belum selesai (status "
                    + Format.namaStatus(pesanan.status())
                    + "). Cucian baru dapat diambil setelah berstatus Selesai.");
        }
        if (tanggalBayar.isBefore(pesanan.tanggalMasuk())) {
            throw new AturanPesananException("Tanggal pengambilan tidak boleh sebelum tanggal masuk ("
                    + Format.tanggal(pesanan.tanggalMasuk()) + ").");
        }
        if (jumlahBayar < pesanan.totalBiaya()) {
            throw new AturanPesananException("Jumlah bayar kurang. Total biaya "
                    + Format.rupiah(pesanan.totalBiaya()) + ", kurang "
                    + Format.rupiah(pesanan.totalBiaya() - jumlahBayar) + ".");
        }

        pembayaranDao.catat(new Pembayaran(0, pesanan, jumlahBayar, tanggalBayar));
        LOG.log(Level.INFO, "Pesanan {0} diambil dan dibayar", pesanan.nomor());
        return jumlahBayar - pesanan.totalBiaya();
    }

    private Pesanan cariPesanan(int pesananId) throws AturanPesananException {
        Pesanan pesanan = pesananDao.cariId(pesananId);
        if (pesanan == null) {
            throw new AturanPesananException("Pesanan tidak ditemukan.");
        }
        return pesanan;
    }
}
