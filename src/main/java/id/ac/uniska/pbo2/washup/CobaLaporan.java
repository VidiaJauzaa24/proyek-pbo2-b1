package id.ac.uniska.pbo2.washup;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.washup.controller.LaporanController;
import id.ac.uniska.pbo2.washup.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.washup.view.PanelLaporan;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** File uji sementara. HAPUS sebelum commit. */
public class CobaLaporan {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            JFrame jendela = new JFrame("Coba Panel Laporan");
            PanelLaporan panel = new PanelLaporan();
            new LaporanController(new LaporanDaoJdbc(), panel).segarkan();
            jendela.add(panel);
            jendela.setSize(1000, 560);
            jendela.setLocationRelativeTo(null);
            jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            jendela.setVisible(true);
        });
    }
}