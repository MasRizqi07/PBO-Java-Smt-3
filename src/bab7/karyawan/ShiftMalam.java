package bab7.karyawan;

public class ShiftMalam extends Karyawan {
    private static final String JAM_SHIFT_MALAM = "22:00 - 06:00 WIB";
    private double tunjanganMalam;

    public ShiftMalam(String namaLengkap, String id, boolean aktif, double tunjanganMalam) {
        super(namaLengkap, id, aktif);
        this.tunjanganMalam = tunjanganMalam;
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
        System.out.print("[SHIFT MALAM | " + JAM_SHIFT_MALAM + "] ");
        super.tampilkanData();
        System.out.printf("   -> Tunjangan Shift Malam: Rp %,.2f%n", tunjanganMalam);
    }
}
