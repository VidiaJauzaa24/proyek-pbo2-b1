package id.ac.uniska.pbo2.washup.dao.jdbc;

import id.ac.uniska.pbo2.washup.config.Database;
import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.PelangganDao;
import id.ac.uniska.pbo2.washup.model.Pelanggan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganDaoJdbc implements PelangganDao {

    private static final String SELECT =
            "SELECT id, nama, no_hp, alamat FROM pelanggan";

    @Override
    public List<Pelanggan> semua() {
        String sql = SELECT + " ORDER BY nama";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Pelanggan> hasil = new ArrayList<>();

            while (rs.next()) {
                hasil.add(kePelanggan(rs));
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil pelanggan.", e);
        }
    }

    @Override
    public List<Pelanggan> cari(String kataKunci) {
        String sql = SELECT
                + " WHERE nama LIKE ? OR no_hp LIKE ? OR alamat LIKE ?"
                + " ORDER BY nama";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + kataKunci + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);

            try (ResultSet rs = ps.executeQuery()) {
                List<Pelanggan> hasil = new ArrayList<>();

                while (rs.next()) {
                    hasil.add(kePelanggan(rs));
                }

                return hasil;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari pelanggan.", e);
        }
    }

    @Override
    public Pelanggan cariId(int id) {
        String sql = SELECT + " WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? kePelanggan(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari pelanggan berdasarkan ID.", e);
        }
    }

    @Override
    public Pelanggan cariNoHp(String noHp) {
        String sql = SELECT + " WHERE no_hp = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, noHp);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? kePelanggan(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari pelanggan berdasarkan nomor HP.", e);
        }
    }

    @Override
    public Pelanggan tambah(Pelanggan pelanggan) {
        String sql = "INSERT INTO pelanggan (nama, no_hp, alamat) VALUES (?, ?, ?)";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            isiParameter(ps, pelanggan);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return pelanggan.denganId(keys.getInt(1));
                }
            }

            throw new SQLException("ID pelanggan baru tidak ditemukan.");

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Nomor HP pelanggan sudah digunakan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan pelanggan.", e);
        }
    }

    @Override
    public void ubah(Pelanggan pelanggan) {
        String sql = "UPDATE pelanggan SET nama = ?, no_hp = ?, alamat = ? WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            isiParameter(ps, pelanggan);
            ps.setInt(4, pelanggan.id());
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Nomor HP pelanggan sudah digunakan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah pelanggan.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM pelanggan WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Pelanggan tidak dapat dihapus karena sudah memiliki pesanan.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus pelanggan.", e);
        }
    }

    private void isiParameter(PreparedStatement ps, Pelanggan pelanggan)
            throws SQLException {
        ps.setString(1, pelanggan.nama());
        ps.setString(2, pelanggan.noHp());
        ps.setString(3, pelanggan.alamat());
    }

    private Pelanggan kePelanggan(ResultSet rs) throws SQLException {
        return new Pelanggan(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("no_hp"),
                rs.getString("alamat")
        );
    }
}
