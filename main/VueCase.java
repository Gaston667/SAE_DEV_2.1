import java.awt.*;
import javax.swing.*;

public class VueCase extends JPanel{
    //private JLabel labelScore;
    private JLabel labelValeur;
    private Image img=null;
    
    
    public VueCase(){
        super();
        this.setPreferredSize(new Dimension(160,160)); //dimension de l'image
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK)); //change la couleur du bord des cases
        this.setLayout(new BorderLayout()); // Permet de changer la position des éléments du JPanel

        
        labelValeur=new JLabel("");
        
        //Affiche la valeur des cases dans le coin supérieur gauche d'une case
        labelValeur.setHorizontalAlignment(JLabel.LEFT);
        labelValeur.setVerticalAlignment(JLabel.TOP);
        this.add(labelValeur);
        
    }
    
    public void update(Case c){
        
        String s=c.getLabel();
        
        //Utilise la bonne fonction selon le type de case pour afficher les PV / la valeur de celle-ci
        if (s.equals("Heros")||s.equals("Monstre")||s.equals("Arme")){
            labelValeur.setText(c.getLabelPv());
        }else{
            labelValeur.setText(String.valueOf(c.getValeur()));
        }

        //stocke l'image correspondant à la case
        this.img=Toolkit.getDefaultToolkit().getImage("../assets/images/" + c.getLabel() + ".png"); //importe l'image correspondant à la case
        repaint();
    }


    protected void paintComponent(Graphics pinceau){
        Graphics secondPinceau = pinceau.create();

        
        super.paintComponent(secondPinceau);
        secondPinceau.drawImage(this.img,0,0,this);
    }
}

