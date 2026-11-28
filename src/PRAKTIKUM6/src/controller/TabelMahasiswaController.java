package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Mahasiswa;

public class TabelMahasiswaController {

    @FXML
    private TableView<Mahasiswa> tblDaftarMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNim;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNama;

    @FXML
    public void initialize() {
        kolomNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        kolomNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        tblDaftarMahasiswa.setItems(buatDataMahasiswa());
    }

    private ObservableList<Mahasiswa> buatDataMahasiswa() {
        return FXCollections.observableArrayList(
            new Mahasiswa(1, "Tysa Luthfia", "2510817220019"),
            new Mahasiswa(2, "Noufal Raditya Wardana", "2510817110008"),
            new Mahasiswa(3, "Aurora Shafa Salsabilla", "2510817220010"),
            new Mahasiswa(4, "Namira Humaira", "2510817220008"),
            new Mahasiswa(5, "Ahmad Muzakki Khaira", "2510817310016"),
            new Mahasiswa(6, "Maula Muhammad Farrel Rabbani", "2510817310008"),
            new Mahasiswa(7, "Nashry Akbar", "2510817210014"),
            new Mahasiswa(8, "Muhammad Raffa Azisha", "2510817210003"),
            new Mahasiswa(9, "Tristan Nathan Naurell Prasetyo", "2510817310005"),
            new Mahasiswa(10, "Zainil Musthofa Radam", "2510817310013")
        );
    }
}