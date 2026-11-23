package bab3;

import java.util.Scanner;

// Modul Praktikum PBO - Bab III: Soal No. 4
public class Antrian {
    String namaPasien;
    String nomorAntrian;

    public Antrian(String namaPasien, String nomorAntrian) {
        this.namaPasien = namaPasien;
        this.nomorAntrian = nomorAntrian;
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
            Antrian[] antrianKlinik = new Antrian[4];

            System.out.println("=== SISTEM REGISTRASI ANTRIAN KLINIK ===");
            for (int i = 0; i < 4; i++) {
                System.out.println("Registrasi Antrian ke-" + (i + 1));
                String noAntrian = bacaTeksWajib(scanner,
                        "Masukkan Nomor Antrian (misal: A-0" + (i + 1) + ") : ");
                String nama = bacaTeksWajib(scanner, "Masukkan Nama Pasien : ");

                antrianKlinik[i] = new Antrian(nama, noAntrian);
                System.out.println();
            }

            // Tahap Output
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
