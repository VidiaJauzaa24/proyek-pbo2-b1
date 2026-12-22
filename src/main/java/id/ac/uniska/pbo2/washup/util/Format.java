/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.util;

import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

/** Format tampilan: tanggal dd/MM/yyyy, rupiah Rp28.000, berat 3,50, dan nama status. */
public final class Format {

    private static final DateTimeFormatter TANGGAL = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final Locale INDONESIA = Locale.forLanguageTag("id-ID");

    private Format() {
        // kelas utilitas
    }

    public static String tanggal(LocalDate tanggal) {
        return tanggal.format(TANGGAL);
    }

    /** Membaca teks dd/MM/yyyy. Melempar DateTimeParseException jika formatnya salah. */
    public static LocalDate parseTanggal(String teks) {
        return LocalDate.parse(teks.trim(), TANGGAL);
    }

    public static String rupiah(long jumlah) {
        return "Rp" + NumberFormat.getIntegerInstance(INDONESIA).format(jumlah);
    }

    /** Berat dengan dua angka di belakang koma, misalnya 3,50. */
    public static String berat(double kg) {
        NumberFormat desimal = NumberFormat.getNumberInstance(INDONESIA);
        desimal.setMinimumFractionDigits(2);
        desimal.setMaximumFractionDigits(2);
        return desimal.format(kg);
    }

    /** DITERIMA menjadi Diterima. */
    public static String namaStatus(StatusPesanan status) {
        String nama = status.name();
        return nama.charAt(0) + nama.substring(1).toLowerCase();
    }
}
