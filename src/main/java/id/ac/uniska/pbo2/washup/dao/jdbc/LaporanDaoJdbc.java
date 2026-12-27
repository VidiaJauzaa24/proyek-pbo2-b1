package id.ac.uniska.pbo2.washup.dao.jdbc;

import id.ac.uniska.pbo2.washup.config.Database;
import id.ac.uniska.pbo2.washup.dao.DataAksesException;
import id.ac.uniska.pbo2.washup.dao.LaporanDao;
import id.ac.uniska.pbo2.washup.model.BarisLaporan;
import id.ac.uniska.pbo2.washup.model.FilterStatus;
import id.ac.uniska.pbo2.washup.model.RekapLayanan;
import id.ac.uniska.pbo2.washup.model.StatusPesanan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Implementasi LaporanDao dengan MySQL. Seluruh kueri laporan berada di kelas ini. */
public class LaporanDaoJdbc implements LaporanDao {
        private static final String SELECT = """
            SELECT ps.id, ps.nomor, p.nama AS nama_pelanggan, p.no_hp AS no_hp_pelanggan,
                   l.nama AS nama_layanan, ps.berat_kg, ps.total_biaya,
                   ps.tanggal_masuk, ps.estimasi_selesai, ps.status
            FROM pesanan ps
            JOIN pelanggan p ON p.id = ps.id_pelanggan
            JOIN layanan l ON l.id = ps.id_layanan
            """;


    @Override
    public List<BarisLaporan> pesananAktif() {
        String sql = SELECT + " WHERE ps.status <> 'DIAMBIL' ORDER BY ps.tanggal_masuk, ps.id";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return bacaBaris(rs);
        } catch (SQLException e) {
            throw new DataAksesException("Data pesanan berjalan gagal dibaca.", e);
        }
    }

    @Override
    public List<BarisLaporan> pesanan(LocalDate dari, LocalDate sampai, FilterStatus status) {
        StatusPesanan dipilih = status.status();
        String sql = SELECT + " WHERE ps.tanggal_masuk BETWEEN ? AND ?"
                + (dipilih == null ? "" : " AND ps.status = ?")
                + " ORDER BY ps.tanggal_masuk, ps.id";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, dari);
            ps.setObject(2, sampai);
            if (dipilih != null) {
                ps.setString(3, dipilih.name());
            }
            try (ResultSet rs = ps.executeQuery()) {
                return bacaBaris(rs);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Laporan pesanan gagal dibaca.", e);
        }
    }

    @Override
    public List<RekapLayanan> rekapPendapatan(LocalDate dari, LocalDate sampai) {
        String sql = """
                SELECT l.nama AS nama_layanan, COUNT(ps.id) AS jumlah_pesanan,
                       SUM(ps.berat_kg) AS total_berat, SUM(ps.total_biaya) AS total_pendapatan
                FROM pesanan ps
                JOIN layanan l ON l.id = ps.id_layanan
                JOIN pembayaran pb ON pb.id_pesanan = ps.id
                WHERE pb.tanggal_bayar BETWEEN ? AND ?
                GROUP BY l.id, l.nama
                ORDER BY total_pendapatan DESC, l.nama
                """;
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, dari);
            ps.setObject(2, sampai);
            try (ResultSet rs = ps.executeQuery()) {
                List<RekapLayanan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new RekapLayanan(rs.getString("nama_layanan"),
                            rs.getInt("jumlah_pesanan"),
                            rs.getBigDecimal("total_berat").doubleValue(),
                            rs.getLong("total_pendapatan")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Laporan pendapatan gagal dibaca.", e);
        }
    }

    private static List<BarisLaporan> bacaBaris(ResultSet rs) throws SQLException {
        List<BarisLaporan> hasil = new ArrayList<>();
        while (rs.next()) {
            hasil.add(new BarisLaporan(rs.getInt("id"), rs.getString("nomor"),
                    rs.getString("nama_pelanggan"), rs.getString("no_hp_pelanggan"),
                    rs.getString("nama_layanan"),
                    rs.getBigDecimal("berat_kg").doubleValue(), rs.getLong("total_biaya"),
                    rs.getObject("tanggal_masuk", LocalDate.class),
                    rs.getObject("estimasi_selesai", LocalDate.class),
                    StatusPesanan.valueOf(rs.getString("status"))));
        }
        return hasil;
    }
}
