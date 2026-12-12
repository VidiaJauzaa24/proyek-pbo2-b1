package id.ac.uniska.pbo2.washup;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.washup.controller.LayananController;
import id.ac.uniska.pbo2.washup.controller.PelangganController;
import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.dao.jdbc.LayananDaoJdbc;
import id.ac.uniska.pbo2.washup.dao.jdbc.PelangganDaoJdbc;
import id.ac.uniska.pbo2.washup.view.JendelaUtama;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiWashUp {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            PelangganDao pelangganDao = new PelangganDaoJdbc();
            LayananDao layananDao = new LayananDaoJdbc();
            JendelaUtama jendela = new JendelaUtama("WashUp: Data Master (MySQL)");
            new PelangganController(pelangganDao, jendela.getPelangganPanel());
            new LayananController(layananDao, jendela.getLayananPanel());
            jendela.setVisible(true);
        });
    }
}

