package bab7.karyawan;

import java.util.ArrayList;
import java.util.Scanner;

public class MainKaryawan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

        daftarKaryawan.add(new ShiftPagi("Ahmad Rizqi Mubarok", "KRY-101", true, "Server & Jaringan Lab"));
        daftarKaryawan.add(new ShiftPagi("Dimas Satria Utama", "KRY-102", false, "Front Desk Layanan"));
        daftarKaryawan.add(new ShiftMalam("Farrel Rizna Afrizal", "KRY-201", true, 150000.0));

        System.out.print("Tambah data karyawan baru? (y/n): ");
        String pilih = scanner.nextLine();

        if (pilih.equalsIgnoreCase("y")) {
            System.out.print("Jenis Shift (1. Shift Pagi | 2. Shift Malam): ");
            int jenisShift = scanner.nextInt();
            scanner.nextLine(); // Bersihkan buffer newline

            System.out.print("Nama Karyawan : ");
            String nama = scanner.nextLine();
            System.out.print("ID Karyawan   : ");
            String id = scanner.nextLine();
            System.out.print("Status Aktif? (true/false): ");
            Boolean aktif = scanner.nextBoolean(); // Wrapper Class Boolean
            scanner.nextLine();

            if (jenisShift == 1) {
                System.out.print("Area Tugas    : ");
                String area = scanner.nextLine();
                daftarKaryawan.add(new ShiftPagi(nama, id, aktif, area));
            } else {
                System.out.print("Tunjangan Malam (Rp): ");
                double tunjangan = scanner.nextDouble();
                scanner.nextLine();
                daftarKaryawan.add(new ShiftMalam(nama, id, aktif, tunjangan));
            }
        }

        System.out.println("\n===========================================================================");
        System.out.println("                    DAFTAR JADWAL & STATUS SHIFT KARYAWAN                  ");
        System.out.println("===========================================================================");
        for (Karyawan k : daftarKaryawan) {
            k.tampilkanData();
            System.out.println("---------------------------------------------------------------------------");
        }
        System.out.println("Total Seluruh Karyawan Terdaftar: " + Karyawan.getTotalKaryawan() + " orang.");
        scanner.close();
    }
}
