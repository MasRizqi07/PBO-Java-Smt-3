package bab5.bengkelcrud;

/**
 * Komponen SukuCadang yang hidup di dalam Bengkel (relasi Komposisi).
 */
public class SukuCadang {
    // PRIVATE: seluruh data inti suku cadang terenkapsulasi
    private String kodePart;
    private String namaPart;
    private int stok;
    private double harga;

    // DEFAULT (package-private): kategori hanya dimodifikasi langsung oleh class di package yang sama
    String kategori;

    public SukuCadang(String kodePart, String namaPart, String kategori, int stok, double harga) {
        this.kodePart = kodePart;
        this.namaPart = namaPart;
        this.kategori = (kategori == null || kategori.trim().isEmpty()) ? "Umum" : kategori.trim();
        this.stok = Math.max(0, stok);
        this.harga = Math.max(0.0, harga);
    }

    public String getKodePart() {
        return kodePart;
    }

    public String getNamaPart() {
        return namaPart;
    }

    public void setNamaPart(String namaPart) {
        if (namaPart != null && !namaPart.trim().isEmpty()) {
            this.namaPart = namaPart.trim();
        }
    }

    public String getKategori() {
        return kategori;
    }

    public int getStok() {
        return stok;
    }

    public double getHarga() {
        return harga;
    }

    // DEFAULT (package-private) method: pembaruan stok & harga dikelola oleh Bengkel
    void perbaruiStok(int stokBaru) {
        if (stokBaru >= 0) {
            this.stok = stokBaru;
        }
    }

    void perbaruiHarga(double hargaBaru) {
        if (hargaBaru >= 0) {
            this.harga = hargaBaru;
        }
    }

    public void tampilkanInfo(int nomorUrut) {
        System.out.printf("  %d. [%-6s] %-22s | Kategori: %-12s | Stok: %3d unit | Harga: Rp %,.2f%n",
                nomorUrut, kodePart, namaPart, kategori, stok, harga);
    }
}
