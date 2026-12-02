package bab7.transportasi;

public class Taksi extends Transportasi {
    private double tarifBukaPintu;
    private double tarifPerKm;

    public Taksi(String nama, int kapasitas, double jarakTempuhKm, double tarifBukaPintu, double tarifPerKm) {
        super(nama, kapasitas, jarakTempuhKm);
        this.tarifBukaPintu = tarifBukaPintu;
        this.tarifPerKm = tarifPerKm;
    }

    @Override
    public void caraPemesanan() {
        System.out.println(
                "Pemesanan    : Order online via aplikasi mobile atau stop langsung di pangkalan resmi (sistem argo).");
    }

    @Override
    public double hitungTarif() {
        return tarifBukaPintu + (getJarakTempuhKm() * tarifPerKm);
    }
}
