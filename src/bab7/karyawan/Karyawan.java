package bab7.karyawan;

public abstract class Karyawan {
    private static int totalKaryawan = 0;

    private String namaLengkap;
    private String id;
    private boolean aktif;

    public Karyawan() {
        this("Karyawan Baru", "KRY-000", true);
    }

    public Karyawan(String namaLengkap, String id, boolean aktif) {
        setNamaLengkap(namaLengkap);
        setId(id);
        this.aktif = aktif;
        totalKaryawan++;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public final void setNamaLengkap(String namaLengkap) {
        if (namaLengkap != null && !namaLengkap.trim().isEmpty()) {
            this.namaLengkap = namaLengkap;
        }
    }

    public String getId() {
        return id;
    }

    public final void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        }
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public static int getTotalKaryawan() {
        return totalKaryawan;
    }

    public abstract String nama();

    public abstract String idKaryawan();

    public abstract boolean statusAktif();

    public void tampilkanData() {
        String labelStatus = statusAktif() ? "AKTIF (Bertugas)" : "NON-AKTIF (Cuti/Libur)";
        System.out.printf("ID: %-8s | Nama: %-22s | Status: %s%n",
                idKaryawan(), nama(), labelStatus);
    }

    public void tampilkanData(String departemen) {
        tampilkanData();
        System.out.println("   -> Penempatan Divisi: " + departemen);
    }
}
