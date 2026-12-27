# LAPORAN JOBSHEET 4
## Percobaan 1 (Aggregation: Laptop dan Processor)
### Class Processor
```java
package relasiClass;
public class Processor {
    private String merk;
    private double cache;

    public Processor() {
    }

    public Processor(String merk, double cache) {
        this.merk = merk;
        this.cache = cache;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getMerk() {
        return merk;
    }

    public void setCache(double cache) {
        this.cache = cache;
    }

    public double getCache() {
        return cache;
    }

    public void info() {
        System.out.printf("Merk Processor = %s\n", merk);
        System.out.printf("Cache Memory = %.2f\n", cache);
    }
}
```
### Class Laptop
```java
package relasiClass;

public class Laptop {
    private String merk;
    private Processor proc;

    public Laptop() {
    }

    public Laptop(String merk, Processor proc) {
        this.merk = merk;
        this.proc = proc;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getMerk() {
        return merk;
    }

    public void setProc(Processor proc) {
        this.proc = proc;
    }

    public Processor getProc() {
        return proc;
    }

    public void info() {
        System.out.println("Merk Laptop = " + merk);
        proc.info();
    }
}
```
### Class Main
```java
package relasiClass;

public class Main {
    public static void main(String[] args) {
        Processor p = new Processor("Intel i5", 3);
        Laptop l = new Laptop("Thinkpad", p);
        l.info();
        Processor p1 = new Processor();
        p1.setMerk("Intel i5");
        p1.setCache(4);
        Laptop l1 = new Laptop();
        l1.setMerk("Thinkpad");
        l1.setProc(p1);
        l1.info();
        Laptop l2 = new Laptop("Thinkpad",
                new Processor("Intel i5", 3));
        l2.info();
    }
}
```
### Output
```
Merk Laptop = Thinkpad
Merk Processor = Intel i5
Cache Memory = 3,00
Merk Laptop = Thinkpad
Merk Processor = Intel i5
Cache Memory = 4,00
Merk Laptop = Thinkpad
Merk Processor = Intel i5
Cache Memory = 3,00
```
### * Cache tampil `3,00` (memakai koma) karena `printf` mengikuti pengaturan bahasa Indonesia di laptop.
## Pertanyaan Percobaan 1
### 1. Apa guna method setter dan getter pada class Processor dan Laptop?
### * Setter untuk mengisi atau mengubah nilai atribut private, getter untuk mengambil nilainya. Atribut tetap private, tetapi class lain masih bisa mengaksesnya lewat method.
### 2. Bagaimana beda penggunaan konstruktor default dan konstruktor berparameter?
### * Konstruktor default membuat objek kosong dulu, lalu atributnya diisi lewat setter (seperti `p1` dan `l1`). Konstruktor berparameter langsung mengisi atribut saat objek dibuat (seperti `p` dan `l`).
### 3. Atribut mana di class Laptop yang bertipe object? Baris mana yang menunjukkan relasi dengan Processor?
### * Atribut `proc`. Relasinya ditunjukkan oleh baris `private Processor proc;`.
### 4. Apa guna sintaks proc.info()?
### * Untuk memanggil method `info()` milik objek Processor, sehingga merk dan cache dicetak oleh Processor sendiri (delegasi).
### 5. Apakah output Langkah 8 dan Langkah 10 berbeda? Mengapa?
### * Tidak berbeda. Keduanya sama-sama mengirim objek Processor dengan isi yang sama ke konstruktor Laptop. Bedanya hanya objek itu disimpan dulu di variabel `p` atau langsung ditulis sebagai argumen.
### 6. Apakah relasi Laptop-Processor termasuk Aggregation atau Composition? Tunjukkan buktinya.
### * Aggregation. Processor dibuat di luar Laptop, yaitu di Main: `Processor p = new Processor("Intel i5", 3);`, lalu diterima lewat parameter `public Laptop(String merk, Processor proc)`.
### 7. Jika Processor dibuat sendiri di dalam konstruktor Laptop, apakah masih Aggregation?
### * Tidak, berubah menjadi Composition, karena yang memanggil `new Processor("Generic", 1)` adalah class Laptop sendiri dan objeknya tidak diterima dari luar.

## Percobaan 2 (Aggregation Ganda: Rental Mobil)
### Class Mobil
```java
package relasiClass;
public class Mobil {
    private String merk;
    private int biaya;

    public Mobil() {
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getMerk() {
        return merk;
    }

    public void setBiaya(int biaya) {
        this.biaya = biaya;
    }

    public int getBiaya() {
        return biaya;
    }

    public int hitungBiayaMobil(int hari) {
        return biaya * hari;
    }
}
```
### Class Sopir
```java
package relasiClass;

public class Sopir {
    private String nama;
    private int biaya;

    public Sopir() {
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setBiaya(int biaya) {
        this.biaya = biaya;
    }

    public int getBiaya() {
        return biaya;
    }

    public int hitungBiayaSopir(int hari) {
        return biaya * hari;
    }
}
```
### Class Pelanggan
```java
package relasiClass;

public class Pelanggan {
    private String nama;
    private Mobil mobil;
    private Sopir sopir;
    private int hari;

    public Pelanggan() {
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setMobil(Mobil mobil) {
        this.mobil = mobil;
    }

    public Mobil getMobil() {
        return mobil;
    }

    public void setSopir(Sopir sopir) {
        this.sopir = sopir;
    }

    public Sopir getSopir() {
        return sopir;
    }

    public void setHari(int hari) {
        this.hari = hari;
    }

    public int getHari() {
        return hari;
    }

    public int hitungBiayaTotal() {
        return mobil.hitungBiayaMobil(hari) + sopir.hitungBiayaSopir(hari);
    }
}
```
### Class MainPercobaan2
```java
package relasiClass;

public class MainPercobaan2 {
    public static void main(String[] args) {
        Mobil m = new Mobil();
        m.setMerk("Avanza");
        m.setBiaya(350000);

        Sopir s = new Sopir();
        s.setNama("John Doe");
        s.setBiaya(200000);

        Pelanggan p = new Pelanggan();
        p.setNama("Jane Doe");
        p.setMobil(m);
        p.setSopir(s);
        p.setHari(2);

        System.out.println("Biaya Total = " + p.hitungBiayaTotal());
        System.out.println(p.getMobil().getMerk());
    }
}
```
### Output
```
Biaya Total = 1100000
Avanza
```
## Pertanyaan Percobaan 2
### 1. Baris mana yang menunjukkan relasi Pelanggan dengan Mobil dan Sopir?
### * `private Mobil mobil;` dan `private Sopir sopir;`.
### 2. Mengapa hitungBiayaSopir dan hitungBiayaMobil harus punya argument hari?
### * Karena Mobil dan Sopir hanya menyimpan biaya per hari. Lama sewa adalah data milik Pelanggan, jadi harus dikirim lewat parameter supaya biaya bisa dikalikan.
### 3. Untuk apa mobil.hitungBiayaMobil(hari) dan sopir.hitungBiayaSopir(hari)?
### * Untuk menghitung biaya sewa mobil dan biaya sopir selama sekian hari. Hasil keduanya dijumlahkan menjadi biaya total.
### 4. Untuk apa p.setMobil(m) dan p.setSopir(s)?
### * Untuk memasukkan objek Mobil dan Sopir yang dibuat di main ke dalam objek Pelanggan.
### 5. Untuk apa proses p.hitungBiayaTotal()?
### * Untuk menghitung total biaya yang harus dibayar pelanggan, yaitu (350000 + 200000) x 2 = 1100000.
### 6. Jelaskan urutan eksekusi p.getMobil().getMerk()!
### * `p.getMobil()` dijalankan dulu dan mengembalikan objek Mobil (`m`). Setelah itu `.getMerk()` dipanggil pada objek Mobil tersebut dan mengembalikan "Avanza".
### 7. Error apa yang muncul jika p.setMobil(m) tidak pernah dipanggil?
### * NullPointerException. Atribut `mobil` belum menunjuk ke objek mana pun (null), sehingga method-nya tidak bisa dipanggil.
```
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "relasiClass.Mobil.hitungBiayaMobil(int)" because "this.mobil" is null
    at relasiClass.Pelanggan.hitungBiayaTotal(Pelanggan.java:45)
    at relasiClass.MainPercobaan2.main(MainPercobaan2.java:19)
```

## Percobaan 3 (Dua Role ke Kelas yang Sama: Kereta Api)
### Class Pegawai
```java
package relasiClass;

public class Pegawai {
    private String nip;
    private String nama;

    public Pegawai(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getNip() {

        return nip;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public String info() {
        String info = "";
        info += "Nip: " + this.nip + "\n";
        info += "Nama: " + this.nama + "\n";
        return info;
    }
}
```
### Class KeretaApi
```java
package relasiClass;

public class KeretaApi {
    private String nama;
    private String kelas;
    private Pegawai masinis;
    private Pegawai asisten;

    public KeretaApi(String nama, String kelas, Pegawai masinis) {
        this.nama = nama;
        this.kelas = kelas;
        this.masinis = masinis;
    }

    public KeretaApi(String nama, String kelas, Pegawai masinis, Pegawai asisten) {
        this.nama = nama;
        this.kelas = kelas;
        this.masinis = masinis;
        this.asisten = asisten;
    }

    public void setMasinis(Pegawai masinis) {
        this.masinis = masinis;
    }

    public Pegawai getMasinis() {

        return masinis;
    }

    public void setAsisten(Pegawai asisten) {
        this.asisten = asisten;
    }

    public Pegawai getAsisten() {
        return asisten;
    }

    public String info() {
        String info = "";
        info += "Nama: " + this.nama + "\n";
        info += "Kelas: " + this.kelas + "\n";
        info += "Masinis: " + this.masinis.info() + "\n";
        if (this.asisten != null) {
            info += "Asisten: " + this.asisten.info() + "\n";
        }
        return info;
    }
}
```
### Class MainPercobaan3
```java
package relasiClass;

public class MainPercobaan3 {

    public static void main(String[] args) {
        Pegawai masinis = new Pegawai("1234", "Spongebob Squarepants");
        Pegawai asisten = new Pegawai("4567", "Patrick Star");
        KeretaApi keretaApi = new KeretaApi("Gaya Baru", "Bisnis", masinis, asisten);
        System.out.println(keretaApi.info());
    }
}
```
### Output
```
Nama: Gaya Baru
Kelas: Bisnis
Masinis: Nip: 1234
Nama: Spongebob Squarepants

Asisten: Nip: 4567
Nama: Patrick Star
```
### Class MainPertanyaan
```java
package relasiClass;

public class MainPertanyaan {
    public static void main(String[] args) {
        Pegawai masinis = new Pegawai("1234", "Spongebob Squarepants");
        KeretaApi keretaApi = new KeretaApi("Gaya Baru", "Bisnis", masinis);

        System.out.println(keretaApi.info());
    }

}
```
### Output MainPertanyaan sebelum diberi guard clause
```
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "relasiClass.Pegawai.info()" because "this.asisten" is null
    at relasiClass.KeretaApi.info(KeretaApi.java:45)
    at relasiClass.MainPertanyaan.main(MainPertanyaan.java:8)
```
### Output MainPertanyaan setelah diberi guard clause
```
Nama: Gaya Baru
Kelas: Bisnis
Masinis: Nip: 1234
Nama: Spongebob Squarepants
```
## Pertanyaan Percobaan 3
### 1. Untuk apa this.masinis.info() dan this.asisten.info()?
### * Untuk mengambil teks NIP dan nama dari objek Pegawai masinis dan asisten, lalu digabungkan ke info KeretaApi.
### 2. Apa output MainPertanyaan sebelum diperbaiki? Mengapa?
### * Program berhenti dengan NullPointerException. Kereta dibuat lewat konstruktor 3 parameter sehingga `asisten` tidak pernah diisi, tetapi `this.asisten.info()` tetap dipanggil.
### 3. Apa isi variabel asisten pada objek yang dibuat lewat konstruktor 3 parameter?
### * Isinya `null`, yaitu nilai awal atribut bertipe objek yang belum menunjuk ke objek mana pun.
### 4. Apakah masinis juga perlu dicek? Apakah mungkin bernilai null?
### * Kedua konstruktor selalu meminta masinis, jadi pada pemakaian normal sudah terisi. Tetapi masih mungkin null kalau pemanggil mengirim `null`, misalnya `new KeretaApi("Gaya Baru", "Bisnis", null)` atau `setMasinis(null)`. Jadi pengecekan tidak wajib untuk program ini, tetapi lebih aman kalau ditambahkan.
### 5. Apakah KeretaApi punya dua objek Pegawai berbeda atau satu objek dipakai dua kali?
### * Dua objek berbeda, karena pada MainPercobaan3 ada dua kali `new Pegawai(...)`: satu untuk Spongebob (masinis) dan satu untuk Patrick (asisten).

## Percobaan 4 (Array of Object: Gerbong, Kursi, Penumpang)
### Class Penumpang
```java
package relasiClass;

public class Penumpang {
    private String ktp;
    private String nama;

    public Penumpang(String ktp, String nama) {
        this.ktp = ktp;
        this.nama = nama;
    }

    public String getKtp() {
        return ktp;
    }

    public String getNama() {
        return nama;
    }

    public String info() {

        String info = "";
        info += "Ktp: " + ktp + "\n";
        info += "Nama: " + nama + "\n";
        return info;
    }
}
```
### Class Kursi
```java
package relasiClass;

public class Kursi {
    private String nomor;
    private Penumpang penumpang;

    public Kursi(String nomor) {
        this.nomor = nomor;
    }

    public void setPenumpang(Penumpang penumpang) {
        this.penumpang = penumpang;
    }

    public Penumpang getPenumpang() {
        return penumpang;
    }

    public String info() {
        String info = "";
        info += "Nomor: " + nomor + "\n";
        if (this.penumpang != null) {
            info += "Penumpang: " + penumpang.info() + "\n";
        }
        return info;
    }
}
```
### Class Gerbong
```java
package relasiClass;

public class Gerbong {
    private String kode;
    private Kursi[] arrayKursi;

    public Gerbong(String kode, int jumlah) {
        this.kode = kode;
        this.arrayKursi = new Kursi[jumlah];
        this.initKursi();
    }

    private void initKursi() {
        for (int i = 0; i < arrayKursi.length; i++) {
            this.arrayKursi[i] = new Kursi(String.valueOf(i + 1));
        }
    }

    public void setPenumpang(Penumpang penumpang, int nomor) {
        this.arrayKursi[nomor - 1].setPenumpang(penumpang);
    }

    public String info() {
        String info = "";
        info += "Kode: " + kode + "\n";
        for (Kursi kursi : arrayKursi) {
            info += kursi.info();
        }
        return info;
    }
}
```
### Class MainPercobaan4
```java
package relasiClass;

public class MainPercobaan4 {
    public static void main(String[] args) {
        Penumpang p = new Penumpang("12345", "Mr. Krab");
        Gerbong gerbong = new Gerbong("A", 10);
        gerbong.setPenumpang(p, 1);
        System.out.println(gerbong.info());
    }
}
```
### Output
```
Kode: A
Nomor: 1
Penumpang: Ktp: 12345
Nama: Mr. Krab

Nomor: 2
Nomor: 3
Nomor: 4
Nomor: 5
Nomor: 6
Nomor: 7
Nomor: 8
Nomor: 9
Nomor: 10
```
## Pertanyaan Percobaan 4
### 1. Berapa jumlah kursi dalam Gerbong A?
### * 10 kursi, dari `new Gerbong("A", 10)`.
### 2. Apa maksud if (this.penumpang != null) pada method info() class Kursi?
### * Data penumpang hanya dicetak kalau kursi sudah ditempati. Kursi kosong itu wajar, jadi dicek dulu supaya tidak terjadi NullPointerException.
### 3. Mengapa nilai nomor dikurangi 1 pada setPenumpang()?
### * Karena indeks array dimulai dari 0, sedangkan nomor kursi dimulai dari 1. Kursi nomor 1 berada di indeks 0.
### 4. Apa yang terjadi jika budi dimasukkan ke kursi 1 yang sudah ditempati Mr. Krab?
### * Mr. Krab tertimpa dan kursi 1 menjadi milik Budi. Java tidak memberi peringatan atau error, karena hanya mengganti nilai referensi.
```
Kode: A
Nomor: 1
Penumpang: Ktp: 67890
Nama: Budi

Nomor: 2
Nomor: 3
Nomor: 4
Nomor: 5
Nomor: 6
Nomor: 7
Nomor: 8
Nomor: 9
Nomor: 10
```
### 5. Modifikasi agar kursi yang sudah ada penumpangnya tidak bisa diduduki!
```java
public void setPenumpang(Penumpang penumpang, int nomor) {
    if (this.arrayKursi[nomor - 1].getPenumpang() != null) {
        System.out.println("Kursi " + nomor + " sudah ditempati penumpang lain!");
        return;
    }
    this.arrayKursi[nomor - 1].setPenumpang(penumpang);
}
```
### Output
```
Kursi 1 sudah ditempati penumpang lain!
Kode: A
Nomor: 1
Penumpang: Ktp: 12345
Nama: Mr. Krab

Nomor: 2
Nomor: 3
Nomor: 4
Nomor: 5
Nomor: 6
Nomor: 7
Nomor: 8
Nomor: 9
Nomor: 10
```
### 6. Kapan memilih array dan kapan memilih atribut bernama satu-satu?
### * Array dipakai kalau jumlah objeknya banyak, bisa berubah, dan perannya sama (Gerbong-Kursi). Atribut bernama dipakai kalau jumlahnya tetap dan setiap objek punya peran berbeda (masinis dan asisten) atau hanya satu (Laptop-Processor).
### 7. Mana yang Aggregation dan mana yang Composition pada Percobaan 4?
### * Gerbong-Kursi adalah Composition, karena Gerbong sendiri yang membuat kursinya: `this.arrayKursi[i] = new Kursi(String.valueOf(i + 1));`.
### * Kursi-Penumpang adalah Aggregation, karena Penumpang dibuat di main (`new Penumpang("12345", "Mr. Krab")`) lalu dimasukkan lewat `setPenumpang(Penumpang penumpang)`.

## Percobaan 5 (Composition: Mobil dan Mesin)
### Class Mesin
```java
package relasiClass;

public class Mesin {
    private String tipe;

    public Mesin() {
        this.tipe = "4-silinder";
    }

    public String getTipe() {
        return tipe;
    }
}
```
### Class Mobil5
```java
package relasiClass;

public class Mobil5 {
    private String merek;
    private Mesin mesin;

    public Mobil5(String merek) {
        this.merek = merek;
        this.mesin = new Mesin();
    }

    public void tampilkanInfo() {
        System.out.println("Mobil: " + merek);
        System.out.println("Mesin: " + mesin.getTipe());
    }
}
```
### Class MainPercobaan5
```java
package relasiClass;

public class MainPercobaan5 {
    public static void main(String[] args) {
        Mobil5 mobil = new Mobil5("Avanza");
        mobil.tampilkanInfo();
    }
}
```
### Output
```
Mobil: Avanza
Mesin: 4-silinder
```
## Pertanyaan Percobaan 5
### 1. Baris mana yang menunjukkan Mesin dimiliki secara eksklusif oleh Mobil?
### * `this.mesin = new Mesin();` di dalam konstruktor Mobil5. Mesin dibuat sendiri oleh Mobil dan tidak pernah diberikan ke luar.
### 2. Apa yang terjadi secara desain jika ditambahkan setMesin(Mesin mesin)?
### * Mesin jadi bisa diganti dengan objek dari luar, sehingga kepemilikannya tidak eksklusif lagi. Relasinya tidak lagi murni Composition dan bergeser menjadi Aggregation.
### 3. Sebutkan satu perbedaan baris kode dengan Percobaan 1!
### * Percobaan 1: `this.proc = proc;` (objek diterima dari parameter, Aggregation). Percobaan 5: `this.mesin = new Mesin();` (objek dibuat sendiri, Composition).
### 4. Apa yang terjadi pada Mesin jika objek mobil di-set null? Bandingkan dengan Processor!
### * Mesin ikut tidak terjangkau dan akan dibersihkan garbage collector, karena satu-satunya referensi ke Mesin ada di dalam Mobil. Processor masih bisa diselamatkan karena variabel `p` di main masih menunjuk ke objek tersebut.
### 5. Jika Mobil punya konstruktor yang menerima parameter Mesin, apakah menjadi Aggregation?
### * Ya, untuk objek yang dibuat lewat konstruktor itu, karena Mesin dibuat di luar lalu dikirim masuk. Kode di luar masih bisa menyimpan dan memakai Mesin tersebut.

## Percobaan 6 (Dependency: Laptop dan Printer)
### Class Printer
```java
package relasiClass;

public class Printer {
    private String merk;

    public Printer(String merk) {
        this.merk = merk;
    }

    public void cetak(String namaFile) {
        System.out.println("[" + merk + "] Mencetak " + namaFile + "...");
        System.out.println("[" + merk + "] Selesai.");
    }
}
```
### Class Laptop6
```java
package relasiClass;

public class Laptop6 {
    private String merk;

    public Laptop6(String merk) {
        this.merk = merk;
    }

    public void cetakDokumen(Printer printer, String namaFile) {
        System.out.println(merk + " mengirim dokumen ke printer...");
        printer.cetak(namaFile);
    }
}
```
### Class MainPercobaan6
```java
package relasiClass;

public class MainPercobaan6 {
    public static void main(String[] args) {
        Laptop6 laptop = new Laptop6("Thinkpad");
        Printer printer = new Printer("Epson L3110");
        laptop.cetakDokumen(printer, "Laporan.pdf");
    }

}
```
### Output
```
Thinkpad mengirim dokumen ke printer...
[Epson L3110] Mencetak Laporan.pdf...
[Epson L3110] Selesai.
```
## Pertanyaan Percobaan 6
### 1. Apakah class Laptop pada percobaan ini memiliki atribut bertipe Printer?
### * Tidak, atributnya hanya `merk`. Berbeda dengan Percobaan 1 yang menyimpan `private Processor proc;`.
### 2. Setelah cetakDokumen() selesai, apakah Laptop masih menyimpan referensi ke printer?
### * Tidak. `printer` hanya parameter pada `cetakDokumen(Printer printer, String namaFile)`, sehingga hilang setelah method selesai.
### 3. Mengapa relasinya disebut Dependency, bukan Aggregation?
### * Karena Laptop hanya memakai Printer sebentar lewat parameter method dan tidak menyimpannya sebagai atribut.
### 4. Jika Printer disimpan sebagai atribut, apakah berubah menjadi Aggregation?
### * Ya, asalkan Printer dibuat di luar lalu dimasukkan lewat konstruktor atau setter. Laptop jadi menyimpan Printer (has-a), bukan sekadar memakainya (uses-a).
### 5. Lengkapi tabel perbandingan!
| Relasi | Disimpan sebagai atribut? | Siapa yang memanggil `new`? |
|---|---|---|
| Aggregation | Ya | Kode di luar class whole (misalnya main) |
| Composition | Ya | Class whole sendiri |
| Dependency | Tidak, hanya lewat parameter method | Kode di luar class pemakai |

## TUGAS
### 1. Studi Kasus: Peminjaman Buku Perpustakaan
### Diagram Kelas
```mermaid
classDiagram
    Peminjaman o-- "1" Anggota : aggregation
    Peminjaman o-- "1" Buku : aggregation
    Anggota *-- "1" KartuAnggota : composition
    Peminjaman ..> PrinterStruk : dependency
    class Peminjaman {
        -Anggota anggota
        -Buku buku
        -int lamaHari
        +cetakStruk(PrinterStruk printer) void
    }
    class Anggota {
        -String nama
        -KartuAnggota kartu
        +info() String
    }
    class KartuAnggota {
        -String nomor
        +getNomor() String
    }
    class Buku {
        -String judul
        -String penulis
        +getJudul() String
        +info() String
    }
    class PrinterStruk {
        -String merk
        +cetak(String teks) void
    }
```
### Class Buku
```java
package relasiClass.tugas;

public class Buku {
    private String judul;
    private String penulis;

    public Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public String info() {
        return judul + " (" + penulis + ")";
    }
}
```
### Class KartuAnggota
```java
package relasiClass.tugas;

public class KartuAnggota {
    private String nomor;

    public KartuAnggota(String nomor) {
        this.nomor = nomor;
    }

    public String getNomor() {
        return nomor;
    }
}
```
### Class Anggota
```java
package relasiClass.tugas;

public class Anggota {
    private String nama;
    private KartuAnggota kartu;

    public Anggota(String nama, String nomorKartu) {
        this.nama = nama;
        this.kartu = new KartuAnggota(nomorKartu); // COMPOSITION
    }

    public String info() {
        return nama + " [kartu " + kartu.getNomor() + "]";
    }
}
```
### Class PrinterStruk
```java
package relasiClass.tugas;

public class PrinterStruk {
    private String merk;

    public PrinterStruk(String merk) {
        this.merk = merk;
    }

    public void cetak(String teks) {
        System.out.println("[" + merk + "] " + teks);
    }
}
```
### Class Peminjaman
```java
package relasiClass.tugas;

public class Peminjaman {
    private Anggota anggota; // AGGREGATION
    private Buku buku;       // AGGREGATION
    private int lamaHari;

    public Peminjaman(Anggota anggota, Buku buku, int lamaHari) {
        this.anggota = anggota;
        this.buku = buku;
        this.lamaHari = lamaHari;
    }

    public void cetakStruk(PrinterStruk printer) { // DEPENDENCY
        printer.cetak("Peminjam : " + anggota.info());
        printer.cetak("Buku     : " + buku.info());
        printer.cetak("Lama     : " + lamaHari + " hari");
    }
}
```
### Class MainTugas
```java
package relasiClass.tugas;

public class MainTugas {
    public static void main(String[] args) {
        Anggota anggota = new Anggota("Dina", "K-001");
        Buku buku = new Buku("Timun Mas", "Bang Supit");
        PrinterStruk printer = new PrinterStruk("Epson L3110");

        Peminjaman pinjam = new Peminjaman(anggota, buku, 7);
        pinjam.cetakStruk(printer);

        // Aggregation: buku tetap ada walaupun data peminjaman dihapus
        pinjam = null;
        System.out.println("Buku masih ada: " + buku.getJudul());
    }
}
```
### Output
```
[Epson L3110] Peminjam : Dina [kartu K-001]
[Epson L3110] Buku     : Timun Mas (Bang Supit)
[Epson L3110] Lama     : 7 hari
Buku masih ada: Timun Mas
```
### Penjelasan Relasi
### * Aggregation: Peminjaman dengan Anggota dan Buku. Keduanya dibuat di main lalu dikirim ke konstruktor Peminjaman, sehingga tetap ada walaupun data peminjaman dihapus.
### * Composition: Anggota dengan KartuAnggota. Kartu dibuat sendiri oleh Anggota lewat `new KartuAnggota(nomorKartu)` dan tidak punya setter.
### * Dependency: Peminjaman dengan PrinterStruk. Printer hanya muncul sebagai parameter `cetakStruk(PrinterStruk printer)` dan tidak disimpan.
### 2. Bagaimana memutuskan sebuah relasi seharusnya Aggregation, Composition, atau Dependency?
### * Pertanyaan pertama: apakah objek itu perlu diingat terus? Kalau hanya dipakai sebentar di satu method, pilih Dependency. Kalau perlu disimpan sebagai atribut, pertanyaan berikutnya: apakah objek itu masih berguna tanpa pemiliknya? Kalau masih bisa berdiri sendiri atau dipakai objek lain, pilih Aggregation dan buat objeknya di luar. Kalau tidak ada artinya tanpa pemilik, pilih Composition dan buat objeknya di dalam konstruktor pemilik.
