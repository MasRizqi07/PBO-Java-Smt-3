package bab7.karyawan;

public class ShiftPagi extends Karyawan {
    private static final String JAM_SHIFT_PAGI = "07:00 - 15:00 WIB";
    private String areaTugas;

    public ShiftPagi(String namaLengkap, String id, boolean aktif, String areaTugas) {
        super(namaLengkap, id, aktif);
        this.areaTugas = areaTugas;
    }

    @Override
    public String nama() {
        return getNamaLengkap();
    }

    @Override
    public String idKaryawan() {
        return getId();
    }

    @Override
    public boolean statusAktif() {
        return isAktif();
    }

    @Override
    public void tampilkanData() {
        System.out.print("[SHIFT PAGI  | " + JAM_SHIFT_PAGI + "] ");
        super.tampilkanData();
        System.out.println("   -> Area Tugas: " + areaTugas);
    }
}
