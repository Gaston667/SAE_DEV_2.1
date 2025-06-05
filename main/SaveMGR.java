import java.io.*;

// Classe de gestion de la sauvegarde
public class SaveMGR {

    // Nom du fichier de sauvegarde
    private static final String FICHIER = "./saveJeu.dat";

    // Méthode pour sauvegarder l'état du jeu
    public static void sauvegarderJeu(Heros heros, Case[][] plateau, int score) {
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

    // Méthode pour charger l'état du jeu
    public static Object[] chargerJeu(){
        Object[] data =new Object[3];
        try {
            // Creation d'un flux d'entrée depuis le fichier
            FileInputStream fis = new FileInputStream(SaveMGR.FICHIER);
            ObjectInputStream ois = new ObjectInputStream(fis); //Permet de lire des objets
            try {
                // Lecture des objets depuis le fichier
                data[0] = ois.readObject();
                data[1] = ois.readObject();
                data[2] = ois.readInt();
                try {
                    ois.close();
                } catch (IOException e) {
                    System.out.println("Erreur lors de la fermeture." + e);
                }
            } catch (IOException e) {
                System.out.println("Erreur lors de la lecture." + e);
            } catch (ClassNotFoundException e) {
                System.out.println("Classe non trouvée." + e);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Impossible d'ouvrir le fichier." + e);
        } catch (IOException e) {
            System.out.println("Erreur d'entrée/sortie." + e);
        }
        return data;
    }




    public static void VoirClassement (){
        try {
            FileReader fr = new FileReader("classement.dat"); // dans le menu demrrage, consultation du classement
            BufferedReader br = new BufferedReader(fr);
            String ligne = "";
            try {
                if (fr.read()==-1){ // vide 
                    System.out.println("eof");
                }else {
                    for (int i =0 ; i<5 ; i++){
                      ligne = br.readLine();
                    }
                }
            } catch(IOException e){
                System.out.println("erreur de lecture");
            }

        } catch (IOException e){
            System.out.println("erreur d'ouverture");
        }
    }


    public static void EcrireClassement(int score, String pseudo){
        
        try {
            FileWriter fw = new FileWriter("classement.dat");
            BufferedWriter bw = new BufferedWriter(fw);
            try {
                bw.write(pseudo);
                bw.write(" = ");
                bw.write(score);
                bw.newLine();
            } catch (IOException e){
                System.out.println("erreur d'ecriture");
            }
            try {
                bw.close();
            } catch(IOException e){
                System.out.println("erreur de fermeture");
            }

        } catch (IOException e){
            System.out.println("erreur d'ouverture");
        }

}



    }