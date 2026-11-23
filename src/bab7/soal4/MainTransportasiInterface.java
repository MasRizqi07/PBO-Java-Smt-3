package bab7.soal4;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class MainTransportasiInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        ArrayList<Transportasi> daftarPerjalanan = new ArrayList<>();

        System.out.println("=== SIMULASI MULTI-INTERFACE TRANSPORTASI & PEMBAYARAN ===");
        System.out.print("Masukkan Jarak Perjalanan (km): ");
        double jarak = scanner.nextDouble();
        scanner.nextLine(); // Bersihkan newline buffer

        Taksi taksi = new Taksi("Express Taxi", jarak, "QRIS");
        Bus bus = new Bus("Trans Jatim Koridor 1", jarak, "EM-889012");
        KeretaApi kereta = new KeretaApi("KA Commuter Line", jarak, "KAI-7741");

        daftarPerjalanan.add(taksi);
        daftarPerjalanan.add(bus);
        daftarPerjalanan.add(kereta);

        System.out.println("\n--- EKSEKUSI KONTRAK INTERFACE ---");
        for (Transportasi moda : daftarPerjalanan) {
            moda.bergerak();
            // Type-casting aman ke interface Pembayaran karena seluruh armada mengimplementasikannya
            if (moda instanceof Pembayaran) {
                ((Pembayaran) moda).bayar();
            }
            System.out.println("----------------------------------------------------------------------");
        }
        scanner.close();
    }
}
