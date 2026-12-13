package app;

import config.KoneksiDB;
import helper.PesanDialog;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.SQLException;

public class Main extends Application {

    @Override
    public void init() {
        System.out.println("Lifecycle [init]: Inisialisasi aplikasi PRAKTIKUM7...");
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        try (Connection conn = KoneksiDB.bukaKoneksi()) {
            System.out.println("Berhasil terhubung ke database: " + conn.getCatalog());
        } catch (SQLException e) {
            PesanDialog.tampilError(
                "Koneksi ke database gagal.\nPastikan MySQL aktif dan database db_toko_buku sudah dibuat.\n\n"
                + e.getMessage()
            );
            Platform.exit();
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/halaman_utama.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("PRAKTIKUM7 - Sistem Toko Buku");
        primaryStage.setScene(new Scene(root, 880, 520));
        primaryStage.show();
    }

    @Override
    public void stop() {
        System.out.println("Lifecycle [stop]: Aplikasi PRAKTIKUM7 ditutup.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}