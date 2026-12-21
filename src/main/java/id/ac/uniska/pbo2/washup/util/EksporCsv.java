package id.ac.uniska.pbo2.washup.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.table.TableModel;

/** Menulis isi model tabel ke file CSV (pemisah titik koma, UTF-8 dengan BOM). */
public final class EksporCsv {

    private static final String BOM = "\uFEFF";
    private static final char PEMISAH = ';';

    private EksporCsv() {
        // kelas utilitas
    }

    public static void tulis(TableModel model, Path file) throws IOException {
        Files.writeString(file, ke(model), StandardCharsets.UTF_8);
    }

    /** Mengubah isi model tabel menjadi teks CSV, baris pertama berisi nama kolom. */
    public static String ke(TableModel model) {
        StringBuilder teks = new StringBuilder(BOM);
        for (int k = 0; k < model.getColumnCount(); k++) {
            if (k > 0) {
                teks.append(PEMISAH);
            }
            teks.append(kutip(model.getColumnName(k)));
        }
        teks.append("\r\n");
        for (int b = 0; b < model.getRowCount(); b++) {
            for (int k = 0; k < model.getColumnCount(); k++) {
                if (k > 0) {
                    teks.append(PEMISAH);
                }
                Object nilai = model.getValueAt(b, k);
                teks.append(kutip(nilai == null ? "" : String.valueOf(nilai)));
            }
            teks.append("\r\n");
        }
        return teks.toString();
    }

    /** Nilai yang memuat pemisah, tanda kutip, atau baris baru dibungkus tanda kutip. */
    private static String kutip(String nilai) {
        boolean perluKutip = nilai.indexOf(PEMISAH) >= 0 || nilai.indexOf('"') >= 0
                || nilai.indexOf('\n') >= 0;
        return perluKutip ? "\"" + nilai.replace("\"", "\"\"") + "\"" : nilai;
    }
}
