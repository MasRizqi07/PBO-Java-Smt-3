package studikasus.TokoSembako;

public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double hargaSatuan;
    private int stok;

    public Barang(String kodeBarang, String namaBarang, double hargaSatuan, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        setHargaSatuan(hargaSatuan);
        setStok(stok);
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        if (hargaSatuan > 0) {
            this.hargaSatuan = hargaSatuan;
        }
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        } else {
            System.out.println("[PERINGATAN] Stok tidak boleh negatif!");
        }
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        }
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && this.stok >= jumlah) {
            this.stok -= jumlah;
            return true;
        }
        return false;
    }
}
