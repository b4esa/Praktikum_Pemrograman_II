package repository;

import config.KoneksiDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Pelanggan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PelangganRepository implements CrudRepository<Pelanggan> {

    @Override
    public ObservableList<Pelanggan> ambilSemua() throws SQLException {
        ObservableList<Pelanggan> hasil = FXCollections.observableArrayList();
        String query = "SELECT pelanggan_id, nama, email, telepon FROM pelanggan ORDER BY pelanggan_id";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Pelanggan(
                    rs.getInt("pelanggan_id"),
                    rs.getString("nama"),
                    rs.getString("email"),
                    rs.getString("telepon")
                ));
            }
        }
        return hasil;
    }

    @Override
    public void simpan(Pelanggan data) throws SQLException {
        String query = "INSERT INTO pelanggan (nama, email, telepon) VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, data.getNama());
            ps.setString(2, data.getEmail());
            ps.setString(3, data.getTelepon());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Pelanggan data) throws SQLException {
        String query = "UPDATE pelanggan SET nama = ?, email = ?, telepon = ? WHERE pelanggan_id = ?";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, data.getNama());
            ps.setString(2, data.getEmail());
            ps.setString(3, data.getTelepon());
            ps.setInt(4, data.getPelangganId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int id) throws SQLException {
        String query = "DELETE FROM pelanggan WHERE pelanggan_id = ?";

        try (Connection conn = KoneksiDB.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}