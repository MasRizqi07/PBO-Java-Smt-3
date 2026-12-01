package studikasus.TokoSembako;

public class Driver {
    private String idDriver;
    private String namaDriver;
    private String jenisArmada;
    private String platNomor;

    public Driver(String idDriver, String namaDriver, String jenisArmada, String platNomor) {
        this.idDriver = idDriver;
        this.namaDriver = namaDriver;
        this.jenisArmada = jenisArmada;
        this.platNomor = platNomor;
    }

    public String getIdDriver() {
        return idDriver;
    }

    public String getNamaDriver() {
        return namaDriver;
    }

    public String getJenisArmada() {
        return jenisArmada;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public void antarMuatan(String asal, String tujuan, String keteranganBarang) {
        System.out.println("[DRIVER] " + namaDriver + " (" + jenisArmada + " - " + platNomor + ")");
        System.out.println("         Mengantar : " + keteranganBarang);
        System.out.println("         Rute      : " + asal + " ---> " + tujuan);
    }
}
