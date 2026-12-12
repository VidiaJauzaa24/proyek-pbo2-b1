package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.Layanan;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Layanan di JTable. Seluruh data diganti setiap kali dimuat ulang. */
public class LayananTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Nama Layanan", "Harga per Kg (Rp)", "Lama (hari)"};

    private List<Layanan> data = List.of();

    public void setData(List<Layanan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Layanan get(int baris) {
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
        return switch (kolom) {
            case 1 -> Long.class;
            case 2 -> Integer.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Layanan l = data.get(baris);
        return switch (kolom) {
            case 0 -> l.nama();
            case 1 -> l.hargaPerKg();
            default -> l.lamaHari();
        };
    }
}
