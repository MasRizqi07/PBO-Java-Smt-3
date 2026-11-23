package bab7.transportasi;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class MainTransportasiAbstract {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        ArrayList<Transportasi> daftarArmada = new ArrayList<>();

        System.out.print("Masukkan jarak perjalanan Anda (dalam km): ");
        double jarakUser = scanner.nextDouble();
        scanner.nextLine(); // Membersihkan karakter newline

        daftarArmada.add(new Taksi("BlueBird Sedan", 4, jarakUser, 8000.0, 4500.0));
        daftarArmada.add(new Bus("Suroboyo Bus", 45, jarakUser, "Bus Kota BRT", 5000.0));
        daftarArmada.add(new KeretaApi("KA Argo Wilis", 350, jarakUser, "Eksekutif", 2500.0, 15000.0));

        System.out.println("\n======================================================================");
        System.out.println("           PERBANDINGAN MODA TRANSPORTASI (ABSTRACT CLASS)            ");
        System.out.println("======================================================================");
        for (Transportasi t : daftarArmada) {
            t.tampilkanRincian();
            System.out.printf("Tarif Promo Mahasiswa (-10%%): Rp %,.2f%n", t.hitungTarif(10.0));
            System.out.println("----------------------------------------------------------------------");
        }
        System.out.println("Total Armada Tersedia: " + Transportasi.getTotalArmada() + " unit.");
        scanner.close();
    }
}
