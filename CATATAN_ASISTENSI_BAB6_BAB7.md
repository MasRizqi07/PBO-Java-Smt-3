# Catatan Asistensi & Evaluasi PBO (Bab VI & Bab VII)
**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)  
**Institusi:** Institut Teknologi Adhi Tama Surabaya (ITATS) — Laboratorium Jaringan Komputer  
**Dosen Pengampu:** Pak Hendro & Bu Rahmi  
**Asisten Laboratorium:** Mas Farrel  

---

## BAGIAN I: TEORI & EVALUASI BAB VI (POLIMORFISME & INHERITANCE)

### 1. Pengertian Polimorfisme (Polymorphism)
Berasal dari bahasa Yunani: *poly* (banyak) dan *morphism* (bentuk). Dalam PBO, polimorfisme adalah prinsip kemampuan suatu entitas (method, referensi, atau pesan) untuk memiliki banyak bentuk perilaku yang berbeda meskipun dipanggil dengan nama yang sama.

### 2. Polimorfisme Statis (Compile-Time Polymorphism / Early Binding)
- **Definisi:** Penentuan method mana yang akan dieksekusi sudah diputuskan oleh kompiler (`javac`) pada saat tahap kompilasi berdasarkan signature method (perbedaan jumlah, tipe, atau urutan parameter).
- **Mekanisme di Java:** 
  1. **Method Overloading**: Beberapa method dalam satu class memiliki nama yang sama persis namun daftar parameter berbeda.
  2. **Constructor Overloading**: Beberapa constructor dalam satu class dengan parameter berbeda.
- **Implementasi di Kode:**
  - `MenuMakanan.java`: `hitungHargaAkhir()` vs `hitungHargaAkhir(double persenDiskon)`.
  - `KalkulatorPesanan.java`: `hitungTotalBiaya(...)` dengan 4 varian parameter (Dine-In, Take Away, Delivery, Promo Member).

### 3. Polimorfisme Dinamis (Runtime Polymorphism / Late Binding)
- **Definisi:** Penentuan implementasi method mana yang dieksekusi baru diputuskan oleh Java Virtual Machine (JVM) saat program sedang berjalan (*runtime*), berdasarkan tipe objek aktual yang diinstansiasi di memori Heap, bukan berdasarkan tipe referensinya.
- **Mekanisme di Java:**
  1. **Method Overriding (`@Override`)**: Subclass menimpa implementasi method milik superclass dengan nama, parameter, dan return type yang identik.
  2. **Upcasting Referensi**: Variabel bertipe superclass menunjuk ke objek subclass (`MenuMakanan item = new MakananUtama(...)`).
- **Implementasi di Kode:**
  - `MainMenuRestoran.java`: Loop `for (MenuMakanan item : daftarMenu)` memanggil `item.tampilkanInfo()`, JVM memanggil method versi `MakananUtama`, `Minuman`, atau `Dessert`.
  - `MainLoginRestoran.java`: `PenggunaRestoran pengguna = databaseUser.get(uname)` memanggil `pengguna.prosesLogin(...)` yang disesuaikan saat runtime (`Kasir`, `Koki`, atau `Manajer`).

---

## BAGIAN II: TEORI & EVALUASI BAB VII (ABSTRACTION & INTERFACES)

### 1. Pengertian Abstract Class
Class yang dideklarasikan dengan kata kunci `abstract` sebagai cetak biru (*blueprint*) dasar bagi subclass-nya dan **tidak dapat diinstansiasi secara langsung** (`new Karyawan()` akan menghasilkan compile error). Abstract class dapat memuat:
- **Abstract Method**: Deklarasi method tanpa blok implementasi (`{}`) yang wajib di-override oleh subclass konkret.
- **Concrete Method**: Method biasa yang sudah memiliki logika kode dan dapat langsung diwariskan atau di-override.

### 2. Pengertian Interface
Kontrak perilaku murni (*pure behavioral contract*) yang dideklarasikan dengan kata kunci `interface`. Di dalam interface:
- Seluruh variabel secara implisit bersifat konstanta (`public static final`).
- Seluruh method abstrak secara implisit bersifat publik dan abstrak (`public abstract`).
- Class mengadopsi kontrak interface menggunakan kata kunci `implements`.

### 3. Tabel Perbedaan Abstract Class vs Interface

| Aspek Perbedaan | Abstract Class | Interface |
| :--- | :--- | :--- |
| **Isi Method** | Dapat berisi *abstract method* maupun *concrete method* (berbadan kode). | Pada kontrak dasar hanya berisi *abstract method* tanpa badan kode. |
| **Penulisan Modifier** | Wajib menuliskan modifier secara eksplisit (`public/protected abstract`). | Tidak perlu menulis `public abstract` karena otomatis publik dan abstrak. |
| **Deklarasi Variabel** | Dapat mendeklarasikan konstanta maupun atribut instans biasa (*instance variable*). | Hanya dapat mendeklarasikan konstanta murni (`public static final`). |
| **Method static & final** | Method di dalamnya diperbolehkan bersifat `static` maupun `final`. | Method kontrak tidak boleh bersifat `final`. |
| **Hubungan Pewarisan** | Satu class hanya dapat mewarisi (`extends`) **maksimal satu** abstract class (Single Inheritance). | Satu class dapat mengimplementasikan (`implements`) **banyak** interface sekaligus (Multiple Interface Implementation). |

---

## BAGIAN III: CHECKLIST CAKUPAN MATERI BAB I – BAB VII

Gunakan tabel referensi cepat ini saat asistensi dengan Mas Farrel:

| Bab | Elemen / Materi Modul | Bukti Implementasi dalam Source Code |
| :---: | :--- | :--- |
| **Bab I** | Class, Object, Attribute, Method, & 4 Pilar OOP | Pemisahan entitas blueprint dan runner class (`Main...`), instansiasi objek via keyword `new`. |
| **Bab II** | `static` member, Naming Convention, Constructor Overloading, `this` | `totalMenuTerdaftar`, `totalArmada` (`static`), PascalCase untuk Class, camelCase untuk variabel/method, SCREAMING_SNAKE_CASE untuk konstanta, serta penggunaan keyword `this` & no-arg/parameterized constructor. |
| **Bab III** | Scanner, pembersihan buffer `\n`, `if-else`, `switch-case`, Looping, `printf` | Pembacaan input interaktif, `scanner.nextLine()` setelah `nextInt()`/`nextDouble()`, `switch-case` pemilihan menu/pesanan, `while` login, `for-each`, dan pemformatan Rupiah `%,.2f`. |
| **Bab IV** | Data Collection (`ArrayList`, `HashMap`) & Wrapper Class (`Integer`, `Double`, `Boolean`) | `ArrayList<MenuMakanan>`, `ArrayList<Karyawan>`, `ArrayList<Transportasi>`, `HashMap<String, PenggunaRestoran>`, serta penggunaan objek Wrapper `Boolean`, `Integer`, dan `Double`. |
| **Bab V** | Encapsulation (`private`, `protected`, Getter-Setter bervalidasi) & Relasi Antar Class | Isolasi atribut dengan `private`/`protected`, proteksi nilai negatif pada `setHargaDasar()` & `setGaji()`, serta relasi Inheritance (IS-A), Aggregation (HAS-A), dan Realization. |
| **Bab VI** | Inheritance (`extends`, `super`), Overloading (Statis), & Overriding (Dinamis) | Pewarisan hierarkis (`MakananUtama`, `Minuman`, `Dessert`), `super(...)`, Overloading `hitungTotalBiaya(...)` 4 versi, dan `@Override prosesLogin(...)` pada `Kasir`/`Koki`/`Manajer`. |
| **Bab VII** | `abstract` class, `abstract` method, operator ternary, & `interface` (`implements`) | `abstract class Karyawan` & `Transportasi`, evaluasi status dengan operator ternary `? :`, serta multiple interface implementation (`implements Transportasi, Pembayaran`). |
