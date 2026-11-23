package bab6.login;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MainLoginRestoran {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Bab IV: HashMap menyimpan akun dengan key username & value objek polimorfik
        HashMap<String, PenggunaRestoran> databaseUser = new HashMap<>();
        ArrayList<String> logSesi = new ArrayList<>();

        databaseUser.put("kasir01", new Kasir("kasir01", "kasir123", "Siti Nur Haliza", "POS-01"));
        databaseUser.put("koki01", new Koki("koki01", "chef123", "Bambang Pamungkas", "KITCHEN-A"));
        databaseUser.put("manajer01", new Manajer("manajer01", "admin999", "Ahmad Rizqi Mubarok", "778899"));

        System.out.println("=== PORTAL OTENTIKASI SISTEM KASIR RESTORAN ===");
        System.out.println("Akun Tersedia: kasir01 | koki01 | manajer01");

        int percobaan = 0;
        boolean loginBerhasil = false;

        // Bab III: Perulangan while untuk batas percobaan login
        while (percobaan < 3 && !loginBerhasil) {
            System.out.print("\nMasukkan Username : ");
            String uname = scanner.nextLine();

            if (!databaseUser.containsKey(uname)) {
                System.out.println("[ERROR] Username tidak terdaftar di sistem.");
                percobaan++;
                continue;
            }

            // Bab VI: Referensi Superclass menampung objek Subclass (Dynamic Polymorphism)
            PenggunaRestoran pengguna = databaseUser.get(uname);

            System.out.print("Masukkan Password : ");
            String pass = scanner.nextLine();

            if (pengguna instanceof Kasir) {
                System.out.print("Masukkan ID Terminal POS (contoh: POS-01): ");
            } else if (pengguna instanceof Koki) {
                System.out.print("Masukkan Kode Stasiun Dapur (contoh: KITCHEN-A): ");
            } else {
                System.out.print("Masukkan PIN Otorisasi 2FA Manajer (contoh: 778899): ");
            }
            String tokenKhusus = scanner.nextLine();

            // Eksekusi method overriding sesuai instance aktual saat runtime
            if (pengguna.prosesLogin(pass, tokenKhusus)) {
                pengguna.tampilkanHakAkses();
                logSesi.add("User [" + pengguna.getUsername() + "] login sebagai " + pengguna.getPeran());
                loginBerhasil = true;
            } else {
                percobaan++;
                System.out.println("Sisa kesempatan percobaan: " + (3 - percobaan));
            }
        }

        System.out.println("\n=== RINGKASAN LOG SESI ===");
        for (String log : logSesi) {
            System.out.println("- " + log);
        }
        System.out.println("Total Sesi Berhasil: " + PenggunaRestoran.getJumlahSesiAktif());
        scanner.close();
    }
}
