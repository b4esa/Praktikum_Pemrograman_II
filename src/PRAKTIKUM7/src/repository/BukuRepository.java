package repository;

import config.KoneksiDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Buku;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BukuRepository implements CrudRepository<Buku> {

    @Override
    public ObservableList<Buku> ambilSemua() throws SQLException {
        ObservableList<Buku> hasil = FXCollections.observableArrayList();
        String query = "SELECT buku_id, judul, penulis, harga, stok FROM buku ORDER BY buku_id";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Buku(
                    rs.getInt("buku_id"),
                    rs.getString("judul"),
                    rs.getString("penulis"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                ));
            }
        }
        return hasil;
    }

    @Override
    public void simpan(Buku data) throws SQLException {
        String query = "INSERT INTO buku (judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, data.getJudul());
            ps.setString(2, data.getPenulis());
            ps.setDouble(3, data.getHarga());
            ps.setInt(4, data.getStok());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Buku data) throws SQLException {
        String query = "UPDATE buku SET judul = ?, penulis = ?, harga = ?, stok = ? WHERE buku_id = ?";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, data.getJudul());
            ps.setString(2, data.getPenulis());
            ps.setDouble(3, data.getHarga());
            ps.setInt(4, data.getStok());
            ps.setInt(5, data.getBukuId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int id) throws SQLException {
        String query = "DELETE FROM buku WHERE buku_id = ?";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}