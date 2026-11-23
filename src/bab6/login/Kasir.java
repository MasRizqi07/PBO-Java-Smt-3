package bab6.login;

public class Kasir extends PenggunaRestoran {
    private String nomorTerminalPos;

    public Kasir(String username, String password, String namaLengkap, String nomorTerminalPos) {
        super(username, password, namaLengkap, "KASIR");
        this.nomorTerminalPos = nomorTerminalPos;
    }

    @Override
    public boolean prosesLogin(String inputPassword, String inputTerminalPos) {
        if (cekPassword(inputPassword) && this.nomorTerminalPos.equalsIgnoreCase(inputTerminalPos)) {
            catatSesiBerhasil();
            System.out.println("[LOGIN KASIR SUKSES] Selamat bertugas, " + namaLengkap + " di Terminal " + nomorTerminalPos);
            return true;
        }
        System.out.println("[LOGIN KASIR GAGAL] Password atau ID Terminal POS tidak cocok!");
        return false;
    }

    @Override
    public void tampilkanHakAkses() {
        System.out.println("Modul Aktif Kasir: Input Pesanan Pelanggan, Cetak Struk, dan Tutup Kas Harian.");
    }
}
