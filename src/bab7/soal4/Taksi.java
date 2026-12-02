package bab7.soal4;

public class Taksi implements Transportasi, Pembayaran {
    private String namaArmada;
    private double jarakKm;
    private String metodeBayar;

    public Taksi(String namaArmada, double jarakKm, String metodeBayar) {
        this.namaArmada = namaArmada;
        this.jarakKm = (jarakKm > 0) ? jarakKm : 1.0;
        this.metodeBayar = metodeBayar;
    }

    @Override
    public void bergerak() {
        System.out.println("[TAKSI - " + namaArmada + "] Melaju di jalan raya mengantar penumpang sejauh " + jarakKm
                + " " + SATUAN_JARAK + ".");
    }

    @Override
    public double hitungTarif() {
        return 8000.0 + (jarakKm * 4500.0);
    }

    @Override
    public void bayar() {
        double totalBayar = hitungTarif() + BIAYA_ADMIN_TRANSAKSI;
        System.out.printf("   -> Pembayaran Taksi via %-10s | Tarif + Admin: Rp %,.2f [LUNAS]%n", metodeBayar,
                totalBayar);
    }
}
