package bab5.bengkelcrud;

import java.util.Scanner;

/**
 * Program utama interaktif berbasis Console I/O untuk mengelola data
 * Bengkel Mekanik (ArrayList + Komposisi + CRUD + 4 Access Modifiers).
 */
public class MainBengkelCRUD {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        Bengkel bengkel = new Bengkel("Bengkel Maju Jaya ITATS", "Jl. Arief Rahman Hakim No. 100, Surabaya");
        isiDataAwal(bengkel);

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenu(bengkel);
            int pilihan = bacaIntRentang("Pilih menu (0-10): ", 0, 10);

            switch (pilihan) {
                case 1 -> menuTambahMekanik(bengkel);
                case 2 -> bengkel.tampilkanDaftarMekanik();
                case 3 -> menuUbahMekanik(bengkel);
                case 4 -> menuHapusMekanik(bengkel);
                case 5 -> menuTambahSukuCadang(bengkel);
                case 6 -> bengkel.tampilkanDaftarSukuCadang();
                case 7 -> menuUbahSukuCadang(bengkel);
                case 8 -> menuHapusSukuCadang(bengkel);
                case 9 -> menuCariData(bengkel);
                case 10 -> menuTutupBengkel(bengkel);
                case 0 -> {
                    System.out.println(
                            "\n[INFO] Terima kasih telah menggunakan sistem " + bengkel.getNamaBengkel() + ".");
                    berjalan = false;
                }
                default -> System.out.println("[PERINGATAN] Pilihan menu tidak dikenali.");
            }
        }
        SCANNER.close();
    }

    private static void isiDataAwal(Bengkel bengkel) {
        System.out.println("=== INISIALISASI DATA AWAL BENGKEL ===");
        bengkel.tambahMekanik("MEK-01", "Ahmad Rizqi", "Kelistrikan & ECU", 4500000.0, "Pagi");
        bengkel.tambahMekanik("MEK-02", "Budi Santoso", "Mesin & Transmisi", 4200000.0, "Siang");
        bengkel.tambahSukuCadang("PRT-01", "Kampas Rem Depan", "Pengereman", 15, 85000.0);
        bengkel.tambahSukuCadang("PRT-02", "Oli Mesin 10W-40", "Pelumas", 30, 65000.0);
    }

    private static void tampilkanMenu(Bengkel bengkel) {
        System.out.println("\n==================================================");
        System.out.println("  SISTEM CRUD " + bengkel.getNamaBengkel().toUpperCase());
        System.out.println("  Alamat: " + bengkel.getAlamat());
        System.out.println("==================================================");
        System.out.println("  [DATA MEKANIK - ArrayList & Komposisi]");
        System.out.println("   1. Tambah Mekanik (Create)");
        System.out.println("   2. Tampilkan Daftar Mekanik (Read)");
        System.out.println("   3. Ubah Data Mekanik (Update)");
        System.out.println("   4. Hapus Mekanik (Delete)");
        System.out.println("  [DATA SUKU CADANG - ArrayList & Komposisi]");
        System.out.println("   5. Tambah Suku Cadang (Create)");
        System.out.println("   6. Tampilkan Inventaris Suku Cadang (Read)");
        System.out.println("   7. Ubah Data Suku Cadang (Update)");
        System.out.println("   8. Hapus Suku Cadang (Delete)");
        System.out.println("  [LAINNYA]");
        System.out.println("   9. Cari Mekanik / Suku Cadang");
        System.out.println("  10. Simulasi Tutup Bengkel (Hapus Semua Komposisi)");
        System.out.println("   0. Keluar");
        System.out.println("==================================================");
    }

    // ======================== HANDLER MENU MEKANIK ========================

    private static void menuTambahMekanik(Bengkel bengkel) {
        System.out.println("\n--- TAMBAH MEKANIK BARU ---");
        String id = bacaTeksWajib("Masukkan ID Mekanik (misal MEK-03) : ");
        String nama = bacaTeksWajib("Masukkan Nama Mekanik             : ");
        String spesialisasi = bacaTeksWajib("Masukkan Spesialisasi             : ");
        double gaji = bacaDoubleNonNegatif("Masukkan Gaji (Rp)                : ");
        String shift = bacaTeksWajib("Masukkan Shift Kerja (Pagi/Siang) : ");
        bengkel.tambahMekanik(id, nama, spesialisasi, gaji, shift);
    }

    private static void menuUbahMekanik(Bengkel bengkel) {
        System.out.println("\n--- UBAH DATA MEKANIK ---");
        bengkel.tampilkanDaftarMekanik();
        String id = bacaTeksWajib("Masukkan ID Mekanik yang akan diubah: ");
        Mekanik m = bengkel.cariMekanikById(id);
        if (m == null) {
            System.out.println("[PERINGATAN] Mekanik dengan ID \"" + id + "\" tidak ditemukan.");
            return;
        }
        System.out.println("(Tekan Enter tanpa mengetik jika nilai tidak ingin diubah)");
        String spesialisasiBaru = bacaTeksOpsional("Spesialisasi baru [" + m.getSpesialisasi() + "]: ");
        Double gajiBaru = bacaDoubleOpsional("Gaji baru [" + m.getGaji() + "]: ");
        String shiftBaru = bacaTeksOpsional("Shift baru [" + m.getShiftKerja() + "]: ");
        Boolean statusBaru = bacaStatusMekanikOpsional(m.isTersedia());

        bengkel.ubahMekanik(id, spesialisasiBaru, gajiBaru, shiftBaru, statusBaru);
    }

    private static void menuHapusMekanik(Bengkel bengkel) {
        System.out.println("\n--- HAPUS DATA MEKANIK ---");
        bengkel.tampilkanDaftarMekanik();
        String id = bacaTeksWajib("Masukkan ID Mekanik yang akan dihapus: ");
        bengkel.hapusMekanik(id);
    }

    // ======================== HANDLER MENU SUKU CADANG ========================

    private static void menuTambahSukuCadang(Bengkel bengkel) {
        System.out.println("\n--- TAMBAH SUKU CADANG BARU ---");
        String kode = bacaTeksWajib("Masukkan Kode Part (misal PRT-03) : ");
        String nama = bacaTeksWajib("Masukkan Nama Suku Cadang         : ");
        String kategori = bacaTeksWajib("Masukkan Kategori                 : ");
        int stok = bacaIntNonNegatif("Masukkan Jumlah Stok              : ");
        double harga = bacaDoubleNonNegatif("Masukkan Harga Satuan (Rp)        : ");
        bengkel.tambahSukuCadang(kode, nama, kategori, stok, harga);
    }

    private static void menuUbahSukuCadang(Bengkel bengkel) {
        System.out.println("\n--- UBAH DATA SUKU CADANG ---");
        bengkel.tampilkanDaftarSukuCadang();
        String kode = bacaTeksWajib("Masukkan Kode Part yang akan diubah: ");
        SukuCadang sc = bengkel.cariSukuCadangByKode(kode);
        if (sc == null) {
            System.out.println("[PERINGATAN] Suku cadang dengan kode \"" + kode + "\" tidak ditemukan.");
            return;
        }
        System.out.println("(Tekan Enter tanpa mengetik jika nilai tidak ingin diubah)");
        String namaBaru = bacaTeksOpsional("Nama baru [" + sc.getNamaPart() + "]: ");
        String kategoriBaru = bacaTeksOpsional("Kategori baru [" + sc.getKategori() + "]: ");
        Integer stokBaru = bacaIntOpsional("Stok baru [" + sc.getStok() + "]: ");
        Double hargaBaru = bacaDoubleOpsional("Harga baru [" + sc.getHarga() + "]: ");

        bengkel.ubahSukuCadang(kode, namaBaru, kategoriBaru, stokBaru, hargaBaru);
    }

    private static void menuHapusSukuCadang(Bengkel bengkel) {
        System.out.println("\n--- HAPUS DATA SUKU CADANG ---");
        bengkel.tampilkanDaftarSukuCadang();
        String kode = bacaTeksWajib("Masukkan Kode Part yang akan dihapus: ");
        bengkel.hapusSukuCadang(kode);
    }

    // ======================== HANDLER CARI & KOMPOSISI ========================

    private static void menuCariData(Bengkel bengkel) {
        System.out.println("\n--- PENCARIAN DATA ---");
        System.out.println("1. Cari Mekanik berdasarkan ID");
        System.out.println("2. Cari Suku Cadang berdasarkan Kode");
        int tipe = bacaIntRentang("Pilih jenis pencarian (1-2): ", 1, 2);
        if (tipe == 1) {
            String id = bacaTeksWajib("Masukkan ID Mekanik: ");
            Mekanik m = bengkel.cariMekanikById(id);
            if (m != null) {
                System.out.println("[DITEMUKAN]");
                m.tampilkanInfo(1);
            } else {
                System.out.println("[INFO] Mekanik dengan ID \"" + id + "\" tidak ditemukan.");
            }
        } else {
            String kode = bacaTeksWajib("Masukkan Kode Suku Cadang: ");
            SukuCadang sc = bengkel.cariSukuCadangByKode(kode);
            if (sc != null) {
                System.out.println("[DITEMUKAN]");
                sc.tampilkanInfo(1);
            } else {
                System.out.println("[INFO] Suku cadang dengan kode \"" + kode + "\" tidak ditemukan.");
            }
        }
    }

    private static void menuTutupBengkel(Bengkel bengkel) {
        String konfirmasi = bacaTeksWajib("Yakin ingin menutup bengkel dan menghapus seluruh data komponen? (y/n): ");
        if (konfirmasi.equalsIgnoreCase("y") || konfirmasi.equalsIgnoreCase("ya")) {
            bengkel.tutupBengkel();
        } else {
            System.out.println("[INFO] Penutupan bengkel dibatalkan.");
        }
    }

    // ======================== HELPER VALIDASI INPUT (PRIVATE)
    // ========================

    private static String bacaTeksWajib(String prompt) {
        while (true) {
            System.out.print(prompt);
            String nilai = SCANNER.nextLine().trim();
            if (!nilai.isEmpty()) {
                return nilai;
            }
            System.out.println("[PERINGATAN] Input tidak boleh kosong.");
        }
    }

    private static String bacaTeksOpsional(String prompt) {
        System.out.print(prompt);
        String nilai = SCANNER.nextLine().trim();
        return nilai.isEmpty() ? null : nilai;
    }

    private static int bacaIntRentang(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String masukan = SCANNER.nextLine().trim();
            try {
                int angka = Integer.parseInt(masukan);
                if (angka >= min && angka <= max) {
                    return angka;
                }
                System.out.println("[PERINGATAN] Masukkan angka antara " + min + " sampai " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa bilangan bulat.");
            }
        }
    }

    private static int bacaIntNonNegatif(String prompt) {
        while (true) {
            System.out.print(prompt);
            String masukan = SCANNER.nextLine().trim();
            try {
                int angka = Integer.parseInt(masukan);
                if (angka >= 0) {
                    return angka;
                }
                System.out.println("[PERINGATAN] Nilai tidak boleh negatif.");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa bilangan bulat.");
            }
        }
    }

    private static Integer bacaIntOpsional(String prompt) {
        while (true) {
            System.out.print(prompt);
            String masukan = SCANNER.nextLine().trim();
            if (masukan.isEmpty()) {
                return null;
            }
            try {
                int angka = Integer.parseInt(masukan);
                if (angka >= 0) {
                    return angka;
                }
                System.out.println("[PERINGATAN] Nilai tidak boleh negatif.");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa bilangan bulat.");
            }
        }
    }

    private static double bacaDoubleNonNegatif(String prompt) {
        while (true) {
            System.out.print(prompt);
            String masukan = SCANNER.nextLine().trim().replace(',', '.');
            try {
                double angka = Double.parseDouble(masukan);
                if (Double.isFinite(angka) && angka >= 0) {
                    return angka;
                }
                System.out.println("[PERINGATAN] Nilai harus berupa angka >= 0.");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa angka yang valid.");
            }
        }
    }

    private static Double bacaDoubleOpsional(String prompt) {
        while (true) {
            System.out.print(prompt);
            String masukan = SCANNER.nextLine().trim();
            if (masukan.isEmpty()) {
                return null;
            }
            try {
                double angka = Double.parseDouble(masukan.replace(',', '.'));
                if (Double.isFinite(angka) && angka >= 0) {
                    return angka;
                }
                System.out.println("[PERINGATAN] Nilai harus berupa angka >= 0.");
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input harus berupa angka yang valid.");
            }
        }
    }

    private static Boolean bacaStatusMekanikOpsional(boolean statusSekarang) {
        String label = statusSekarang ? "Tersedia" : "Sedang Servis";
        while (true) {
            System.out.print("Status tersedia (y/n) [" + label + "]: ");
            String masukan = SCANNER.nextLine().trim();
            if (masukan.isEmpty()) {
                return null;
            }
            if (masukan.equalsIgnoreCase("y") || masukan.equalsIgnoreCase("ya")) {
                return true;
            }
            if (masukan.equalsIgnoreCase("n") || masukan.equalsIgnoreCase("tidak")) {
                return false;
            }
            System.out.println("[PERINGATAN] Ketik 'y', 'n', atau Enter untuk melewati.");
        }
    }
}
