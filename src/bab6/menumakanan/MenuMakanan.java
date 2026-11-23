package bab6.menumakanan;

public class MenuMakanan {
    // Bab II: Static attribute & konstanta SCREAMING_SNAKE_CASE
    private static int totalMenuTerdaftar = 0;
    public static final double PAJAK_RESTORAN = 0.10;

    // Bab V: Encapsulation dengan access modifier private & protected
    private String kodeMenu;
    protected String namaMenu;
    protected double hargaDasar;

    // Bab II: Constructor Tanpa Parameter (No-Arg Constructor)
    public MenuMakanan() {
        this("MN-000", "Menu Default", 0.0);
    }

    // Bab II: Constructor Dengan Parameter & keyword 'this'
    public MenuMakanan(String kodeMenu, String namaMenu, double hargaDasar) {
        this.kodeMenu = kodeMenu;
        this.namaMenu = namaMenu;
        setHargaDasar(hargaDasar); // Validasi via setter
        totalMenuTerdaftar++;
    }

    // Bab V: Getter & Setter bervalidasi
    public String getKodeMenu() {
        return kodeMenu;
    }

    public void setKodeMenu(String kodeMenu) {
        if (kodeMenu != null && !kodeMenu.trim().isEmpty()) {
            this.kodeMenu = kodeMenu;
        }
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        if (namaMenu != null && !namaMenu.trim().isEmpty()) {
            this.namaMenu = namaMenu;
        }
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public final void setHargaDasar(double hargaDasar) {
        if (hargaDasar >= 0) {
            this.hargaDasar = hargaDasar;
        } else {
            System.out.println("[PERINGATAN] Harga tidak boleh negatif. Diset ke Rp 0.");
            this.hargaDasar = 0;
        }
    }

    // Bab II: Static Method
    public static int getTotalMenuTerdaftar() {
        return totalMenuTerdaftar;
    }

    public static void tampilkanHeaderRestoran() {
        System.out.println("============================================================");
        System.out.println("        KATALOG DIGITAL MENU RESTORAN NUSANTARA JARKOM      ");
        System.out.println("============================================================");
    }

    // Bab VI: Static Polymorphism (Overloading) untuk kalkulasi harga
    public double hitungHargaAkhir() {
        return hargaDasar + (hargaDasar * PAJAK_RESTORAN);
    }

    public double hitungHargaAkhir(double persenDiskon) {
        double potongan = hargaDasar * (persenDiskon / 100.0);
        double hargaSetelahDiskon = hargaDasar - potongan;
        return hargaSetelahDiskon + (hargaSetelahDiskon * PAJAK_RESTORAN);
    }

    // Method dasar yang akan di-override oleh subclass
    public void tampilkanInfo() {
        System.out.printf("[%s] %-22s | Harga Dasar: Rp %,.2f | +PB1 10%%: Rp %,.2f%n",
                kodeMenu, namaMenu, hargaDasar, hitungHargaAkhir());
    }
}
