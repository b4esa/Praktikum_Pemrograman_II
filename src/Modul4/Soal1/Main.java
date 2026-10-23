package Modul4.Soal1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nama Hewan Peliharaan: ");
        String namaHewan = scanner.nextLine();

        System.out.print("Ras: ");
        String rasHewan = scanner.nextLine();

        HewanPeliharaan pet = new HewanPeliharaan(rasHewan, namaHewan);
        pet.display();

        scanner.close();
    }
}