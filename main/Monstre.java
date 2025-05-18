import java.util.Random;

public class Monstre extends Case {
    private int pv;
    public Monstre(){
        this.pv = new Random().nextInt(26)+10;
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

    @Override  
    public int getValeur() {
        return this.pv;
    }

    public int dropOr(){ // prend la vie du monstre pour la lacher en Or après sa mort
        return this.valeur;
    }

    public void subiDegats(int valeur) {
        this.pv -= valeur;
        if (this.pv < 0 ) {
            this.pv = 0;
        }
    }

}