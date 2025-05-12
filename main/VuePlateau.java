import java.awt.*;
import javax.swing.*;

public class VuePlateau extends JPanel{
    private VueCase[][] cases;
    private int vuePoints;
    
    public VuePlateau(){
        this.setLayout(new GridLayout(3,3));
        this.vuePoints=0;
        this.cases=new VueCase[3][3];
        // rempli le tableau de VueCase
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                cases[i][j]=new VueCase();
                this.add(cases[i][j]);
            }
        }
    }
    
    public void upPoint(int c){
        this.vuePoints+=c;
    }
    
    public void update(Case nc,int x,int y){
        cases[x][y].update(nc);
    }
}
