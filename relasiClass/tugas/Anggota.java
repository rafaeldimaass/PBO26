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
