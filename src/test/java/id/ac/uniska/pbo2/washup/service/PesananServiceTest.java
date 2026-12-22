package id.ac.uniska.pbo2.washup.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import id.ac.uniska.pbo2.washup.dao.memori.LayananDaoMemori;
import id.ac.uniska.pbo2.washup.dao.memori.PelangganDaoMemori;
import id.ac.uniska.pbo2.washup.dao.memori.PembayaranDaoMemori;
import id.ac.uniska.pbo2.washup.dao.memori.PesananDaoMemori;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PesananServiceTest {

    private static final LocalDate MASUK = LocalDate.of(2026, 12, 15);

    private PesananDaoMemori pesananDao;
    private PembayaranDaoMemori pembayaranDao;
    private PesananService service;
    private Pelanggan pelanggan;
    private Layanan layanan;

    @BeforeEach
    void siapkanData() {
        PelangganDaoMemori pelangganDao = new PelangganDaoMemori();
        LayananDaoMemori layananDao = new LayananDaoMemori();
        pesananDao = new PesananDaoMemori();
        pembayaranDao = new PembayaranDaoMemori(pesananDao);
        service = new PesananService(pelangganDao, layananDao, pesananDao, pembayaranDao);

        pelanggan = pelangganDao.tambah(
                new Pelanggan(0, "Siti Rahma", "081250010001", "Jl. A. Yani Km 5, Banjarmasin"));
        layanan = layananDao.tambah(new Layanan(0, "Cuci Setrika", 8000, 3));
    }

    private Pesanan pesananSelesai() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 3.5, MASUK);
        service.perbaruiStatus(p.id(), StatusPesanan.DIPROSES);
        service.perbaruiStatus(p.id(), StatusPesanan.SELESAI);
        return p;
    }

    @Test
    @DisplayName("Total biaya adalah berat dikali harga per kg")
    void totalBiayaBeratDikaliHarga() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 3.5, MASUK);

        assertEquals(28000, p.totalBiaya());
    }

    @Test
    @DisplayName("Estimasi selesai adalah tanggal masuk ditambah lama pengerjaan")
    void estimasiSelesaiTanggalMasukDitambahLamaPengerjaan() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 2, MASUK);

        assertEquals(LocalDate.of(2026, 12, 18), p.estimasiSelesai());
    }

    @Test
    @DisplayName("Pesanan baru berstatus Diterima, tersimpan, dan bernomor otomatis berurutan")
    void pesananBaruBerstatusDiterimaDanBernomorOtomatis() throws AturanPesananException {
        Pesanan pertama = service.buatPesanan(pelanggan.id(), layanan.id(), 2, MASUK);
        Pesanan kedua = service.buatPesanan(pelanggan.id(), layanan.id(), 2, MASUK);

        assertEquals(StatusPesanan.DITERIMA, pertama.status());
        assertNotNull(pesananDao.cariId(pertama.id()));
        assertEquals("WU-20261215-001", pertama.nomor());
        assertEquals("WU-20261215-002", kedua.nomor());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, 0.5, 0.99, -2})
    @DisplayName("Berat kurang dari 1 kg ditolak dan tidak disimpan")
    void beratKurangDariSatuKgDitolak(double berat) {
        assertThrows(AturanPesananException.class,
                () -> service.buatPesanan(pelanggan.id(), layanan.id(), berat, MASUK));
        assertTrue(pesananDao.semua().isEmpty());
    }

    @Test
    @DisplayName("Pelanggan atau layanan yang tidak ada ditolak")
    void pelangganAtauLayananTidakAdaDitolak() {
        assertThrows(AturanPesananException.class,
                () -> service.buatPesanan(999, layanan.id(), 2, MASUK));
        assertThrows(AturanPesananException.class,
                () -> service.buatPesanan(pelanggan.id(), 999, 2, MASUK));
    }

    @Test
    @DisplayName("Status berubah berurutan dan tersimpan")
    void statusBerubahBerurutan() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 2, MASUK);

        service.perbaruiStatus(p.id(), StatusPesanan.DIPROSES);

        assertEquals(StatusPesanan.DIPROSES, pesananDao.cariId(p.id()).status());
    }

    @Test
    @DisplayName("Status yang melompat atau mundur ditolak")
    void statusMelompatAtauMundurDitolak() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 2, MASUK);

        assertThrows(AturanPesananException.class,
                () -> service.perbaruiStatus(p.id(), StatusPesanan.SELESAI));

        service.perbaruiStatus(p.id(), StatusPesanan.DIPROSES);
        assertThrows(AturanPesananException.class,
                () -> service.perbaruiStatus(p.id(), StatusPesanan.DITERIMA));
    }

    @Test
    @DisplayName("Status Diambil tidak dapat diubah lewat perbaruiStatus")
    void statusDiambilHanyaLewatPembayaran() throws AturanPesananException {
        Pesanan p = pesananSelesai();

        assertThrows(AturanPesananException.class,
                () -> service.perbaruiStatus(p.id(), StatusPesanan.DIAMBIL));
    }

    @Test
    @DisplayName("Pengambilan sebelum status Selesai ditolak")
    void pengambilanSebelumSelesaiDitolak() throws AturanPesananException {
        Pesanan p = service.buatPesanan(pelanggan.id(), layanan.id(), 3.5, MASUK);

        assertThrows(AturanPesananException.class,
                () -> service.bayarDanAmbil(p.id(), 50000, MASUK));
        assertEquals(StatusPesanan.DITERIMA, pesananDao.cariId(p.id()).status());
    }

    @Test
    @DisplayName("Jumlah bayar kurang ditolak, pembayaran tidak tersimpan, status tetap Selesai")
    void jumlahBayarKurangDitolak() throws AturanPesananException {
        Pesanan p = pesananSelesai();

        AturanPesananException e = assertThrows(AturanPesananException.class,
                () -> service.bayarDanAmbil(p.id(), 27999, MASUK.plusDays(3)));

        assertTrue(e.getMessage().contains("kurang"));
        assertTrue(pembayaranDao.semua().isEmpty());
        assertEquals(StatusPesanan.SELESAI, pesananDao.cariId(p.id()).status());
    }

    @Test
    @DisplayName("Pembayaran berhasil: kembalian benar, pembayaran tersimpan, status menjadi Diambil")
    void pembayaranBerhasilMengubahStatusDanMenghitungKembalian() throws AturanPesananException {
        Pesanan p = pesananSelesai();

        long kembalian = service.bayarDanAmbil(p.id(), 30000, MASUK.plusDays(3));

        assertEquals(2000, kembalian);
        assertEquals(1, pembayaranDao.semua().size());
        assertEquals(StatusPesanan.DIAMBIL, pesananDao.cariId(p.id()).status());
    }

    @Test
    @DisplayName("Pesanan yang sudah diambil tidak dapat dibayar dua kali")
    void pesananTidakDapatDibayarDuaKali() throws AturanPesananException {
        Pesanan p = pesananSelesai();
        service.bayarDanAmbil(p.id(), 30000, MASUK.plusDays(3));

        assertThrows(AturanPesananException.class,
                () -> service.bayarDanAmbil(p.id(), 30000, MASUK.plusDays(3)));
        assertEquals(1, pembayaranDao.semua().size());
    }
}
