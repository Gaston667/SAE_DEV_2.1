import java.util.Random;

public class Monstre extends Case {
    private int pv;
    public Monstre(){
        this.pv = new Random().nextInt(25)+10;

    }


    
    @Override
    public String getLabel(){
        return "Monstre";
    }

    //ajout Mathis pour modifier la vie du monstre quand il se prend le coup d'une arme et qu'il n'en meure pas
    public void setPV(int Pv){
        this.pv = Pv;
    }

    @Override
    public int getValeur(){
        return pv;
    }

    @Override
    public String getLabelPv() {
        return pv + " PV";
    }
}