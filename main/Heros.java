public class Heros extends Case { // Algassimou a rajouter l'heritage 
    private int pv;
    private Arme arme;
    public Heros (){
        this.pv = 100; /* Par defaut il a 100pv et peut en accumuler 400 au total */
        this.arme = null; /* Par defaut il n'a pas d'arme */
    }

    @Override // ALgassimou a rajouter cette methode pour pouvoir compiler sont code
    public String getLabel() {
        return "Heros"; // Représentation du héros
    }

    @Override
        public String getLabelPv() {
        return pv + " PV"; 
    }

    
    public int getValeur() {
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
            Monstre m = (Monstre) c;
            int degats = c.getValeur();
            this.pv -= degats;
        
        
            if (m.getValeur()==0) {
                return true; // On peut avancer
            } else {
                System.out.println("Le monstre est encore en vie.");
                return false; // On ne peut pas avancer
            }
        
            } else if (c instanceof Potion) {
                this.pv += c.getValeur();
                if (this.pv > 400) this.pv = 400;
        
                System.out.println("PV du héros : " + this.pv);
                return true;
        
            } else if (c instanceof Arme) {
                this.arme = (Arme) c;
                System.out.println("Nouvelle arme acquise : +" + arme.getValeur() + " ATQ");
                return true;
        
            } else if (c instanceof Or) {
                System.out.println(" Pièces trouvées.");
                return true;
            }
        
            return true;
        }
        

        /* s'il rencontre un monstre alors le boolean s'active à vrai 
         */


        /*
         * Logique que je propose (plus simple à gérer je pense de mon cote):
         * Si on veut aller dans une case (controlleur):
         *          Gestion de case avec monstre:
         *              On retourne True:
         *                  - Si le monstre est mort (battue, possibilité de se deplacer)
         *              On retourne False
         *                  - Si le monstre est toujour vivant (on se daplace pas)
         *         Gestion de case autre que monstre:
         *              On retorne  TRUE si:
         *                  - si la case destination est OR (gestion niveau du controlleur), POTION, ARME
         *                  - Aplique la gestion pour potion et sur arme
         *          
         * 
         */
    }
    



/* possède une à 0 arme */