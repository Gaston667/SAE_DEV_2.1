import java.util.Random;

public class Arme extends CaseBonus{

    private int pv;

     public Arme(){
        pv = new Random().nextInt(20)+10;
    }

    //Ajout Mathis pour récupérer la valeur de l'Arme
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
} 