package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import id.ac.uniska.pbo2.washup.util.Format;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;

/** Halaman transaksi pesanan laundry. Tidak mengakses database secara langsung. */
public class PanelPesanan extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    public PanelPesanan() {
        initComponents();

        pelangganCombo.setModel(new DefaultComboBoxModel<>());
        layananCombo.setModel(new DefaultComboBoxModel<>());
        pelangganCombo.setRenderer(new PenampilPilihan());
        layananCombo.setRenderer(new PenampilPilihan());
        pesananBaruLabel.putClientProperty("FlatLaf.styleClass", "h3");
        daftarLabel.putClientProperty("FlatLaf.styleClass", "h3");
        tanggalField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        beratField.putClientProperty("JTextField.placeholderText", "Contoh: 3,5");
        jumlahBayarField.putClientProperty("JTextField.placeholderText", "Contoh: 50000");

        pesananTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        pesananTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cariField.putClientProperty("JTextField.placeholderText", "Nomor pesanan, nama, atau nomor HP");
        TableRowSorter<BarisLaporanTableModel> penyaring = new TableRowSorter<>(model);
        pesananTable.setRowSorter(penyaring);
        cariField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                terapkanPenyaring(penyaring);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                terapkanPenyaring(penyaring);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                terapkanPenyaring(penyaring);
            }
        });
        pesananTable.getColumnModel().getColumn(0).setPreferredWidth(130);
        pesananTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        pesananTable.getColumnModel().getColumn(2).setPreferredWidth(120);

        // Tombol Majukan Status dan Ambil dan Bayar hanya aktif jika ada baris yang dipilih
        pesananTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());

        // Sorotan baris dibuat jelas, termasuk saat tabel tidak sedang fokus
        pesananTable.setSelectionBackground(new java.awt.Color(0x1565C0));
        pesananTable.setSelectionForeground(java.awt.Color.WHITE);
        perbaruiTombol();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        atasPanel = new javax.swing.JPanel();
        pesananBaruLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        pelangganLabel = new javax.swing.JLabel();
        pelangganCombo = new javax.swing.JComboBox<>();
        tanggalLabel = new javax.swing.JLabel();
        tanggalField = new javax.swing.JTextField();
        layananLabel = new javax.swing.JLabel();
        layananCombo = new javax.swing.JComboBox<>();
        beratLabel = new javax.swing.JLabel();
        beratField = new javax.swing.JTextField();
        simpanPanel = new javax.swing.JPanel();
        simpanButton = new javax.swing.JButton();
        tengahPanel = new javax.swing.JPanel();
        tabelScroll = new javax.swing.JScrollPane();
        pesananTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        aksiPanel = new javax.swing.JPanel();
        statusButton = new javax.swing.JButton();
        jumlahBayarLabel = new javax.swing.JLabel();
        jumlahBayarField = new javax.swing.JTextField();
        bayarButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();
        judulPanel = new javax.swing.JPanel();
        judulPanel1 = new javax.swing.JPanel();
        daftarLabel = new javax.swing.JLabel();
        cariPanel = new javax.swing.JPanel();
        cariLabel = new javax.swing.JLabel();
        cariField = new javax.swing.JTextField();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 12));

        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));

        pesananBaruLabel.setText("Pesanan Baru");
        atasPanel.add(pesananBaruLabel, java.awt.BorderLayout.NORTH);

        formPanel.setLayout(new java.awt.GridLayout(0, 4, 12, 8));

        pelangganLabel.setText("Pelanggan");
        formPanel.add(pelangganLabel);
        formPanel.add(pelangganCombo);

        tanggalLabel.setText("Tanggal Masuk");
        formPanel.add(tanggalLabel);

        tanggalField.setColumns(10);
        formPanel.add(tanggalField);

        layananLabel.setText("Layanan");
        formPanel.add(layananLabel);
        formPanel.add(layananCombo);

        beratLabel.setText("Berat (kg)");
        formPanel.add(beratLabel);

        beratField.setColumns(10);
        formPanel.add(beratField);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        simpanPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        simpanButton.setText("Simpan Pesanan");
        simpanPanel.add(simpanButton);

        atasPanel.add(simpanPanel, java.awt.BorderLayout.SOUTH);

        add(atasPanel, java.awt.BorderLayout.NORTH);

        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));

        pesananTable.setModel(model);
        tabelScroll.setViewportView(pesananTable);

        tengahPanel.add(tabelScroll, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        aksiPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        statusButton.setText("Majukan Status");
        aksiPanel.add(statusButton);

        jumlahBayarLabel.setText("Jumlah Bayar (Rp)");
        aksiPanel.add(jumlahBayarLabel);

        jumlahBayarField.setColumns(12);
        aksiPanel.add(jumlahBayarField);

        bayarButton.setText("Ambil dan Bayar");
        aksiPanel.add(bayarButton);

        bawahPanel.add(aksiPanel, java.awt.BorderLayout.NORTH);

        statusLabel.setText(" ");
        bawahPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);

        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);

        judulPanel.setLayout(new java.awt.BorderLayout());

        judulPanel1.setLayout(new java.awt.BorderLayout());

        daftarLabel.setText("Pesanan Berjalan (belum diambil)");
        judulPanel1.add(daftarLabel, java.awt.BorderLayout.WEST);

        judulPanel.add(judulPanel1, java.awt.BorderLayout.NORTH);

        cariPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 8, 8));

        cariLabel.setText("Cari Pesanan");
        cariPanel.add(cariLabel);

        cariField.setColumns(18);
        cariPanel.add(cariField);

        judulPanel.add(cariPanel, java.awt.BorderLayout.EAST);

        tengahPanel.add(judulPanel, java.awt.BorderLayout.NORTH);

        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

	

        // Listener tombol dipasang oleh controller melalui getter berikut
    public JButton getSimpanButton() { return simpanButton; }
    public JButton getStatusButton() { return statusButton; }
    public JButton getBayarButton() { return bayarButton; }

    public Pelanggan getPelangganTerpilih() {
        return (Pelanggan) pelangganCombo.getSelectedItem();
    }

    public Layanan getLayananTerpilih() {
        return (Layanan) layananCombo.getSelectedItem();
    }

    public String getTanggal() { return tanggalField.getText(); }
    public void setTanggal(String tanggal) { tanggalField.setText(tanggal); }
    public String getBerat() { return beratField.getText(); }
    public String getJumlahBayar() { return jumlahBayarField.getText(); }

    /** Mengisi pilihan pelanggan dan layanan. */
    public void tampilkanPilihan(List<Pelanggan> pelanggan, List<Layanan> layanan) {
        pelangganCombo.setModel(new DefaultComboBoxModel<>(pelanggan.toArray(new Pelanggan[0])));
        layananCombo.setModel(new DefaultComboBoxModel<>(layanan.toArray(new Layanan[0])));
    }

    public void tampilkanPesananAktif(List<BarisLaporan> data) {
        model.setData(data);
        statusLabel.setText(data.size() + " pesanan berjalan");
        perbaruiTombol();
    }

    /** Pesanan pada baris yang dipilih, atau null jika belum ada yang dipilih. */
    public BarisLaporan getPesananTerpilih() {
        int baris = pesananTable.getSelectedRow();
        return baris < 0 ? null : model.get(pesananTable.convertRowIndexToModel(baris));
    }

    /** Mengosongkan isian berat dan jumlah bayar setelah transaksi berhasil. */
    public void kosongkanIsian() {
        beratField.setText("");
        jumlahBayarField.setText("");
        beratField.requestFocusInWindow();
    }

    public void tampilkanInfo(String pesan) { statusLabel.setText(pesan); }

    public void tampilkanBerhasil(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Aturan bisnis yang dilanggar atau isian yang salah (bukan kegagalan sistem). */
    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Isian", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    /** Menyaring tabel menurut kata yang diketik; kalau tinggal satu baris, baris itu langsung disorot. */
    private void terapkanPenyaring(TableRowSorter<BarisLaporanTableModel> penyaring) {
        String kata = cariField.getText().trim().toLowerCase();
        if (kata.isEmpty()) {
            penyaring.setRowFilter(null);
            return;
        }
        penyaring.setRowFilter(new RowFilter<BarisLaporanTableModel, Integer>() {
            @Override
            public boolean include(Entry<? extends BarisLaporanTableModel, ? extends Integer> baris) {
                BarisLaporan b = baris.getModel().get(baris.getIdentifier());
                return b.nomor().toLowerCase().contains(kata)
                        || b.namaPelanggan().toLowerCase().contains(kata)
                        || b.noHp().contains(kata);
            }
        });
        if (pesananTable.getRowCount() == 1) {
            pesananTable.setRowSelectionInterval(0, 0);
        }
    }

    /** Mengatur tombol: yang harus diklik berikutnya diberi warna menonjol, dan statusnya diberi petunjuk. */
    private void perbaruiTombol() {
        BarisLaporan pesanan = getPesananTerpilih();
        boolean adaPilihan = pesanan != null;
        boolean siapDiambil = adaPilihan && pesanan.status() == StatusPesanan.SELESAI;

        statusButton.setEnabled(adaPilihan);
        bayarButton.setEnabled(adaPilihan);

        String gayaMenonjol = "background: #1E88E5; foreground: #FFFFFF; font: bold";
        statusButton.putClientProperty("FlatLaf.style", adaPilihan && !siapDiambil ? gayaMenonjol : null);
        bayarButton.putClientProperty("FlatLaf.style", siapDiambil ? gayaMenonjol : null);

        if (!adaPilihan) {
            statusButton.setText("Majukan Status");
            return;
        }
        if (siapDiambil) {
            statusButton.setText("Majukan Status");
            statusLabel.setText("Cucian " + pesanan.nomor()
                    + " sudah selesai. Isi jumlah bayar, lalu klik Ambil dan Bayar.");
        } else {
            StatusPesanan[] semua = StatusPesanan.values();
            StatusPesanan berikut = semua[Math.min(pesanan.status().ordinal() + 1, semua.length - 1)];
            statusButton.setText("Majukan ke " + Format.namaStatus(berikut));
            statusLabel.setText("Langkah berikutnya untuk " + pesanan.nomor()
                    + ": klik Majukan ke " + Format.namaStatus(berikut) + ".");
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aksiPanel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JButton bayarButton;
    private javax.swing.JTextField beratField;
    private javax.swing.JLabel beratLabel;
    private javax.swing.JTextField cariField;
    private javax.swing.JLabel cariLabel;
    private javax.swing.JPanel cariPanel;
    private javax.swing.JLabel daftarLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel judulPanel;
    private javax.swing.JPanel judulPanel1;
    private javax.swing.JTextField jumlahBayarField;
    private javax.swing.JLabel jumlahBayarLabel;
    private javax.swing.JComboBox<id.ac.uniska.pbo2.washup.model.Layanan> layananCombo;
    private javax.swing.JLabel layananLabel;
    private javax.swing.JComboBox<id.ac.uniska.pbo2.washup.model.Pelanggan> pelangganCombo;
    private javax.swing.JLabel pelangganLabel;
    private javax.swing.JLabel pesananBaruLabel;
    private javax.swing.JTable pesananTable;
    private javax.swing.JButton simpanButton;
    private javax.swing.JPanel simpanPanel;
    private javax.swing.JButton statusButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JTextField tanggalField;
    private javax.swing.JLabel tanggalLabel;
    private javax.swing.JPanel tengahPanel;
    // End of variables declaration//GEN-END:variables
}