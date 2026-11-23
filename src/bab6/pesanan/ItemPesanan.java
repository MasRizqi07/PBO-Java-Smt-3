package bab6.pesanan;

public class ItemPesanan {
    private String namaItem;
    private double hargaSatuan;
    private int kuantitas;

    // Constructor Overloading 1: No-Arg
    public ItemPesanan() {
        this("Item Kosong", 0.0, 1);
    }

    // Constructor Overloading 2: Parameterized
    public ItemPesanan(String namaItem, double hargaSatuan, int kuantitas) {
        this.namaItem = namaItem;
        setHargaSatuan(hargaSatuan);
        setKuantitas(kuantitas);
    }

    public String getNamaItem() {
        return namaItem;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public final void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = (hargaSatuan >= 0) ? hargaSatuan : 0;
    }

    public int getKuantitas() {
        return kuantitas;
    }

    public final void setKuantitas(int kuantitas) {
        this.kuantitas = (kuantitas > 0) ? kuantitas : 1;
    }

    public double getSubtotalItem() {
        return hargaSatuan * kuantitas;
    }
}
