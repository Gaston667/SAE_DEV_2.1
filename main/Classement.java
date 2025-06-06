import javax.swing.*;
import java.io.*;

public class Classement extends JFrame {

    public Classement() {
        setTitle("Classement");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // exit on close fermerait le programme et pas que la fenetre

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);

        try { // lecture du fichier classement
            FileReader fr = new FileReader("classement.dat");
            BufferedReader br = new BufferedReader(fr);
            String ligne;
            int i = 0;

            try {
            while ((ligne = br.readLine()) != null && i < 5) { // si le fichier n'est pas vide (methode readline) et qu'on n'a pas lu 5 lignes on fait : 
                textArea.append((i + 1) + ". " + ligne + "\n"); 
                i++;
            }

        }catch(IOException e ){
            System.out.println("erreur de lecture");
        }
        try {
            br.close();
        } catch(IOException e){
            System.out.println("pb de fermeture");
        }
            if (i == 0) {
                textArea.setText("Aucun score enregistré.");
            }
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier.");
        }


         add(new JScrollPane(textArea));
        setVisible(true);
    }
}

