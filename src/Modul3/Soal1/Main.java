package Modul3.Soal1;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedList<soal1.Dadu> daftarDadu = new LinkedList<>();

        int jumlahDadu = input.nextInt();
        int totalNilai = 0;

        for (int i = 1; i <= jumlahDadu; i++) {
            soal1.Dadu dadu = new soal1.Dadu();
            daftarDadu.add(dadu);
            System.out.println("Dadu ke-" + i + " bernilai " + dadu.getNilai());
            totalNilai += dadu.getNilai();
        }

        System.out.println("Total nilai dadu keseluruhan " + totalNilai);
    }
}