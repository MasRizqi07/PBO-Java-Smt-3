package studikasus.TokoSembako;

public class Transaksi {
    private String kodeTransaksi;
    private String namaPembeli;
    private TokoSembako toko;
    private Barang barangDibeli;
    private int jumlahBeli;
    private Driver driverPengantar;

    public Transaksi(String kodeTransaksi, String namaPembeli, TokoSembako toko, Barang barangDibeli, int jumlahBeli) {
        this.kodeTransaksi = kodeTransaksi;
        this.namaPembeli = namaPembeli;
        this.toko = toko;
        this.barangDibeli = barangDibeli;
        this.jumlahBeli = jumlahBeli;
        this.driverPengantar = null;
    }

    public double hitungTotal() {
        return barangDibeli.getHargaSatuan() * jumlahBeli;
    }

    public double hitungTotal(double ongkosKirim) {
        return (barangDibeli.getHargaSatuan() * jumlahBeli) + ongkosKirim;
    }

    public void prosesTransaksiLangsung() {
        System.out.println("
=== TRANSAKSI PENJUALAN LANGSUNG [" + kodeTransaksi + "] ===");
        if (barangDibeli != null && barangDibeli.kurangiStok(jumlahBeli)) {
            double total = hitungTotal();
            cetakStruk(total, 0);
        } else {
            System.out.println("[GAGAL] Stok barang tidak mencukupi untuk transaksi " + kodeTransaksi);
        }
    }

    public void prosesTransaksiAntar(Driver driver, double ongkosKirim) {
        System.out.println("
=== TRANSAKSI PESAN ANTAR [" + kodeTransaksi + "] ===");
        this.driverPengantar = driver;
        if (barangDibeli != null && barangDibeli.kurangiStok(jumlahBeli)) {
            driver.antarMuatan(toko.getNama(), "Rumah Pembeli (" + namaPembeli + ")",
                    barangDibeli.getNamaBarang() + " (" + jumlahBeli + " unit)");
            double total = hitungTotal(ongkosKirim);
            cetakStruk(total, ongkosKirim);
        } else {
            System.out.println("[GAGAL] Stok barang tidak mencukupi untuk transaksi " + kodeTransaksi);
        }
    }

    private void cetakStruk(double totalBayar, double ongkir) {
        System.out.println("--------------------------------------------------");
        System.out.println("STRUK BELANJA - " + toko.getNama());
        System.out.println("No. Transaksi : " + kodeTransaksi);
        System.out.println("Pembeli       : " + namaPembeli);
        System.out.println("Barang        : " + barangDibeli.getNamaBarang() + " x " + jumlahBeli);
        if (driverPengantar != null) {
            System.out.println("Metode        : Pesan Antar (Driver: " + driverPengantar.getNamaDriver() + ")");
            System.out.printf("Ongkos Kirim  : Rp %,.0f%n", ongkir);
        } else {
            System.out.println("Metode        : Beli Langsung di Toko");
        }
        System.out.printf("TOTAL BAYAR   : Rp %,.0f%n", totalBayar);
        System.out.println("--------------------------------------------------");
    }
}
