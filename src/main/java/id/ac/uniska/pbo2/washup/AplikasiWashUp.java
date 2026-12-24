package id.ac.uniska.pbo2.washup;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.washup.controller.LaporanController;
import id.ac.uniska.pbo2.washup.controller.LayananController;
import id.ac.uniska.pbo2.washup.controller.PelangganController;
import id.ac.uniska.pbo2.washup.controller.PesananController;
import id.ac.uniska.pbo2.washup.dao.LaporanDao;
import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.dao.PembayaranDao;
import id.ac.uniska.pbo2.washup.dao.PesananDao;
import id.ac.uniska.pbo2.washup.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.washup.dao.jdbc.LayananDaoJdbc;
import id.ac.uniska.pbo2.washup.dao.jdbc.PelangganDaoJdbc;
import id.ac.uniska.pbo2.washup.dao.jdbc.PembayaranDaoJdbc;
import id.ac.uniska.pbo2.washup.dao.jdbc.PesananDaoJdbc;
import id.ac.uniska.pbo2.washup.service.PesananService;
import id.ac.uniska.pbo2.washup.view.JendelaUtama;
import id.ac.uniska.pbo2.washup.view.PanelLaporan;
import id.ac.uniska.pbo2.washup.view.PanelPesanan;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit DAO, service, controller, dan tampilan. */
public class AplikasiWashUp {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            PelangganDao pelangganDao = new PelangganDaoJdbc();
            LayananDao layananDao = new LayananDaoJdbc();
            PesananDao pesananDao = new PesananDaoJdbc();
            PembayaranDao pembayaranDao = new PembayaranDaoJdbc();
            LaporanDao laporanDao = new LaporanDaoJdbc();
            PesananService service = new PesananService(pelangganDao, layananDao, pesananDao, pembayaranDao);

            JendelaUtama jendela = new JendelaUtama("WashUp");
            new PelangganController(pelangganDao, jendela.getPelangganPanel());
            new LayananController(layananDao, jendela.getLayananPanel());

            PanelPesanan panelPesanan = new PanelPesanan();
            PesananController pesananController =
                    new PesananController(service, pelangganDao, layananDao, laporanDao, panelPesanan);
            jendela.tambahHalaman("Pesanan", panelPesanan, pesananController::segarkan);

            PanelLaporan panelLaporan = new PanelLaporan();
            LaporanController laporanController = new LaporanController(laporanDao, panelLaporan);
            jendela.tambahHalaman("Laporan", panelLaporan, laporanController::segarkan);

            jendela.setVisible(true);
        });
    }
}
