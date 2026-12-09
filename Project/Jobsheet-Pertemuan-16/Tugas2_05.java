
import java.util.Scanner;

public class Tugas2_05 {

    static double hitungDiskon(double harga, int tahap, int jumlahTahap) {
        if (tahap > jumlahTahap) {
            return harga;
        } else {
            double hargaDiskon = harga * 0.90;

            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n",
                    tahap, hargaDiskon);

            return hitungDiskon(hargaDiskon, tahap + 1, jumlahTahap);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        if (hargaAwal < 0 || jumlahTahap < 0) {
            System.out.println("Input tidak boleh negatif.");
        } else {
            System.out.println();

            double hargaAkhir = hitungDiskon(
                    hargaAwal, 1, jumlahTahap);

            System.out.printf("%nHarga akhir: Rp%.2f%n", hargaAkhir);
        }

        sc.close();
    }
}
