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
