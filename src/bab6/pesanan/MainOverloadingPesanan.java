package bab6.pesanan;

import java.util.Locale;
import java.util.Scanner;

public class MainOverloadingPesanan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Masukkan Nama Pelanggan: ");
        String nama = scanner.nextLine();

        KalkulatorPesanan kasir = new KalkulatorPesanan(nama);
        kasir.tambahItem(new ItemPesanan("Nasi Goreng Spesial", 28000.0, 2));
        kasir.tambahItem(new ItemPesanan("Es Teh Manis Jumbo", 8000.0, 2));

        kasir.cetakRingkasanKeranjang();
        double subtotal = kasir.hitungSubtotalKeranjang();

        System.out.println("\nPilih Metode Pesanan:");
        System.out.println("1. Dine-In   (Subtotal + PB1 10% + Service Meja Rp 5.000)");
        System.out.println("2. Take Away (Subtotal + Biaya Kemasan Rp 4.000)");
        System.out.println("3. Delivery  (Subtotal + Ongkos Kirim Berbasis Jarak)");
        System.out.print("Pilihan (1-3): ");
        int pilihan = scanner.nextInt();
        scanner.nextLine(); // Konsumsi newline buffer

        double totalAkhir = 0;
        switch (pilihan) {
            case 1:
                // Memanggil overload 3 parameter
                totalAkhir = kasir.hitungTotalBiaya(subtotal, 10.0, 5000.0);
                System.out.printf("Jenis: DINE-IN   | Total Tagihan Akhir: Rp %,.2f%n", totalAkhir);
                break;
            case 2:
                // Memanggil overload 2 parameter
                totalAkhir = kasir.hitungTotalBiaya(subtotal, 4000.0);
                System.out.printf("Jenis: TAKE AWAY | Total Tagihan Akhir: Rp %,.2f%n", totalAkhir);
                break;
            case 3:
                System.out.print("Masukkan Zona (SURABAYA_TIMUR / SURABAYA_PUSAT / SIDOARJO): ");
                String zona = scanner.nextLine();
                System.out.print("Masukkan Jarak Pengantaran (km): ");
                Double jarak = scanner.nextDouble(); // Wrapper Class Double
                scanner.nextLine();
                double tarifKm = kasir.getTarifPerKmZona(zona);
                // Memanggil overload 4 parameter
                totalAkhir = kasir.hitungTotalBiaya(subtotal, jarak, tarifKm, 2000.0);
                System.out.printf("Jenis: DELIVERY (%.1f km @ Rp %,.0f/km, Diskon Ongkir Rp 2.000)%n", jarak, tarifKm);
                System.out.printf("Total Tagihan Akhir: Rp %,.2f%n", totalAkhir);
                break;
            default:
                System.out.println("Pilihan tidak tersedia.");
        }
        scanner.close();
    }
}
