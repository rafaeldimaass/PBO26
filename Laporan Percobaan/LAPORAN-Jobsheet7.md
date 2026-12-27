# LAPORAN JOBSHEET 7
## Percobaan 1 (Overloading Method)
### Class Perkalian
```java
package id.ac.polinema.overloading.percobaan1;

public class Perkalian {
    public int kali(int a, int b) {
        return a * b;
    }

    public int kali(int a, int b, int c) {
        return a * b * c;
    }

    public double kali(double a, double b) {
        return a * b;
    }

    public void tampilkan(int nomor, String label) {
        System.out.println(nomor + ". " + label);
    }

    public void tampilkan(String label, int nomor) {
        System.out.println(label + " #" + nomor);
    }
}
```
### Class MainPercobaan1
```java
package id.ac.polinema.overloading.percobaan1;

public class MainPercobaan1 {
    public static void main(String[] args) {
        Perkalian p = new Perkalian();
        System.out.println("kali(25, 43) = " + p.kali(25, 43));
        System.out.println("kali(34, 23, 56) = " + p.kali(34, 23, 56));
        System.out.println("kali(25.5, 4.0) = " + p.kali(25.5, 4.0));

        p.tampilkan(1, "Perkalian");
        p.tampilkan("Perkalian", 1);
    }
}
```
### Output
```
kali(25, 43) = 1075
kali(34, 23, 56) = 43792
kali(25.5, 4.0) = 102.0
1. Perkalian
Perkalian #1
```
### Eksperimen
| Tambahan | Hasil |
|---|---|
| `public long kali(int a, int b)` | `error: method kali(int,int) is already defined in class Perkalian` |
| `public int kali(int x, int y)` | `error: method kali(int,int) is already defined in class Perkalian` |
| `p.kali(5, 2.5)`, `p.kali(2, 3)`, `p.kali(2.0, 3)` | `12.5`, `6`, `6.0` |
## Pertanyaan Percobaan 1
### 1. Sebutkan method hasil overloading dan pembedanya!
### * `kali(int, int)` dan `kali(int, int, int)`: beda jumlah parameter.
### * `kali(int, int)` dan `kali(double, double)`: beda tipe parameter.
### * `kali(int, int, int)` dan `kali(double, double)`: beda jumlah dan tipe parameter.
### * `tampilkan(int, String)` dan `tampilkan(String, int)`: beda urutan tipe parameter.
### 2. Pada p.kali(25.5, 4.0), versi mana yang dipanggil?
### * `kali(double, double)`, karena kedua argumen bertipe double. Versi int tidak cocok karena double tidak bisa otomatis dipersempit menjadi int.
### 3. Mengapa beda urutan parameter sah, sedangkan beda tipe kembalian atau nama parameter tidak?
### * Compiler memilih method dari tipe argumen saat dipanggil. Urutan `(int, String)` dan `(String, int)` bisa dibedakan dari argumennya, sedangkan tipe kembalian dan nama parameter tidak terlihat dari argumen.
### 4. Mengapa kali(5, 2.5) menghasilkan 12.5 dan bukan error?
### * Karena angka 5 diperlebar otomatis (widening) dari int menjadi double, sehingga cocok dengan `kali(double, double)`.

## Percobaan 2 (Pemilihan Overload oleh Compiler)
### Class Resolusi
```java
package id.ac.polinema.overloading.percobaan2;

public class Resolusi {
    public static void tampil(long x) {
        System.out.println("tampil(long) : " + x);
    }

    public static void tampil(Integer x) {
        System.out.println("tampil(Integer) : " + x);
    }

    public static void tampil(Object x) {
        System.out.println("tampil(Object) : " + x);
    }

    public static void tampil(int... x) {
        System.out.println("tampil(int...) : " + x.length + " elemen");
    }
}
```
### Class MainPercobaan2
```java
package id.ac.polinema.overloading.percobaan2;

public class MainPercobaan2 {
    public static void main(String[] args) {
        Resolusi.tampil(5);
        Resolusi.tampil(5L);
        Resolusi.tampil(Integer.valueOf(7));
        Resolusi.tampil(3.5);
        Resolusi.tampil("Java");
        Resolusi.tampil();
        Resolusi.tampil(1, 2, 3);
    }
}
```
### Output
```
tampil(long) : 5
tampil(long) : 5
tampil(Integer) : 7
tampil(Object) : 3.5
tampil(Object) : Java
tampil(int...) : 0 elemen
tampil(int...) : 3 elemen
```
### Hasil Pemanggilan
| Pemanggilan | Hasil sebenarnya |
|---|---|
| `tampil(5)` | `tampil(long) : 5` |
| `tampil(5L)` | `tampil(long) : 5` |
| `tampil(Integer.valueOf(7))` | `tampil(Integer) : 7` |
| `tampil(3.5)` | `tampil(Object) : 3.5` |
| `tampil("Java")` | `tampil(Object) : Java` |
| `tampil()` | `tampil(int...) : 0 elemen` |
| `tampil(1, 2, 3)` | `tampil(int...) : 3 elemen` |
### Eksperimen Kumulatif
| Kondisi | Overload yang dipanggil oleh `tampil(5)` |
|---|---|
| Semua overload aktif | `tampil(long)` |
| `tampil(long)` dikomentari | `tampil(Integer)` |
| `tampil(long)` dan `tampil(Integer)` dikomentari | `tampil(Object)` |
| `tampil(long)`, `tampil(Integer)`, dan `tampil(Object)` dikomentari | `tampil(int...)` |
### Class Eksperimen2
```java
package id.ac.polinema.overloading.percobaan2;

public class Eksperimen2 {
    static void tampilLong(Long x) {
        System.out.println("Long: " + x);
    }

    public static void main(String[] args) {
        // tampilLong(5);
        tampilLong(5L); // versi yang lolos kompilasi
    }
}
```
### Error ketika tampilLong(5) diaktifkan
```
Eksperimen2.java:9: error: incompatible types: int cannot be converted to Long
        tampilLong(5);
                   ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```
## Pertanyaan Percobaan 2
### 1. Mengapa tampil(5) memilih tampil(long) dan bukan tampil(Integer)?
### * Karena compiler mencoba widening dulu (fase 1). int bisa diperlebar menjadi long, jadi pencarian berhenti sebelum masuk boxing (fase 2).
### 2. Jelaskan perpindahan overload pada tabel Langkah 3!
### * Semua aktif: dipilih `long` lewat widening. Tanpa `long`: dipilih `Integer` lewat boxing. Tanpa `Integer`: 5 di-boxing menjadi Integer lalu dipandang sebagai `Object`. Tanpa ketiganya: dipilih `int...` lewat varargs, yaitu pilihan terakhir.
### 3. Mengapa tampilLong(5) gagal, sedangkan tampil(5) bisa berakhir di tampil(Object)?
### * `tampilLong(5)` butuh int ke long lalu ke Long, yaitu widening dilanjutkan boxing, dan ini tidak diizinkan. `tampil(Object)` memakai int ke Integer lalu ke Object, yaitu boxing dilanjutkan widening, dan ini diizinkan.
### 4. Tantangan: output Resolusi.tampil((short) 3) dan Resolusi.tampil('A')?
### * Keduanya memanggil `tampil(long)` karena short dan char bisa diperlebar menjadi long. Huruf 'A' tercetak 65 karena itu kode karakternya.
```
tampil(long) : 3
tampil(long) : 65
```

## Percobaan 3 (Overloading Konstruktor)
### Class Kucing
```java
package id.ac.polinema.overloading.percobaan3;

public class Kucing {
    private String nama;
    private int umur;

    // Pertanyaan 3: konstruktor tanpa parameter
    public Kucing() {
        this("Tanpa Nama");
        System.out.println("Konstruktor 0 parameter selesai");
    }

    public Kucing(String nama) {
        this(nama, 1);
        System.out.println("Konstruktor 1 parameter selesai");
    }

    public Kucing(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        System.out.println("Konstruktor 2 parameter selesai");
    }

    public void info() {
        System.out.println("Kucing " + nama + ", umur " + umur + " tahun");
    }
}
```
### Class MainPercobaan3
```java
package id.ac.polinema.overloading.percobaan3;

public class MainPercobaan3 {
    public static void main(String[] args) {
        Kucing a = new Kucing("Tom");
        a.info();
        System.out.println();
        Kucing b = new Kucing("Garfield", 5);
        b.info();

        // Pertanyaan 3: uji konstruktor tanpa parameter
        System.out.println();
        Kucing c = new Kucing();
        c.info();
    }
}
```
### Output
```
Konstruktor 2 parameter selesai
Konstruktor 1 parameter selesai
Kucing Tom, umur 1 tahun

Konstruktor 2 parameter selesai
Kucing Garfield, umur 5 tahun

Konstruktor 2 parameter selesai
Konstruktor 1 parameter selesai
Konstruktor 0 parameter selesai
Kucing Tanpa Nama, umur 1 tahun
```
### Eksperimen: new Kucing() sebelum ada konstruktor tanpa parameter
```
MainPercobaan3.java:13: error: no suitable constructor found for Kucing(no arguments)
        Kucing c = new Kucing();
                   ^
    constructor Kucing.Kucing(String) is not applicable
      (actual and formal argument lists differ in length)
    constructor Kucing.Kucing(String,int) is not applicable
      (actual and formal argument lists differ in length)
1 error
```
## Pertanyaan Percobaan 3
### 1. Mengapa "Konstruktor 2 parameter selesai" tercetak lebih dulu pada new Kucing("Tom")?
### * Baris pertama konstruktor 1 parameter adalah `this(nama, 1);`, sehingga konstruktor 2 parameter dijalankan sampai selesai dulu, baru kembali mencetak pesan konstruktor 1 parameter.
### 2. Apa keuntungan this(nama, 1) dibandingkan menyalin isi konstruktor kedua?
### * Pengisian atribut cukup ditulis di satu tempat. Kalau ada perubahan, cukup mengubah satu konstruktor.
### 3. Tambahkan public Kucing(). Tuliskan output dan urutan konstruktornya!
### * Hasilnya ada di bagian akhir output di atas. `Kucing()` dipanggil lebih dulu, lalu `Kucing(String)`, lalu `Kucing(String, int)`. Yang selesai dan mencetak pesan urutannya terbalik: 2 parameter, 1 parameter, lalu 0 parameter.

## Percobaan 4 (Dasar Overriding)
### Class Ikan
```java
package id.ac.polinema.overriding.percobaan4;

public class Ikan {
    public void swim() {
        System.out.println("Ikan bisa berenang");
    }

    public Ikan beranak() {
        return new Ikan();
    }
}
```
### Class Piranha
```java
package id.ac.polinema.overriding.percobaan4;

public class Piranha extends Ikan {
    @Override
    public void swim() {
        super.swim();
        System.out.println("Piranha bisa makan daging");
    }

    @Override
    public Piranha beranak() {
        return new Piranha();
    }
}
```
### Class MainPercobaan4
```java
package id.ac.polinema.overriding.percobaan4;

public class MainPercobaan4 {
    public static void main(String[] args) {
        Ikan a = new Ikan();
        Piranha c = new Piranha();

        a.swim();
        c.swim();

        Piranha anak = c.beranak();
        System.out.println("Tipe objek anak: " + anak.getClass().getSimpleName());
    }
}
```
### Output
```
Ikan bisa berenang
Ikan bisa berenang
Piranha bisa makan daging
Tipe objek anak: Piranha
```
### Eksperimen
| Perubahan | Pesan error |
|---|---|
| Hapus `public` pada `swim()` di Piranha | `swim() in Piranha cannot override swim() in Ikan; attempting to assign weaker access privileges; was public` |
| Tambahkan `final` pada `swim()` di Ikan | `swim() in Piranha cannot override swim() in Ikan; overridden method is final` |
| Ubah menjadi `swim(int jarak)`, `@Override` tetap ada | `swim(int) in Piranha does not override or implement a method from a supertype` |
| Tambahkan `throws Exception` pada `swim()` di Piranha | `swim() in Piranha cannot override swim() in Ikan; overridden method does not throw Exception` |
### * Pada baris keempat, compiler juga menampilkan `unreported exception Exception; must be caught or declared to be thrown` di MainPercobaan4 karena `c.swim()` dipanggil tanpa try-catch.
## Pertanyaan Percobaan 4
### 1. Bandingkan a.swim() dan c.swim(). Apa peran super.swim()?
### * `a.swim()` mencetak satu baris milik Ikan. `c.swim()` mencetak dua baris karena `super.swim()` menjalankan versi Ikan dulu. Bila `super.swim()` dihapus, `c.swim()` hanya mencetak "Piranha bisa makan daging".
### 2. Apa manfaat covariant return pada beranak()? Apakah Piranha anak = a.beranak(); valid?
### * Hasil `c.beranak()` langsung bertipe Piranha sehingga tidak perlu casting. `Piranha anak = a.beranak();` tidak valid, karena `a` bertipe Ikan dan method-nya mengembalikan Ikan: `incompatible types: Ikan cannot be converted to Piranha`.
### 3. Untuk tiap baris tabel, sebutkan aturan overriding yang dilanggar!
### * Baris 1: access modifier tidak boleh lebih sempit dari superclass.
### * Baris 2: method final tidak boleh di-override.
### * Baris 3: nama dan daftar parameter harus sama persis.
### * Baris 4: tidak boleh melempar checked exception baru.
### 4. Pada baris ketiga, apa yang terjadi bila @Override dihapus?
### * Kode lolos kompilasi. `swim(int)` menjadi overloading, bukan overriding, sehingga `c.swim()` menjalankan versi Ikan.
```
Ikan bisa berenang
Ikan bisa berenang
Tipe objek anak: Piranha
```
### 5. Tantangan: jika swim() di Ikan dibuat private, apa yang terjadi?
### * Terjadi error. Method private tidak terlihat oleh subclass, sehingga `@Override` di Piranha tidak punya method yang ditimpa. `super.swim()` dan `a.swim()` juga ikut error.
```
MainPercobaan4.java:8: error: swim() has private access in Ikan
        a.swim();
         ^
Piranha.java:4: error: swim() in Piranha does not override or implement a method from a supertype
    @Override
    ^
Piranha.java:6: error: swim() has private access in Ikan
        super.swim();
             ^
3 errors
```

## Percobaan 5 (Overloading dan Overriding Bersama)
### Class Karyawan
```java
package id.ac.polinema.overriding.percobaan5;

public class Karyawan {
    protected String nip;
    protected String nama;
    protected String golongan;
    protected double gajiPokok;

    public Karyawan(String nip, String nama, String golongan) {
        this.nip = nip;
        this.nama = nama;
        this.golongan = golongan;
        this.gajiPokok = hitungGajiPokok(golongan);
    }

    private static double hitungGajiPokok(String golongan) {
        return switch (golongan) {
            case "1" -> 5000000;
            case "2" -> 3000000;
            case "3" -> 2000000;
            case "4" -> 1000000;
            case "5" -> 750000;
            default -> throw new IllegalArgumentException(
                    "Golongan tidak dikenal: " + golongan);
        };
    }

    public String getNama() {
        return nama;
    }

    public double getGaji() {
        return gajiPokok;
    }

    public void lihatInfo() {
        System.out.println("NIP       : " + nip);
        System.out.println("Nama      : " + nama);
        System.out.println("Golongan  : " + golongan);
        System.out.printf("Gaji      : %.0f%n", getGaji());
    }
}
```
### Class Staff
```java
package id.ac.polinema.overriding.percobaan5;

public class Staff extends Karyawan {
    private int jamLembur;
    private double tarifLembur;

    public Staff(String nip, String nama, String golongan,
                 int jamLembur, double tarifLembur) {
        super(nip, nama, golongan);
        this.jamLembur = jamLembur;
        this.tarifLembur = tarifLembur;
    }

    // OVERLOADING: nama sama dengan getGaji() Karyawan, parameter berbeda
    public double getGaji(int jamLembur, double tarifLembur) {
        return super.getGaji() + jamLembur * tarifLembur;
    }

    // OVERRIDING: signature sama persis dengan getGaji() Karyawan
    @Override
    public double getGaji() {
        return getGaji(jamLembur, tarifLembur);
    }

    @Override
    public void lihatInfo() {
        super.lihatInfo();
        System.out.println("Jam lembur: " + jamLembur);
        System.out.printf("Tarif/jam : %.0f%n", tarifLembur);
    }
}
```
### Class Manager
```java
package id.ac.polinema.overriding.percobaan5;

public class Manager extends Karyawan {
    private double tunjangan;
    private String bagian;
    private Staff[] bawahan;

    public Manager(String nip, String nama, String golongan,
                   double tunjangan, String bagian, Staff[] bawahan) {
        super(nip, nama, golongan);
        this.tunjangan = tunjangan;
        this.bagian = bagian;
        this.bawahan = bawahan;
    }

    @Override
    public double getGaji() {
        return super.getGaji() + tunjangan;
    }

    public void viewStaff() {
        System.out.println("----------------------------");
        for (Staff s : bawahan) {
            s.lihatInfo();
            System.out.println("----------------------------");
        }
    }

    @Override
    public void lihatInfo() {
        System.out.println("Manager   : " + bagian);
        super.lihatInfo();
        System.out.printf("Tunjangan : %.0f%n", tunjangan);
        viewStaff();
    }
}
```
### Class MainPercobaan5
```java
package id.ac.polinema.overriding.percobaan5;

public class MainPercobaan5 {
    public static void main(String[] args) {
        Staff usman = new Staff("0003", "Usman", "2", 10, 10000);
        Staff anugrah = new Staff("0005", "Anugrah", "2", 10, 55000);

        Manager tedjo = new Manager("101", "Tedjo", "1", 5000000,
                "Administrasi", new Staff[] {usman, anugrah});

        tedjo.lihatInfo();

        System.out.println();
        System.out.println("Simulasi lembur Usman 20 jam @ 15000 = "
                + (long) usman.getGaji(20, 15000));
    }
}
```
### Output
```
Manager   : Administrasi
NIP       : 101
Nama      : Tedjo
Golongan  : 1
Gaji      : 10000000
Tunjangan : 5000000
----------------------------
NIP       : 0003
Nama      : Usman
Golongan  : 2
Gaji      : 3100000
Jam lembur: 10
Tarif/jam : 10000
----------------------------
NIP       : 0005
Nama      : Anugrah
Golongan  : 2
Gaji      : 3550000
Jam lembur: 10
Tarif/jam : 55000
----------------------------

Simulasi lembur Usman 20 jam @ 15000 = 3300000
```
## Pertanyaan Percobaan 5
### 1. Tunjuk method overloading dan overriding pada ketiga class!
### * Overloading: `getGaji(int jamLembur, double tarifLembur)` di Staff terhadap `getGaji()`. Namanya sama, parameternya berbeda.
### * Overriding: `getGaji()` di Staff dan Manager, serta `lihatInfo()` di Staff dan Manager. Nama dan parameternya sama persis dengan milik Karyawan.
### 2. Mengapa getGaji(int, double) memakai super.getGaji()? Apa yang terjadi bila diganti getGaji()?
### * `super.getGaji()` mengambil gaji pokok dari Karyawan, sedangkan `getGaji()` di Staff memakai ulang rumus di `getGaji(int, double)`. Bila diganti `getGaji()`, kedua method saling memanggil tanpa henti dan program berhenti dengan `StackOverflowError`.
### 3. Apa akibatnya bila getGaji() di Staff ditulis return jamLembur * tarifLembur;?
### * Gaji pokok hilang: Usman menjadi 100000 dan Anugrah menjadi 550000. Gaji Manager tidak berubah (tetap 10000000) karena Manager punya `getGaji()` sendiri yang memakai gaji pokok Karyawan.
### 4. Apa hubungan Manager dengan Staff? Bandingkan dengan Karyawan!
### * Manager dengan Staff adalah has-a (agregasi) lewat atribut `private Staff[] bawahan;`. Manager dengan Karyawan adalah is-a lewat `extends Karyawan`.

## TUGAS
### Tugas 1 (Overloading pada Segitiga)
### Class Segitiga
```java
package id.ac.polinema.overloading.tugas1;

public class Segitiga {
    private int sudut;

    // Mengembalikan jumlah dua sudut lain: 180 - sudutA
    public int sisaSudut(int sudutA) {
        validasiSudut(sudutA);
        sudut = 180 - sudutA;
        return sudut;
    }

    // Mengembalikan sudut ketiga: 180 - (sudutA + sudutB)
    public int sisaSudut(int sudutA, int sudutB) {
        validasiSudut(sudutA + sudutB);
        sudut = 180 - (sudutA + sudutB);
        return sudut;
    }

    // Keliling segitiga sembarang
    public int keliling(int sisiA, int sisiB, int sisiC) {
        return sisiA + sisiB + sisiC;
    }

    // Keliling segitiga siku-siku (sisiA dan sisiB = sisi tegak)
    public double keliling(int sisiA, int sisiB) {
        double c = Math.sqrt(sisiA * sisiA + sisiB * sisiB);
        return sisiA + sisiB + c;
    }

    public int getSudut() {
        return sudut;
    }

    private void validasiSudut(int jumlahSudut) {
        if (jumlahSudut <= 0 || jumlahSudut >= 180) {
            throw new IllegalArgumentException(
                    "Jumlah sudut harus > 0 dan < 180, diberikan: " + jumlahSudut);
        }
    }
}
```
### Class MainTugas1
```java
package id.ac.polinema.overloading.tugas1;

public class MainTugas1 {
    public static void main(String[] args) {
        Segitiga t = new Segitiga();
        System.out.println("Jumlah dua sudut lain : " + t.sisaSudut(60));
        System.out.println("Sudut ketiga          : " + t.sisaSudut(60, 50));
        System.out.println("Keliling 3, 4, 5      : " + t.keliling(3, 4, 5));
        System.out.println("Keliling siku 3, 4    : " + t.keliling(3, 4));
        System.out.println("Keliling siku 5, 12   : " + t.keliling(5, 12));
    }
}
```
### Output
```
Jumlah dua sudut lain : 120
Sudut ketiga          : 70
Keliling 3, 4, 5      : 12
Keliling siku 3, 4    : 12.0
Keliling siku 5, 12   : 30.0
```
### (a) Apakah tipe kembalian yang berbeda membuat keliling() sah sebagai overloading?
### * Bukan. Pembeda sebenarnya adalah jumlah parameternya: `keliling(3, 4, 5)` punya tiga dan `keliling(3, 4)` punya dua. Tipe kembalian tidak dihitung sebagai pembeda.
### (b) Apa yang terjadi bila t.keliling(3, 4.0) dipanggil?
### * Error kompilasi, karena `keliling(int, int)` hanya menerima int, dan 4.0 (double) tidak bisa otomatis dipersempit menjadi int.
```
MainTugas1.java:10: error: incompatible types: possible lossy conversion from double to int
        System.out.println("Keliling siku 5, 12   : " + t.keliling(3, 4.0));
                                                                      ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```
### Tugas 2 (Manusia, Dosen, Mahasiswa)
### Class Manusia
```java
package id.ac.polinema.overriding.tugas2;

public class Manusia {
    public void bernafas() {
        System.out.println("Manusia bernafas dengan paru-paru");
    }

    public void makan() {
        System.out.println("Manusia makan nasi");
    }
}
```
### Class Dosen
```java
package id.ac.polinema.overriding.tugas2;

public class Dosen extends Manusia {
    @Override
    public void makan() {
        super.makan();
        System.out.println("Dosen makan di kantin fakultas");
    }

    public void lembur() {
        System.out.println("Dosen lembur menilai ujian");
    }
}
```
### Class Mahasiswa
```java
package id.ac.polinema.overriding.tugas2;

public class Mahasiswa extends Manusia {
    @Override
    public void makan() {
        System.out.println("Mahasiswa makan di kantin kampus");
    }

    public void tidur() {
        System.out.println("Mahasiswa tidur di perpustakaan");
    }
}
```
### Class MainTugas2
```java
package id.ac.polinema.overriding.tugas2;

public class MainTugas2 {
    public static void main(String[] args) {
        Manusia manusia = new Manusia();
        Dosen dosen = new Dosen();
        Mahasiswa mhs = new Mahasiswa();

        System.out.println("== Manusia ==");
        manusia.bernafas();
        manusia.makan();

        System.out.println("== Dosen ==");
        dosen.bernafas();
        dosen.makan();
        dosen.lembur();

        System.out.println("== Mahasiswa ==");
        mhs.bernafas();
        mhs.makan();
        mhs.tidur();
    }
}
```
### Output
```
== Manusia ==
Manusia bernafas dengan paru-paru
Manusia makan nasi
== Dosen ==
Manusia bernafas dengan paru-paru
Manusia makan nasi
Dosen makan di kantin fakultas
Dosen lembur menilai ujian
== Mahasiswa ==
Manusia bernafas dengan paru-paru
Mahasiswa makan di kantin kampus
Mahasiswa tidur di perpustakaan
```
### (a) Mengapa bernafas() pada Mahasiswa mencetak teks milik Manusia, sedangkan makan() tidak?
### * Karena `bernafas()` tidak di-override sehingga memakai versi warisan, sedangkan `makan()` di-override oleh Mahasiswa.
### (b) Bandingkan makan() pada Dosen dan Mahasiswa!
### * Dosen memanggil `super.makan()`, sehingga "Manusia makan nasi" ikut tercetak sebelum teks Dosen. Mahasiswa tidak memanggilnya, sehingga perilaku lama diganti seluruhnya.
### Tugas 3 (Jawab Singkat)
### 1. Lengkapi tabel perbandingan!
| Aspek | Overloading | Overriding |
|---|---|---|
| Lokasi terjadi | Di class yang sama, atau antara superclass dan subclass | Di subclass terhadap method superclass |
| Signature (parameter) | Harus berbeda jumlah, tipe, atau urutannya | Harus sama persis |
| Tipe kembalian | Bebas, tetapi bukan pembeda | Sama, atau subclass-nya (covariant) |
| Access modifier | Bebas | Sama atau lebih luas |
| Peran `@Override` | Tidak dipakai | Memastikan method benar-benar menimpa milik superclass |
### 2. Kapan memilih overloading dan kapan overriding?
### * Overloading dipilih kalau fungsinya sama tetapi inputnya berbeda, contohnya `kali(int, int)` dan `kali(double, double)`. Overriding dipilih kalau subclass perlu perilaku berbeda dari superclass, contohnya `getGaji()` di Staff dan Manager.
### 3. Mengapa method static, private, dan final tidak dapat di-override?
### * static: milik class, bukan milik objek, sehingga method yang sama di subclass hanya menyembunyikan (hiding), bukan menimpa.
### * private: tidak terlihat oleh subclass, sehingga method bernama sama di subclass dianggap method baru.
### * final: memang dikunci oleh pembuat class supaya perilakunya tidak bisa diubah subclass.
