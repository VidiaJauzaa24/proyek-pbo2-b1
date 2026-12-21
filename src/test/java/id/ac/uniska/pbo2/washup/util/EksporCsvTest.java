package id.ac.uniska.pbo2.washup.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class EksporCsvTest {

    private static DefaultTableModel contoh() {
        return new DefaultTableModel(
                new Object[][]{{"WU-1", "Siti Rahma", 28000L}, {"WU-2", "Budi; Santoso", 30000L}},
                new Object[]{"Nomor", "Pelanggan", "Total"});
    }

    @Test
    void barisPertamaBerisiNamaKolom() {
        String[] baris = EksporCsv.ke(contoh()).substring(1).split("\r\n");

        assertEquals("Nomor;Pelanggan;Total", baris[0]);
        assertEquals("WU-1;Siti Rahma;28000", baris[1]);
    }

    @Test
    void nilaiYangMemuatPemisahDibungkusTandaKutip() {
        String[] baris = EksporCsv.ke(contoh()).substring(1).split("\r\n");

        assertEquals("WU-2;\"Budi; Santoso\";30000", baris[2]);
    }

    @Test
    void fileDiawaliBomUtf8() {
        assertTrue(EksporCsv.ke(contoh()).startsWith("\uFEFF"));
    }

    @Test
    void tulisMenghasilkanFile(@TempDir Path folder) throws IOException {
        Path file = folder.resolve("laporan.csv");

        EksporCsv.tulis(contoh(), file);

        assertTrue(Files.size(file) > 0);
    }
}
