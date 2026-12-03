package id.ac.polinema.interfaceLatihan.Tugas;

public class Keledai extends Hewan implements IHerbivora {
    private String suara;
    private String warnaBulu;

    public Keledai(String nama, int jmlKaki, String suara, String warnaBulu) {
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
