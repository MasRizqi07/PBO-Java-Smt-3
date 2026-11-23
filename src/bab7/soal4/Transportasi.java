package bab7.soal4;

public interface Transportasi {
    // Konstanta implisit: public static final
    String SATUAN_JARAK = "km";

    // Abstract method implisit: public abstract
    void bergerak();
    double hitungTarif();
}
