package bab5.asosiasi;

public class Mekanik {
    private String idMekanik;
    private String nama;
    private String keahlian;

    public Mekanik(String idMekanik, String nama, String keahlian) {
        this.idMekanik = idMekanik;
        this.nama = nama;
        this.keahlian = keahlian;
    }

    public String getIdMekanik() {
        return idMekanik;
    }

    public String getNama() {
        return nama;
    }

    public String getKeahlian() {
        return keahlian;
    }
}
