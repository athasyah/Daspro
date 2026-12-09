
import java.util.Scanner;

public class Tugas1_05 {

    static long hitungRekursif(int n, int bilangan, int selisih) {
        if (n == 0) {
            return 0;
        } else {
            return bilangan + hitungRekursif(n - 1, bilangan + selisih, selisih);
        }
    }
    static long hitungIteratif(int n, int bilangan, int selisih) {
        long total = 0;

        for (int i = 1; i <= n; i++) {
            total += bilangan;
            bilangan += selisih;
        }

        return total;
    }
    static void cetakDeret(int n, int bilangan, int selisih) {
        for (int i = 1; i <= n; i++) {
            System.out.print(bilangan);

            if (i < n) {
                System.out.print(" + ");
            }

            bilangan += selisih;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nomor absen: ");
        int absen = sc.nextInt();

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N tidak boleh negatif.");
        } else {
            int bilangan;
            int selisih = 2;

            if (absen % 2 == 1) {
                bilangan = 1;
                System.out.println("\nAbsen Ganjil:");
            } else {
                bilangan = 2;
                System.out.println("\nAbsen Genap:");
            }

            System.out.println("\nRekursif:");
            cetakDeret(n, bilangan, selisih);
            System.out.println(" = " +
                    hitungRekursif(n, bilangan, selisih));

            System.out.println("\nIteratif:");
            cetakDeret(n, bilangan, selisih);
            System.out.println(" = " +
                    hitungIteratif(n, bilangan, selisih));

        }

        sc.close();
    }
}
