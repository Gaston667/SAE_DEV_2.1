import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class DonjonInfini{
    public static final int TAILLE_PLATEAU = 3; // Taille du plateau de jeu
        public static final int LARGEUR_PLATEAU = 1000;
    public static final int HAUTEUR_PLATEAU = 800;
    
    public static final String NOM_FENETRE = "Donjon Infini"; // Nom de la fenêtre de jeu
    public static JFrame win;
    public static void main(String[] args) {
        int choix;
        while (true){
            choix = MenuDemarrage.afficherMenu();
            if (choix == 0){
                win = DonjonInfini.LancerLaSauvegarde();
            }else if (choix == 1) {
                System.out.println(choix);
                win = nouvellePartie();
            }
            while (win.isVisible()){
                try {
                        Thread.sleep(100); // pause pour ne pas saturer le CPU risque de sur chauffe
                    } catch (InterruptedException e) {
                        System.out.println("Erreur: "+e);
                }
            }
        }
    }

    public static JFrame nouvellePartie() {
        // Je defini uen var pour la taille du plateau
        int taillePlateau = 3;
        int tailleFen = 800; //Modification Mathis pour afficher toutes la fenetre
        // création du héros
        Heros hero =new Heros();
        // La Creation du plateau de Jeu
        Case[][] plateau =new Case[taillePlateau][taillePlateau];
        // On Genere le contenue des cases
        for (int ligne = 0; ligne < taillePlateau; ligne++) {
            for (int col = 0; col < taillePlateau; col++) {
                plateau[ligne][col] = Case.newRandomCase();
            }
        }
        // placement du héros
        plateau[1][1] = hero;
        // création de la vue, du contrôleur, de la fenêtre
        VuePlateau vue =new VuePlateau();
        //On affiche chaque case creer sur la fenetre. c mettre à jour chaque case  
        for (int ligne = 0; ligne < taillePlateau; ligne++) {
            for (int col = 0; col < taillePlateau; col++) {
                vue.update(plateau[ligne][col], ligne, col);
            }
        }

        

        // Apres je configure la fenêtre
        JFrame fenetre =new JFrame("Donjon Infini");
        fenetre.setSize(LARGEUR_PLATEAU, HAUTEUR_PLATEAU);
        fenetre.setResizable(false);
        fenetre.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // permet de bien exécuter la méthode windowClosing

        Controleur controleur =new Controleur(hero, plateau, vue,fenetre);
        // creation de l'écouteur de fenêtre pour la fermeture avec une class anonyme
        // qui va sauvegarder l'état du jeu avant la fermeture de la fenêtre
        // On utilise un WindowAdapter pour ne pas avoir a redéfinir toutes les méthodes de WindowListener
        // car on ne veut que la méthode windowClosed
        WindowAdapter ecouteurFenetre = new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                //System.out.println("fermeture de la fenetre");
                fenetre.dispose();
                //System.out.println("Sauvegarde de l'état du jeu...");
                SaveMGR.sauvegarderJeu(hero, plateau, controleur.points); // Sauvegarde de l'état du jeu avant la fermeture de la fenêtre
                //System.out.println("Fenêtre fermée, jeu sauvegardé. Fermeture du programme.");
                //System.exit(0); // je quitte le programme
            }
        };

        fenetre.addWindowListener(ecouteurFenetre); // Ajout de l'écouteur a la fenêtre


        fenetre.setLocationRelativeTo(null); 
        fenetre.add(vue); // ajoute la vue a la fenetre (donc le plateau normalment)
        //fenetre.setContentPane(vue); // Remplace tout le contenu de la fenêtre par vue on verra after. alternative a add(vue) et bien plus propre mais on a aussi le score a afficher
        fenetre.addKeyListener(controleur); // c'est ici qu'on lie le contrôleur a la fenetre 
        fenetre.setVisible(true);
        return fenetre;
    }

    public static JFrame LancerLaSauvegarde() {
        // lecture du fichier de sauvegarde
        Object[] data = SaveMGR.chargerJeu();
        // si le fichier de sauvegarde est vide, on lance une nouvelle partie
        if (data[0] == null || data[1] == null || data[2] == null) {
            System.out.println("Aucune sauvegarde trouvée, lancement d'une nouvelle partie.");
            DonjonInfini.nouvellePartie();
            return null;
        }
        // sinon, on récupère les données de la sauvegarde
        // reconstitution du héros, du plateau et du contrôleur
        Heros hero = (Heros) data[0];
        Case[][] plateau = (Case[][]) data[1];
        int score = (int) data[2];
        //System.out.println("Sauvegarde trouvée, chargement de la partie...");
        //System.out.println("Score: " + score);

        // on crée et on met à jour la vue
        VuePlateau vue = new VuePlateau();
        for (int i = 0; i < TAILLE_PLATEAU; i++) {
            for(int j=0; j < TAILLE_PLATEAU; j++) {
                vue.update(plateau[i][j], i, j);
            }
        }

        // on crée le contrôleur
        
        

        // Apres je configure la fenêtre
        JFrame fenetre =new JFrame(NOM_FENETRE);
        fenetre.setSize(LARGEUR_PLATEAU, HAUTEUR_PLATEAU);
        fenetre.setResizable(false);
        fenetre.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // permet de bien exécuter la méthode windowClosing
        Controleur controleur = new Controleur(hero, plateau, vue,fenetre);
        controleur.points = score; // on met à jour les points du contrôleur avec ceux de la sauvegarde
        vue.upPoint(score); // MAJ de point version graphique
        // creation de l'écouteur de fenêtre pour la fermeture avec une class anonyme
        // qui va sauvegarder l'état du jeu avant la fermeture de la fenêtre
        // On utilise un WindowAdapter pour ne pas avoir a redéfinir toutes les méthodes de WindowListener
        // car on ne veut que la méthode windowClosed
        WindowAdapter ecouteurFenetre = new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                //System.out.println("fermeture de la fenetre");
                fenetre.dispose();
                //System.out.println("Sauvegarde de l'état du jeu...");
                SaveMGR.sauvegarderJeu(hero, plateau, controleur.points); // Sauvegarde de l'état du jeu avant la fermeture de la fenêtre
                //System.out.println("Fenêtre fermée, jeu sauvegardé. Fermeture du programme.");
                System.exit(0); // je quitte le programme
            }
        };

        fenetre.addWindowListener(ecouteurFenetre); // Ajout de l'écouteur a la fenêtre


        fenetre.setLocationRelativeTo(null); 
        fenetre.add(vue); // ajoute la vue a la fenetre (donc le plateau normalment)
        //fenetre.setContentPane(vue); // Remplace tout le contenu de la fenêtre par vue on verra after. alternative a add(vue) et bien plus propre mais on a aussi le score a afficher
        fenetre.addKeyListener(controleur); // c'est ici qu'on lie le contrôleur a la fenetre 
        fenetre.setVisible(true);  
        
        return fenetre;
    }

    public static void EcrireClassement(String pseudo, int score) {
    try {
        FileWriter fw = new FileWriter("classement.dat", true); // append = true
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(pseudo + " = " + score);
        bw.newLine();
        bw.close();
    } catch (IOException e) {
        System.out.println("Erreur d'écriture du score.");
    }
}

}
