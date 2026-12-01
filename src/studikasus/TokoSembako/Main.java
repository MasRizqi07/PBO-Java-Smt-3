package studikasus.TokoSembako;

// Main Class untuk menjalankan seluruh simulasi dan membuktikan Polymorphism & Inheritance
public class Main {
    public static void main(String[] args) {
        // 1. Instansiasi Objek dari Subclass (TokoSembako, Gudang, Distributor)
        Distributor distributor = new Distributor(
                "DST-01", "PT Sumber Pangan Jaya", "Jl. Rungkut Industri No. 45, Surabaya",
                "Jawa Timur", "031-8432100"
        );
        Gudang gudang = new Gudang(
                "GDG-01", "Gudang Sentral Mulyorejo", "Jl. Mulyorejo Utara No. 12, Surabaya", 5000
        );
        TokoSembako toko = new TokoSembako(
                "TKO-01", "Toko Sembako Berkah", "Jl. Klampis Ngasem No. 88, Surabaya", "07.00 - 21.00 WIB"
        );

        // 2. Instansiasi Objek Driver
        Driver driverLogistik = new Driver("DRV-01", "Pak Budi", "Mobil Pick Up Box", "L 8821 AB");
        Driver driverKurir = new Driver("DRV-02", "Mas Andi", "Motor Kurir", "L 4512 XY");

        // 3. Demonstrasi Runtime Polymorphism (Superclass menampung berbagai Subclass)
        System.out.println("==================================================");
        System.out.println("   DEMONSTRASI POLYMORPHISM ENTITAS RANTAI PASOK  ");
        System.out.println("==================================================");
        EntitasUsaha[] daftarEntitas = { distributor, gudang, toko };

        for (EntitasUsaha entitas : daftarEntitas) {
            entitas.tampilkanInfo();   // Memanggil method override masing-masing subclass
            entitas.jalankanPeran();   // Perilaku berbeda sesuai wujud objek aslinya
            System.out.println("--------------------------------------------------");
        }

        // 4. Distributor menyuplai barang sembako ke Gudang
        Barang berasGrosir = new Barang("BRG-01", "Beras Premium 5kg", 65000, 100);
        Barang minyakGrosir = new Barang("BRG-02", "Minyak Goreng 2L", 32000, 150);

        distributor.kirimSuplaiKeGudang(gudang, berasGrosir, driverLogistik);
        distributor.kirimSuplaiKeGudang(gudang, minyakGrosir, driverLogistik);
        gudang.tampilkanStokGudang();

        // 5. Proses Restock dari Gudang ke Toko Sembako via Driver
        Restock restock1 = new Restock("RST-001", gudang, toko, driverLogistik, "BRG-01", 20);
        Restock restock2 = new Restock("RST-002", gudang, toko, driverLogistik, "BRG-02", 30);
        restock1.jalankanRestock();
        restock2.jalankanRestock();

        System.out.println("
=== KONDISI STOK SETELAH RESTOCK ===");
        gudang.tampilkanStokGudang();
        toko.tampilkanEtalase();

        // 6. Proses Transaksi Penjualan di Toko Sembako (Beli Langsung & Pesan Antar Driver)
        Barang berasToko = toko.cariBarang("BRG-01");
        Barang minyakToko = toko.cariBarang("BRG-02");

        // Transaksi 1: Beli langsung di toko (Overloading hitungTotal())
        Transaksi trx1 = new Transaksi("TRX-101", "Ibu Siti", toko, berasToko, 2);
        trx1.prosesTransaksiLangsung();

        // Transaksi 2: Pesan antar memakai Driver (Overloading hitungTotal(ongkir))
        Transaksi trx2 = new Transaksi("TRX-102", "Pak Hendra", toko, minyakToko, 3);
        trx2.prosesTransaksiAntar(driverKurir, 10000);

        // 7. Cek Sisa Stok Akhir di Etalase Toko
        System.out.println("
=== SISA STOK ETALASE TOKO SETELAH TRANSAKSI ===");
        toko.tampilkanEtalase();
    }
}
