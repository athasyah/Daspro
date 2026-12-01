
import java.util.Scanner;

public class RekapLaundry05 {

    static Scanner input = new Scanner(System.in);

    static String[] inputNamaLayanan(int n) {
        String[] nama = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            nama[i] = input.nextLine();
        }

        return nama;
    }

    static int[] inputHarga(int n) {
        int[] harga = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Harga per kg " + ": Rp");
            harga[i] = input.nextInt();
        }

        return harga;
    }

    static int[][] inputData(int n, int m) {
        int[][] data = new int[n][m];

        for (int i = 0; i < n; i++) {
            System.out.println("\nLayanan: " + (i + 1));

            for (int j = 0; j < m; j++) {
                System.out.print("Berat Hari ke-" +
                        (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }

        return data;
    }

    static void tampilData(String[] nama, int[][] data) {
        System.out.println("\n=== REKAP LAUNDRY ===");

        System.out.printf("%-18s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", nama[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbanyak(String[] nama, int[][] data) {
        int indeks = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeks)) {
                indeks = i;
            }
        }

        System.out.println("\nLayanan terbanyak: " +
                nama[indeks]);

        System.out.println("Total berat: " +
                totalPerLayanan(data, indeks) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeks = 0;

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][indeks];
            }

            if (totalHari > totalTerbesar) {
                indeks = j;
            }
        }

        return indeks;
    }

    static void tampilPendapatan(
            String[] nama, int[] harga, int[][] data) {

        int totalPendapatan = 0;

        System.out.println("\n=== PENDAPATAN LAUNDRY ===");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(nama[i]);
            System.out.println("Total berat: " +
                    totalBerat + " kg");
            System.out.println("Pendapatan: Rp" +
                    pendapatan);
            System.out.println();
        }

        System.out.println("Total pendapatan: Rp" +
                totalPendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah layanan: ");
        int n = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int m = input.nextInt();

        if (n <= 0 || m <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            input.close();
            return;
        }

        input.nextLine();

        String[] nama = inputNamaLayanan(n);
        int[] harga = inputHarga(n);
        int[][] data = inputData(n, m);

        tampilData(nama, data);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");

        for (int i = 0; i < n; i++) {
            System.out.println(nama[i] + ": " +
                    totalPerLayanan(data, i) + " kg");
        }

        layananTerbanyak(nama, data);

        int indeksHari = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-" +
                (indeksHari + 1));

        tampilPendapatan(nama, harga, data);

        input.close();
    }
}
