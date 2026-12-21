/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.util.Format;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar BarisLaporan di JTable (dipakai halaman pesanan dan laporan daftar). */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Nomor", "Pelanggan", "Layanan", "Berat (kg)",
        "Total (Rp)", "Tgl Masuk", "Estimasi", "Status"};
    private List<BarisLaporan> data = List.of();

    public void setData(List<BarisLaporan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return kolom == 4 ? Long.class : String.class;
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporan b = data.get(baris);
        return switch (kolom) {
            case 0 -> b.nomor();
            case 1 -> b.namaPelanggan();
            case 2 -> b.namaLayanan();
            case 3 -> Format.berat(b.beratKg());
            case 4 -> b.totalBiaya();
            case 5 -> Format.tanggal(b.tanggalMasuk());
            case 6 -> Format.tanggal(b.estimasiSelesai());
            default -> Format.namaStatus(b.status());
        };
    }
}
