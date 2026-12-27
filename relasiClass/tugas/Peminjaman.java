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
