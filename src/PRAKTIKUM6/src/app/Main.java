package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void init() {
        // Tahap 1 Lifecycle: persiapan sebelum tampilan (UI) dibuat
        System.out.println("Lifecycle [init]: Mempersiapkan aplikasi...");
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Tahap 2 Lifecycle: memuat FXML dan menampilkan Stage
        System.out.println("Lifecycle [start]: Menampilkan tampilan utama...");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/tabel_mahasiswa.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Daftar Mahasiswa - Praktikum 6");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    public void stop() {
        // Tahap 3 Lifecycle: dijalankan otomatis saat jendela aplikasi ditutup
        System.out.println("Lifecycle [stop]: Aplikasi ditutup.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}