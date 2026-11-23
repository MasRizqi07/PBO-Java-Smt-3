package bab5.bengkelcrud;

/**
 * Subclass Mekanik yang mewarisi PegawaiBengkel.
 * Objek Mekanik diciptakan dan dikelola di dalam Bengkel (relasi Komposisi).
 */
public class Mekanik extends PegawaiBengkel {
    // PRIVATE: atribut khusus milik Mekanik
    private String spesialisasi;

    // DEFAULT (package-private): status ketersediaan hanya dikelola internal package
    boolean tersedia;

    public Mekanik(String idMekanik, String nama, String spesialisasi, double gaji, String shiftKerja) {
        super(idMekanik, nama, gaji, shiftKerja);
        this.spesialisasi = spesialisasi;
        this.tersedia = true;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        if (spesialisasi != null && !spesialisasi.trim().isEmpty()) {
            this.spesialisasi = spesialisasi.trim();
        } else {
            System.out.println("[PERINGATAN] Spesialisasi tidak boleh kosong.");
        }
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public void tampilkanInfo(int nomorUrut) {
        // Mengakses formatIdentitas() (protected), shiftKerja (default), dan getGaji() (public untuk private field)
        String status = tersedia ? "Tersedia" : "Sedang Servis";
        System.out.printf("  %d. %-25s | Spesialisasi: %-22s | Shift: %-6s | Gaji: Rp %,.2f | Status: %s%n",
                nomorUrut, formatIdentitas(), spesialisasi, shiftKerja, getGaji(), status);
    }
}
