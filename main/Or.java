
public class Or extends CaseBonus{
    public Or(){
        this.valeur = 25;
    }

    public void setOr(int vieM){ // defini l'or qui doit etre laché (equivalent à la vie du monstre)
        this.valeur = vieM;
    }

    @Override
    public String getLabel(){
        return "Or";
    }
} 