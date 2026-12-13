package controller;

import helper.InputValidator;
import helper.PesanDialog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Buku;
import repository.BukuRepository;
import repository.CrudRepository;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class BukuController {

    @FXML private TextField inputJudul;
    @FXML private TextField inputPenulis;
    @FXML private TextField inputHarga;
    @FXML private TextField inputStok;

    @FXML private Button btnTambah;
    @FXML private Button btnUbah;
    @FXML private Button btnHapus;

    @FXML private TableView<Buku> tabelBuku;
    @FXML private TableColumn<Buku, String> kolomJudul;
    @FXML private TableColumn<Buku, String> kolomPenulis;
    @FXML private TableColumn<Buku, Double> kolomHarga;
    @FXML private TableColumn<Buku, Integer> kolomStok;

    private final CrudRepository<Buku> repo = new BukuRepository();
    private final ObservableList<Buku> listBuku = FXCollections.observableArrayList();
    private final NumberFormat formatAngka = NumberFormat.getNumberInstance(Locale.of("id", "ID"));

    @FXML
    public void initialize() {
        formatAngka.setMaximumFractionDigits(0);

        kolomJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        kolomPenulis.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        kolomHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        kolomStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        kolomHarga.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double nilai, boolean kosong) {
                super.updateItem(nilai, kosong);
                setText(kosong || nilai == null ? null : "Rp " + formatAngka.format(nilai));
            }
        });

        tabelBuku.setItems(listBuku);

        tabelBuku.getSelectionModel().selectedItemProperty().addListener(
            (obs, lama, terpilih) -> isiForm(terpilih)
        );

        btnTambah.setOnAction(e -> prosesTambah());
        btnUbah.setOnAction(e -> prosesUbah());
        btnHapus.setOnAction(e -> prosesHapus());

        segarkanTabel();
    }

    private void prosesTambah() {
        String error = InputValidator.validasiBuku(
            inputJudul.getText(), inputPenulis.getText(), inputHarga.getText(), inputStok.getText()
        );
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        Buku baru = new Buku(
            inputJudul.getText().trim(),
            inputPenulis.getText().trim(),
            Double.parseDouble(inputHarga.getText().trim()),
            Integer.parseInt(inputStok.getText().trim())
        );

        try {
            repo.simpan(baru);
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal menyimpan data buku:\n" + ex.getMessage());
        }
    }

    private void prosesUbah() {
        Buku dipilih = tabelBuku.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris buku di tabel yang ingin diubah.");
            return;
        }

        String error = InputValidator.validasiBuku(
            inputJudul.getText(), inputPenulis.getText(), inputHarga.getText(), inputStok.getText()
        );
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        dipilih.setJudul(inputJudul.getText().trim());
        dipilih.setPenulis(inputPenulis.getText().trim());
        dipilih.setHarga(Double.parseDouble(inputHarga.getText().trim()));
        dipilih.setStok(Integer.parseInt(inputStok.getText().trim()));

        try {
            repo.ubah(dipilih);
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal mengubah data buku:\n" + ex.getMessage());
        }
    }

    private void prosesHapus() {
        Buku dipilih = tabelBuku.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris buku di tabel yang ingin dihapus.");
            return;
        }

        if (!PesanDialog.tanyaKonfirmasi("Yakin ingin menghapus buku \"" + dipilih.getJudul() + "\"?")) {
            return;
        }

        try {
            repo.hapus(dipilih.getBukuId());
            segarkanTabel();
            resetForm();
        } catch (SQLException ex) {
            if ("23000".equals(ex.getSQLState())) {
                PesanDialog.tampilError("Buku tidak dapat dihapus karena masih tercatat di data penjualan.");
            } else {
                PesanDialog.tampilError("Gagal menghapus data buku:\n" + ex.getMessage());
            }
        }
    }

    public void segarkanTabel() {
        try {
            listBuku.setAll(repo.ambilSemua());
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal memuat data buku:\n" + ex.getMessage());
        }
    }

    private void isiForm(Buku data) {
        if (data == null) {
            inputJudul.clear();
            inputPenulis.clear();
            inputHarga.clear();
            inputStok.clear();
        } else {
            inputJudul.setText(data.getJudul());
            inputPenulis.setText(data.getPenulis());
            inputHarga.setText(String.format(Locale.US, "%.0f", data.getHarga()));
            inputStok.setText(String.valueOf(data.getStok()));
        }
    }

    private void resetForm() {
        tabelBuku.getSelectionModel().clearSelection();
        isiForm(null);
    }
}