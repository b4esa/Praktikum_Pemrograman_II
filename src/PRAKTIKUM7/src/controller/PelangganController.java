package controller;

import helper.InputValidator;
import helper.PesanDialog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Pelanggan;
import repository.CrudRepository;
import repository.PelangganRepository;

import java.sql.SQLException;

public class PelangganController {

    @FXML private TextField inputNama;
    @FXML private TextField inputEmail;
    @FXML private TextField inputTelepon;

    @FXML private Button btnTambah;
    @FXML private Button btnUbah;
    @FXML private Button btnHapus;    
    
    @FXML private TableView<Pelanggan> tabelPelanggan;
    @FXML private TableColumn<Pelanggan, String> kolomNama;
    @FXML private TableColumn<Pelanggan, String> kolomEmail;
    @FXML private TableColumn<Pelanggan, String> kolomTelepon;

    private final CrudRepository<Pelanggan> repo = new PelangganRepository();
    private final ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        kolomNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        kolomEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        kolomTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        tabelPelanggan.setItems(listPelanggan);

        tabelPelanggan.getSelectionModel().selectedItemProperty().addListener(
            (obs, lama, terpilih) -> isiForm(terpilih)
        );

        btnTambah.setOnAction(e -> prosesTambah());
        btnUbah.setOnAction(e -> prosesUbah());
        btnHapus.setOnAction(e -> prosesHapus());

        segarkanTabel();
    }

    private void prosesTambah() {
        String error = InputValidator.validasiPelanggan(
            inputNama.getText(), inputEmail.getText(), inputTelepon.getText()
        );
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        Pelanggan baru = new Pelanggan(
            inputNama.getText().trim(),
            inputEmail.getText().trim(),
            inputTelepon.getText().trim()
        );

        try {
            repo.simpan(baru);
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal menyimpan data pelanggan:\n" + ex.getMessage());
        }
    }

    private void prosesUbah() {
        Pelanggan dipilih = tabelPelanggan.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris pelanggan di tabel yang ingin diubah.");
            return;
        }

        String error = InputValidator.validasiPelanggan(
            inputNama.getText(), inputEmail.getText(), inputTelepon.getText()
        );
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        dipilih.setNama(inputNama.getText().trim());
        dipilih.setEmail(inputEmail.getText().trim());
        dipilih.setTelepon(inputTelepon.getText().trim());

        try {
            repo.ubah(dipilih);
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal mengubah data pelanggan:\n" + ex.getMessage());
        }
    }

    private void prosesHapus() {
        Pelanggan dipilih = tabelPelanggan.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris pelanggan di tabel yang ingin dihapus.");
            return;
        }

        if (!PesanDialog.tanyaKonfirmasi("Yakin ingin menghapus pelanggan \"" + dipilih.getNama() + "\"?")) {
            return;
        }

        try {
            repo.hapus(dipilih.getPelangganId());
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            if ("23000".equals(ex.getSQLState())) {
                PesanDialog.tampilError("Pelanggan tidak dapat dihapus karena masih tercatat di data penjualan.");
            } else {
                PesanDialog.tampilError("Gagal menghapus data pelanggan:\n" + ex.getMessage());
            }
        }
    }

    public void segarkanTabel() {
        try {
            listPelanggan.setAll(repo.ambilSemua());
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal memuat data pelanggan:\n" + ex.getMessage());
        }
    }

    private void isiForm(Pelanggan data) {
        if (data == null) {
            inputNama.clear();
            inputEmail.clear();
            inputTelepon.clear();
        } else {
            inputNama.setText(data.getNama());
            inputEmail.setText(data.getEmail());
            inputTelepon.setText(data.getTelepon());
        }
    }

    private void resetForm() {
        tabelPelanggan.getSelectionModel().clearSelection();
        isiForm(null);
    }
}