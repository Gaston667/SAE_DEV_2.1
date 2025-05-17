import java.awt.event.*;

public class Controleur implements KeyListener{
    private int xHeros;
    private int yHeros;
    private int points;
    private final Heros hero;
    private final Case[][] plateau;
    private final VuePlateau vue;

    public Controleur(Heros h, Case[][] pla, VuePlateau v){
        this.hero = h;
        this.plateau = pla;
        this.vue = v;
        this.xHeros = 1;
        this.yHeros = 1;
        this.points = 0;
    }

    private  void rencontre(int xNew, int yNew){
        // Verifions que les cordonne sont dans les limites (dans le plateau)
        if ((xNew >= 3) || (xNew < 0) || (yNew >= 3) || (yNew < 0)) {
            return;
        }

        Case destination = this.plateau[yNew][xNew];
        
        Boolean sedeplacer = this.hero.rencontrer(destination); // déplacement + stockage dans une variable de l'execution de rencontrer pour éviter d'avoir à vérifer que le héros est mort dans le if et dans le else

        if (this.hero.getValeur() <= 0) {
                System.out.println("Game over.");
                System.out.println("Score : " + points);
                System.exit(0); // ferme le jeu
        }

        if (sedeplacer) { // je veux savoir ce que le hero fais en fonction de la case destination si true on se deplace veut dire que case bonus detecter
            
            if (destination instanceof Or) {
                this.points += destination.getValeur();
            }else if (destination instanceof Potion) {
                this.points += destination.getValeur();
            }else if (destination instanceof Arme) {
                this.points += destination.getValeur();
            }
            vue.upPoint(points); // MAJ de point version graphique
            

            // je creer une nouvelle case aléatoire à l'ancienne position
            plateau[this.yHeros][this.xHeros] = Case.newRandomCase();
            vue.update(plateau[this.yHeros][this.xHeros], this.yHeros, this.xHeros); //Mathis : correction pour éviter les doublons de héros sur le plateau.

            // je MAJ les coordonne du héros
            this.xHeros = xNew;
            this.yHeros = yNew;
            
            // je déplace le héros vers la nouvelle case
            plateau[this.yHeros][this.xHeros]= this.hero;
            vue.update(this.hero, this.yHeros, this.xHeros);    

           // System.out.println("Le hero est à la case(l,c) : ("+this.yHeros+";"+this.xHeros+")"); // debug
        }else{

            if (destination instanceof Monstre && destination.getValeur() > 0){
            /*puisque le héros n'a pas pu se déplacer, la case du monstre est mise à jour et la case du héro aussi puisque 
            c'est cette actualisation qui met à jour le tableau d'info sur le côté*/
                vue.update(plateau[yNew][xNew],yNew,xNew);
                vue.update(plateau[this.yHeros][this.xHeros],this.yHeros,this.xHeros);
            } else if (destination instanceof Monstre && destination.getValeur() <= 0){
                Or newCaseOr = new Or();
                Monstre caseDuMonstre = (Monstre) plateau[yNew][xNew];

                newCaseOr.setOr(caseDuMonstre.dropOr());
                plateau[yNew][xNew] = newCaseOr;
                vue.update(plateau[yNew][xNew], yNew, xNew); 

                // je déplace le héros vers la nouvelle case
                plateau[this.yHeros][this.xHeros]= this.hero;
                vue.update(this.hero, this.yHeros, this.xHeros);
            }
            /*else if (destination instanceof Monstre && destination.getValeur() <= 0){ // Si le Monstre dead on verifie qu'il est mort et que c un monstre(c  sûr c un monstre)
                // MAJ de la nouvelle case or et des points 
                plateau[yNew][xNew] = this.hero.getRecompense();
                vue.update(plateau[yNew][xNew],yNew,xNew);
                vue.update(plateau[this.yHeros][this.xHeros],this.yHeros,this.xHeros);
            }*/
        }
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
    }


    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        int X = this.xHeros;
        int Y = this.yHeros;
        switch (key) { // Trop envie de le transformer en rule switch (java 14+) car vscode me fais chierrrrrr !
            case KeyEvent.VK_LEFT: 
                X = this.xHeros -1; 
                break;
            case KeyEvent.VK_RIGHT: 
                X = this.xHeros +1; 
                break;
            case KeyEvent.VK_DOWN: 
                Y = this.yHeros + 1; 
                break;
            case KeyEvent.VK_UP: 
                Y = this.yHeros - 1; 
                break;
            default:
                
               return; // Je ne fais rien si la touche n’est pas une flèche.
        }
//        Son.jouerSon("../assets/son/Calculette_ancienne_touche.wav");
        rencontre(X, Y);       
    }

    @Override
    public void keyTyped(KeyEvent e) {}

}