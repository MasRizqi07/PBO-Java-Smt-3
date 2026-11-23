package bab4;

import java.util.ArrayList;

public class PerpustakaanArrayList {
    public static void main(String[] args) {
        ArrayList<String> daftarBuku = new ArrayList<>();

        daftarBuku.add("Pemrograman Berorientasi Objek dengan Java");
        daftarBuku.add("Struktur Data dan Algoritma");
        daftarBuku.add("Rekayasa Perangkat Lunak Modern");
        daftarBuku.add("Jaringan Komputer dan Komunikasi Data");

        System.out.println("=== DAFTAR AWAL BUKU PERPUSTAKAAN ===");
        tampilkanBuku(daftarBuku);

        String bukuDihapus = "Struktur Data dan Algoritma";
        if (daftarBuku.contains(bukuDihapus)) {
            daftarBuku.remove(bukuDihapus);
            System.out.println("\n[INFO] Buku \"" + bukuDihapus + "\" berhasil dihapus (tidak tersedia).");
        } else {
            System.out.println("\n[PERINGATAN] Buku tidak ditemukan di dalam sistem.");
        }

        System.out.println("\n=== DAFTAR BUKU TERKINI PERPUSTAKAAN ===");
        tampilkanBuku(daftarBuku);
    }

    public static void tampilkanBuku(ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("Daftar buku kosong.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
        System.out.println("Total Koleksi: " + list.size() + " judul buku.");
    }
}
