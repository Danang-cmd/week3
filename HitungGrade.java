import java.util.Scanner;

public class HitungGrade {
    public static void main(String[] args) {
        System.out.println("Masukkan nilai (0-100): ");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        if(a >= 60){
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }

        if (a >= 85 && a <= 100) {
            System.out.println("Grade: A");
        } else if (a >= 70 && a < 85) {
            System.out.println("Grade: B");
        } else if (a >= 60 && a < 69) {
            System.out.println("Grade: C");
        } else if (a >= 50 && a < 59) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: E");
        }
        scanner.close();
    }
}
