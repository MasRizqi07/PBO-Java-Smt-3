package bab6.login;

public class Koki extends PenggunaRestoran {
    private String kodeStasiunDapur;

    public Koki(String username, String password, String namaLengkap, String kodeStasiunDapur) {
        super(username, password, namaLengkap, "KOKI");
        this.kodeStasiunDapur = kodeStasiunDapur;
    }

    @Override
    public boolean prosesLogin(String inputPassword, String inputStasiun) {
        if (cekPassword(inputPassword) && this.kodeStasiunDapur.equalsIgnoreCase(inputStasiun)) {
            catatSesiBerhasil();
            System.out.println("[LOGIN KOKI SUKSES] Chef " + namaLengkap + " terhubung ke Kitchen Display (" + kodeStasiunDapur + ")");
            return true;
        }
        System.out.println("[LOGIN KOKI GAGAL] Password atau Kode Stasiun Dapur salah!");
        return false;
    }

    @Override
    public void tampilkanHakAkses() {
        System.out.println("Modul Aktif Koki: Antrean Pesanan Masuk, Update Status Masak, dan Cek Stok Bahan.");
    }
}
