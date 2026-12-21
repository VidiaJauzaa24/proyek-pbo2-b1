/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.RekapLayanan;
import id.ac.uniska.pbo2.washup.util.Format;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan laporan ringkasan pendapatan per layanan di JTable. */
public class RekapLayananTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Layanan", "Jumlah Pesanan", "Total Berat (kg)", "Pendapatan (Rp)"};
    private List<RekapLayanan> data = List.of();

    public void setData(List<RekapLayanan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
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
        return switch (kolom) {
            case 1 -> Integer.class;
            case 3 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        RekapLayanan r = data.get(baris);
        return switch (kolom) {
            case 0 -> r.namaLayanan();
            case 1 -> r.jumlahPesanan();
            case 2 -> Format.berat(r.totalBerat());
            default -> r.totalPendapatan();
        };
    }
}

