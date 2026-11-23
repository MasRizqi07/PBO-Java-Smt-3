package bab6.menumakanan;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class MainMenuRestoran {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        // Bab IV: Data Collection ArrayList menyimpan objek polimorfik MenuMakanan
        ArrayList<MenuMakanan> daftarMenu = new ArrayList<>();

        // Instansiasi awal masing-masing subclass
        daftarMenu.add(new MakananUtama("MU-01", "Ayam Bakar Madu", 32000.0, 3, "Nasi Uduk + Lalapan"));
        daftarMenu.add(new Minuman("MN-01", "Es Kopi Susu Aren", 18000.0, true, "Large (16 oz)"));
        daftarMenu.add(new Dessert("DS-01", "Puding Cokelat Vla", 15000.0, 240, "Kacang Almond Panggang"));

        // Bab III: Input interaktif dengan Scanner & penanganan buffer newline
        System.out.print("Apakah ingin menambahkan 1 menu baru ke katalog? (y/n): ");
        String jawab = scanner.nextLine();

        if (jawab.equalsIgnoreCase("y")) {
            System.out.println("Pilih Jenis Menu: 1. Makanan Utama | 2. Minuman | 3. Dessert");
            System.out.print("Pilihan (1-3): ");
            int jenis = scanner.nextInt();
            scanner.nextLine(); // Membersihkan karakter newline (\n)

            System.out.print("Masukkan Kode Menu  : ");
            String kode = scanner.nextLine();
            System.out.print("Masukkan Nama Menu  : ");
            String nama = scanner.nextLine();
            System.out.print("Masukkan Harga Dasar: ");
            double harga = scanner.nextDouble();
            scanner.nextLine(); // Membersihkan karakter newline (\n)

            switch (jenis) {
                case 1:
                    System.out.print("Level Pedas (1-5)   : ");
                    int pedas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Pelengkap Nasi      : ");
                    String nasi = scanner.nextLine();
                    daftarMenu.add(new MakananUtama(kode, nama, harga, pedas, nasi));
                    break;
                case 2:
                    System.out.print("Disajikan Dingin? (true/false): ");
                    Boolean isDingin = scanner.nextBoolean(); // Bab IV: Wrapper Class Boolean
                    scanner.nextLine();
                    System.out.print("Ukuran Gelas        : ");
                    String gelas = scanner.nextLine();
                    daftarMenu.add(new Minuman(kode, nama, harga, isDingin, gelas));
                    break;
                case 3:
                    System.out.print("Jumlah Kalori (kkal): ");
                    Integer kalori = scanner.nextInt(); // Bab IV: Wrapper Class Integer
                    scanner.nextLine();
                    System.out.print("Topping Utama       : ");
                    String topping = scanner.nextLine();
                    daftarMenu.add(new Dessert(kode, nama, harga, kalori, topping));
                    break;
                default:
                    System.out.println("Kategori tidak valid, data dibatalkan.");
            }
        }

        System.out.println();
        MenuMakanan.tampilkanHeaderRestoran();
        // Bab III & VI: For-each loop & Dynamic Polymorphism (Overriding)
        for (MenuMakanan item : daftarMenu) {
            item.tampilkanInfo();
            System.out.println("------------------------------------------------------------");
        }
        System.out.println("Total Seluruh Varian Menu Terdaftar: " + MenuMakanan.getTotalMenuTerdaftar() + " item.");
        scanner.close();
    }
}
