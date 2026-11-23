package bab5.komposisi;

import java.util.ArrayList;

class SukuCadang {
    private String kodePart;
    private String namaPart;
    private int stok;
    private double harga;

    public SukuCadang(String kodePart, String namaPart, int stok, double harga) {
        this.kodePart = kodePart;
        this.namaPart = namaPart;
        this.stok = stok;
        this.harga = harga;
    }

    public void infoPart() {
        System.out.printf("  - [%s] %-18s | Stok: %2d unit | Harga: Rp %,.2f%n",
                kodePart, namaPart, stok, harga);
    }
}

public class BengkelKomposisi {
    private String namaBengkel;
    private ArrayList<SukuCadang> inventarisPart;

    public BengkelKomposisi(String namaBengkel) {
        this.namaBengkel = namaBengkel;
        this.inventarisPart = new ArrayList<>();
    }

    public void pasokSukuCadang(String kode, String nama, int stok, double harga) {
        SukuCadang partBaru = new SukuCadang(kode, nama, stok, harga);
        this.inventarisPart.add(partBaru);
    }

    public void tampilkanInventaris() {
        System.out.println("=== INVENTARIS SUKU CADANG " + namaBengkel.toUpperCase() + " ===");
        if (inventarisPart.isEmpty()) {
            System.out.println("Stok suku cadang kosong.");
            return;
        }
        for (SukuCadang sc : inventarisPart) {
            sc.infoPart();
        }
        System.out.println("Total Item: " + inventarisPart.size() + " varian suku cadang.");
        System.out.println("------------------------------------------------------------");
    }

    public static void main(String[] args) {
        BengkelKomposisi bengkelPusat = new BengkelKomposisi("Bengkel Sentosa Motor");
        bengkelPusat.pasokSukuCadang("PRT-01", "Kampas Rem Depan", 15, 85000.0);
        bengkelPusat.pasokSukuCadang("PRT-02", "Oli Mesin 10W-40", 30, 65000.0);
        bengkelPusat.pasokSukuCadang("PRT-03", "Busi Iridium", 20, 45000.0);

        bengkelPusat.tampilkanInventaris();

        System.out.println("\n[SIMULASI] Bengkel Sentosa Motor ditutup dan objek dihapus (dibuat null)...");
        bengkelPusat = null;
        System.gc();

        if (bengkelPusat == null) {
            System.out.println(
                    "[STATUS] Objek Bengkel berhasil dihapus. Seluruh data SukuCadang di dalamnya otomatis ikut hilang dari memori.");
        }
    }
}
