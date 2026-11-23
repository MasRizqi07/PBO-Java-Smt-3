package bab6.menumakanan;

public class Dessert extends MenuMakanan {
    // Atribut khusus Dessert
    private int jumlahKalori;
    private String toppingUtama;

    public Dessert(String kodeMenu, String namaMenu, double hargaDasar, int jumlahKalori, String toppingUtama) {
        super(kodeMenu, namaMenu, hargaDasar);
        this.jumlahKalori = jumlahKalori;
        this.toppingUtama = toppingUtama;
    }

    public int getJumlahKalori() {
        return jumlahKalori;
    }

    public String getToppingUtama() {
        return toppingUtama;
    }

    @Override
    public void tampilkanInfo() {
        System.out.print("[DESSERT]       ");
        super.tampilkanInfo();
        System.out.println("    -> Detail Khusus: Estimasi " + jumlahKalori + " kkal | Topping: " + toppingUtama);
    }
}
