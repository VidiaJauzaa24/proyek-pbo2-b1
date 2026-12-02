/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.washup.controller.PelangganController;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.dao.memori.PelangganDaoMemori;
import id.ac.uniska.pbo2.washup.view.JendelaPelanggan;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiWashUp {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            PelangganDao dao = PelangganDaoMemori.denganContoh();
            JendelaPelanggan jendela = new JendelaPelanggan("WashUp: Data Pelanggan");
            new PelangganController(dao, jendela.getPelangganPanel());
            jendela.setVisible(true);
        });
    }
}

