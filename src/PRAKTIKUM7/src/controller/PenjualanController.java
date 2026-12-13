package controller;

import helper.InputValidator;
import helper.PesanDialog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Buku;
import model.Pelanggan;
import model.Penjualan;
import repository.BukuRepository;
import repository.CrudRepository;
import repository.PelangganRepository;
import repository.PenjualanRepository;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class PenjualanController {

    @FXML private ComboBox<Pelanggan> cmbPelanggan;
    @FXML private ComboBox<Buku> cmbBuku;
    @FXML private TextField inputJumlah;
    @FXML private TextField inputTotalHarga;
    @FXML private DatePicker pickerTanggal;

    @FXML private Button btnTambah;
    @FXML private Button btnUbah;
    @FXML private Button btnHapus;

    @FXML private TableView<Penjualan> tabelPenjualan;
    @FXML private TableColumn<Penjualan, String> kolomPelanggan;
    @FXML private TableColumn<Penjualan, String> kolomBuku;
    @FXML private TableColumn<Penjualan, Integer> kolomJumlah;
    @FXML private TableColumn<Penjualan, Double> kolomTotal;
    @FXML private TableColumn<Penjualan, LocalDate> kolomTanggal;

    private final CrudRepository<Penjualan> penjualanRepo = new PenjualanRepository();
    private final CrudRepository<Pelanggan> pelangganRepo = new PelangganRepository();
    private final CrudRepository<Buku> bukuRepo = new BukuRepository();

    private final ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();
    private final NumberFormat formatAngka = NumberFormat.getNumberInstance(Locale.of("id", "ID"));

    @FXML
    public void initialize() {
        formatAngka.setMaximumFractionDigits(0);

        kolomPelanggan.setCellValueFactory(new PropertyValueFactory<>("namaPelanggan"));
        kolomBuku.setCellValueFactory(new PropertyValueFactory<>("judulBuku"));
        kolomJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        kolomTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        kolomTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        kolomTotal.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double nilai, boolean kosong) {
                super.updateItem(nilai, kosong);
                setText(kosong || nilai == null ? null : "Rp " + formatAngka.format(nilai));
            }
        });

        tabelPenjualan.setItems(listPenjualan);
        pickerTanggal.setValue(LocalDate.now());

        cmbBuku.valueProperty().addListener((obs, lama, baru) -> hitungTotalOtomatis());
        inputJumlah.textProperty().addListener((obs, lama, baru) -> hitungTotalOtomatis());

        tabelPenjualan.getSelectionModel().selectedItemProperty().addListener(
            (obs, lama, terpilih) -> isiForm(terpilih)
        );

        btnTambah.setOnAction(e -> prosesTambah());
        btnUbah.setOnAction(e -> prosesUbah());
        btnHapus.setOnAction(e -> prosesHapus());

        segarkanSemua();
    }

    private void prosesTambah() {
        Pelanggan pelanggan = cmbPelanggan.getValue();
        Buku buku = cmbBuku.getValue();
        LocalDate tanggal = pickerTanggal.getValue();

        String error = InputValidator.validasiPenjualan(pelanggan, buku, inputJumlah.getText(), tanggal);
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        int jumlah = Integer.parseInt(inputJumlah.getText().trim());
        double totalHarga = jumlah * buku.getHarga();

        Penjualan baru = new Penjualan(
            jumlah, totalHarga, tanggal, pelanggan.getPelangganId(), buku.getBukuId()
        );

        try {
            penjualanRepo.simpan(baru);
            segarkanSemua();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal menyimpan transaksi penjualan:\n" + ex.getMessage());
        }
    }

    private void prosesUbah() {
        Penjualan dipilih = tabelPenjualan.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris penjualan di tabel yang ingin diubah.");
            return;
        }

        Pelanggan pelanggan = cmbPelanggan.getValue();
        Buku buku = cmbBuku.getValue();
        LocalDate tanggal = pickerTanggal.getValue();

        String error = InputValidator.validasiPenjualan(pelanggan, buku, inputJumlah.getText(), tanggal);
        if (error != null) {
            PesanDialog.tampilPeringatan(error);
            return;
        }

        int jumlah = Integer.parseInt(inputJumlah.getText().trim());
        double totalHarga = jumlah * buku.getHarga();

        dipilih.setPelangganId(pelanggan.getPelangganId());
        dipilih.setBukuId(buku.getBukuId());
        dipilih.setJumlah(jumlah);
        dipilih.setTotalHarga(totalHarga);
        dipilih.setTanggal(tanggal);

        try {
            penjualanRepo.ubah(dipilih);
            segarkanSemua();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal mengubah transaksi penjualan:\n" + ex.getMessage());
        }
    }

    private void prosesHapus() {
        Penjualan dipilih = tabelPenjualan.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            PesanDialog.tampilPeringatan("Pilih baris penjualan di tabel yang ingin dihapus.");
            return;
        }

        if (!PesanDialog.tanyaKonfirmasi("Yakin ingin menghapus transaksi #" + dipilih.getPenjualanId() + "?")) {
            return;
        }

        try {
            penjualanRepo.hapus(dipilih.getPenjualanId());
            segarkanSemua();
            resetForm();
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal menghapus transaksi penjualan:\n" + ex.getMessage());
        }
    }

    public void segarkanSemua() {
        try {
            cmbPelanggan.setItems(pelangganRepo.ambilSemua());
            cmbBuku.setItems(bukuRepo.ambilSemua());
            listPenjualan.setAll(penjualanRepo.ambilSemua());
        } catch (SQLException ex) {
            PesanDialog.tampilError("Gagal memuat data penjualan:\n" + ex.getMessage());
        }
    }

    private void hitungTotalOtomatis() {
        Buku buku = cmbBuku.getValue();
        String teksJumlah = inputJumlah.getText() == null ? "" : inputJumlah.getText().trim();
        if (buku == null || teksJumlah.isEmpty()) {
            inputTotalHarga.clear();
            return;
        }
        try {
            int jumlah = Integer.parseInt(teksJumlah);
            if (jumlah > 0) {
                inputTotalHarga.setText("Rp " + formatAngka.format(jumlah * buku.getHarga()));
            } else {
                inputTotalHarga.clear();
            }
        } catch (NumberFormatException ignored) {
            inputTotalHarga.clear();
        }
    }

    private void isiForm(Penjualan data) {
        if (data == null) {
            cmbPelanggan.setValue(null);
            cmbBuku.setValue(null);
            inputJumlah.clear();
            inputTotalHarga.clear();
            pickerTanggal.setValue(LocalDate.now());
            return;
        }

        cmbPelanggan.getItems().stream()
            .filter(p -> p.getPelangganId() == data.getPelangganId())
            .findFirst()
            .ifPresent(cmbPelanggan::setValue);

        cmbBuku.getItems().stream()
            .filter(b -> b.getBukuId() == data.getBukuId())
            .findFirst()
            .ifPresent(cmbBuku::setValue);

        inputJumlah.setText(String.valueOf(data.getJumlah()));
        pickerTanggal.setValue(data.getTanggal());
        hitungTotalOtomatis();
    }

    private void resetForm() {
        tabelPenjualan.getSelectionModel().clearSelection();
        isiForm(null);
    }
}