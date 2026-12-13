package repository;

import config.KoneksiDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Penjualan;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PenjualanRepository implements CrudRepository<Penjualan> {

    @Override
    public ObservableList<Penjualan> ambilSemua() throws SQLException {
        ObservableList<Penjualan> hasil = FXCollections.observableArrayList();
        String query = """
            SELECT p.penjualan_id, p.jumlah, p.total_harga, p.tanggal,
                   p.pelanggan_id, p.buku_id,
                   pl.nama AS nama_pelanggan,
                   b.judul AS judul_buku
            FROM penjualan p
            INNER JOIN pelanggan pl ON p.pelanggan_id = pl.pelanggan_id
            INNER JOIN buku b ON p.buku_id = b.buku_id
            ORDER BY p.penjualan_id
            """;

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Penjualan(
                    rs.getInt("penjualan_id"),
                    rs.getInt("jumlah"),
                    rs.getDouble("total_harga"),
                    rs.getDate("tanggal").toLocalDate(),
                    rs.getInt("pelanggan_id"),
                    rs.getInt("buku_id"),
                    rs.getString("nama_pelanggan"),
                    rs.getString("judul_buku")
                ));
            }
        }
        return hasil;
    }

    @Override
    public void simpan(Penjualan data) throws SQLException {
        String query = """
            INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, data.getJumlah());
            ps.setDouble(2, data.getTotalHarga());
            ps.setDate(3, Date.valueOf(data.getTanggal()));
            ps.setInt(4, data.getPelangganId());
            ps.setInt(5, data.getBukuId());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Penjualan data) throws SQLException {
        String query = """
            UPDATE penjualan
            SET jumlah = ?, total_harga = ?, tanggal = ?, pelanggan_id = ?, buku_id = ?
            WHERE penjualan_id = ?
            """;

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, data.getJumlah());
            ps.setDouble(2, data.getTotalHarga());
            ps.setDate(3, Date.valueOf(data.getTanggal()));
            ps.setInt(4, data.getPelangganId());
            ps.setInt(5, data.getBukuId());
            ps.setInt(6, data.getPenjualanId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int id) throws SQLException {
        String query = "DELETE FROM penjualan WHERE penjualan_id = ?";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}