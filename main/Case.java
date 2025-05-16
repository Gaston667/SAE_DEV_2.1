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
        // valeur entre 0.0 et 1.0
        double r = new Random().nextDouble(); // Algassimou a changer car avec int on peut pas avoir de valeur decimal
        if (r<0.20){
            return new Or();
        }  // 0 à 19 ==> or (20%) *100
        if (r<0.325){
            return new Potion();
        } // 20 à 32,5 ==> Potion (12,5%) Algassimou a modifier car tu avais mis à 15%
        if (r<0.50){
            return new Arme();
        } // 35 à 59 ==> arme (17,5%) Algassimou a modifier car tu avais mis à 25%
        return new Monstre();
        // le reste = monstre (50%) et non 40%   Algassimou a modifier
    }

}