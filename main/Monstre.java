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

    @Override
    public String getLabelPv() {
        return pv + " PV";
    }
}