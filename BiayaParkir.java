import java.util.Scanner;

public class BiayaParkir {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int hari;
        int motor = 2000;
        int mobil = 5000;
        int biaya = 0;

        System.out.print("Masukkan jumlah hari masuk kampus: ");
        hari = scanner.nextInt();

        for (int i = 1; i <= hari; i++) {
            System.out.print("Hari ke-" + i);
            System.out.print(" (motor/mobil): ");
            String kendaraan = scanner.next();

            if (kendaraan.equals("motor")) {
                biaya += motor;
            } else if (kendaraan.equals("mobil")) {
                biaya += mobil;
            } else {
                System.out.println("Jenis kendaraan tidak dikenali.");
                i--;
                continue;
            }
        }
        System.out.println("Total biaya parkir: " + biaya);
        scanner.close();
    }
}
