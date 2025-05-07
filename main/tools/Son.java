package tools;
import java.io.*;
import javax.sound.sampled.*;

public class Son {

    public static void jouerSon(String chemin) {
        try {
            // Charger le fichier audio
            File fichierAudio = new File(chemin);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(fichierAudio);

            // Créer le clip et le jouer
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

        } catch (UnsupportedAudioFileException e) {
            System.err.println("Format audio non supporté : " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erreur d'entrée/sortie (Flux) : " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.err.println("Ligne audio indisponible : " + e.getMessage());
        }
    }
}

