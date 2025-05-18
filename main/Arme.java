import java.util.Random;

public class Arme extends CaseBonus{

    private int pv;

    public Arme(){
        pv = new Random().nextInt(20)+10;
    }

    @Override
    public int getValeur(){
        return pv;
    }

    @Override
    public String getLabel(){
        return "Arme";
    }

    @Override
    public String getLabelPv() {
        return "+" + pv + " PV";
    }

    public void perdPuissancePV(int valeur) { // fonction pour faire predre des degat a l'arme
        this.pv -= valeur;
        if (this.pv < 0){
            this.pv = 0;
        } 
    }

} 