package bab7.soal4;

public class KeretaApi implements Transportasi, Pembayaran {
    private String namaArmada;
    private double jarakKm;
    private String kodeBooking;

    public KeretaApi(String namaArmada, double jarakKm, String kodeBooking) {
        this.namaArmada = namaArmada;
        this.jarakKm = (jarakKm > 0) ? jarakKm : 1.0;
        this.kodeBooking = kodeBooking;
    }

    @Override
    public void bergerak() {
        System.out.println("[KERETA API - " + namaArmada + "] Melaju di jalur rel antar-kota sejauh " + jarakKm + " "
                + SATUAN_JARAK + ".");
    }

    @Override
    public double hitungTarif() {
        return (jarakKm * 2500.0) + 15000.0;
    }

    @Override
    public void bayar() {
        double totalBayar = hitungTarif() + BIAYA_ADMIN_TRANSAKSI;
        System.out.printf("   -> Virtual Account KAI (Kode: %s) | Total: Rp %,.2f [TERVERIFIKASI]%n",
                kodeBooking, totalBayar);
    }
}
