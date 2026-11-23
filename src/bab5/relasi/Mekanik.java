package bab5.relasi;

public class Mekanik {
    private String idMekanik;
    private String namaMekanik;
    private String spesialisasi;

    public Mekanik(String idMekanik, String namaMekanik, String spesialisasi) {
        this.idMekanik = idMekanik;
        this.namaMekanik = namaMekanik;
        this.spesialisasi = spesialisasi;
    }

    public String getIdMekanik() {
        return idMekanik;
    }

    public void setIdMekanik(String idMekanik) {
        this.idMekanik = idMekanik;
    }

    public String getNamaMekanik() {
        return namaMekanik;
    }

    public void setNamaMekanik(String namaMekanik) {
        this.namaMekanik = namaMekanik;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        this.spesialisasi = spesialisasi;
    }

    public void perbaikiKendaraan(Pelanggan pelanggan) {
        System.out.println("[PROSES SERVIS] Mekanik " + this.namaMekanik + " (" + this.spesialisasi +
                ") sedang menangani kendaraan milik " + pelanggan.getNamaPelanggan() +
                " dengan kendala: \"" + pelanggan.getKeluhan() + "\"");
    }
}
