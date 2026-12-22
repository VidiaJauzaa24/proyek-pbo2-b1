package id.ac.uniska.pbo2.washup.dao.jdbc;

import id.ac.uniska.pbo2.washup.config.Database;
import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.PesananDao;
import id.ac.uniska.pbo2.washup.model.Layanan;
import id.ac.uniska.pbo2.washup.model.Pelanggan;
import id.ac.uniska.pbo2.washup.model.Pesanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

/** Implementasi PesananDao dengan MySQL. Seluruh SQL tabel pesanan berada di kelas ini. */
public class PesananDaoJdbc implements PesananDao {

    private static final String SELECT = """
            SELECT ps.id, ps.nomor, ps.berat_kg, ps.total_biaya, ps.tanggal_masuk,
                   ps.estimasi_selesai, ps.status,
                   p.id AS p_id, p.nama AS p_nama, p.no_hp AS p_no_hp, p.alamat AS p_alamat,
                   l.id AS l_id, l.nama AS l_nama, l.harga_per_kg AS l_harga, l.lama_hari AS l_lama
            FROM pesanan ps
            JOIN pelanggan p ON p.id = ps.id_pelanggan
            JOIN layanan l ON l.id = ps.id_layanan
            """;

    @Override
    public Pesanan tambah(Pesanan pesanan) {
        String sql = "INSERT INTO pesanan (nomor, id_pelanggan, id_layanan, berat_kg, total_biaya, "
                + "tanggal_masuk, estimasi_selesai, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pesanan.nomor());
            ps.setInt(2, pesanan.pelanggan().id());
            ps.setInt(3, pesanan.layanan().id());
            ps.setBigDecimal(4, BigDecimal.valueOf(pesanan.beratKg()));
            ps.setLong(5, pesanan.totalBiaya());
            ps.setObject(6, pesanan.tanggalMasuk());
            ps.setObject(7, pesanan.estimasiSelesai());
            ps.setString(8, pesanan.status().name());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return new Pesanan(kunci.getInt(1), pesanan.nomor(), pesanan.pelanggan(),
                        pesanan.layanan(), pesanan.beratKg(), pesanan.totalBiaya(),
                        pesanan.tanggalMasuk(), pesanan.estimasiSelesai(), pesanan.status());
            }
        } catch (SQLException e) {
            throw new DataAksesException("Pesanan gagal disimpan.", e);
        }
    }

    @Override
    public Pesanan cariId(int id) {
        String sql = SELECT + " WHERE ps.id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? kePesanan(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data pesanan gagal dibaca.", e);
        }
    }

    @Override
    public void ubahStatus(int id, StatusPesanan status) {
        String sql = "UPDATE pesanan SET status = ? WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Status pesanan gagal diubah.", e);
        }
    }

    @Override
    public int jumlahPadaTanggal(LocalDate tanggal) {
        String sql = "SELECT COUNT(*) FROM pesanan WHERE tanggal_masuk = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, tanggal);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Nomor pesanan gagal dibuat.", e);
        }
    }

    private static Pesanan kePesanan(ResultSet rs) throws SQLException {
        Pelanggan pelanggan = new Pelanggan(rs.getInt("p_id"), rs.getString("p_nama"),
                rs.getString("p_no_hp"), rs.getString("p_alamat"));
        Layanan layanan = new Layanan(rs.getInt("l_id"), rs.getString("l_nama"),
                rs.getLong("l_harga"), rs.getInt("l_lama"));
        return new Pesanan(rs.getInt("id"), rs.getString("nomor"), pelanggan, layanan,
                rs.getBigDecimal("berat_kg").doubleValue(), rs.getLong("total_biaya"),
                rs.getObject("tanggal_masuk", LocalDate.class),
                rs.getObject("estimasi_selesai", LocalDate.class),
                StatusPesanan.valueOf(rs.getString("status")));
    }
}
