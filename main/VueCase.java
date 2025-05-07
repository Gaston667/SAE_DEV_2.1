import java.awt.*;
import javax.swing.*;

public class VueCase extends JPanel{
    private JLabel labelType;
    private JLabel labelValeur;
    
    public VueCase(){
        super();
        this.setPreferredSize(new Dimension(100,100));
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK)); //change la couleur du bord des cases
        
        labelType=new JLabel("",SwingConstants.CENTER);   //Centre le texte
        labelValeur=new JLabel("",SwingConstants.CENTER); //Centre le texte
        
        this.setLayout(new GridLayout(2,1));
        this.add(labelType);
        this.add(labelValeur);
    }
    
    public void update(Case c){
        String s=c.getLabel();
        
        labelType.setText(s);
        if (s.equals("Hero")||s.equals("Monstre")||s.equals("Arme")){
            labelValeur.setText(c.getLabelPv());
        }else{
            labelValeur.setText(String.valueOf(c.getValeur()));
        }
        repaint();
    }
}
