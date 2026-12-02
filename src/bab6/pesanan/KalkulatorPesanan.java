package bab6.pesanan;

import java.util.ArrayList;
import java.util.HashMap;

public class KalkulatorPesanan {
    private static int nomorStrukCounter = 100;
    private String namaPemesan;
    private ArrayList<ItemPesanan> daftarItem;
    private HashMap<String, Double> tarifZona;

    public KalkulatorPesanan(String namaPemesan) {
        this.namaPemesan = namaPemesan;
        this.daftarItem = new ArrayList<>();
        this.tarifZona = new HashMap<>();
        inisialisasiZona();
        nomorStrukCounter++;
    }

    private void inisialisasiZona() {
        tarifZona.put("SURABAYA_TIMUR", 3000.0);
        tarifZona.put("SURABAYA_PUSAT", 4000.0);
        tarifZona.put("SIDOARJO", 5000.0);
    }

    public void tambahItem(ItemPesanan item) {
        daftarItem.add(item);
    }

    public double hitungSubtotalKeranjang() {
        double total = 0;
        for (ItemPesanan item : daftarItem) {
            total += item.getSubtotalItem();
        }
        return total;
    }

    public double getTarifPerKmZona(String kodeZona) {
        return tarifZona.getOrDefault(kodeZona.toUpperCase(), 3500.0);
    }

    public double hitungTotalBiaya(double subtotal, double persenPajak, double biayaLayananMeja) {
        double nominalPajak = subtotal * (persenPajak / 100.0);
        return subtotal + nominalPajak + biayaLayananMeja;
    }

    public double hitungTotalBiaya(double subtotal, double biayaKemasan) {
        return subtotal + biayaKemasan;
    }

    public double hitungTotalBiaya(double subtotal, double jarakKm, double tarifPerKm, double diskonOngkir) {
        double ongkosKirim = (jarakKm * tarifPerKm) - diskonOngkir;
        if (ongkosKirim < 0) {
            ongkosKirim = 0;
        }
        return subtotal + ongkosKirim;
    }

    public double hitungTotalBiaya(ArrayList<ItemPesanan> keranjang, String kodePromoMember) {
        double total = 0;
        for (ItemPesanan ip : keranjang) {
            total += ip.getSubtotalItem();
        }
        if ("HEMAT10".equalsIgnoreCase(kodePromoMember)) {
            total *= 0.90;
        }
        return total;
    }

    public void cetakRingkasanKeranjang() {
        System.out.println("\n--- RINCIAN KERANJANG PESANAN (#TRX-" + nomorStrukCounter + ") ---");
        System.out.println("Pemesan : " + namaPemesan);
        for (int i = 0; i < daftarItem.size(); i++) {
            ItemPesanan ip = daftarItem.get(i);
            System.out.printf("%d. %-20s x%d  = Rp %,.2f%n",
                    (i + 1), ip.getNamaItem(), ip.getKuantitas(), ip.getSubtotalItem());
        }
        System.out.printf("Subtotal Belanja        : Rp %,.2f%n", hitungSubtotalKeranjang());
    }
}
