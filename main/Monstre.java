import java.util.Random;

public class Monstre extends Case {
    private int pv;
    public Monstre(){
        this.pv = new Random().nextInt(25)+10;
        this.valeur = pv;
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

    public int dropOr(){
        return this.valeur;
    }

    public void subiDegats(int valeur) {
        this.pv -= valeur;
        if (this.pv < 0 ) {
            this.pv = 0;
        }
    }

}