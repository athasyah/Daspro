
import java.util.Scanner;

public class NilaiMhs05 {

    static double hitungNilaiAkhir(double kuis, double uts,
            double uas, double rataTugas) {

        double na = (0.35 * kuis) + (0.15 * uts)
                + (0.30 * uas) + (0.20 * rataTugas);

        return na;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, tambah;
        double kuis, uts, uas;
        double[] nilaiTugas = new double[5];

        double totalTugas, rataTugas, na;

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        do {
            System.out.println("\n=== INPUT NILAI MAHASISWA ===");

            System.out.print("Nama mahasiswa: ");
            nama = sc.nextLine();

            do {
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            totalTugas = 0;

            for (int i = 0; i < nilaiTugas.length; i++) {
                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    nilaiTugas[i] = sc.nextDouble();

                    if (nilaiTugas[i] < 0 || nilaiTugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (nilaiTugas[i] < 0 || nilaiTugas[i] > 100);

                totalTugas += nilaiTugas[i];
            }

            rataTugas = totalTugas / 5;

            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);

            String status = tentukanStatus(na);

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama            : " + nama);
            System.out.println("Rata-rata Tugas : " + rataTugas);
            System.out.println("Nilai Akhir     : " + na);
            System.out.println("Status          : " + status);

            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.next();

            sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAPITULASI AKHIR ===");
        System.out.println("Jumlah Mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah Lulus      : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
