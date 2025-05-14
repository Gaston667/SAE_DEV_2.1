import java.util.*;

public abstract class Case {
    protected int valeur;

    public abstract String getLabel();

    public String getLabelPv(){
        return getLabel();
    }
    public int getValeur(){
        return valeur;
    }
    public static Case newRandomCase(){ // Algassimou a rajouter static ici
        int r = new Random().nextInt(100);
        if (r<20){
            return new Or();
        }  // 0 à 19 ==> or (20%)
        if (r<35){
            return new Potion();
        } // 20 à 34 ==> Potion (15%)
        if (r<60){
            return new Arme();
        } // 35 à 59 ==> arme (25%)
        return new Monstre();
        // le reste = monstre (40%)

    
}

}