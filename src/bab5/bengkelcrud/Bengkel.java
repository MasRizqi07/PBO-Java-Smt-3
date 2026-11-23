package bab5.bengkelcrud;

import java.util.ArrayList;

/**
 * Class induk Komposisi (Whole) yang memiliki dan mengelola siklus hidup
 * objek Mekanik dan SukuCadang di dalam ArrayList, lengkap dengan operasi CRUD.
 */
public class Bengkel {
    private String namaBengkel;
    private String alamat;

    // Relasi Komposisi: Bengkel menciptakan dan mengendalikan penuh daftar Mekanik & SukuCadang
    private final ArrayList<Mekanik> daftarMekanik;
    private final ArrayList<SukuCadang> daftarSukuCadang;

    public Bengkel(String namaBengkel, String alamat) {
        this.namaBengkel = namaBengkel;
        this.alamat = alamat;
        this.daftarMekanik = new ArrayList<>();
        this.daftarSukuCadang = new ArrayList<>();
    }

    public String getNamaBengkel() {
        return namaBengkel;
    }

    public String getAlamat() {
        return alamat;
    }

    // Helper DEFAULT (package-private) untuk tampilan konsisten
    static void cetakGaris() {
        System.out.println("----------------------------------------------------------------------------------------------");
    }

    // ======================== CRUD MEKANIK (KOMPOSISI) ========================

    // CREATE: Objek Mekanik dibuat langsung di dalam Bengkel (Komposisi)
    public boolean tambahMekanik(String id, String nama, String spesialisasi, double gaji, String shift) {
        if (cariMekanikById(id) != null) {
            System.out.println("[PERINGATAN] ID Mekanik \"" + id + "\" sudah terdaftar.");
            return false;
        }
        Mekanik mekanikBaru = new Mekanik(id, nama, spesialisasi, gaji, shift);
        daftarMekanik.add(mekanikBaru);
        System.out.println("[INFO] Mekanik " + mekanikBaru.formatIdentitas() + " berhasil ditambahkan ke " + namaBengkel + ".");
        return true;
    }

    // READ: Tampilkan semua mekanik
    public void tampilkanDaftarMekanik() {
        System.out.println("\n=== DAFTAR MEKANIK - " + namaBengkel.toUpperCase() + " ===");
        cetakGaris();
        if (daftarMekanik.isEmpty()) {
            System.out.println("  Belum ada data mekanik.");
        } else {
            for (int i = 0; i < daftarMekanik.size(); i++) {
                daftarMekanik.get(i).tampilkanInfo(i + 1);
            }
        }
        cetakGaris();
        System.out.println("Total Mekanik: " + daftarMekanik.size() + " orang.");
    }

    // READ (Search)
    public Mekanik cariMekanikById(String id) {
        if (id == null) {
            return null;
        }
        for (Mekanik m : daftarMekanik) {
            // Mengakses field protected idPegawai dalam satu package
            if (m.idPegawai.equalsIgnoreCase(id.trim())) {
                return m;
            }
        }
        return null;
    }

    // UPDATE: Ubah data mekanik berdasarkan ID
    public boolean ubahMekanik(String id, String spesialisasiBaru, Double gajiBaru, String shiftBaru, Boolean tersediaBaru) {
        Mekanik target = cariMekanikById(id);
        if (target == null) {
            System.out.println("[PERINGATAN] Mekanik dengan ID \"" + id + "\" tidak ditemukan.");
            return false;
        }
        if (spesialisasiBaru != null && !spesialisasiBaru.trim().isEmpty()) {
            target.setSpesialisasi(spesialisasiBaru);
        }
        if (gajiBaru != null) {
            target.setGaji(gajiBaru);
        }
        if (shiftBaru != null && !shiftBaru.trim().isEmpty()) {
            // Memanggil method default (package-private) aturShift
            target.aturShift(shiftBaru);
        }
        if (tersediaBaru != null) {
            target.setTersedia(tersediaBaru);
        }
        System.out.println("[INFO] Data mekanik " + target.formatIdentitas() + " berhasil diperbarui.");
        return true;
    }

    // DELETE: Hapus mekanik berdasarkan ID
    public boolean hapusMekanik(String id) {
        for (int i = 0; i < daftarMekanik.size(); i++) {
            Mekanik m = daftarMekanik.get(i);
            if (m.idPegawai.equalsIgnoreCase(id.trim())) {
                daftarMekanik.remove(i);
                System.out.println("[INFO] Mekanik " + m.formatIdentitas() + " berhasil dihapus dari sistem.");
                return true;
            }
        }
        System.out.println("[PERINGATAN] Mekanik dengan ID \"" + id + "\" tidak ditemukan.");
        return false;
    }

    // ======================== CRUD SUKU CADANG (KOMPOSISI) ========================

    // CREATE: Objek SukuCadang dibuat langsung di dalam Bengkel (Komposisi)
    public boolean tambahSukuCadang(String kode, String nama, String kategori, int stok, double harga) {
        if (cariSukuCadangByKode(kode) != null) {
            System.out.println("[PERINGATAN] Kode Suku Cadang \"" + kode + "\" sudah terdaftar.");
            return false;
        }
        SukuCadang partBaru = new SukuCadang(kode, nama, kategori, stok, harga);
        daftarSukuCadang.add(partBaru);
        System.out.println("[INFO] Suku cadang \"" + partBaru.getNamaPart() + "\" [" + partBaru.getKodePart() + "] berhasil ditambahkan.");
        return true;
    }

    // READ: Tampilkan semua suku cadang
    public void tampilkanDaftarSukuCadang() {
        System.out.println("\n=== INVENTARIS SUKU CADANG - " + namaBengkel.toUpperCase() + " ===");
        cetakGaris();
        if (daftarSukuCadang.isEmpty()) {
            System.out.println("  Stok suku cadang kosong.");
        } else {
            for (int i = 0; i < daftarSukuCadang.size(); i++) {
                daftarSukuCadang.get(i).tampilkanInfo(i + 1);
            }
        }
        cetakGaris();
        System.out.println("Total Varian Suku Cadang: " + daftarSukuCadang.size() + " item.");
    }

    // READ (Search)
    public SukuCadang cariSukuCadangByKode(String kode) {
        if (kode == null) {
            return null;
        }
        for (SukuCadang sc : daftarSukuCadang) {
            if (sc.getKodePart().equalsIgnoreCase(kode.trim())) {
                return sc;
            }
        }
        return null;
    }

    // UPDATE: Ubah nama, kategori, stok, atau harga suku cadang berdasarkan Kode
    public boolean ubahSukuCadang(String kode, String namaBaru, String kategoriBaru, Integer stokBaru, Double hargaBaru) {
        SukuCadang target = cariSukuCadangByKode(kode);
        if (target == null) {
            System.out.println("[PERINGATAN] Suku cadang dengan kode \"" + kode + "\" tidak ditemukan.");
            return false;
        }
        if (namaBaru != null && !namaBaru.trim().isEmpty()) {
            target.setNamaPart(namaBaru);
        }
        if (kategoriBaru != null && !kategoriBaru.trim().isEmpty()) {
            // Mengakses field default (package-private) kategori
            target.kategori = kategoriBaru.trim();
        }
        if (stokBaru != null) {
            // Memanggil method default (package-private) perbaruiStok
            target.perbaruiStok(stokBaru);
        }
        if (hargaBaru != null) {
            // Memanggil method default (package-private) perbaruiHarga
            target.perbaruiHarga(hargaBaru);
        }
        System.out.println("[INFO] Suku cadang [" + target.getKodePart() + "] berhasil diperbarui.");
        return true;
    }

    // DELETE: Hapus suku cadang berdasarkan Kode
    public boolean hapusSukuCadang(String kode) {
        for (int i = 0; i < daftarSukuCadang.size(); i++) {
            SukuCadang sc = daftarSukuCadang.get(i);
            if (sc.getKodePart().equalsIgnoreCase(kode.trim())) {
                daftarSukuCadang.remove(i);
                System.out.println("[INFO] Suku cadang \"" + sc.getNamaPart() + "\" [" + sc.getKodePart() + "] berhasil dihapus.");
                return true;
            }
        }
        System.out.println("[PERINGATAN] Suku cadang dengan kode \"" + kode + "\" tidak ditemukan.");
        return false;
    }

    // ======================== SIMULASI SIKLUS HIDUP KOMPOSISI ========================

    /**
     * Mendemonstrasikan relasi komposisi: saat Bengkel ditutup/dihancurkan,
     * seluruh objek komponen (Mekanik & SukuCadang) di dalamnya ikut dimusnahkan.
     */
    public void tutupBengkel() {
        int jumlahMekanik = daftarMekanik.size();
        int jumlahPart = daftarSukuCadang.size();
        daftarMekanik.clear();
        daftarSukuCadang.clear();
        System.out.println("\n[KOMPOSISI] " + namaBengkel + " ditutup.");
        System.out.println("[KOMPOSISI] Seluruh " + jumlahMekanik + " data Mekanik dan "
                + jumlahPart + " data SukuCadang di dalamnya otomatis ikut terhapus.");
    }
}
