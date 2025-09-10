import java.util.Scanner;
public class Hitung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int a = scanner.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = scanner.nextInt();

        Kalkulator kalkulator = new Kalkulator();

        System.out.println("Pilih Operasi: ");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Perkalian");
        System.out.println("3. Pengurangan");
        System.out.println("4. Pembagian");
        int c = scanner.nextInt();

        switch (c) {
            case 1:
                System.out.println("Hasil penjumlahan: " + kalkulator.tambah(a, b));
                break;
            case 2:
                System.out.println("Hasil perkalian: " + kalkulator.kali(a, b));
                break;
            case 3:
                System.out.println("Hasil pengurangan: " + kalkulator.kurang(a, b));
                break;
            case 4:
                System.out.println("Hasil pembagian: " + kalkulator.bagi(a, b));
                break;
            default:
                System.out.println("Operasi tidak valid");
                break;
        }

        scanner.close();
    }
}
