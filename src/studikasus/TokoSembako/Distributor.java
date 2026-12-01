package studikasus.TokoSembako;

public class Distributor extends EntitasUsaha {
    private String wilayahDistribusi;
    private String kontakSupplier;

    public Distributor(String idEntitas, String nama, String alamat, String wilayahDistribusi, String kontakSupplier) {
        super(idEntitas, nama, alamat);
        this.wilayahDistribusi = wilayahDistribusi;
        this.kontakSupplier = kontakSupplier;
    }

    public String getWilayahDistribusi() {
        return wilayahDistribusi;
    }

    public String getKontakSupplier() {
        return kontakSupplier;
    }

    public void kirimSuplaiKeGudang(Gudang gudang, Barang barangBaru, Driver driver) {
        System.out.println("
=== PROSES SUPLAI DISTRIBUTOR KE GUDANG ===");
        driver.antarMuatan(getNama(), gudang.getNama(), barangBaru.getNamaBarang() + " (" + barangBaru.getStok() + " unit)");
        gudang.simpanStok(barangBaru);
        System.out.println("[SUKSES] Suplai dari " + getNama() + " berhasil masuk ke " + gudang.getNama() + ".");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Kategori   : Distributor Utama");
        System.out.println("Wilayah    : " + wilayahDistribusi);
        System.out.println("Kontak     : " + kontakSupplier);
    }

    @Override
    public void jalankanPeran() {
        System.out.println("[PERAN DISTRIBUTOR] " + getNama() + " memasok barang sembako skala besar wilayah "
                + wilayahDistribusi + ".");
    }
}
