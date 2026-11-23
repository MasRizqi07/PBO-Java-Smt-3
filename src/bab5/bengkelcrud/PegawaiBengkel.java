package bab5.bengkelcrud;

/**
 * Superclass untuk mendemonstrasikan seluruh Access Modifier Java:
 * - public    : class, constructor, getter/setter, dan method umum
 * - protected : idPegawai, nama, dan formatIdentitas() (diakses subclass Mekanik & satu package)
 * - default   : shiftKerja dan aturShift() (hanya dapat diakses dalam package bab5.bengkelcrud)
 * - private   : gaji dan validasiDanSimpanGaji() (terenkapsulasi ketat hanya di class ini)
 */
public class PegawaiBengkel {
    // PROTECTED: dapat diakses langsung oleh subclass (Mekanik) dan class satu package
    protected String idPegawai;
    protected String nama;

    // DEFAULT (package-private): hanya dapat diakses oleh class di package bab5.bengkelcrud
    String shiftKerja;

    // PRIVATE: hanya dapat diakses di dalam class PegawaiBengkel
    private double gaji;

    public PegawaiBengkel(String idPegawai, String nama, double gaji, String shiftKerja) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.shiftKerja = (shiftKerja == null || shiftKerja.trim().isEmpty()) ? "Pagi" : shiftKerja.trim();
        validasiDanSimpanGaji(gaji);
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        } else {
            System.out.println("[PERINGATAN] Nama pegawai tidak boleh kosong.");
        }
    }

    public double getGaji() {
        return gaji;
    }

    public void setGaji(double gaji) {
        validasiDanSimpanGaji(gaji);
    }

    // PRIVATE helper untuk menghindari pemanggilan method overridable dari constructor
    private void validasiDanSimpanGaji(double gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            System.out.println("[PERINGATAN] Gaji tidak boleh negatif! Nilai diset ke Rp 0,00.");
            this.gaji = 0;
        }
    }

    // DEFAULT (package-private) method: hanya bisa dipanggil oleh class dalam package ini (mis. Bengkel)
    void aturShift(String shiftBaru) {
        if (shiftBaru != null && !shiftBaru.trim().isEmpty()) {
            this.shiftKerja = shiftBaru.trim();
        }
    }

    public String getShiftKerja() {
        return shiftKerja;
    }

    // PROTECTED method: diwariskan & dipakai langsung oleh subclass Mekanik
    protected String formatIdentitas() {
        return "[" + idPegawai + "] " + nama;
    }
}
