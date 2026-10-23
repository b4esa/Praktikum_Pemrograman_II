package Modul4.Soal2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Pilih jenis hewan yang ingin diinputkan:");
        System.out.println("1 = Kucing");
        System.out.println("2 = Anjing");
        System.out.print("Masukkan pilihan: ");
        int opsi = scanner.nextInt();
        scanner.nextLine();

        switch (opsi) {
            case 1:
                System.out.print("Nama hewan peliharaan: ");
                String namaKucing = scanner.nextLine();
                System.out.print("Ras: ");
                String rasKucing = scanner.nextLine();
                System.out.print("Warna Bulu: ");
                String buluKucing = scanner.nextLine();

                Kucing kcg = new Kucing(rasKucing, namaKucing, buluKucing);
                kcg.displayDetailKucing();
                break;

            case 2:
                System.out.print("Nama hewan peliharaan: ");
                String namaAnjing = scanner.nextLine();
                System.out.print("Ras: ");
                String rasAnjing = scanner.nextLine();
                System.out.print("Warna Bulu: ");
                String buluAnjing = scanner.nextLine();
                System.out.print("Kemampuan: ");
                String inputSkill = scanner.nextLine();

                String[] arrSkill = inputSkill.split(",\\s*");
                Anjing ajg = new Anjing(namaAnjing, rasAnjing, buluAnjing, arrSkill);
                ajg.displayDetailAnjing();
                break;

            default:
                System.out.println("Pilihan tidak tersedia.");
        }
        scanner.close();
    }
}