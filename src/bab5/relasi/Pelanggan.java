package bab5.relasi;

public class Pelanggan {
    private String idPelanggan;
    private String namaPelanggan;
    private String nomorPolisi;
    private String keluhan;
    private Mekanik mekanik;

    public Pelanggan(String idPelanggan, String namaPelanggan, String nomorPolisi, String keluhan) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.nomorPolisi = nomorPolisi;
        this.keluhan = keluhan;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public Mekanik getMekanik() {
        return mekanik;
    }

    public void setMekanik(Mekanik mekanik) {
        this.mekanik = mekanik;
    }

    public void cetakNotaServis() {
        System.out.println("==================================================");
        System.out.println("               NOTA SERVIS KENDARAAN              ");
        System.out.println("==================================================");
        System.out.println("ID Pelanggan    : " + idPelanggan);
        System.out.println("Nama Pelanggan  : " + namaPelanggan);
        System.out.println("Nomor Polisi    : " + nomorPolisi);
        System.out.println("Keluhan Servis  : " + keluhan);
        System.out.println("--------------------------------------------------");
        if (mekanik != null) {
            System.out.println("Mekanik Handal  : " + mekanik.getNamaMekanik() + " [" + mekanik.getIdMekanik() + "]");
            System.out.println("Spesialisasi    : " + mekanik.getSpesialisasi());
        } else {
            System.out.println("Mekanik Handal  : Belum ditentukan (Menunggu antrian)");
        }
        System.out.println("==================================================\n");
    }
}
