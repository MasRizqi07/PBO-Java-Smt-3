# PBO-Java-Smt-3

Implementasi praktikum dan studi kasus mata kuliah **Pemrograman Berorientasi Objek (PBO)** Semester 3 — Institut Teknologi Adhi Tama Surabaya (ITATS), Laboratorium Jaringan Komputer (Dosen: Pak Hendro & Bu Rahmi, Aslab: Mas Farrel).

## Struktur Direktori & Package

Semua source code berada di bawah folder `src/` menggunakan package Java standar agar terisolasi rapi tanpa tabrakan nama class:

- `src/bab2/` (`package bab2;`) — Class, Object, Constructor & Static Method
  - `Toko.java`, `Produk.java`, `Karyawan.java`, `Kendaraan.java`
- `src/bab3/` (`package bab3;`) — Input, Process, Output & Validasi
  - `Pasien.java`, `Obat.java`, `Antrian.java`, `AntrianBaru.java`
- `src/bab4/` (`package bab4;`) — Java Collections (`ArrayList`, `HashMap`)
  - `PerpustakaanArrayList.java`, `KelolaAnggotaHashMap.java`
- `src/bab5/` — Encapsulation, Relasi Antar Class, & CRUD
  - `bab5.enkapsulasi`: `Mekanik.java`
  - `bab5.asosiasi`: `Mekanik.java`, `Bengkel.java`, `MainAsosiasi.java`
  - `bab5.komposisi`: `BengkelKomposisi.java`
  - `bab5.relasi`: `Mekanik.java`, `Pelanggan.java`, `MainRelasi.java`
  - `bab5.bengkelcrud`: `PegawaiBengkel.java`, `Mekanik.java`, `SukuCadang.java`, `Bengkel.java`, `MainBengkelCRUD.java` (Tugas Aslab: Access Modifier, I/O, `ArrayList`, Komposisi, & CRUD)
- `src/bab6/` — Inheritance, Polymorphism (Overloading & Overriding)
  - `bab6.menumakanan`: `MenuMakanan.java`, `MakananUtama.java`, `Minuman.java`, `Dessert.java`, `MainMenuRestoran.java` (Soal 3: Hierarki Menu Restoran)
  - `bab6.pesanan`: `ItemPesanan.java`, `KalkulatorPesanan.java`, `MainOverloadingPesanan.java` (Soal 5: Method Overloading)
  - `bab6.login`: `PenggunaRestoran.java`, `Kasir.java`, `Koki.java`, `Manajer.java`, `MainLoginRestoran.java` (Soal 6: Method Overriding)
- `src/bab7/` — Abstraction & Interfaces
  - `bab7.karyawan`: `Karyawan.java`, `ShiftPagi.java`, `ShiftMalam.java`, `MainKaryawan.java` (Soal 2: Abstract Class Karyawan)
  - `bab7.transportasi`: `Transportasi.java`, `Taksi.java`, `Bus.java`, `KeretaApi.java`, `MainTransportasiAbstract.java` (Soal 3: Abstract Class Transportasi)
  - `bab7.soal4`: `Transportasi.java`, `Pembayaran.java`, `Taksi.java`, `Bus.java`, `KeretaApi.java`, `MainTransportasiInterface.java` (Soal 4: Multiple Interface Implementation)
- `src/studikasus/` — Studi Kasus Inheritance, Polymorphism & Aggregation
  - `studikasus.rentalmobil`: `Kendaraan.java`, `Mobil.java`, `Pelanggan.java`, `Main.java`
  - `studikasus.sistemakademik`: `Pengguna.java`, `Dosen.java`, `MataKuliah.java`, `Mahasiswa.java`, `Main.java`

## Catatan Teori & Checklist Asistensi

Dokumentasi teori lengkap, perbedaan Abstract Class vs Interface, penjelasan Polimorfisme Statis vs Dinamis, serta tabel checklist materi Bab I – Bab VII tersedia di file [CATATAN_ASISTENSI_BAB6_BAB7.md](file:///d:/MY%20CODE/VS%20CODE/PBO-Java-Smt-3/CATATAN_ASISTENSI_BAB6_BAB7.md).

## Prasyarat

- Java Development Kit (JDK 17+ / 25 LTS)

## Cara Compile & Run

### 1. Lewat Terminal (PowerShell / Bash)

Compile seluruh file sekaligus ke folder `out/`:

```powershell
# PowerShell (Windows)
New-Item -ItemType Directory -Force -Path out | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out @files
```

```bash
# Bash / Git Bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

Jalankan program mana saja dengan menyertakan nama package-nya:

```bash
# Program Bab 6
java -cp out bab6.menumakanan.MainMenuRestoran
java -cp out bab6.pesanan.MainOverloadingPesanan
java -cp out bab6.login.MainLoginRestoran

# Program Bab 7
java -cp out bab7.karyawan.MainKaryawan
java -cp out bab7.transportasi.MainTransportasiAbstract
java -cp out bab7.soal4.MainTransportasiInterface

# Program Bab Sebelumnya
java -cp out bab5.bengkelcrud.MainBengkelCRUD
java -cp out bab5.komposisi.BengkelKomposisi
java -cp out bab5.relasi.MainRelasi
java -cp out studikasus.rentalmobil.Main
java -cp out studikasus.sistemakademik.Main
```

### 2. Lewat VS Code

- Klik **Run** langsung di atas method `main` pada file mana saja, atau
- Tekan `Ctrl+Shift+B` untuk menjalankan task **Compile Java Programs**, lalu jalankan **Run Java Program** dari menu *Terminal -> Run Task...*.
