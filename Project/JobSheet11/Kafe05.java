
import java.util.Scanner;

public class Kafe05 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh tarik - Rp 12,000");
        System.out.println("5. Roti bakar - Rp 10,000");
        System.out.println("6. Mie goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang diinginkan.");
    }

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPersen = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskonPersen = 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskonPersen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskonPersen += 10;
        }

        return total * diskonPersen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = sc.nextLine();

        System.out.print("Member (y/n): ");
        String status = sc.nextLine();

        boolean member = status.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung: ");
        int jam = sc.nextInt();

        Menu(nama, member, jam);

        System.out.print("Berapa jenis menu yang ingin dipesan: ");
        int jumlahPesanan = sc.nextInt();

        int totalBayar = 0;

        for (int i = 1; i <= jumlahPesanan; i++) {
            System.out.print("Masukkan nomor menu ke-" + i + ": ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                i--;
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();

            totalBayar += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
        }

        sc.nextLine();

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int diskon = hitungDiskon(totalBayar, kodePromo, member);

        int totalAkhir = totalBayar - diskon;

        System.out.println("==========================");
        System.out.println("Total harga : Rp" + totalBayar);
        System.out.println("Besar diskon: Rp" + diskon);
        System.out.println("Total bayar : Rp" + totalAkhir);

        sc.close();
    }
}
