package id.ac.uniska.pbo2.washup.dao.jdbc;

import id.ac.uniska.pbo2.washup.config.Database;
import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.PembayaranDao;
import id.ac.uniska.pbo2.washup.model.Pembayaran;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;

/** Implementasi PembayaranDao dengan MySQL. Pembayaran dan perubahan status disimpan dalam satu transaksi. */
public class PembayaranDaoJdbc implements PembayaranDao {

    @Override
    public Pembayaran catat(Pembayaran pembayaran) {
        String simpan = "INSERT INTO pembayaran (id_pesanan, jumlah_bayar, tanggal_bayar) VALUES (?, ?, ?)";
        String ubahStatus = "UPDATE pesanan SET status = ? WHERE id = ?";

        try (Connection conn = Database.buka()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psSimpan = conn.prepareStatement(simpan, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psStatus = conn.prepareStatement(ubahStatus)) {

                psSimpan.setInt(1, pembayaran.pesanan().id());
                psSimpan.setLong(2, pembayaran.jumlahBayar());
                psSimpan.setObject(3, pembayaran.tanggalBayar());
                psSimpan.executeUpdate();

                int idBaru;
                try (ResultSet kunci = psSimpan.getGeneratedKeys()) {
                    kunci.next();
                    idBaru = kunci.getInt(1);
                }

                psStatus.setString(1, StatusPesanan.DIAMBIL.name());
                psStatus.setInt(2, pembayaran.pesanan().id());
                psStatus.executeUpdate();

                conn.commit();
                return new Pembayaran(idBaru, pembayaran.pesanan(), pembayaran.jumlahBayar(),
                        pembayaran.tanggalBayar());
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Pesanan ini sudah memiliki pembayaran.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Pembayaran gagal disimpan.", e);
        }
    }
}
