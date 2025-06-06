import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;

public class Controleur implements KeyListener{
    private int xHeros;
    private int yHeros;
    public int points;
    private final JFrame fenetre;
    private final Heros hero;
    private final Case[][] plateau;
    private final VuePlateau vue;
    
    

    public Controleur(Heros h, Case[][] pla, VuePlateau v,JFrame win) { // j'ai ajouté un paramètre points pour actualiser les points dans la vue au démarrage du jeu 
        this.hero = h;
        this.plateau = pla;
        this.vue = v;
        // this.xHeros = 1;
        // this.yHeros = 1;    
        this.fenetre = win;
        trouverPositionHeros();
        this.points = 0;
    }

    // Seconde parite de la sae 
    private void trouverPositionHeros() { // pour eviter la duplication du heros dans le plateau
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j] == hero) {
                    this.yHeros = i;
                    this.xHeros = j;
                    return;
                }
            }
        }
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
            fenetre.dispose();

            // demander le pseudo
            JOptionPane optionPane = new JOptionPane("Votre pseudo :", JOptionPane.QUESTION_MESSAGE);
            String pseudo = (String) optionPane.showInputDialog(null, "Votre pseudo :");

        if (pseudo != null && !pseudo.trim().isEmpty()) { // trim = methode utile pour la propreté du pseudo au lieu d'utiliser une regex, et pseudo vide pas valide
            ecrireClassement(pseudo, points); // Enregistrer le score
            new Classement(); // Afficher la fenêtre du classement
        }
            
            //System.exit(0); // ferme le jeu
            
            
            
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
            vue.update(plateau[this.yHeros][this.xHeros], this.yHeros, this.xHeros); 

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
        switch (key) { 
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
        rencontre(X, Y);       
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    public void ecrireClassement(String pseudo, int score) { // enregistrement score 
    try {
        FileWriter fw = new FileWriter("classement.dat", true); // le true permet d'append chaque nouvelle info a la suite
        BufferedWriter bw = new BufferedWriter(fw);
        try {    
            bw.write(pseudo + " = " + score); // format score ex : toto = 1034
            bw.newLine(); // saut de ligne
        } catch (IOException e){
            System.out.println("erreur d'écriture");
        }
        try {
            bw.close(); // fermeture
        } catch (IOException e){
            System.out.println("erreur de fermeture");
        }
    } catch (IOException e) {
        System.out.println("Erreur d'écriture du score.");
    }
}
    

}