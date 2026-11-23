package bab6.login;

public class Manajer extends PenggunaRestoran {
    private String pinOtorisasi2FA;

    public Manajer(String username, String password, String namaLengkap, String pinOtorisasi2FA) {
        super(username, password, namaLengkap, "MANAJER");
        this.pinOtorisasi2FA = pinOtorisasi2FA;
    }

    @Override
    public boolean prosesLogin(String inputPassword, String inputPin2FA) {
        if (cekPassword(inputPassword) && this.pinOtorisasi2FA.equals(inputPin2FA)) {
            catatSesiBerhasil();
            System.out.println("[LOGIN MANAJER SUKSES] Otorisasi Penuh diberikan kepada " + namaLengkap);
            return true;
        }
        System.out.println("[LOGIN MANAJER GAGAL] Password atau PIN Otorisasi 2FA ditolak!");
        return false;
    }

    @Override
    public void tampilkanHakAkses() {
        System.out.println("Modul Aktif Manajer: Laporan Laba Rugi, Otorisasi Void Transaksi, dan Manajemen Karyawan.");
    }
}
