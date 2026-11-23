package bab6.login;

public class PenggunaRestoran {
    private static int jumlahSesiAktif = 0;

    private String username;
    private String password;
    protected String namaLengkap;
    protected String peran;

    public PenggunaRestoran() {
        this("guest", "123456", "Tamu Restoran", "GUEST");
    }

    public PenggunaRestoran(String username, String password, String namaLengkap, String peran) {
        this.username = username;
        setPassword(password);
        this.namaLengkap = namaLengkap;
        this.peran = peran;
    }

    public String getUsername() {
        return username;
    }

    protected boolean cekPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    public final void setPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.password = password;
        } else {
            this.password = "default123";
        }
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getPeran() {
        return peran;
    }

    public static void catatSesiBerhasil() {
        jumlahSesiAktif++;
    }

    public static int getJumlahSesiAktif() {
        return jumlahSesiAktif;
    }

    // Method yang akan di-override oleh masing-masing jenis pengguna
    public boolean prosesLogin(String inputPassword, String kredensialTambahan) {
        return cekPassword(inputPassword);
    }

    public void tampilkanHakAkses() {
        System.out.println("Hak akses standar pengguna sistem.");
    }
}
