import javax.swing.*;


public class DonjonInfini {
    public static void main(String[] args) {
        // Je defini uen var pour la taille du plateau
        int taillePlateau = 3;
        int tailleFen = 800; //Modification Mathis pour afficher toutes la fenetre

        // La premiere chose c'est de creer le hero
        Heros hero =new Heros();

        // La Creation du plateau de Jeu
        Case[][] plateau =new Case[taillePlateau][taillePlateau];

        // On Genere le contenue des cases
        for (int ligne = 0; ligne < taillePlateau; ligne++) {
            for (int col = 0; col < taillePlateau; col++) {
                plateau[ligne][col] = Case.newRandomCase();
            }
        }
        // Je place le Hero
        plateau[1][1] = hero;

        // Creation de la vue;
        VuePlateau vue =new VuePlateau(); // Peut etre il prend un plateau je sais pas voir avec mathis : bah ca initialise le plateau non? -chloé 


        // ajout de chloé : sinon ca affiche pas dans touyes les cases, onliger de mettre à jour chaque case  

        for (int ligne = 0; ligne < taillePlateau; ligne++) {
            for (int col = 0; col < taillePlateau; col++) {
                vue.update(plateau[ligne][col], ligne, col);
            }
        }

        // On cree le controleur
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

        // j'affiche la fenetre 
        fenetre.setVisible(true);
    }
}
