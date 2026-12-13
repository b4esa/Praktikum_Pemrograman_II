package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_toko_buku";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private KoneksiDB() {
    }

    public static Connection bukaKoneksi() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}