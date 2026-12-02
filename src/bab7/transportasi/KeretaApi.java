package bab7.transportasi;

public class KeretaApi extends Transportasi {
    private String kelasGerbong;
    private double tarifPerKm;
    private double biayaReservasiKursi;

    public KeretaApi(String nama, int kapasitas, double jarakTempuhKm, String kelasGerbong, double tarifPerKm,
            double biayaReservasiKursi) {
        super(nama, kapasitas, jarakTempuhKm);
        this.kelasGerbong = kelasGerbong;
        this.tarifPerKm = tarifPerKm;
        this.biayaReservasiKursi = biayaReservasiKursi;
    }

    @Override
    public void caraPemesanan() {
        System.out.println("Pemesanan    : Wajib booking tiket & pilih nomor kursi (" + kelasGerbong
                + ") via aplikasi KAI Access / loket stasiun.");
    }

    @Override
    public double hitungTarif() {
        return (getJarakTempuhKm() * tarifPerKm) + biayaReservasiKursi;
    }
}
