package studikasus.TokoSembako;

import java.util.ArrayList;

public class Gudang extends EntitasUsaha {
    private int kapasitasMaksimal;
    private ArrayList<Barang> stokGudang;

    public Gudang(String idEntitas, String nama, String alamat, int kapasitasMaksimal) {
        super(idEntitas, nama, alamat);
        this.kapasitasMaksimal = kapasitasMaksimal;
        this.stokGudang = new ArrayList<>();
    }

    public int getKapasitasMaksimal() {
        return kapasitasMaksimal;
    }

    public ArrayList<Barang> getStokGudang() {
        return stokGudang;
    }

    public void simpanStok(Barang barang) {
        stokGudang.add(barang);
    }

    public Barang cariBarang(String kodeBarang) {
        for (Barang b : stokGudang) {
            if (b.getKodeBarang().equalsIgnoreCase(kodeBarang)) {
                return b;
            }
        }
        return null;
    }

    public void tampilkanStokGudang() {
        System.out.println("--- Stok di " + getNama() + " ---");
        for (Barang b : stokGudang) {
            System.out.printf("  [%s] %-22s | Stok: %3d unit | Harga: Rp %,.0f%n",
                    b.getKodeBarang(), b.getNamaBarang(), b.getStok(), b.getHargaSatuan());
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kategori   : Gudang Penyimpanan");
        System.out.println("Kapasitas  : " + kapasitasMaksimal + " unit");
    }

    @Override
    public void jalankanPeran() {
        System.out.println(
                "[PERAN GUDANG] " + getNama() + " menyimpan stok grosir dan menyuplai kebutuhan restock toko.");
    }
}
