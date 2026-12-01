package studikasus.TokoSembako;

import java.util.ArrayList;

public class TokoSembako extends EntitasUsaha {
    private String jamOperasional;
    private ArrayList<Barang> etalaseToko;

    public TokoSembako(String idEntitas, String nama, String alamat, String jamOperasional) {
        super(idEntitas, nama, alamat);
        this.jamOperasional = jamOperasional;
        this.etalaseToko = new ArrayList<>();
    }

    public String getJamOperasional() {
        return jamOperasional;
    }

    public void tambahBarangEtalase(Barang barang) {
        Barang existing = cariBarang(barang.getKodeBarang());
        if (existing != null) {
            existing.tambahStok(barang.getStok());
        } else {
            etalaseToko.add(barang);
        }
    }

    public Barang cariBarang(String kodeBarang) {
        for (Barang b : etalaseToko) {
            if (b.getKodeBarang().equalsIgnoreCase(kodeBarang)) {
                return b;
            }
        }
        return null;
    }

    public void tampilkanEtalase() {
        System.out.println("--- Etalase " + getNama() + " ---");
        for (Barang b : etalaseToko) {
            System.out.printf("  [%s] %-22s | Stok: %3d unit | Harga Jual: Rp %,.0f%n",
                    b.getKodeBarang(), b.getNamaBarang(), b.getStok(), b.getHargaSatuan());
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kategori   : Toko Sembako Ritel");
        System.out.println("Jam Buka   : " + jamOperasional);
    }

    @Override
    public void jalankanPeran() {
        System.out.println(
                "[PERAN TOKO] " + getNama() + " melayani transaksi penjualan harian dan mengajukan restock ke gudang.");
    }
}
