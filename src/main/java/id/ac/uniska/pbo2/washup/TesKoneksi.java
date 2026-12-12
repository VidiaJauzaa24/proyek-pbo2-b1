/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup;
import id.ac.uniska.pbo2.washup.config.Database;
import java.sql.Connection;
/**
 *
 * @author User
 */
public class TesKoneksi {
    public static void main(String[] args) {
        try (Connection koneksi = Database.buka()) {
            System.out.println("KONEKSI DATABASE BERHASIL!");
            System.out.println("Database: " 
                    + koneksi.getCatalog());
        } catch (Exception e) {
            System.out.println("KONEKSI GAGAL!");
            e.printStackTrace();
        }
    }
}

