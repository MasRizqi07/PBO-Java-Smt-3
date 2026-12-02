package bab7.soal4;

public class Bus implements Transportasi, Pembayaran {
    private String namaArmada;
    private double jarakKm;
    private String nomorKartuEmoney;

    public Bus(String namaArmada, double jarakKm, String nomorKartuEmoney) {
        this.namaArmada = namaArmada;
        this.jarakKm = (jarakKm > 0) ? jarakKm : 1.0;
        this.nomorKartuEmoney = nomorKartuEmoney;
    }

    @Override
    public void bergerak() {
        System.out.println("[BUS - " + namaArmada + "] Beroperasi menyusuri koridor halte sejauh " + jarakKm + " "
                + SATUAN_JARAK + ".");
    }

    @Override
    public double hitungTarif() {
        return 5000.0;
    }

    @Override
    public void bayar() {
        System.out.printf("   -> Tap E-Money (%s) | Tarif Flat: Rp %,.2f [TERPOTONG OTOMATIS]%n",
                nomorKartuEmoney, hitungTarif());
    }
}
