import java.util.Random;

public class Potion extends CaseBonus{
     public Potion(){
        this.valeur = new Random().nextInt(30)+20;
    }

    @Override
    public String getLabel(){
        return "Potion";
    }

    @Override
    public String getLabelPv() {
        return "+" + valeur + " PV";
    }
} 