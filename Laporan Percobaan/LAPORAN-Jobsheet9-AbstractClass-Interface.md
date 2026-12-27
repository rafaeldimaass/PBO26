# LAPORAN JOBSHEET 9 (ABSTRACT CLASS DAN INTERFACE)
## Percobaan 1 (Abstract Class)
### Class Hewan
```java
package id.ac.polinema.abstractClass;

public abstract class Hewan {
    protected int umur;

    protected Hewan() {
        this.umur = 0;
    }
    public void bertambahUmur() {
        this.umur += 1;
    }
    public abstract void bergerak();
}
```
### * Hewan dibuat abstract karena bersifat umum. Method `bergerak()` tidak punya isi dan wajib dilengkapi oleh class turunannya.
### Class Kucing
```java
package id.ac.polinema.abstractClass;

public class Kucing extends Hewan {
    @Override 
    public void bergerak() {
        System.out.println("Berjalan dengan KAKI, \"tap..tap..\"");
    }
}
```
### Class Ikan
```java
package id.ac.polinema.abstractClass;

public class Ikan extends Hewan {
    @Override 
    public void bergerak() {
        System.out.println("Berenang dengan SIRIP, \"wush..wush..\"");
    }
}
```
### Class Orang
```java
package id.ac.polinema.abstractClass;

public class Orang {
    private String nama;
    private Hewan hewanPeliharaan;

    public Orang(String nama) {
        this.nama = nama;
    }
    public void peliharaHewan(Hewan hewan) {
        this.hewanPeliharaan = hewan;
    }
    public void ajakPeliharaanJalanJalan() {
        System.out.println("Namaku " + this.nama);
        System.out.println("Hewan peliharaanku berjalan dengan cara: ");
        this.hewanPeliharaan.bergerak();
        System.out.println("---------------------------------------");
    }
}
```
### Class Program
```java
package id.ac.polinema.abstractClass;

public class Program {
    public static void main(String[] args) {
        Kucing kucingKampung = new Kucing();
        Ikan lumbaLumba = new Ikan();

        Orang ani = new Orang("Ani");
        Orang budi = new Orang("Budi");

        ani.peliharaHewan(kucingKampung);
        budi.peliharaHewan(lumbaLumba);

        ani.ajakPeliharaanJalanJalan();
        budi.ajakPeliharaanJalanJalan();
    }
}
```
### Output
```
Namaku Ani
Hewan peliharaanku berjalan dengan cara:
Berjalan dengan KAKI, "tap..tap.."
---------------------------------------
Namaku Budi
Hewan peliharaanku berjalan dengan cara:
Berenang dengan SIRIP, "wush..wush.."
---------------------------------------
```
## Pertanyaan Percobaan 1
### 1. Jelaskan jalannya program. Mengapa bergerak() menghasilkan output berbeda untuk Ani dan Budi?
### * Program membuat objek Kucing dan Ikan, lalu memberikannya ke Ani dan Budi lewat `peliharaHewan()`. Saat `ajakPeliharaanJalanJalan()` dipanggil, `bergerak()` yang berjalan mengikuti objek aslinya. Milik Ani adalah Kucing dan milik Budi adalah Ikan, sehingga outputnya berbeda.
### 2. Tambahkan Hewan hewan = new Hewan();. Tunjukkan hasilnya!
### * Error, karena abstract class tidak bisa dibuat objeknya dengan `new`.
```
Program.java:5: error: Hewan is abstract; cannot be instantiated
        Hewan hewan = new Hewan();
                      ^
1 error
```
### 3. Bolehkah class yang meng-extend abstract class tidak mengimplementasikan abstract method induknya?
### * Tidak boleh, kecuali class itu juga dideklarasikan abstract. Ketika `bergerak()` dihapus dari Ikan, muncul error:
```
Ikan.java:3: error: Ikan is not abstract and does not override abstract method bergerak() in Hewan
public class Ikan extends Hewan {
       ^
1 error
```
### 4. Tambahkan public abstract void bernapas(); di class Ikan. Aturan apa yang dilanggar?
### * Class yang punya abstract method wajib dideklarasikan sebagai abstract class, sedangkan Ikan adalah class biasa.
```
Ikan.java:3: error: Ikan is not abstract and does not override abstract method bernapas() in Ikan
public class Ikan extends Hewan {
       ^
1 error
```

## Percobaan 2 (Interface)
### Interface ICumlaude
```java
package id.ac.polinema.interfaceLatihan;

public interface ICumlaude {
    public abstract void lulus();
    public abstract void meraihIPKTinggi();
} 
    
```
### Class Mahasiswa
```java
package id.ac.polinema.interfaceLatihan;

public class Mahasiswa {
    protected String nama;
    public Mahasiswa(String nama) {
        this.nama = nama;
    }
    public void kuliahDiKampus() {
        System.out.println("Aku mahasiswa, namaku " + this.nama);
        System.out.println("Aku berkuliah di kampus");
    }
}
```
### Class Sarjana
```java
package id.ac.polinema.interfaceLatihan;

public class Sarjana extends Mahasiswa implements ICumlaude{
    public Sarjana(String nama) {
        super(nama);
    }

    @Override 
    public void lulus() {
        System.out.println("Aku sudah menyelesaikan SKRIPSI");
    }

    @Override 
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,51");
    } 
}
```
### Class PascaSarjana
```java
package id.ac.polinema.interfaceLatihan;

public class PascaSarjana extends Mahasiswa implements ICumlaude {
    public PascaSarjana(String nama) {
        super(nama);
    }

    @Override 
    public void lulus() {
        System.out.println("Aku sudah menyelesaikan TESIS");
    }

    @Override 
    public void meraihIPKTinggi() {
        System.out.println("IPKku lebih dari 3,71");
    }
}
```
### Class Rektor
```java
package id.ac.polinema.interfaceLatihan;

public class Rektor {
    public void beriSertifikatCumlaude (ICumlaude mahasiswaCumlaude) {
        System.out.println("Saya REKTOR, memberikan sertifikat cumlaude");
        System.out.println("SELAMAT! Silakan perkenalkan diri Anda...");

        mahasiswaCumlaude.lulus();
        mahasiswaCumlaude.meraihIPKTinggi();

        System.out.println("-------------------------------------------------");

    }
}
```
### Class Program
```java
package id.ac.polinema.interfaceLatihan;

public class Program {
    public static void main(String[] args) {
        Rektor paRektor = new Rektor();

        Mahasiswa mhsBiasa = new Mahasiswa("Charlie");
        Sarjana sarjanaCumlaude = new Sarjana("Dini");
        PascaSarjana masterCumlaude = new PascaSarjana("Elok");

        // paRektor.beriSertifikatCumlaude(mhsBiasa);
        paRektor.beriSertifikatCumlaude(sarjanaCumlaude);
        paRektor.beriSertifikatCumlaude(masterCumlaude);
    }
}
```
### Output
```
Saya REKTOR, memberikan sertifikat cumlaude
SELAMAT! Silakan perkenalkan diri Anda...
Aku sudah menyelesaikan SKRIPSI
IPK-ku lebih dari 3,51
-------------------------------------------------
Saya REKTOR, memberikan sertifikat cumlaude
SELAMAT! Silakan perkenalkan diri Anda...
Aku sudah menyelesaikan TESIS
IPKku lebih dari 3,71
-------------------------------------------------
```
## Pertanyaan Percobaan 2
### 1. Mengapa pada langkah 7 terjadi error? Bagaimana memperbaikinya?
### * Karena class Mahasiswa tidak meng-implements ICumlaude, sedangkan parameter `beriSertifikatCumlaude()` bertipe ICumlaude. Perbaikannya dengan menjadikan komentar baris `paRektor.beriSertifikatCumlaude(mhsBiasa);`.
```
Program.java:11: error: incompatible types: Mahasiswa cannot be converted to ICumlaude
        paRektor.beriSertifikatCumlaude(mhsBiasa);
                                        ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```
### 2. Dapatkah kuliahDiKampus() dipanggil dari objek sarjanaCumlaude?
### * Bisa, karena `sarjanaCumlaude` adalah objek class Sarjana yang meng-extend Mahasiswa, sehingga mewarisi method tersebut.
### 3. Dapatkah kuliahDiKampus() dipanggil dari parameter mahasiswaCumlaude di class Rektor?
### * Tidak bisa, karena parameternya bertipe ICumlaude. Compiler hanya mengenal `lulus()` dan `meraihIPKTinggi()`.
```
Rektor.java:8: error: cannot find symbol
        mahasiswaCumlaude.kuliahDiKampus();
                         ^
  symbol:   method kuliahDiKampus()
  location: variable mahasiswaCumlaude of type ICumlaude
1 error
```
### 4. Hapus public pada method lulus() di class Sarjana. Jelaskan hasilnya!
### * Error, karena method di interface otomatis public dan class yang mengimplementasikannya tidak boleh memberi akses yang lebih sempit.
```
Sarjana.java:9: error: lulus() in Sarjana cannot implement lulus() in ICumlaude
    void lulus() {
         ^
  attempting to assign weaker access privileges; was public
1 error
```

## Percobaan 3 (Multiple Interface)
### Interface IBerprestasi
```java
package id.ac.polinema.interfaceLatihan;

public interface IBerprestasi {
    public abstract void menjuaraiKompetisi();
    public abstract void membuatPublikasiIlmiah();
    
} 
```
### Class PascaSarjana
```java
package id.ac.polinema.interfaceLatihan;

public class PascaSarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public PascaSarjana(String nama) {
        super(nama);
    }

    @Override 
    public void lulus() {
        System.out.println("Aku sudah menyelesaikan TESIS");
    }

    @Override 
    public void meraihIPKTinggi() {
        System.out.println("IPKku lebih dari 3,71");
    }

    @Override 
    public void menjuaraiKompetisi() {
        System.out.println("Saya telah menjuarai kompetisi INTERNASIONAL");
    }

    @Override 
    public void membuatPublikasiIlmiah(){
        System.out.println("Saya menerbitkan artikel di jurnal INTERNASIONAL");
    }
}
```
### Class Rektor
```java
package id.ac.polinema.interfaceLatihan;

public class Rektor {
    public void beriSertifikatCumlaude (ICumlaude mahasiswaCumlaude) {
        System.out.println("Saya REKTOR, memberikan sertifikat cumlaude");
        System.out.println("SELAMAT! Silakan perkenalkan diri Anda...");

        mahasiswaCumlaude.lulus();
        mahasiswaCumlaude.meraihIPKTinggi();

        System.out.println("-------------------------------------------------");

    }
    public void beriSertifikatMawapres(IBerprestasi mahasiswaBerprestasi) {
        System.out.println("Saya REKTOR, memberikan sertifikat MAWAPRES");
        System.out.println("Selamat! Bagaimana Anda bisa berprestasi?");

        mahasiswaBerprestasi.menjuaraiKompetisi();
        mahasiswaBerprestasi.membuatPublikasiIlmiah();

        System.out.println("-----------------------------------------");
    }
}
```
### Class Program
```java
package id.ac.polinema.interfaceLatihan;

public class Program {
    public static void main(String[] args) {
        Rektor paRektor = new Rektor();

        Sarjana sarjanaCumlaude = new Sarjana("Dini");
        PascaSarjana masterCumlaude = new PascaSarjana("Elok");

        // paRektor.beriSertifikatMawapres(sarjanaCumlaude);
        paRektor.beriSertifikatMawapres(masterCumlaude);
    }
}
```
### Error pada langkah 4
```
Program.java:15: error: incompatible types: Sarjana cannot be converted to IBerprestasi
        paRektor.beriSertifikatMawapres(sarjanaCumlaude);
                                        ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```
### * Sarjana belum meng-implements IBerprestasi, sehingga baris `beriSertifikatMawapres(sarjanaCumlaude)` dijadikan komentar.
### Output
```
Saya REKTOR, memberikan sertifikat MAWAPRES
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi INTERNASIONAL
Saya menerbitkan artikel di jurnal INTERNASIONAL
-----------------------------------------
```
## Pertanyaan Percobaan 3
### 1. Apa yang terjadi jika modifier di IBerprestasi diganti protected dan private?
### * Error. Abstract method di interface harus public supaya bisa diisi oleh class lain. `protected` tidak diizinkan di interface, dan `private` tidak bisa digabung dengan `abstract` karena method private tidak bisa di-override.
```
IBerprestasi.java:4: error: modifier protected not allowed here
    protected abstract void menjuaraiKompetisi();
                            ^
IBerprestasi.java:5: error: illegal combination of modifiers: abstract and private
    private abstract void membuatPublikasiIlmiah();
                          ^
PascaSarjana.java:23: error: membuatPublikasiIlmiah() in PascaSarjana does not override or implement a method from a supertype
    @Override
    ^
Rektor.java:19: error: membuatPublikasiIlmiah() has private access in IBerprestasi
        mahasiswaBerprestasi.membuatPublikasiIlmiah();
                            ^
4 errors
```
### 2. Mengapa IBerprestasi prestasi = new IBerprestasi(); error?
### * Karena interface hanya berisi kontrak tanpa isi method dan tidak punya konstruktor, sehingga tidak bisa dibuat objeknya.
```
Program.java:7: error: IBerprestasi is abstract; cannot be instantiated
        IBerprestasi prestasi = new IBerprestasi();
                                ^
1 error
```
### 3. Modifikasi agar Rektor dapat memberikan sertifikat mawapres kepada sarjanaCumlaude!
### * Class Sarjana ditambahi `IBerprestasi` dan dua method-nya, lalu baris `paRektor.beriSertifikatMawapres(sarjanaCumlaude);` di Program diaktifkan.
### Class Sarjana
```java
package id.ac.polinema.interfaceLatihan;

public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public Sarjana(String nama) {
        super(nama);
    }

    @Override 
    public void lulus() {
        System.out.println("Aku sudah menyelesaikan SKRIPSI");
    }

    @Override 
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,51");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println("Saya telah menjuarai kompetisi NASIONAL");
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println("Saya menerbitkan artikel di jurnal NASIONAL");
    }
}
```
### Output
```
Saya REKTOR, memberikan sertifikat MAWAPRES
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi NASIONAL
Saya menerbitkan artikel di jurnal NASIONAL
-----------------------------------------
Saya REKTOR, memberikan sertifikat MAWAPRES
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi INTERNASIONAL
Saya menerbitkan artikel di jurnal INTERNASIONAL
-----------------------------------------
```

## TUGAS
### UML
```mermaid
classDiagram
    class Binatang {
        <<abstract>>
        #String nama
        #int jmlKaki
        +Binatang(String nama, int jmlKaki)
        +setNama(String nama) void
        +getNama() String
        +setKaki(int jmlKaki) void
        +getKaki() int
        +displayBinatang() void
    }
    class IKarnivora {
        <<interface>>
        +displayMakan() void
    }
    class IHerbivora {
        <<interface>>
        +displayMakan() void
    }
    class Singa {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }
    class Keledai {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }
    class Gorilla {
        -String suara
        -String warnaBulu
        +displayMakan() void
        +displayBinatang() void
        +displayData() void
    }
    Binatang <|-- Singa
    Binatang <|-- Keledai
    Binatang <|-- Gorilla
    IKarnivora <|.. Singa
    IHerbivora <|.. Keledai
    IKarnivora <|.. Gorilla
    IHerbivora <|.. Gorilla
```
### Class Binatang
```java
package id.ac.polinema.tugas;

public abstract class Binatang {
    protected String nama;
    protected int jmlKaki;

    public Binatang(String nama, int jmlKaki) {
        this.nama = nama;
        this.jmlKaki = jmlKaki;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setKaki(int jmlKaki) {
        this.jmlKaki = jmlKaki;
    }

    public int getKaki() {
        return jmlKaki;
    }

    public void displayBinatang() {
        System.out.println("Nama: " + nama);
        System.out.println("Jumlah Kaki: " + jmlKaki);
    }
}
```
### * Abstract class yang menyimpan data umum semua binatang, yaitu nama dan jumlah kaki.
### Interface IKarnivora
```java
package id.ac.polinema.tugas;

public interface IKarnivora {
    void displayMakan();
}
```
### Interface IHerbivora
```java
package id.ac.polinema.tugas;

public interface IHerbivora {
    void displayMakan();
}
```
### * Dua interface ini menandai jenis makanan binatang lewat method `displayMakan()`.
### Class Keledai
```java
package id.ac.polinema.tugas;

public class Keledai extends Binatang implements IHerbivora {
    private String suara;
    private String warnaBulu;

    public Keledai(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis: Herbivora");
        System.out.println("Makanan: Tumbuhan");
    }

    @Override
    public void displayBinatang() {
        super.displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
    }
}
```
### Class Singa
```java
package id.ac.polinema.tugas;

public class Singa extends Binatang implements IKarnivora {
    private String suara;
    private String warnaBulu;

    public Singa(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis: Karnivora");
        System.out.println("Makanan: Daging");
    }

    @Override
    public void displayBinatang() {
        super.displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
    }
}
```
### Class Gorilla
```java
package id.ac.polinema.tugas;

public class Gorilla extends Binatang implements IKarnivora, IHerbivora {
    private String suara;
    private String warnaBulu;

    public Gorilla(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis: Karnivora + Herbivora");
        System.out.println("Makanan: Daging + Tumbuhan");
    }

    @Override
    public void displayBinatang() {
        super.displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
    }
}
```
### * Gorilla meng-implements dua interface sekaligus. Karena `displayMakan()` di kedua interface sama, cukup ditulis satu kali.
### Class Program
```java
package id.ac.polinema.tugas;

public class Program {
    public static void main(String[] args) {
        Keledai keledai = new Keledai("Keledai", 4, "Hehehehe", "Abu-Abu");
        Gorilla gorilla = new Gorilla("Gulali", 4, "Haaum Hauum", "Hitam Manis");
        Singa singa = new Singa("CingaCing", 4, "Roaar Roaaar", "Coklat");

        keledai.displayData();
        System.out.println();
        gorilla.displayData();
        System.out.println();
        singa.displayData();
    }
}
```
### Output
```
Jenis: Herbivora
Makanan: Tumbuhan
Nama: Keledai
Jumlah Kaki: 4
Suara: Hehehehe
Warna Bulu: Abu-Abu

Jenis: Karnivora + Herbivora
Makanan: Daging + Tumbuhan
Nama: Gulali
Jumlah Kaki: 4
Suara: Haaum Hauum
Warna Bulu: Hitam Manis

Jenis: Karnivora
Makanan: Daging
Nama: CingaCing
Jumlah Kaki: 4
Suara: Roaar Roaaar
Warna Bulu: Coklat
```
