import java.io.Serializable;
import java.util.*;

public abstract class Case implements Serializable {
    protected int valeur;

    public abstract String getLabel();

    public String getLabelPv(){
        return getLabel();
    }
    public int getValeur(){
        return valeur;
    }
    public static Case newRandomCase(){ 
        // valeur entre 0.0 et 1.0
        double r = new Random().nextDouble(); 
        if (r<0.20){
            return new Or();
        }  // 0 à 19 ==> or (20%) *100
        if (r<0.325){
            return new Potion();
        } // 20 à 32,5 ==> Potion (12,5%) 
        if (r<0.50){
            return new Arme();
        } // 32,5 à 50 ==> arme (17,5%) 
        return new Monstre();
        // le reste = monstre (50%) 
    }

}