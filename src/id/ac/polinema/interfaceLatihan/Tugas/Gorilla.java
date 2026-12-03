package id.ac.polinema.interfaceLatihan.Tugas;

public class Gorilla extends Hewan implements Ikarnivora, IHerbivora {
    private String suara;
    private String warnaBulu;

    public Gorilla(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }
    @Override 
    public void displayMakan() {
        
    }
    public void displayBinatang() {

    }
    public void displayData() {

    }
}
