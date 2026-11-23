package bab7.transportasi;

public class Bus extends Transportasi {
    private String tipeLayananBus;
    private double tarifFlat;

    public Bus(String nama, int kapasitas, double jarakTempuhKm, String tipeLayananBus, double tarifFlat) {
        super(nama, kapasitas, jarakTempuhKm);
        this.tipeLayananBus = tipeLayananBus;
        this.tarifFlat = tarifFlat;
    }

    @Override
    public void caraPemesanan() {
        System.out.println("Pemesanan    : Naik dari halte resmi (" + tipeLayananBus + ") dan tap kartu uang elektronik (E-Money/QRIS).");
    }

    @Override
    public double hitungTarif() {
        // Tarif flat untuk jarak <= 25 km, ditambah ekstra Rp 3.000 jika rute jarak jauh
        return (getJarakTempuhKm() <= 25.0) ? tarifFlat : tarifFlat + 3000.0;
    }
}
