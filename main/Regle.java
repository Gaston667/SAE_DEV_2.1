import java.awt.*;
import javax.swing.*;


public class Regle extends JPanel{
    public Regle(){
        super();
        this.setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(260,160));
        this.setBorder(BorderFactory.createTitledBorder("Règles du jeu"));

        JTextArea textRegle = new JTextArea(
            "Le but du jeu est de marqué un maximum de points\n\n" +
            "Utiliser les flèches pour déplacer le héro\n\n"+
            "Tuer des monstres pour gagner de l'or\n\n" + 
            "Ramasser l'or, les potions et les armes pour gagner des points\n\n" +
            "Si les PV du héro tombent à 0 la partie est perdue "
        );

        //textRegle.setWrapStyleWord(true);
        textRegle.setLineWrap(true); //retourne à la ligne quand la ligne dépasse la largeur allouée
        textRegle.setFocusable(false); //empêche l'utilisateur de modifier le contenu du JTextAera
        textRegle.setOpaque(false); 
        this.add(textRegle,BorderLayout.CENTER);
    }
}