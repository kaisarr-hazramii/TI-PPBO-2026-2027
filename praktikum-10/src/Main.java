
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Memasukkan nominal belanja
        System.out.print("Masukkan nominal belanja: Rp");
        double jumlah = input.nextDouble();

        // Array dengan minimal 4 object
        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new KartuKredit()
        };

        double totalBersihTerendah = Double.MAX_VALUE;
        MetodePembayaran metodeTerbaik = null;

        System.out.println("\n===== HASIL PEMBAYARAN =====");

        // Satu perulangan untuk semua metode pembayaran
        for (MetodePembayaran metode : daftar) {

            System.out.println("\n---------------------------");

            // Memproses pembayaran
            metode.prosesPembayaran(jumlah);

            // Menghitung cashback
            double cashback = 0;

            if (metode instanceof BisaCashback) {

                BisaCashback bc = (BisaCashback) metode;
                cashback = bc.hitungCashback(jumlah);

                System.out.println("Cashback          : Rp" + cashback);
            } else {
                System.out.println("Cashback          : Rp0.0");
            }

            // Menghitung total bersih
            double biayaAdmin = metode.hitungBiayaAdmin(jumlah);
            double totalBersih = jumlah + biayaAdmin - cashback;

            System.out.println("Total Bersih      : Rp" + totalBersih);

            // Mencari metode pembayaran termurah
            if (totalBersih < totalBersihTerendah) {
                totalBersihTerendah = totalBersih;
                metodeTerbaik = metode;
            }
        }

        // Menampilkan metode pembayaran terbaik
        System.out.println("\n===== PEMBAYARAN TERMURAH =====");
        System.out.println("Metode Terbaik : " + metodeTerbaik.namaMetode);
        System.out.println("Total Bersih   : Rp" + totalBersihTerendah);

        input.close();
    }
}
