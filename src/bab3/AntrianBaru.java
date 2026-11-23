package bab3;

import java.util.Scanner;

// Pengembangan Bab III Soal No. 4 - Jumlah Antrian Dinamis
public class AntrianBaru {
    String namaPasien;
    String nomorAntrian;

    public AntrianBaru(String namaPasien, String nomorAntrian) {
        this.namaPasien = namaPasien;
        this.nomorAntrian = nomorAntrian;
    }

    private static int bacaJumlahAntrian(Scanner scanner) {
        while (true) {
            System.out.print("Masukkan Jumlah Antrian (Minimal 1) : ");
            String masukan = scanner.nextLine().trim();
            try {
                int jumlah = Integer.parseInt(masukan);
                if (jumlah >= 1) {
                    return jumlah;
                }
                System.out.println("[PERINGATAN] Jumlah antrian minimal 1 orang.");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Jumlah antrian harus berupa bilangan bulat.");
            }
        }
    }

    private static String bacaTeksWajib(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String nilai = scanner.nextLine().trim();
            if (!nilai.isEmpty()) {
                return nilai;
            }
            System.out.println("[PERINGATAN] Input tidak boleh kosong.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== SISTEM REGISTRASI ANTRIAN KLINIK (DINAMIS) ===");
            int jumlah = bacaJumlahAntrian(scanner);
            AntrianBaru[] antrianKlinik = new AntrianBaru[jumlah];
            System.out.println();

            for (int i = 0; i < jumlah; i++) {
                System.out.println("Registrasi Antrian ke-" + (i + 1));
                String noAntrian = bacaTeksWajib(scanner,
                        "Masukkan Nomor Antrian (misal: A-0" + (i + 1) + ") : ");
                String nama = bacaTeksWajib(scanner, "Masukkan Nama Pasien : ");

                antrianKlinik[i] = new AntrianBaru(nama, noAntrian);
                System.out.println();
            }

            System.out.println("=== DAFTAR ANTRIAN PEMERIKSAAN ===");
            for (int i = 0; i < antrianKlinik.length; i++) {
                System.out.println("Urutan " + (i + 1) + " -> [No: " + antrianKlinik[i].nomorAntrian
                        + "] Nama Pasien: " + antrianKlinik[i].namaPasien);
            }
            System.out.println("----------------------------------------");
            System.out.println("Jumlah Total Pasien Mengantre: " + antrianKlinik.length + " orang.");
        }
    }
}
