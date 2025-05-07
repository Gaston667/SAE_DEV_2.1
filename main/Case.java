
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
        double random = Math.random();
        double bonusRandom = Math.random();
        if (random<50){
            return new Monstre();
        } else {
            if (bonusRandom<0.4){
                return new Or();
            } else if (bonusRandom<0.75){
                return new Arme();
            } else {
                return new Potion();
            }
        }
    }
}