package bab7.transportasi;

public abstract class Transportasi {
    private static int totalArmada = 0;

    // Atribut sesuai soal dengan proteksi encapsulation
    protected String nama;
    protected int kapasitas;
    private double jarakTempuhKm;

    public Transportasi() {
        this("Armada Umum", 1, 1.0);
    }

    public Transportasi(String nama, int kapasitas, double jarakTempuhKm) {
        this.nama = nama;
        setKapasitas(kapasitas);
        setJarakTempuhKm(jarakTempuhKm);
        totalArmada++;
    }

    public String getNama() {
        return nama;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public final void setKapasitas(int kapasitas) {
        this.kapasitas = (kapasitas > 0) ? kapasitas : 1;
    }

    public double getJarakTempuhKm() {
        return jarakTempuhKm;
    }

    public final void setJarakTempuhKm(double jarakTempuhKm) {
        this.jarakTempuhKm = (jarakTempuhKm > 0) ? jarakTempuhKm : 1.0;
    }

    public static int getTotalArmada() {
        return totalArmada;
    }

    // Bab VII: Method abstract yang wajib diimplementasikan subclass
    public abstract void caraPemesanan();
    public abstract double hitungTarif();

    // Bab VI: Method Overloading pada abstract class
    public double hitungTarif(double persenDiskon) {
        double tarifNormal = hitungTarif();
        return tarifNormal - (tarifNormal * (persenDiskon / 100.0));
    }

    // Method non-abstract untuk merangkum informasi
    public void tampilkanRincian() {
        System.out.println("Armada       : " + nama + " (Kapasitas: " + kapasitas + " penumpang)");
        System.out.printf("Jarak Tempuh : %.1f km%n", jarakTempuhKm);
        caraPemesanan();
        System.out.printf("Total Tarif  : Rp %,.2f%n", hitungTarif());
    }
}
