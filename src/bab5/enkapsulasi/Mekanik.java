package bab5.enkapsulasi;

public class Mekanik {
    private String nama;
    private double gaji;
    private String spesialisasi;

    public Mekanik(String nama, double gaji, String spesialisasi) {
        this.nama = nama;
        terapkanGaji(gaji);
        this.spesialisasi = spesialisasi;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("[PERINGATAN] Nama mekanik tidak boleh kosong.");
        }
    }

    public double getGaji() {
        return gaji;
    }

    public void setGaji(double gaji) {
        terapkanGaji(gaji);
    }

    private void terapkanGaji(double gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            System.out.println("[PERINGATAN] Gaji tidak boleh bernilai negatif! Nilai diset ke 0.");
            this.gaji = 0;
        }
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        if (spesialisasi != null && !spesialisasi.trim().isEmpty()) {
            this.spesialisasi = spesialisasi;
        } else {
            System.out.println("[PERINGATAN] Spesialisasi mekanik wajib diisi.");
        }
    }

    public void tampilkanProfil() {
        System.out.println("Nama Mekanik : " + nama);
        System.out.printf("Besaran Gaji : Rp %,.2f%n", gaji);
        System.out.println("Spesialisasi : " + spesialisasi);
        System.out.println("----------------------------------------");
    }

    public static void main(String[] args) {
        Mekanik m1 = new Mekanik("Budi Santoso", 4500000.0, "Transmisi dan Mesin Diesel");
        m1.tampilkanProfil();

        System.out.println("Uji coba memasukkan gaji negatif (-1500000):");
        m1.setGaji(-1500000.0);
        m1.tampilkanProfil();
    }
}
