/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.view;

import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.util.Format;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/** Menampilkan object Pelanggan dan Layanan sebagai teks yang mudah dibaca di combo box. */
public class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> daftar, Object nilai, int indeks,
            boolean terpilih, boolean fokus) {
        super.getListCellRendererComponent(daftar, nilai, indeks, terpilih, fokus);
        if (nilai instanceof Pelanggan p) {
            setText(p.nama() + " (" + p.noHp() + ")");
        } else if (nilai instanceof Layanan l) {
            setText(l.nama() + " - " + Format.rupiah(l.hargaPerKg()) + "/kg, " + l.lamaHari() + " hari");
        }
        return this;
    }
}

