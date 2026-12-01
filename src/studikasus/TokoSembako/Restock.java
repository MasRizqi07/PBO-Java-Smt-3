package studikasus.TokoSembako;

public class Restock {
    private String kodeRestock;
    private Gudang gudangAsal;
    private TokoSembako tokoTujuan;
    private Driver driver;
    private String kodeBarang;
    private int jumlahRestock;
    private String status;

    public Restock(String kodeRestock, Gudang gudangAsal, TokoSembako tokoTujuan, Driver driver, String kodeBarang,
            int jumlahRestock) {
        this.kodeRestock = kodeRestock;
        this.gudangAsal = gudangAsal;
        this.tokoTujuan = tokoTujuan;
        this.driver = driver;
        this.kodeBarang = kodeBarang;
        this.jumlahRestock = jumlahRestock;
        this.status = "MENUNGGU PROSES";
    }

    public void jalankanRestock() {
        System.out.println("
=== PROSES RESTOCK BARANG [" + kodeRestock + "] ===");
        Barang barangDiGudang = gudangAsal.cariBarang(kodeBarang);

        if (barangDiGudang == null) {
            this.status = "GAGAL (Barang tidak ditemukan di gudang)";
            System.out.println("[GAGAL] Kode barang " + kodeBarang + " tidak tersedia di " + gudangAsal.getNama());
            return;
        }

        if (barangDiGudang.kurangiStok(jumlahRestock)) {
            driver.antarMuatan(gudangAsal.getNama(), tokoTujuan.getNama(),
                    barangDiGudang.getNamaBarang() + " (" + jumlahRestock + " unit)");

            double hargaJualToko = barangDiGudang.getHargaSatuan() * 1.10;
            Barang barangMasukToko = new Barang(
                    barangDiGudang.getKodeBarang(),
                    barangDiGudang.getNamaBarang(),
                    hargaJualToko,
                    jumlahRestock
            );
            tokoTujuan.tambahBarangEtalase(barangMasukToko);
            this.status = "SELESAI";
            System.out.println("[STATUS RESTOCK] " + status + " -> Stok toko bertambah " + jumlahRestock + " unit.");
        } else {
            this.status = "GAGAL (Stok gudang kurang)";
            System.out.println("[GAGAL] Stok " + barangDiGudang.getNamaBarang() + " di gudang tidak mencukupi.");
        }
    }
}
