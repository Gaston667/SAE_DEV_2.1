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

    //ajout Mathis modification de la valeur pv de l'arme lorsqu'elle donne un coup à un monstre et qu'elle n'est pas détruite
    public void setPV(int valeur){
        this.pv -= valeur;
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