package id.ac.uniska.pbo2.washup.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;

class FormatTest {

    @Test
    void rupiahMemakaiTitikSebagaiPemisahRibuan() {
        assertEquals("Rp28.000", Format.rupiah(28000));
        assertEquals("Rp0", Format.rupiah(0));
    }

    @Test
    void beratMemakaiKomaDanDuaAngkaDesimal() {
        assertEquals("3,50", Format.berat(3.5));
    }

    @Test
    void tanggalBerformatHariBulanTahun() {
        assertEquals("15/12/2026", Format.tanggal(LocalDate.of(2026, 12, 15)));
        assertEquals(LocalDate.of(2026, 12, 15), Format.parseTanggal("15/12/2026"));
    }

    @Test
    void tanggalYangTidakAdaDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("31/02/2026"));
    }

    @Test
    void namaStatusDiawaliHurufKapital() {
        assertEquals("Diterima", Format.namaStatus(StatusPesanan.DITERIMA));
    }
}
