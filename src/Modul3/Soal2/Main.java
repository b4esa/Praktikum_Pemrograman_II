package Modul3.Soal2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedList<Negara> daftarNegara = new LinkedList<>();

        HashMap<Integer, String> mapBulan = new HashMap<>();
        mapBulan.put(1, "Januari");   mapBulan.put(7, "Juli");
        mapBulan.put(2, "Februari");  mapBulan.put(8, "Agustus");
        mapBulan.put(3, "Maret");     mapBulan.put(9, "September");
        mapBulan.put(4, "April");     mapBulan.put(10, "Oktober");
        mapBulan.put(5, "Mei");       mapBulan.put(11, "November");
        mapBulan.put(6, "Juni");      mapBulan.put(12, "Desember");

        int jumlahNegara = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahNegara; i++) {
            String nama = input.nextLine();
            String jenisKepemimpinan = input.nextLine();
            String namaPemimpin = input.nextLine();

            if (jenisKepemimpinan.equalsIgnoreCase("monarki")) {
                daftarNegara.add(new Negara(nama, jenisKepemimpinan, namaPemimpin, 0, 0, 0));
            } else {
                int tanggal = input.nextInt();
                int bulan = input.nextInt();
                int tahun = input.nextInt();
                input.nextLine();
                daftarNegara.add(new Negara(nama, jenisKepemimpinan, namaPemimpin, tanggal, bulan, tahun));
            }
        }

        System.out.println();
        for (Negara negara : daftarNegara) {
            String jenis = negara.getJenisKepemimpinan();
            String gelar = "";

            if (jenis.equalsIgnoreCase("presiden")) gelar = "Presiden";
            else if (jenis.equalsIgnoreCase("monarki")) gelar = "Raja";
            else if (jenis.equalsIgnoreCase("perdana menteri")) gelar = "Perdana Menteri";

            System.out.println("Negara " + negara.getNama() + " mempunyai " + gelar + " bernama " + negara.getNamaPemimpin());

            if (!jenis.equalsIgnoreCase("monarki")) {
                System.out.println("Deklarasi Kemerdekaan pada Tanggal " + negara.getTanggal() + " " + mapBulan.get(negara.getBulan()) + " " + negara.getTahun());
            }
            System.out.println();
        }
    }
}