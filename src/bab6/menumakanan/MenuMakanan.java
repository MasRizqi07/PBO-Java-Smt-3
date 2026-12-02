package bab6.menumakanan;

public class MenuMakanan {
    private static int totalMenuTerdaftar = 0;
    public static final double PAJAK_RESTORAN = 0.10;

    private String kodeMenu;
    protected String namaMenu;
    protected double hargaDasar;

    public MenuMakanan() {
        this("MN-000", "Menu Default", 0.0);
    }

    public MenuMakanan(String kodeMenu, String namaMenu, double hargaDasar) {
        this.kodeMenu = kodeMenu;
        this.namaMenu = namaMenu;
        setHargaDasar(hargaDasar);
        totalMenuTerdaftar++;
    }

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

    public static int getTotalMenuTerdaftar() {
        return totalMenuTerdaftar;
    }

    public static void tampilkanHeaderRestoran() {
        System.out.println("============================================================");
        System.out.println("        KATALOG DIGITAL MENU RESTORAN NUSANTARA JARKOM      ");
        System.out.println("============================================================");
    }

    public double hitungHargaAkhir() {
        return hargaDasar + (hargaDasar * PAJAK_RESTORAN);
    }

    public double hitungHargaAkhir(double persenDiskon) {
        double potongan = hargaDasar * (persenDiskon / 100.0);
        double hargaSetelahDiskon = hargaDasar - potongan;
        return hargaSetelahDiskon + (hargaSetelahDiskon * PAJAK_RESTORAN);
    }

    public void tampilkanInfo() {
        System.out.printf("[%s] %-22s | Harga Dasar: Rp %,.2f | +PB1 10%%: Rp %,.2f%n",
                kodeMenu, namaMenu, hargaDasar, hitungHargaAkhir());
    }
}
