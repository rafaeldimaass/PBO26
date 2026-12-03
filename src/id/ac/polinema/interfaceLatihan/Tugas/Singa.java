package id.ac.polinema.interfaceLatihan.Tugas;

public class Singa extends Hewan implements Ikarnivora {
     private String suara;
    private String warnaBulu;

    public Singa(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    public void displayMakan() {

    }

    public void displayBinatang() {

    }
    public void displayData() {
        
    }
}
