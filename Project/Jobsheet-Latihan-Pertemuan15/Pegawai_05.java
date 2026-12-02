
import java.util.Scanner;

public class Pegawai_05 {

    static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n=== DATA PEGAWAI KE-" + (i + 1) + " ===");

            System.out.print("Nama pegawai: ");
            nama[i] = sc.next();

            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();

                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }

                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);

                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\n=== HASIL PEGAWAI ===");
            System.out.println("Nama              : " + nama[i]);
            System.out.println("Total Jam Kerja   : " + totalJam);
            System.out.println("Jam Terbanyak     : " + jamTerbanyak);
            System.out.println("Status            : " + status);
        }

        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");

        int hariTertinggi = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Hari ke-" + (i + 1) + " : " + totalPerHari[i]);

            if (totalPerHari[i] > totalPerHari[hariTertinggi]) {
                hariTertinggi = i;
            }
        }

        System.out.println("\nHari dengan total jam kerja tertinggi: Hari ke-"
                + (hariTertinggi + 1));
        System.out.println("Total jam kerja: " + totalPerHari[hariTertinggi]);

        sc.close();
    }
}
