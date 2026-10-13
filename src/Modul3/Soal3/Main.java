package Modul3.Soal3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
        HashMap<String, Mahasiswa> mapMahasiswa = new HashMap<>();

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Hapus Mahasiswa berdasarkan NIM");
            System.out.println("3. Cari Mahasiswa berdasarkan NIM");
            System.out.println("4. Tampilkan Daftar Mahasiswa");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.print("Masukkan Nama Mahasiswa: ");
                String nama = input.nextLine();
                System.out.print("Masukkan NIM Mahasiswa (harus unik): ");
                String nim = input.nextLine();

                Mahasiswa mhs = new Mahasiswa(nama, nim);
                daftarMahasiswa.add(mhs);
                mapMahasiswa.put(nim, mhs);
                System.out.println("Mahasiswa " + nama + " ditambahkan.");
                System.out.println();

            } else if (pilihan == 2) {
                System.out.print("Masukkan NIM Mahasiswa yang akan dihapus: ");
                String nim = input.nextLine();

                if (mapMahasiswa.containsKey(nim)) {
                    Mahasiswa mhs = mapMahasiswa.get(nim);
                    daftarMahasiswa.remove(mhs);
                    mapMahasiswa.remove(nim);
                    System.out.println("Mahasiswa dengan NIM " + nim + " dihapus.");
                } else {
                    System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
                }
                System.out.println();

            } else if (pilihan == 3) {
                System.out.print("Masukkan NIM Mahasiswa yang dicari: ");
                String nim = input.nextLine();

                if (mapMahasiswa.containsKey(nim)) {
                    Mahasiswa mhs = mapMahasiswa.get(nim);
                    System.out.println("Data Mahasiswa ditemukan:");
                    System.out.println("NIM: " + mhs.getNim() + ", Nama: " + mhs.getNama());
                } else {
                    System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
                }
                System.out.println();

            } else if (pilihan == 4) {
                System.out.println("Daftar Mahasiswa:");
                for (Mahasiswa mhs : daftarMahasiswa) {
                    System.out.println("NIM: " + mhs.getNim() + ", Nama: " + mhs.getNama());
                }
                System.out.println();

            } else if (pilihan == 0) {
                daftarMahasiswa.clear();
                mapMahasiswa.clear();
                System.out.println("Terima kasih!");
                break;

            } else {
                System.out.println("Pilihan tidak valid.");
                System.out.println();
            }
        }
    }
}
