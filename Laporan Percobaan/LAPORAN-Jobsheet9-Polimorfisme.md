# LAPORAN JOBSHEET 9 (POLIMORFISME)
## Percobaan 1 (Bentuk Dasar Polimorfisme)
### Class GambaranDasar
```java
package id.ac.polinema.polimorfisme.gambaran;

public class GambaranDasar {
    interface Vegetarian { }
    static class Animal { }
    static class Deer extends Animal implements Vegetarian { }
    static class Lion extends Animal { }

    public static void main(String[] args) {
        Deer d = new Deer();
        Lion l = new Lion();

        Animal a = d;          // valid: Deer adalah Animal
        Animal a2 = l;         // valid: Lion adalah Animal
        Vegetarian v = d;      // valid: Deer implements Vegetarian
        // Vegetarian v2 = l;     // tidak valid: Lion tidak implements Vegetarian

        System.out.println("a menunjuk objek " + a.getClass().getSimpleName());
        System.out.println("a2 menunjuk objek " + a2.getClass().getSimpleName());
        System.out.println("v menunjuk objek " + v.getClass().getSimpleName());
    }
}
```
### Output
```
a menunjuk objek Deer
a2 menunjuk objek Lion
v menunjuk objek Deer
```
### Class Employee
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getEmployeeInfo() {
        return "Name = " + name;
    }
}
```
### Interface Payable
```java
package id.ac.polinema.polimorfisme.pegawai;

public interface Payable {
    int getPaymentAmount();
}
```
### Class InternshipEmployee
```java
package id.ac.polinema.polimorfisme.pegawai;

public class InternshipEmployee extends Employee {
    private int length;

    public InternshipEmployee(String name, int length) {
        super(name);
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    @Override
    public String getEmployeeInfo() {
        String info = super.getEmployeeInfo() + "\n";
        info += "Registered as internship employee for " + length + " month/s\n";
        return info;
    }
}
```
### Class PermanentEmployee
```java
package id.ac.polinema.polimorfisme.pegawai;

public class PermanentEmployee extends Employee implements Payable {
    private int salary;

    public PermanentEmployee(String name, int salary) {
        super(name);
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public int getPaymentAmount() {
        return (int) (salary + 0.05 * salary);    // gaji + bonus 5%
    }

    @Override
    public String getEmployeeInfo() {
        String info = super.getEmployeeInfo() + "\n";
        info += "Registered as permanent employee with salary " + salary + "\n";
        return info;
    }
}
```
### Class ElectricityBill
```java
package id.ac.polinema.polimorfisme.pegawai;

public class ElectricityBill implements Payable {
    private int kwh;
    private String category;

    public ElectricityBill(int kwh, String category) {
        this.kwh = kwh;
        this.category = category;
    }

    public int getKwh() {
        return kwh;
    }

    public void setKwh(int kwh) {
        this.kwh = kwh;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public int getPaymentAmount() {
        return kwh * getBasePrice();
    }

    public int getBasePrice() {
        return switch (category) {
            case "R-1" -> 100;
            case "R-2" -> 200;
            default -> 0;
        };
    }

    public String getBillInfo() {
        return "kWH = " + kwh + "\n"
                + "Category = " + category + " (" + getBasePrice() + " per kWH)\n";
    }
}
```
### Class MainPercobaan1
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan1 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ElectricityBill eBill = new ElectricityBill(5, "R-1");
        Employee e;
        Payable p;

        e = pEmp;
        System.out.println("e menunjuk objek " + e.getClass().getSimpleName());
        e = iEmp;
        System.out.println("e menunjuk objek " + e.getClass().getSimpleName());
        p = pEmp;
        System.out.println("p menunjuk objek " + p.getClass().getSimpleName());
        p = eBill;
        System.out.println("p menunjuk objek " + p.getClass().getSimpleName());
    }
}
```
### Output
```
e menunjuk objek PermanentEmployee
e menunjuk objek InternshipEmployee
p menunjuk objek PermanentEmployee
p menunjuk objek ElectricityBill
```
### Eksperimen
| Perubahan | Pesan error |
|---|---|
| Aktifkan baris `Vegetarian v2 = l;` | `incompatible types: Lion cannot be converted to Vegetarian` |
| `p = iEmp;` | `incompatible types: InternshipEmployee cannot be converted to Payable` |
| `e = eBill;` | `incompatible types: ElectricityBill cannot be converted to Employee` |
## Pertanyaan Percobaan 1
### 1. Class apa saja yang merupakan turunan dari class Employee?
### * `InternshipEmployee` dan `PermanentEmployee`.
### 2. Class apa saja yang meng-implements interface Payable?
### * `PermanentEmployee` dan `ElectricityBill`.
### 3. Mengapa e dapat diisi dengan objek pEmp dan iEmp?
### * Karena keduanya subclass dari Employee (is-a). Referensi bertipe superclass boleh menunjuk objek subclass-nya.
### 4. Mengapa p dapat diisi dengan objek pEmp dan eBill?
### * Karena keduanya meng-implements Payable. Referensi bertipe interface boleh menunjuk objek dari class yang meng-implements interface tersebut.
### 5. Apa penyebab error pada p = iEmp; dan e = eBill;?
### * `InternshipEmployee` tidak meng-implements Payable, dan `ElectricityBill` bukan turunan Employee. Penyebabnya sama dengan `Vegetarian v2 = l;`, yaitu Lion tidak meng-implements Vegetarian. Ketiganya ditolak compiler karena tidak ada relasi is-a.
### 6. Apa beda tipe referensi dan tipe objek?
### * Tipe referensi adalah tipe variabel saat dideklarasikan (`Animal a`) dan dipakai compiler. Tipe objek adalah tipe asli objek yang dibuat dengan `new` (`Deer`). `getClass()` menampilkan tipe objek, sehingga hasilnya Deer.
### 7. Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme!
### * Polimorfisme berarti satu objek bisa dipandang dalam banyak bentuk. Bentuk dasarnya adalah variabel bertipe superclass atau interface yang menunjuk objek subclass atau class yang meng-implements-nya.

## Percobaan 2 (Virtual Method Invocation)
### Class MainPercobaan2
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan2 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        Employee e;
        e = pEmp;
        System.out.println(e.getEmployeeInfo());
        System.out.println("------------------");
        System.out.println(pEmp.getEmployeeInfo());
        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        e = iEmp;
        System.out.println("------------------");
        System.out.println(e.getEmployeeInfo());   // pernyataan sama, objek berbeda
    }
}
```
### Output
```
Name = Dedik
Registered as permanent employee with salary 500

------------------
Name = Dedik
Registered as permanent employee with salary 500

------------------
Name = Sunarto
Registered as internship employee for 5 month/s
```
### Eksperimen (memanggil e.getSalary())
```
MainPercobaan2.java:13: error: cannot find symbol
        System.out.println(e.getSalary());
                            ^
  symbol:   method getSalary()
  location: variable e of type Employee
1 error
```
## Pertanyaan Percobaan 2
### 1. Mengapa e.getEmployeeInfo() dan pEmp.getEmployeeInfo() hasilnya sama?
### * Karena `e` dan `pEmp` menunjuk objek yang sama, sehingga yang dijalankan sama-sama versi milik PermanentEmployee.
### 2. Mengapa e.getEmployeeInfo() disebut virtual, sedangkan pEmp.getEmployeeInfo() tidak?
### * Pada `e`, compiler mengenal method milik Employee tetapi yang dijalankan milik PermanentEmployee. Pada `pEmp`, tipe referensi dan tipe objeknya sama, jadi method yang dikenali dan yang dijalankan juga sama.
### 3. Jelaskan maksud virtual method invocation!
### * Pemanggilan method hasil overriding lewat referensi superclass. Disebut virtual karena method yang dilihat compiler berbeda dengan method yang benar-benar dijalankan JVM saat program berjalan.
### 4. Mengapa pernyataan yang sama menghasilkan keluaran berbeda pada Langkah 3?
### * Karena setelah `e = iEmp;`, objek yang ditunjuk `e` berganti menjadi InternshipEmployee, sehingga versi method yang dijalankan ikut berganti.
### 5. Mengapa e.getSalary() ditolak compiler?
### * Karena `e` bertipe Employee dan class Employee tidak punya `getSalary()`. Tipe referensi menentukan method yang boleh dipanggil, tipe objek menentukan versi yang dijalankan.

## Percobaan 3 (Heterogeneous Collection)
### Class MainPercobaan3
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan3 {
    public static void main(String[] args) {
        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ElectricityBill eBill = new ElectricityBill(5, "R-1");

        Employee[] e = {pEmp, iEmp};
        Payable[] p = {pEmp, eBill};
        // Employee[] e2 = {pEmp, iEmp, eBill};   // tidak valid

        for (Employee emp : e) {
            System.out.println(emp.getEmployeeInfo());
        }

        int total = 0;
        for (Payable tagihan : p) {
            total += tagihan.getPaymentAmount();
        }
        System.out.println("Total tagihan bulan ini = " + total);
    }
}
```
### Output
```
Name = Dedik
Registered as permanent employee with salary 500

Name = Sunarto
Registered as internship employee for 5 month/s

Total tagihan bulan ini = 1025
```
### Eksperimen (mengaktifkan array e2)
```
MainPercobaan3.java:11: error: incompatible types: ElectricityBill cannot be converted to Employee
        Employee[] e2 = {pEmp, iEmp, eBill};   // tidak valid
                                     ^
1 error
```
## Pertanyaan Percobaan 3
### 1. Mengapa array e dapat berisi pEmp dan iEmp?
### * Karena array bertipe `Employee[]` dan keduanya adalah turunan Employee.
### 2. Mengapa array p dapat berisi pEmp dan eBill?
### * Karena array bertipe `Payable[]` dan keduanya meng-implements Payable.
### 3. Mengapa terjadi error pada Employee[] e2 = {pEmp, iEmp, eBill};?
### * Karena `ElectricityBill` bukan turunan Employee.
### 4. Mengapa setiap elemen menghasilkan teks berbeda padahal pemanggilannya sama?
### * Karena `emp.getEmployeeInfo()` adalah virtual method invocation seperti pada Percobaan 2. Setiap perulangan, `emp` menunjuk objek yang berbeda dan JVM menjalankan versi method milik objek tersebut.

## Percobaan 4 (Polymorphic Argument, instanceof, dan Casting)
### Class Owner
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Owner {
    public void pay(Payable p) {
        System.out.println("Total payment = " + p.getPaymentAmount());
        if (p instanceof ElectricityBill) {
            ElectricityBill eb = (ElectricityBill) p;
            System.out.println(eb.getBillInfo());
        } else if (p instanceof PermanentEmployee) {
            PermanentEmployee pe = (PermanentEmployee) p;
            System.out.println(pe.getEmployeeInfo());
        }
    }

    public void showMyEmployee(Employee e) {
        System.out.println(e.getEmployeeInfo());
        if (e instanceof PermanentEmployee) {
            System.out.println("You have to pay her/him monthly!!!");
        } else {
            System.out.println("No need to pay him/her :)");
        }
    }
}
```
### Class MainPercobaan4
```java
package id.ac.polinema.polimorfisme.pegawai;

public class MainPercobaan4 {
    public static void main(String[] args) {
        Owner ow = new Owner();

        ElectricityBill eBill = new ElectricityBill(5, "R-1");
        ow.pay(eBill);                        // bayar tagihan listrik
        System.out.println("------------------------------");

        PermanentEmployee pEmp = new PermanentEmployee("Dedik", 500);
        ow.pay(pEmp);                         // bayar pegawai tetap
        System.out.println("------------------------------");

        InternshipEmployee iEmp = new InternshipEmployee("Sunarto", 5);
        ow.showMyEmployee(pEmp);              // info pegawai tetap
        System.out.println("------------------------------");
        ow.showMyEmployee(iEmp);              // info pegawai magang
    }
}
```
### Output
```
Total payment = 500
kWH = 5
Category = R-1 (100 per kWH)

------------------------------
Total payment = 525
Name = Dedik
Registered as permanent employee with salary 500

------------------------------
Name = Dedik
Registered as permanent employee with salary 500

You have to pay her/him monthly!!!
------------------------------
Name = Sunarto
Registered as internship employee for 5 month/s

No need to pay him/her :)
```
### Eksperimen 1 (ow.pay(iEmp))
```
MainPercobaan4.java:18: error: incompatible types: InternshipEmployee cannot be converted to Payable
        ow.pay(iEmp);              // info pegawai magang
               ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```
### Eksperimen 2 (Class Eksperimen4)
```java
package id.ac.polinema.polimorfisme.pegawai;

public class Eksperimen4 {
    public static void main(String[] args) {
        Employee e = new InternshipEmployee("Sunarto", 5);
        System.out.println("Sebelum casting");
        PermanentEmployee pe = (PermanentEmployee) e;
        System.out.println("Sesudah casting: " + pe.getSalary());
    }
}
```
### Output
```
Sebelum casting
Exception in thread "main" java.lang.ClassCastException: class id.ac.polinema.polimorfisme.pegawai.InternshipEmployee cannot be cast to class id.ac.polinema.polimorfisme.pegawai.PermanentEmployee (id.ac.polinema.polimorfisme.pegawai.InternshipEmployee and id.ac.polinema.polimorfisme.pegawai.PermanentEmployee are in unnamed module of loader 'app')
    at id.ac.polinema.polimorfisme.pegawai.Eksperimen4.main(Eksperimen4.java:7)
```
## Pertanyaan Percobaan 4
### 1. Mengapa ow.pay(eBill) dan ow.pay(pEmp) dapat dilakukan?
### * Karena ElectricityBill dan PermanentEmployee meng-implements Payable, sehingga keduanya otomatis di-upcasting ke tipe parameter Payable.
### 2. Apa tujuan membuat parameter bertipe Payable pada method pay()?
### * Supaya satu method bisa menerima semua objek yang bisa dibayar, tanpa membuat method terpisah untuk setiap jenis.
### 3. Mengapa ow.pay(iEmp) menyebabkan error?
### * Karena InternshipEmployee tidak meng-implements Payable.
### 4. Untuk apa p instanceof ElectricityBill diperlukan?
### * Untuk memeriksa jenis objek asli di dalam `p`, supaya casting setelahnya aman.
### 5. Untuk apa casting (ElectricityBill) p diperlukan?
### * Karena tipe Payable hanya mengenal `getPaymentAmount()`. Method `getBillInfo()` ada di ElectricityBill, jadi `p` harus di-cast dulu supaya method itu bisa dipanggil.
### 6. Mengapa Eksperimen4 lolos kompilasi tetapi gagal saat dijalankan? Bagaimana instanceof mencegahnya?
### * Compiler hanya memeriksa apakah casting masuk akal. PermanentEmployee memang turunan Employee, tetapi objek aslinya InternshipEmployee sehingga terjadi ClassCastException. Dengan `if (e instanceof PermanentEmployee)`, casting hanya dijalankan kalau jenis objeknya cocok.

## TUGAS
### Tugas 1 (Zombie, Barrier, dan Plant)
### Interface Destroyable
```java
package id.ac.polinema.polimorfisme.zombie;

public interface Destroyable {
    void destroyed();
}
```
### Class Zombie
```java
package id.ac.polinema.polimorfisme.zombie;

public abstract class Zombie implements Destroyable {
    protected int health;
    protected int level;

    public Zombie(int health, int level) {
        this.health = health;
        this.level = level;
    }

    public abstract void heal();

    @Override
    public abstract void destroyed();

    public String getZombieInfo() {
        return "Health = " + health + "\n"
                + "Level = " + level + "\n";
    }
}
```
### Class WalkingZombie
```java
package id.ac.polinema.polimorfisme.zombie;

public class WalkingZombie extends Zombie {

    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int persen = switch (level) {
            case 1 -> 10;
            case 2 -> 30;
            case 3 -> 40;
            default -> 0;     // level di luar 1-3 tidak mengubah health
        };
        health = Math.min(100, health + health * persen / 100);
    }

    @Override
    public void destroyed() {
        health -= health * 20 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data = \n" + super.getZombieInfo();
    }
}
```
### Class JumpingZombie
```java
package id.ac.polinema.polimorfisme.zombie;

public class JumpingZombie extends Zombie {

    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int persen = switch (level) {
            case 1 -> 30;
            case 2 -> 40;
            case 3 -> 50;
            default -> 0;     // level di luar 1-3 tidak mengubah health
        };
        health = Math.min(100, health + health * persen / 100);
    }

    @Override
    public void destroyed() {
        health -= health * 10 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data = \n" + super.getZombieInfo();
    }
}
```
### Class Barrier
```java
package id.ac.polinema.polimorfisme.zombie;

public class Barrier implements Destroyable {
    private int strength;

    public Barrier(int strength) {
        this.strength = strength;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    @Override
    public void destroyed() {
        strength = strength * 9 / 10;
    }

    public String getBarrierInfo() {
        return "Barrier Strength = " + strength + "\n";
    }
}
```
### Class Plant
```java
package id.ac.polinema.polimorfisme.zombie;

public class Plant {
    public void doDestroy(Destroyable d) {
        d.destroyed();
    }
}
```
### Class MainTugas1
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas1 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("----------------------");

        for (int i = 0; i < 4; i++) {     // hancurkan 4 kali
            p.doDestroy(wz);
            p.doDestroy(jz);
            p.doDestroy(b);
        }

        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
    }
}
```
### Output
```
Walking Zombie Data =
Health = 100
Level = 1

Jumping Zombie Data =
Health = 100
Level = 2

Barrier Strength = 100

----------------------
Walking Zombie Data =
Health = 42
Level = 1

Jumping Zombie Data =
Health = 66
Level = 2

Barrier Strength = 64
```
### (a) Mengapa Plant.doDestroy() dapat menerima WalkingZombie, JumpingZombie, dan Barrier?
### * Karena parameternya bertipe interface Destroyable. Barrier meng-implements langsung, sedangkan kedua zombie mewarisinya dari class Zombie.
### (b) Apa tipe referensi dan tipe objek pada d.destroyed()?
### * Tipe referensinya selalu Destroyable. Tipe objek dan versi method yang dijalankan mengikuti argumennya:

| Pemanggilan | Tipe objek | Versi `destroyed()` |
|---|---|---|
| `p.doDestroy(wz)` | WalkingZombie | milik WalkingZombie (health berkurang 20%) |
| `p.doDestroy(jz)` | JumpingZombie | milik JumpingZombie (health berkurang 10%) |
| `p.doDestroy(b)` | Barrier | milik Barrier (strength menjadi 90%) |
### (c) Apa yang terjadi bila menulis new Zombie(100, 1)?
### * Error kompilasi: `Zombie is abstract; cannot be instantiated`.
### Tugas 2 (Heterogeneous Collection, instanceof, dan Casting)
### Class MainTugas2
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas2 {
    public static void main(String[] args) {
        Destroyable[] targets = {
            new WalkingZombie(100, 1),
            new JumpingZombie(100, 2),
            new Barrier(100)
        };
        Plant plant = new Plant();

        // hancurkan semua elemen sebanyak 4 kali
        for (int i = 0; i < 4; i++) {
            for (Destroyable d : targets) {
                plant.doDestroy(d);
            }
        }

        // telusuri array: Zombie di-heal lalu dicetak, Barrier langsung dicetak
        for (Destroyable d : targets) {
            if (d instanceof Zombie) {
                Zombie z = (Zombie) d;
                z.heal();
                System.out.println(z.getZombieInfo());
            } else if (d instanceof Barrier) {
                Barrier b = (Barrier) d;
                System.out.println(b.getBarrierInfo());
            }
        }
    }
}
```
### Output
```
Walking Zombie Data =
Health = 46
Level = 1

Jumping Zombie Data =
Health = 92
Level = 2

Barrier Strength = 64
```
### (a) Mengapa array harus bertipe Destroyable, bukan Zombie?
### * Karena Barrier bukan turunan Zombie. Tipe yang dimiliki ketiganya hanya Destroyable.
### (b) Mengapa casting ke Zombie diperlukan sebelum memanggil heal()?
### * Karena interface Destroyable hanya mengenal `destroyed()`. Method `heal()` dan `getZombieInfo()` ada di class Zombie.
### (c) Apa yang terjadi bila instanceof dihilangkan dan Barrier di-cast ke Zombie?
### * Kode lolos kompilasi, tetapi program berhenti dengan `ClassCastException` (`Barrier cannot be cast to class ...Zombie`) ketika sampai di elemen Barrier.
### Tugas 3 (Prediksi Hasil Kompilasi)
| Pernyataan | Prediksi | Alasan |
|---|---|---|
| `Zombie z = new WalkingZombie(100, 1);` | OK | WalkingZombie turunan Zombie (upcasting otomatis) |
| `Destroyable d = z;` | OK | Zombie meng-implements Destroyable |
| `Zombie z2 = d;` | Error kompilasi | Downcasting harus ditulis eksplisit |
| `Zombie z3 = (Zombie) d;` | OK | Casting eksplisit dan objek aslinya memang WalkingZombie |
| `Zombie z4 = new Zombie(100, 1);` | Error kompilasi | Zombie adalah abstract class |
| `Destroyable d2 = new Plant();` | Error kompilasi | Plant tidak meng-implements Destroyable |
| `Zombie z5 = new JumpingZombie(100, 2);` | OK | JumpingZombie turunan Zombie |
| `WalkingZombie w = (WalkingZombie) z5;` | Error saat dijalankan | Lolos kompilasi, tetapi objek aslinya JumpingZombie sehingga ClassCastException |
### Class MainTugas3
```java
package id.ac.polinema.polimorfisme.zombie;

public class MainTugas3 {
    public static void main(String[] args) {
        Zombie z = new WalkingZombie(100, 1);          // OK: upcasting otomatis
        System.out.println("z  -> " + z.getClass().getSimpleName());

        Destroyable d = z;                             // OK: Zombie implements Destroyable
        System.out.println("d  -> " + d.getClass().getSimpleName());

        // Zombie z2 = d;                              // error kompilasi: incompatible types

        Zombie z3 = (Zombie) d;                        // OK: objek asli memang WalkingZombie
        System.out.println("z3 -> " + z3.getClass().getSimpleName());

        // Zombie z4 = new Zombie(100, 1);             // error kompilasi: Zombie is abstract

        // Destroyable d2 = new Plant();               // error kompilasi: Plant bukan Destroyable

        Zombie z5 = new JumpingZombie(100, 2);         // OK: upcasting otomatis
        System.out.println("z5 -> " + z5.getClass().getSimpleName());

        try {
            WalkingZombie w = (WalkingZombie) z5;      // lolos kompilasi, gagal saat dijalankan
            System.out.println("w  -> " + w.getClass().getSimpleName());
        } catch (ClassCastException ex) {
            System.out.println("Error saat dijalankan: " + ex);
        }
    }
}
```
### Output
```
z  -> WalkingZombie
d  -> WalkingZombie
z3 -> WalkingZombie
z5 -> JumpingZombie
Error saat dijalankan: java.lang.ClassCastException: class id.ac.polinema.polimorfisme.zombie.JumpingZombie cannot be cast to class id.ac.polinema.polimorfisme.zombie.WalkingZombie (id.ac.polinema.polimorfisme.zombie.JumpingZombie and id.ac.polinema.polimorfisme.zombie.WalkingZombie are in unnamed module of loader 'app')
```
### Pesan error ketika ketiga baris komentar diaktifkan
```
MainTugas3.java:11: error: incompatible types: Destroyable cannot be converted to Zombie
        Zombie z2 = d;                              // error kompilasi: incompatible types
                    ^
MainTugas3.java:16: error: Zombie is abstract; cannot be instantiated
        Zombie z4 = new Zombie(100, 1);             // error kompilasi: Zombie is abstract
                    ^
MainTugas3.java:18: error: incompatible types: Plant cannot be converted to Destroyable
        Destroyable d2 = new Plant();               // error kompilasi: Plant bukan Destroyable
                         ^
3 errors
```
