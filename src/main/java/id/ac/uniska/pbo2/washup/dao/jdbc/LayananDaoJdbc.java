
package id.ac.uniska.pbo2.washup.dao.jdbc;

import id.ac.uniska.pbo2.washup.config.Database;
import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.LayananDao;
import id.ac.uniska.pbo2.washup.model.Layanan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LayananDaoJdbc implements LayananDao {

    private static final String SELECT =
            "SELECT id, nama, harga_per_kg, lama_hari FROM layanan";

    @Override
    public List<Layanan> semua() {
        String sql = SELECT + " ORDER BY nama";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Layanan> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(keLayanan(rs));
            }
            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil layanan.", e);
        }
    }

    @Override
    public List<Layanan> cari(String kataKunci) {
        String sql = SELECT + " WHERE nama LIKE ? ORDER BY nama";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kataKunci + "%");

            try (ResultSet rs = ps.executeQuery()) {
                List<Layanan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keLayanan(rs));
                }
                return hasil;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari layanan.", e);
        }
    }

    @Override
    public Layanan cariId(int id) {
        String sql = SELECT + " WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? keLayanan(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari layanan berdasarkan ID.", e);
        }
    }

    @Override
    public Layanan cariNama(String nama) {
        String sql = SELECT + " WHERE nama = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? keLayanan(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari layanan berdasarkan nama.", e);
        }
    }

    @Override
    public Layanan tambah(Layanan layanan) {
        String sql = "INSERT INTO layanan (nama, harga_per_kg, lama_hari) VALUES (?, ?, ?)";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            isiParameter(ps, layanan);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return layanan.denganId(keys.getInt(1));
                }
            }
            throw new SQLException("ID layanan baru tidak ditemukan.");

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Nama layanan sudah digunakan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan layanan.", e);
        }
    }

    @Override
    public void ubah(Layanan layanan) {
        String sql = "UPDATE layanan SET nama = ?, harga_per_kg = ?, lama_hari = ? WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(ps, layanan);
            ps.setInt(4, layanan.id());
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Nama layanan sudah digunakan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah layanan.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM layanan WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Layanan tidak dapat dihapus karena sudah dipakai pesanan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus layanan.", e);
        }
    }

    private void isiParameter(PreparedStatement ps, Layanan layanan)
            throws SQLException {
        ps.setString(1, layanan.nama());
        ps.setLong(2, layanan.hargaPerKg());
        ps.setInt(3, layanan.lamaHari());
    }

    private Layanan keLayanan(ResultSet rs) throws SQLException {
        return new Layanan(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getLong("harga_per_kg"),
                rs.getInt("lama_hari")
        );
    }
}
