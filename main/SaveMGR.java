import java.io.*;

// Classe de gestion de la sauvegarde
public class SaveMGR {

    // Nom du fichier de sauvegarde
    private static final String FICHIER = "./saveJeu.txt";

    // Méthode pour sauvegarder l'état du jeu
    public static void sauvegarder(Heros heros, Case[][] plateau, int score) {
        try {
            // Création d'un flux de sortie vers le fichier
            FileOutputStream fos = new FileOutputStream(SaveMGR.FICHIER);
            ObjectOutputStream oos = new ObjectOutputStream(fos); //Permet d'écrire des objets

            // Écriture des objets dans le fichier
            oos.writeObject(heros);
            oos.writeObject(plateau);
            oos.writeInt(score);
            
            // Fermeture des flux
            try {
                oos.close();
            } catch (IOException e) {
                System.out.println("Erreur lors de la fermeture." + e);
            }
            System.out.println("Sauvegarde réussie !");
        } catch (IOException e) {
            System.out.println("Impossible d'ouvrir le fichier." + e);
        }
    }
}