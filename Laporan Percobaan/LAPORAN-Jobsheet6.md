# LAPORAN JOBSHEET 6
## Percobaan 1 (Single Inheritance)
### Class ClassA
```java
package id.ac.polinema.inheritance.percobaan1;

public class ClassA {
    public int x, y;
    public void getNilai() {
        System.out.println("Nilai x: " + x);
        System.out.println("Nilai y: " + y);
    }
}
```
### Error ketika ClassB belum memakai extends
```
ClassB.java:9: error: cannot find symbol
        System.out.println("Jumlah: " + (x + y + z));
                                         ^
  symbol:   variable x
  location: class ClassB
ClassB.java:9: error: cannot find symbol
        System.out.println("Jumlah: " + (x + y + z));
                                             ^
  symbol:   variable y
  location: class ClassB
MainPercobaan1.java:6: error: cannot find symbol
        hitung.x = 20;
              ^
  symbol:   variable x
  location: variable hitung of type ClassB
MainPercobaan1.java:7: error: cannot find symbol
        hitung.y = 30;
              ^
  symbol:   variable y
  location: variable hitung of type ClassB
MainPercobaan1.java:9: error: cannot find symbol
        hitung.getNilai();
              ^
  symbol:   method getNilai()
  location: variable hitung of type ClassB
5 errors
```
### Class ClassB
```java
package id.ac.polinema.inheritance.percobaan1;

public class ClassB extends ClassA {
    public int z;
    public void getNilaiZ() {
        System.out.println("Nilai z: " + z);
    }
    public void getJumlah() {
        System.out.println("Jumlah: " + (x + y + z));
    }
}
```
### Class MainPercobaan1
```java
package id.ac.polinema.inheritance.percobaan1;

public class MainPercobaan1 {
    public static void main(String[] args) {
        ClassB hitung = new ClassB();
        hitung.x = 20;
        hitung.y = 30;
        hitung.z = 5;
        hitung.getNilai();
        hitung.getNilaiZ();
        hitung.getJumlah();
    }
}
```
### Output
```
Nilai x: 20
Nilai y: 30
Nilai z: 5
Jumlah: 55
```
## Pertanyaan Percobaan 1
### 1. Mengapa kompilasi pada Langkah 5 gagal? Tuliskan pesan error pertama!
### * Karena ClassB memakai `x` dan `y` padahal belum mewarisi ClassA. Pesan pertama: `ClassB.java:9: error: cannot find symbol, symbol: variable x, location: class ClassB`.
### 2. Baris mana yang diubah pada Langkah 6 dan apa artinya?
### * Deklarasi class menjadi `public class ClassB extends ClassA`. Artinya ClassB mewarisi ClassA. ClassA sebagai superclass dan ClassB sebagai subclass.
### 3. Sebutkan atribut dan method yang dapat dipakai objek hitung!
### * Dari ClassA: `x`, `y`, `getNilai()`.
### * Dari ClassB: `z`, `getNilaiZ()`, `getJumlah()`.
### 4. Mengapa hitung.x = 20 diperbolehkan padahal x tidak dideklarasikan di ClassB?
### * Karena `x` diwarisi dari ClassA dan bersifat public, sehingga objek ClassB juga memilikinya.
### 5. Apa risiko atribut x dan y dibuat public?
### * Nilainya bisa diubah bebas dari class mana pun tanpa pengecekan, sehingga data bisa berisi nilai yang salah (melanggar encapsulation).
### 6. Apa yang terjadi jika ClassB extends ClassA, ClassD?
### * Terjadi error kompilasi. Java hanya mengizinkan satu superclass langsung untuk setiap class.
```
ClassB.java:3: error: '{' expected
public class ClassB extends ClassA, ClassD {
                                  ^
1 error
```

## Percobaan 2 (Hak Akses)
### Error ketika getJumlah() memakai x dan y yang private
```
ClassB.java:14: error: x has private access in ClassA
        System.out.println("Jumlah: " + (x + y + z));
                                         ^
ClassB.java:14: error: y has private access in ClassA
        System.out.println("Jumlah: " + (x + y + z));
                                             ^
2 errors
```
### Perbaikan A (protected)
```java
public class ClassA {
    protected int x, y;
```
### Output
```
Nilai x: 20
Nilai y: 30
Nilai z: 5
Jumlah: 55
```
### Perbaikan B (private dan getter)
### Class ClassA
```java
package id.ac.polinema.inheritance.percobaan2;

public class ClassA {
    private  int x, y;

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void getNilai() {
        System.out.println("Nilai x: " + x);
        System.out.println("Nilai y: " + y);
    }
}
```
### Class ClassB
```java
package id.ac.polinema.inheritance.percobaan2;

public class ClassB extends ClassA {
    public int z;

    public void setZ(int z) {
        this.z = z;
    }

    public void getNilaiZ() {
        System.out.println("Nilai z: " + z);
    }
    public void getJumlah() {
        System.out.println("Jumlah: " + (getX() + getY() + z));
    }
}
```
### Class MainPercobaan1
```java
package id.ac.polinema.inheritance.percobaan2;

public class MainPercobaan1 {
    public static void main(String[] args) {
        ClassB hitung = new ClassB();
        hitung.setX(20);
        hitung.setY(30);
        hitung.z = 5;
        hitung.getNilai();
        hitung.getNilaiZ();
        hitung.getJumlah();
    }
}
```
### Output
```
Nilai x: 20
Nilai y: 30
Nilai z: 5
Jumlah: 55
```
## Pertanyaan Percobaan 2
### 1. Di file dan baris mana error muncul? Mengapa tidak muncul di class main?
### * Di `ClassB.java` baris 14, pesannya `x has private access in ClassA` dan `y has private access in ClassA`. Class main tidak error karena hanya memanggil method public seperti `setX()` dan `getNilai()`.
### 2. Jelaskan penyebab error berdasarkan tabel kontrol pengaksesan!
### * Member private hanya bisa diakses oleh class yang sama. ClassB adalah class lain walaupun subclass dan satu package, jadi tidak boleh mengakses `x` dan `y` langsung.
### 3. Mengapa hitung.setX(20) diperbolehkan padahal x private? Di mana nilai x tersimpan?
### * Karena `setX()` public dan diwarisi ClassB. Yang mengubah `x` adalah kode di dalam ClassA sendiri. Nilainya tersimpan di dalam objek `hitung`, pada bagian yang berasal dari ClassA.
### 4. Bandingkan Perbaikan A dan Perbaikan B. Mana yang dipilih?
### * Perbaikan A lebih singkat, tetapi subclass dan class satu package bisa mengubah `x` dan `y` langsung. Perbaikan B tetap menyembunyikan atribut dan aksesnya lewat method. Untuk program sungguhan saya memilih Perbaikan B karena encapsulation lebih terjaga dan validasi bisa ditambahkan di setter.
### 5. Jika beda package, apakah ClassB tetap bisa mengakses atribut protected? Bagaimana jika default?
### * Atribut protected tetap bisa diakses karena ClassB adalah subclass. Atribut default tidak bisa, karena hanya berlaku untuk package yang sama.

## Percobaan 3 (this dan super)
### Class Bangun
```java
package id.ac.polinema.inheritance.percobaan3;

public class Bangun {
    protected double phi;
    protected int r;
}
```
### Class Tabung (setelah Eksperimen 1 dan Eksperimen 2)
```java
package id.ac.polinema.inheritance.percobaan3;

public class Tabung extends Bangun{
    protected int t;
    protected int r = 5;

    public void setSuperPhi(double phi) {
        this.phi = phi;
    }
    public void setSuperR(int r) {
        super.r = r;
    }
    public void setT(int t) {
        this.t = t;
    }
    public void volume() {
        System.out.println("Volume tabung adalah: " + (this.phi * super.r * super.r * this.t));
    }

    public void cekR() {
        System.out.println("r   = " + r);
        System.out.println("this.r = " + this.r);
        System.out.println("super.r = " + super.r);
    }
}
```
### Class MainPercobaan3
```java
package id.ac.polinema.inheritance.percobaan3;

public class MainPercobaan3 {
    public static void main(String[] args) {
        Tabung tabung = new Tabung();
        tabung.setSuperPhi(3.14);
        tabung.setSuperR(10);
        tabung.setT(3);
        tabung.volume();
        tabung.cekR();
    }
}
```
### Output
```
Volume tabung adalah: 942.0
r   = 5
this.r = 5
super.r = 10
```
### * Dengan `super.phi` maupun `this.phi`, volume yang tercetak sama yaitu 942.0.
## Pertanyaan Percobaan 3
### 1. Jelaskan fungsi super pada setSuperPhi() dan setSuperR()!
### * `super` menunjuk atribut `phi` dan `r` milik Bangun, sehingga nilai parameter disimpan ke atribut superclass, bukan ke parameter yang namanya sama.
### 2. Jelaskan fungsi super dan this pada rumus volume()!
### * `super.phi` dan `super.r` mengambil nilai dari Bangun, sedangkan `this.t` mengambil tinggi milik Tabung sendiri.
### 3. Mengapa Tabung bisa mengakses phi dan r? Apa yang terjadi bila keduanya private?
### * Karena keduanya diwarisi dari Bangun dan bersifat protected. Bila diubah menjadi private, muncul error `phi has private access in Bangun` dan `r has private access in Bangun`.
### 4. Pada Eksperimen 1, apakah output berubah?
### * Tidak. Tabung tidak punya atribut `phi` sendiri, sehingga `this.phi` dan `super.phi` menunjuk atribut yang sama yaitu milik Bangun.
### 5. Pada Eksperimen 2, mengapa r, this.r, dan super.r berbeda? Kapan super. wajib dipakai?
### * `r` dan `this.r` menunjuk atribut milik Tabung (5), sedangkan `super.r` menunjuk milik Bangun (10). Awalan `super.` wajib ketika subclass punya atribut bernama sama (shadowing) dan kita butuh nilai milik superclass.

## Percobaan 4 (Konstruktor dan Multilevel Inheritance)
### Class ClassA
```java
package id.ac.polinema.inheritance.percobaan4;

public class ClassA {
    ClassA() {
        System.out.println("Konstruktor A dijalankan");
    }
}
```
### Class ClassB
```java
package id.ac.polinema.inheritance.percobaan4;

public class ClassB extends ClassA{
    ClassB() {
        System.out.println("Konstruktor B dijalankan");
    }
}
```
### Class ClassC
```java
package id.ac.polinema.inheritance.percobaan4;

public class ClassC extends ClassB{
    ClassC() {
        System.out.println("Konstruktor C dijalankan");
    }
}
```
### Class MainPercobaan4
```java
package id.ac.polinema.inheritance.percobaan4;

public class MainPercobaan4 {
    public static void main(String[] args) {
        ClassC test = new ClassC();
    }
}
```
### Output
```
Konstruktor A dijalankan
Konstruktor B dijalankan
Konstruktor C dijalankan
```
### Modifikasi 1 (super() di baris pertama)
```java
ClassC() {
    super();
    System.out.println("Konstruktor C dijalankan");
}
```
### Output
```
Konstruktor A dijalankan
Konstruktor B dijalankan
Konstruktor C dijalankan
```
### Modifikasi 2 (super() di baris kedua)
```java
package id.ac.polinema.inheritance.percobaan4;

public class ClassC extends ClassB{
    ClassC() {
        
        System.out.println("Konstruktor C dijalankan");
        super();
    }
}
```
### Hasil kompilasi dengan aturan Java 21 (`javac --release 21`)
```
ClassC.java:7: error: flexible constructors is not supported in -source 21
        super();
             ^
  (use -source 25 or higher to enable flexible constructors)
1 error
```
### Hasil dengan JDK 27 yang terpasang di laptop
```
Konstruktor C dijalankan
Konstruktor A dijalankan
Konstruktor B dijalankan
```
### * Pada jobsheet, Modifikasi 2 seharusnya error. Di laptop saya memakai JDK 27, dan sejak JDK 25 pernyataan boleh ditulis sebelum `super()` (flexible constructor bodies), sehingga kodenya lolos kompilasi. Urutan output berubah: C tercetak lebih dulu, baru A dan B.
## Pertanyaan Percobaan 4
### 1. Sebutkan superclass dan subclass. Mengapa ClassB berperan ganda?
### * ClassA superclass dari ClassB, dan ClassB superclass dari ClassC. ClassB berperan ganda karena menjadi subclass (`extends ClassA`) sekaligus superclass bagi ClassC.
### 2. Mengapa konstruktor ClassA dan ClassB ikut dijalankan?
### * Karena setiap konstruktor subclass memanggil konstruktor superclass-nya lebih dulu. Bagian ClassA dan ClassB di dalam objek ClassC harus disiapkan dulu.
### 3. Mengapa output Modifikasi 1 tidak berbeda?
### * Karena compiler sudah menambahkan `super();` otomatis kalau tidak ditulis. Menulisnya sendiri hasilnya sama.
### 4. Aturan apa yang dilanggar pada Modifikasi 2 dan mengapa aturan itu ada?
### * Sebelum JDK 25, `super(...)` wajib menjadi pernyataan pertama di konstruktor. Tujuannya supaya bagian superclass selesai disiapkan sebelum subclass memakainya. Pada JDK 25 ke atas aturan ini dilonggarkan, asalkan kode sebelum `super()` tidak memakai objek yang sedang dibuat.
### 5. Tuliskan urutan proses ketika new ClassC() dieksekusi!
1. `new ClassC()` memanggil konstruktor ClassC.
2. Konstruktor ClassC memanggil konstruktor ClassB lewat `super()`.
3. Konstruktor ClassB memanggil konstruktor ClassA lewat `super()`.
4. Konstruktor ClassA berjalan dan mencetak "Konstruktor A dijalankan".
5. Kembali ke ClassB, tercetak "Konstruktor B dijalankan".
6. Kembali ke ClassC, tercetak "Konstruktor C dijalankan".

## Percobaan 5 (Konstruktor Berparameter dan Overriding)
### Class Komputer
```java
package id.ac.polinema.inheritance.percobaan5;

public class Komputer {
    protected String merk;
    protected int kapasitasMemory;
    protected int kecepatanCPU;
    
    public Komputer(String merk, int memory, int cpu) {
        this.merk = merk;
        this.kapasitasMemory = memory;
        this.kecepatanCPU = cpu;
    }

    public void showInfo() {
        System.out.println("Merk               : " + merk);
        System.out.println("Kapasitas Memory    :" + kapasitasMemory + " MB");
        System.out.println("Kecepatan CPU    :" + kecepatanCPU + " MHz");
    }
    public void nyalakanKomputer() {
        System.out.println("Komputer " + merk + " dinyalakan");
    }
}
```
### Class Desktop
```java
package id.ac.polinema.inheritance.percobaan5;

public class Desktop extends Komputer{
    protected String printer;

    public Desktop(String merk, int memory, int cpu, String printer) {
        super(merk, memory, cpu);
        this.printer = printer;
    }

    @Override 
    public void showInfo() {
        super.showInfo();
        System.out.println("Printer     : " + printer);
    }
}
```
### Class Laptop
```java
package id.ac.polinema.inheritance.percobaan5;

public class Laptop extends Komputer{
    protected int resolusiLayar;

    public Laptop(String merk, int memory, int cpu, int resolusi) {
        super(merk, memory, cpu);
        this.resolusiLayar = resolusi;
    }

    @Override 
    public void showInfo() {
        super.showInfo();
        System.out.println("Resolusi Layar  : " + resolusiLayar + "p");
    }
}
```
### Class MainPercobaan5
```java
package id.ac.polinema.inheritance.percobaan5;

public class MainPercobaan5 {
    public static void main(String[] args) {
        Desktop desk = new Desktop("Dell", 2048, 3500, "Canon");
        Laptop lap = new Laptop("Asus", 4096, 2500, 720);
        desk.showInfo();
        System.out.println();
        lap.showInfo();
        System.out.println();
        desk.nyalakanKomputer();
    }
}
```
### Output
```
Merk               : Dell
Kapasitas Memory    :2048 MB
Kecepatan CPU    :3500 MHz
Printer     : Canon

Merk               : Asus
Kapasitas Memory    :4096 MB
Kecepatan CPU    :2500 MHz
Resolusi Layar  : 720p

Komputer Dell dinyalakan
```
### Eksperimen 1 (super(...) dihapus)
```
Desktop.java:6: error: constructor Komputer in class Komputer cannot be applied to given types;
    public Desktop(String merk, int memory, int cpu, String printer) {
                                                                     ^
  required: String,int,int
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```
### Eksperimen 2 (showinfo() dengan @Override)
```
Desktop.java:11: error: showinfo() in Desktop does not override or implement a method from a supertype
    @Override
    ^
1 error
```
### Eksperimen 2 (showinfo() tanpa @Override)
```
Merk               : Dell
Kapasitas Memory    :2048 MB
Kecepatan CPU    :3500 MHz

Merk               : Asus
Kapasitas Memory    :4096 MB
Kecepatan CPU    :2500 MHz
Resolusi Layar  : 720p

Komputer Dell dinyalakan
```
## Pertanyaan Percobaan 5
### 1. Jelaskan fungsi super(merk, memory, cpu) pada konstruktor Desktop!
### * Memanggil konstruktor Komputer untuk mengisi `merk`, `kapasitasMemory`, dan `kecepatanCPU`. Baris berikutnya, `this.printer = printer;`, mengisi atribut milik Desktop sendiri.
### 2. Mengapa Eksperimen 1 error, padahal di Percobaan 4 super() tidak ditulis tetapi tetap jalan?
### * Compiler menambahkan `super();` tanpa argumen. Pada Percobaan 4 konstruktor tanpa parameter memang ada, sedangkan Komputer hanya punya konstruktor dengan 3 parameter.
### 3. Apa istilah untuk showInfo() yang ditulis di Komputer dan Desktop? Apa yang tercetak bila super.showInfo() dihapus?
### * Istilahnya overriding. Bila `super.showInfo();` pada Desktop dihapus, bagian Desktop hanya mencetak `Printer     : Canon`, tanpa merk, memory, dan CPU.
### 4. Jelaskan perbedaan hasil dengan dan tanpa @Override. Apa manfaatnya?
### * Dengan `@Override`, salah ketik langsung ditolak compiler. Tanpa `@Override`, kode lolos tetapi `showinfo()` dianggap method baru, sehingga baris Printer tidak tercetak. Manfaatnya, kesalahan nama method ketahuan sejak kompilasi.
### 5. Tantangan: class Workstation
### Class Workstation
```java
package id.ac.polinema.inheritance.percobaan5;

public class Workstation extends Desktop {
    protected String gpu;

    public Workstation(String merk, int memory, int cpu, String printer, String gpu) {
        super(merk, memory, cpu, printer);
        this.gpu = gpu;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("GPU         : " + gpu);
    }
}
```
### Class MainWorkstation
```java
package id.ac.polinema.inheritance.percobaan5;

public class MainWorkstation {
    public static void main(String[] args) {
        Workstation ws = new Workstation("HP", 16384, 4200, "Epson", "RTX A2000");
        ws.showInfo();
    }
}
```
### Output
```
Merk               : HP
Kapasitas Memory    :16384 MB
Kecepatan CPU    :4200 MHz
Printer     : Epson
GPU         : RTX A2000
```
### * Konstruktor yang terpanggil adalah Workstation, Desktop, dan Komputer. Isi yang selesai dijalankan berurutan mulai dari Komputer, lalu Desktop, lalu Workstation.

## TUGAS
### Tugas 1 (Pegawai, Dosen, DaftarGaji)
### Class Pegawai
```java
package id.ac.polinema.inheritance.tugas1;

public class Pegawai {
    protected String nip;
    protected String nama;
    protected String alamat;

    public Pegawai(String nip, String nama, String alamat) {
        this.nip = nip;
        this.nama = nama;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public int getGaji() {
        return 1500000;
    }
}
```
### Class Dosen
```java
package id.ac.polinema.inheritance.tugas1;

public class Dosen extends Pegawai {
    protected static final int TARIF_SKS = 100000;
    protected int jumlahSKS;

    public Dosen(String nip, String nama, String alamat) {
        super(nip, nama, alamat);
    }

    public void setSKS(int jumlahSKS) {
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public int getGaji() {
        return super.getGaji() + jumlahSKS * TARIF_SKS;
    }
}
```
### Class DaftarGaji
```java
package id.ac.polinema.inheritance.tugas1;

public class DaftarGaji {
    private Pegawai[] listPegawai;
    private int jumlah;

    public DaftarGaji(int kapasitas) {
        this.listPegawai = new Pegawai[kapasitas];
        this.jumlah = 0;
    }

    public void addPegawai(Pegawai p) {
        if (jumlah >= listPegawai.length) {
            System.out.println("Daftar gaji sudah penuh");
            return;
        }
        listPegawai[jumlah] = p;
        jumlah++;
    }

    public void printSemuaGaji() {
        for (int i = 0; i < jumlah; i++) {
            System.out.println(listPegawai[i].getNama() + " : " + listPegawai[i].getGaji());
        }
    }
}
```
### Class MainTugas1
```java
package id.ac.polinema.inheritance.tugas1;

public class MainTugas1 {
    public static void main(String[] args) {
        Pegawai budi = new Pegawai("P001", "Budi", "Malang");
        Dosen siti = new Dosen("D001", "Siti", "Surabaya");
        siti.setSKS(12);

        DaftarGaji daftar = new DaftarGaji(10);
        daftar.addPegawai(budi);
        daftar.addPegawai(siti);
        daftar.printSemuaGaji();
    }
}
```
### Output
```
Budi : 1500000
Siti : 2700000
```
### (a) Mengapa array Pegawai[] dapat menampung objek Dosen?
### * Karena Dosen adalah turunan Pegawai (is-a), sehingga objek Dosen juga dianggap Pegawai.
### (b) Versi getGaji() milik class mana yang dijalankan pada objek Dosen?
### * Versi milik Dosen, karena Java memilih method berdasarkan objek aslinya. Hasilnya 1500000 + 12 x 100000 = 2700000.
### Tugas 2 (Televisi dan TelevisiModern)
### Class Televisi
```java
package id.ac.polinema.inheritance.tugas2;

public class Televisi {
    public String merek;
    public int jumlahChannel;
    private int channelAktif;

    public Televisi(String merek, int jumlahChannel) {
        this.merek = merek;
        this.jumlahChannel = jumlahChannel;
        this.channelAktif = 1;
    }

    public void pindahChannel(int channel) {
        if (channel >= 1 && channel <= jumlahChannel) {
            this.channelAktif = channel;
        }
    }

    public int getChannelAktif() {
        return channelAktif;
    }
}
```
### Class TelevisiModern
```java
package id.ac.polinema.inheritance.tugas2;

public class TelevisiModern extends Televisi {
    private String modeTampilan;
    private String dvd;

    public TelevisiModern(String merek, int jumlahChannel) {
        super(merek, jumlahChannel);
        this.modeTampilan = "TV";
        this.dvd = "kosong";
    }

    public void gantiModusTampilan(String mode) {
        this.modeTampilan = mode;
    }

    public void masukkanDVD(String judul) {
        this.dvd = judul;
    }

    public void mainkanDVD() {
        System.out.println("Sedang memainkan DVD: " + dvd);
    }
}
```
### Class MainTugas2
```java
package id.ac.polinema.inheritance.tugas2;

public class MainTugas2 {
    public static void main(String[] args) {
        TelevisiModern tv = new TelevisiModern("Samsung", 100);
        System.out.println("Channel aktif: " + tv.getChannelAktif());
        tv.pindahChannel(20);
        System.out.println("Channel aktif sekarang: "
                + tv.getChannelAktif());
        tv.gantiModusTampilan("HDMI");
        tv.mainkanDVD();
        tv.masukkanDVD("The Matrix");
        tv.mainkanDVD();

        // Uji tambahan: channel di luar rentang 1 sampai 100
        tv.pindahChannel(150);
        System.out.println("Setelah pindahChannel(150): " + tv.getChannelAktif());
    }
}
```
### Output
```
Channel aktif: 1
Channel aktif sekarang: 20
Sedang memainkan DVD: kosong
Sedang memainkan DVD: The Matrix
Setelah pindahChannel(150): 20
```
### Uji Tambahan
### * Setelah `tv.pindahChannel(150)`, channel tetap 20 karena 150 di luar rentang 1 sampai 100. `channelAktif` tidak bisa diubah langsung dari MainTugas2 karena bersifat private di class Televisi. Jika dipaksa, muncul error:
```
MainTugas2.java:16: error: channelAktif has private access in Televisi
        tv.channelAktif = 150;
          ^
1 error
```
### Tugas 3 (Karakter Game)
### Class Character
```java
package id.ac.polinema.inheritance.pengayaan;

public class Character {
    protected String name;
    protected int level;
    protected int health;

    public Character(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public void attack(Character target) {
        target.health -= 10;
    }

    public void showStatus() {
        System.out.println(name + " | level: " + level + " | health: " + health);
    }
}
```
### Class Angel
```java
package id.ac.polinema.inheritance.pengayaan;

public class Angel extends Character {
    protected int potion;

    public Angel(String name, int level, int health, int potion) {
        super(name, level, health);
        this.potion = potion;
    }

    public void cure(Character target) {
        target.health = 100;
        potion--;
    }
}
```
### Class Human
```java
package id.ac.polinema.inheritance.pengayaan;

public class Human extends Character {
    protected int strength;

    public Human(String name, int level, int health, int strength) {
        super(name, level, health);
        this.strength = strength;
    }

    public void specialAttack(Character target) {
        target.health -= 10 + strength;
    }
}
```
### Class Wizard
```java
package id.ac.polinema.inheritance.pengayaan;

public class Wizard extends Character {
    protected int spell;

    public Wizard(String name, int level, int health, int spell) {
        super(name, level, health);
        this.spell = spell;
    }

    public void magic(Character target) {
        target.health -= 50;
        spell--;
    }
}
```
### Class MainTugas3
```java
package id.ac.polinema.inheritance.pengayaan;

public class MainTugas3 {
    public static void main(String[] args) {
        Angel esther = new Angel("Esther", 10, 100, 5);
        Human jackal = new Human("Jackal", 13, 100, 7);
        Wizard quistis = new Wizard("Quistis", 20, 100, 3);

        System.out.println("Begin game...");
        esther.showStatus();
        jackal.showStatus();
        quistis.showStatus();

        System.out.println("Jackal special attack to quistis, "
                + "quistis cast magic to jackal,");
        System.out.println("esther cure jackal, quistis attack esther...");
        jackal.specialAttack(quistis);
        quistis.magic(jackal);
        esther.cure(jackal);
        quistis.attack(esther);

        esther.showStatus();
        jackal.showStatus();
        quistis.showStatus();
    }
}
```
### Output
```
Begin game...
Esther | level: 10 | health: 100
Jackal | level: 13 | health: 100
Quistis | level: 20 | health: 100
Jackal special attack to quistis, quistis cast magic to jackal,
esther cure jackal, quistis attack esther...
Esther | level: 10 | health: 90
Jackal | level: 13 | health: 100
Quistis | level: 20 | health: 83
```
### Tugas 4 (Jawab Singkat)
### 1. Jelaskan perbedaan hubungan is-a dan has-a beserta contohnya!
### * is-a berarti sebuah class adalah jenis dari class lain dan ditulis dengan `extends`, contohnya Dosen adalah Pegawai. has-a berarti sebuah class memiliki objek class lain sebagai atribut, contohnya DaftarGaji memiliki kumpulan Pegawai (`private Pegawai[] listPegawai`).
### 2. Ringkas aturan pewarisan untuk member private, protected, dan konstruktor!
### * Member private tidak bisa diakses langsung oleh subclass, jadi harus lewat method seperti getter dan setter. Member protected bisa diakses subclass, termasuk yang beda package, dan juga class lain dalam package yang sama. Konstruktor tidak diwariskan, tetapi konstruktor superclass selalu dijalankan lebih dulu lewat `super(...)`. Kalau superclass hanya punya konstruktor berparameter, subclass wajib memanggil `super(...)` dengan argumen yang sesuai.
