package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class UtamaController {

    @FXML private TabPane tabPaneUtama;
    @FXML private Tab tabPelanggan;
    @FXML private Tab tabBuku;
    @FXML private Tab tabPenjualan;

    @FXML private PelangganController halamanPelangganController;
    @FXML private BukuController halamanBukuController;
    @FXML private PenjualanController halamanPenjualanController;

    @FXML
    public void initialize() {
        tabPaneUtama.getSelectionModel().selectedItemProperty().addListener((obs, tabLama, tabBaru) -> {
            if (tabBaru == tabPelanggan && halamanPelangganController != null) {
                halamanPelangganController.segarkanTabel();
            } else if (tabBaru == tabBuku && halamanBukuController != null) {
                halamanBukuController.segarkanTabel();
            } else if (tabBaru == tabPenjualan && halamanPenjualanController != null) {
                halamanPenjualanController.segarkanSemua();
            }
        });
    }
}