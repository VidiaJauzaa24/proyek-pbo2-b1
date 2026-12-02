package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.Pelanggan;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Pelanggan di JTable. Seluruh data diganti setiap kali dimuat ulang. */
public class PelangganTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Nama", "No. HP", "Alamat"};
    private List<Pelanggan> data = List.of();

    public void setData(List<Pelanggan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Pelanggan get(int baris) {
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
    public Object getValueAt(int baris, int kolom) {
        Pelanggan p = data.get(baris);
        return switch (kolom) {
            case 0 -> p.nama();
            case 1 -> p.noHp();
            default -> p.alamat();
        };
    }
}
