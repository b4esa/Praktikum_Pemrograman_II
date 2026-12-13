package helper;

import model.Buku;
import model.Pelanggan;
import java.time.LocalDate;

public final class InputValidator {

    private InputValidator() {
    }

    public static boolean teksKosong(String teks) {
        return teks == null || teks.trim().isEmpty();
    }

    public static String validasiPelanggan(String nama, String email, String telepon) {
        if (teksKosong(nama) || teksKosong(email) || teksKosong(telepon)) {
            return "Nama, Email, dan Telepon tidak boleh kosong.";
        }
        if (nama.trim().length() > 100) {
            return "Nama maksimal 100 karakter.";
        }
        if (!email.trim().matches("^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            return "Format email tidak valid (contoh: user@domain.com).";
        }
        if (!telepon.trim().matches("^\\+?[0-9]{8,15}$")) {
            return "Nomor telepon harus berupa 8–15 digit angka.";
        }
        return null;
    }

    public static String validasiBuku(String judul, String penulis, String hargaTeks, String stokTeks) {
        if (teksKosong(judul) || teksKosong(penulis) || teksKosong(hargaTeks) || teksKosong(stokTeks)) {
            return "Semua kolom data buku wajib diisi.";
        }
        if (judul.trim().length() > 150 || penulis.trim().length() > 100) {
            return "Judul maksimal 150 karakter dan Penulis maksimal 100 karakter.";
        }
        try {
            double harga = Double.parseDouble(hargaTeks.trim());
            if (harga <= 0) {
                return "Harga buku harus lebih dari 0.";
            }
        } catch (NumberFormatException e) {
            return "Harga buku harus berupa angka yang valid.";
        }
        try {
            int stok = Integer.parseInt(stokTeks.trim());
            if (stok < 0) {
                return "Stok tidak boleh bernilai negatif.";
            }
        } catch (NumberFormatException e) {
            return "Stok harus berupa bilangan bulat.";
        }
        return null;
    }

    public static String validasiPenjualan(Pelanggan pelanggan, Buku buku, String jumlahTeks, LocalDate tanggal) {
        if (pelanggan == null || buku == null) {
            return "Silakan pilih Pelanggan dan Buku terlebih dahulu.";
        }
        if (teksKosong(jumlahTeks)) {
            return "Jumlah pembelian wajib diisi.";
        }
        try {
            int jumlah = Integer.parseInt(jumlahTeks.trim());
            if (jumlah <= 0) {
                return "Jumlah pembelian harus lebih dari 0.";
            }
        } catch (NumberFormatException e) {
            return "Jumlah pembelian harus berupa bilangan bulat.";
        }
        if (tanggal == null) {
            return "Tanggal transaksi wajib dipilih.";
        }
        return null;
    }
}