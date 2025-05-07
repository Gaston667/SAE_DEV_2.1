import java.util.Random;

public class Arme extends CaseBonus{

    private int pv;

     public Arme(){
        pv = new Random().nextInt(20)+10;
    }

    @Override
    public String getLabel(){
        return "Arme";
    }

    @Override
    public String getLabelPv() {
        return "+" + valeur + " PV";
    }
} 