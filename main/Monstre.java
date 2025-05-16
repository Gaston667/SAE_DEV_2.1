import java.util.Random;

public class Monstre extends Case {
    private int pv;
    public Monstre(){
        this.pv = new Random().nextInt(25)+10;

    }

    @Override
    public String getLabel(){
        return "Monstre";
    }

    @Override
    public String getLabelPv() {
        return pv + " PV";
    }

    @Override  // Algassimou a rajouter ça pour que le hero prenne des degats 
    public int getValeur() {
        return this.pv;
    }

    public void subiDegats(int valeur) {
        this.pv -= valeur;
        // on pourais rajouter un if pour faire mourir le heros corectement 
    }

}