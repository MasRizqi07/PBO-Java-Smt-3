package bab4;

import java.util.HashMap;

public class KelolaAnggotaHashMap {
    public static void main(String[] args) {
        HashMap<String, String> dataAnggota = new HashMap<>();

        System.out.println("=== SISTEM KELOLA DATA ANGGOTA PERPUSTAKAAN ===");

        dataAnggota.put("LIB-001", "Ahmad Rizqi Mubarok");
        dataAnggota.put("LIB-002", "Dimas Satria Utama");
        dataAnggota.put("LIB-003", "Siti Nur Haliza");
        dataAnggota.put("LIB-004", "Farrel Ardiansyah");
        System.out.println("Pendaftaran anggota berhasil. Jumlah total: " + dataAnggota.size());

        String idCari = "LIB-001";
        String namaDitemukan = dataAnggota.get(idCari);
        System.out.println("\n--- PENCARIAN ANGGOTA ---");
        if (namaDitemukan != null) {
            System.out.println("Data Ditemukan -> ID: " + idCari + " | Nama: " + namaDitemukan);
        } else {
            System.out.println("Data dengan ID " + idCari + " tidak ditemukan.");
        }

        String idHapus = "LIB-003";
        System.out.println("\n--- PENGHAPUSAN ANGGOTA ---");
        if (dataAnggota.containsKey(idHapus)) {
            String namaTerhapus = dataAnggota.remove(idHapus);
            System.out.println(
                    "Anggota atas nama \"" + namaTerhapus + "\" (ID: " + idHapus + ") telah dihapus dari sistem.");
        }

        System.out.println("\n--- DAFTAR ANGGOTA AKTIF ---");
        for (String key : dataAnggota.keySet()) {
            System.out.println("ID Anggota: " + key + " | Nama Lengkap: " + dataAnggota.get(key));
        }
        System.out.println("Total Anggota Aktif: " + dataAnggota.size() + " orang.");
    }
}
