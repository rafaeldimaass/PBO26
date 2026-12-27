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
