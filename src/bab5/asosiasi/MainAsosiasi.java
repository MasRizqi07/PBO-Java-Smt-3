package bab5.asosiasi;

public class MainAsosiasi {
    public static void main(String[] args) {
        Mekanik m1 = new Mekanik("MEK-01", "Ahmad Rizqi", "Kelistrikan & ECU");
        Mekanik m2 = new Mekanik("MEK-02", "Bambang Pamungkas", "Tune Up & Overhaul");
        Mekanik m3 = new Mekanik("MEK-03", "Hendro Wijaya", "Spooring & Balancing");

        Bengkel bengkelJaya = new Bengkel("Bengkel Motor Jaya ITATS", "Jl. Arief Rahman Hakim No. 100, Surabaya");

        bengkelJaya.tugaskanMekanik(m1);
        bengkelJaya.tugaskanMekanik(m2);
        bengkelJaya.tugaskanMekanik(m3);

        bengkelJaya.tampilkanMekanikBertugas();
    }
}
