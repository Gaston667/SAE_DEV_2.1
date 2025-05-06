import com.sun.source.tree.CaseTree;
import java.awt.event.*;

public class Controleur implements KeyListener{
    private int xHeros;
    private int yHeros;
    private int points;
    private Heros hero;
    private Case[][] plateau;
    private VuePlateau vue;

    public Controleur(Heros h, Case[][] pla, VuePlateau v){
        this.hero = h;
        this.plateau = pla;
        this.vue = v;
        this.xHeros = 1;
        this.yHeros = 1;
        this.points = 0;
    }

    private void rencontre(int xNew, int yNew){
        // Verifions que les cordonne sont dans les limites (dans le plateau)
        if ((xNew >= 3) || (xNew < 0) || (yNew >= 3) || (yNew < 0)) {
            return;
        }

        Case destination = this.plateau[xNew][yNew];
        
        if (this.hero.rencontrer(destination)) { // je veux savoir ce que le hero fais en fonction de la case destination si true on se deplace veut dire que case bonus detecter
            if (destination instanceof Or) {
                this.points += destination.getValeur();
                vue.upPoint(points); // MAJ de point version graphique
            }

            // je creer une nouvelle case aléatoire à l'ancienne position
            plateau[this.xHeros][this.yHeros] = Case.newRandomCase();
            vue.update(plateau[this.xHeros][this.yHeros], this.xHeros, this.yHeros);

            // je MAJ les coordonne du héros
            this.xHeros = xNew;
            this.yHeros = yNew;
            
            // je déplace le héros vers la nouvelle case
            plateau[this.xNew][this.yNew] = this.hero;
            vue.update(this.hero, this.xHeros, this.yHeros);

            

        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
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
                Y = this.yHeros -1; 
                break;
            case KeyEvent.VK_UP: 
                Y = this.yHeros +1; 
                break;
            default:
                break;

            rencontre(X, Y);
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}