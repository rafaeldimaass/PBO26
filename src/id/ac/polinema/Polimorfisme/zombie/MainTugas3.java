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
