package bab6.menumakanan;

public class Minuman extends MenuMakanan {
    // Atribut khusus Minuman
    private boolean dingin;
    private String ukuranGelas;

    public Minuman(String kodeMenu, String namaMenu, double hargaDasar, boolean dingin, String ukuranGelas) {
        super(kodeMenu, namaMenu, hargaDasar);
        this.dingin = dingin;
        this.ukuranGelas = ukuranGelas;
    }

    public boolean isDingin() {
        return dingin;
    }

    public String getUkuranGelas() {
        return ukuranGelas;
    }

    @Override
    public void tampilkanInfo() {
        String penyajian = dingin ? "Dingin (Es)" : "Hangat / Panas";
        System.out.print("[MINUMAN]       ");
        super.tampilkanInfo();
        System.out.println("    -> Detail Khusus: Penyajian " + penyajian + " | Ukuran Gelas: " + ukuranGelas);
    }
}
