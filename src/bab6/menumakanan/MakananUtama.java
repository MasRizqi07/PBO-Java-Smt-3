package bab6.menumakanan;

public class MakananUtama extends MenuMakanan {
    private int levelPedas;
    private String paketNasi;

    public MakananUtama(String kodeMenu, String namaMenu, double hargaDasar, int levelPedas, String paketNasi) {
        super(kodeMenu, namaMenu, hargaDasar);
        this.levelPedas = levelPedas;
        this.paketNasi = paketNasi;
    }

    public int getLevelPedas() {
        return levelPedas;
    }

    public String getPaketNasi() {
        return paketNasi;
    }

    @Override
    public void tampilkanInfo() {
        System.out.print("[MAKANAN UTAMA] ");
        super.tampilkanInfo();
        System.out.println("    -> Detail Khusus: Level Pedas " + levelPedas + "/5 | Pelengkap: " + paketNasi);
    }
}
