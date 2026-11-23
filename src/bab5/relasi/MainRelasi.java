package bab5.relasi;

public class MainRelasi {
    public static void main(String[] args) {
        Mekanik mekanik1 = new Mekanik("MK-001", "Ahmad Rizqi Mubarok", "Kelistrikan & Mesin Injeksi");
        Mekanik mekanik2 = new Mekanik("MK-002", "Bambang Santoso", "Sistem Pengereman & Kaki-kaki");

        Pelanggan pelanggan1 = new Pelanggan("CUST-101", "Dimas Satria", "L 1945 DEV", "Mesin brebet saat RPM tinggi");
        Pelanggan pelanggan2 = new Pelanggan("CUST-102", "Farrel Ardiansyah", "W 2026 JKT",
                "Kampas rem bunyi berdecit tajam");

        pelanggan1.setMekanik(mekanik1);
        pelanggan2.setMekanik(mekanik2);

        pelanggan1.cetakNotaServis();
        pelanggan2.cetakNotaServis();

        System.out.println("--- LOG TINDAKAN PERBAIKAN MEKANIK ---");
        mekanik1.perbaikiKendaraan(pelanggan1);
        mekanik2.perbaikiKendaraan(pelanggan2);
    }
}
