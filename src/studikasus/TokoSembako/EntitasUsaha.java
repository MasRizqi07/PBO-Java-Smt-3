package studikasus.TokoSembako;

public class EntitasUsaha {
    private String idEntitas;
    private String nama;
    private String alamat;

    public EntitasUsaha(String idEntitas, String nama, String alamat) {
        this.idEntitas = idEntitas;
        this.nama = nama;
        this.alamat = alamat;
    }

    public String getIdEntitas() {
        return idEntitas;
    }

    public void setIdEntitas(String idEntitas) {
        this.idEntitas = idEntitas;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void tampilkanInfo() {
        System.out.println("ID Entitas : " + idEntitas);
        System.out.println("Nama       : " + nama);
        System.out.println("Alamat     : " + alamat);
    }

    public void jalankanPeran() {
        System.out.println(nama + " menjalankan operasional umum rantai pasok.");
    }
}
