public class Heros {
    private int pv;
    private Arme arme;
    public Heros (){
        this.pv = 100; /* Par defaut il a 100pv et peut en accumuler 400 au total */
        this.arme = null; /* Par defaut il n'a pas d'arme */
    }

    public int getPv() {
        return pv;
    }

    public Arme getArme() {
        return arme;
    }

    public boolean estMort() {
        if (pv <= 0){
            return true; 
        } else {
            return false;
        }
         
    }

    public boolean rencontrer(Case c) {
        if (c instanceof Monstre) {
            pv -= c.getValeur(); // Le monstre inflige des dégâts
            return pv > 0; // Retourne vrai si le héros survit
        } else if (c instanceof Potion) {
            pv += c.getValeur(); // cumul des pv donné par la potion
            if (pv > 400){
                pv = 400;
            } 
        } else if (c instanceof Arme) {
            this.arme = (Arme) c; 
        } else if (c instanceof Or) {
        }
        return true; 

        /* s'il rencontre un monstre alors le boolean s'active à vrai 
         */
    }
    

}

/* possède une à 0 arme */