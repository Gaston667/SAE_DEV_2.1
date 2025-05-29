import javax.swing.*;


public class DonjonInfini {
    public static void main(String[] args) {
        int choix = MenuDemarrage.afficherMenu();
        if (choix == 0){
            DonjonInfini.LancerLaSauvegarde();
        }else if (choix == 1) {
            System.out.println(choix);
            nouvellePartie();
        }         
    }

    public static void nouvellePartie() {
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
        Controleur controleur =new Controleur(hero, plateau, vue);
        // Apres je configure la fenêtre
        JFrame fenetre =new JFrame("Donjon Infini");
        fenetre.setSize(tailleFen, tailleFen);
        fenetre.setResizable(false);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(null); // Centrer la fenêtre sur l’écran
        fenetre.add(vue); // ajoute la vue a la fenetre (donc le plateau normalment)
        //fenetre.setContentPane(vue); // Remplace tout le contenu de la fenêtre par vue on verra after. alternative a add(vue) et bien plus propre mais on a aussi le score a afficher
        fenetre.addKeyListener(controleur); // c'est ici qu'on lie le contrôleur a la fenetre 
        fenetre.setVisible(true);
    }

    public static void LancerLaSauvegarde() {
        // lecture du fichier de sauvegarde
        // reconstitution du héros, du plateau
        // création de la vue, du contrôleur, de la fenêtre
    }


    
}
