package studikasus.sistemakademik;

// Studi Kasus Akademik - Slide 8-19 P4 (File 1/5)
public class Pengguna {
    private String nama;

    public Pengguna(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void tampilkanInfo() {
        System.out.println("Nama      : " + nama);
    }
}
