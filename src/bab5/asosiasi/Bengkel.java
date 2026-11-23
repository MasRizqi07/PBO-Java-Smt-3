package bab5.asosiasi;

import java.util.ArrayList;

public class Bengkel {
    private String namaBengkel;
    private String alamat;
    private ArrayList<Mekanik> daftarMekanik;

    public Bengkel(String namaBengkel, String alamat) {
        this.namaBengkel = namaBengkel;
        this.alamat = alamat;
        this.daftarMekanik = new ArrayList<>();
    }

    public void tugaskanMekanik(Mekanik mekanik) {
        daftarMekanik.add(mekanik);
        System.out.println("[PENUGASAN] Mekanik " + mekanik.getNama() + " berhasil ditugaskan di " + namaBengkel);
    }

    public void tampilkanMekanikBertugas() {
        System.out.println("\n========================================");
        System.out.println("BENGKEL       : " + namaBengkel);
        System.out.println("ALAMAT        : " + alamat);
        System.out.println("DAFTAR MEKANIK BERTUGAS (" + daftarMekanik.size() + " Orang):");
        if (daftarMekanik.isEmpty()) {
            System.out.println("  Belum ada mekanik yang ditugaskan.");
        } else {
            for (int i = 0; i < daftarMekanik.size(); i++) {
                Mekanik m = daftarMekanik.get(i);
                System.out.println("  " + (i + 1) + ". [" + m.getIdMekanik() + "] " + m.getNama() + " - Bidang: "
                        + m.getKeahlian());
            }
        }
        System.out.println("========================================");
    }
}
