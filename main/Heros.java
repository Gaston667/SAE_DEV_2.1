import java.io.Serializable;
public class Heros extends Case implements Serializable { 
    private int pv;
    private Arme arme;
    public Heros (){
        this.pv = 100; /* Par defaut il a 100pv et peut en accumuler 400 au total */
        this.arme = null; /* Par defaut il n'a pas d'arme */
    }

    @Override 
    public String getLabel() {
        return "Heros"; 
    }

    @Override
        public String getLabelPv() {
        return pv + " PV"; 
    }

    @Override    
    public int getValeur() {
        return pv;
    }

    public Arme getArme() {
        return arme;
    }

    public boolean estMort() { // fonction pour code plus clair 
        if (pv <= 0){
            return true; 
        } else {
            return false;
        }
         
    }

    public boolean rencontrer(Case c) {
        if (c instanceof Monstre) {
            Monstre m = (Monstre) c;

            // On verifie si il n'a pas une arme
            if(this.arme == null){
                // Donc il  subit les dégâts
                int degats = m.getValeur();
                this.pv -= degats;
                m.subiDegats(this.pv);
                //System.out.println("haha pas d'arme ! Le héros prend " + m.getValeur() + " dégâts.\n");

                // Vue que on le verifie aussi dans le cotroleur je sais pas trop ça fais du code en plus
                if (this.estMort()) {
                    //System.out.println("Le héros est mort !");
                    return true; 
                }
                return false; // Le héros se déplace pas si il n'est pas mort

            }else {
                // Le héros a une arme donc il attaque et larme perd aussi de la valeur
                int vieMonstreAvant = m.getValeur();
                m.subiDegats(this.arme.getValeur());
                this.arme.perdPuissancePV(vieMonstreAvant); 

                if (this.arme.getValeur() <= 0) {
                    //System.out.println("L'arme est cassée !\n");
                    this.arme = null;
                }

                if (m.getValeur() <= 0 ) {
                    //System.out.println("Monstre vaincu !");
                    return false; // Le héros peut pas avancer car lor est là 
                }else {
                    //System.out.println("Le monstre est encore en vie !\n");
                    return false; // Le héros reste sur place
                }
            }

           
        } else if (c instanceof Potion) {
            this.pv += c.getValeur();
            if (this.pv > 400) this.pv = 400;
            //System.out.println("PV du héros : " + this.pv);
            return true;
        
        } else if (c instanceof Arme) {
            Arme newArme = (Arme) c;
            if(this.arme == null){
                this.arme = newArme;
//                System.out.println("Nouvelle arme acquise : +" + arme.getValeur());
            }else if (newArme.getValeur() > this.arme.getValeur()){
                this.arme = newArme;
//                System.out.println("Arme change car plus puissante");
            }else{
//                System.out.println("Arme ignorer car faible");
            }
            return true;
        
        } else if (c instanceof Or) {
            //System.out.println(" Pièces trouvées.");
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
