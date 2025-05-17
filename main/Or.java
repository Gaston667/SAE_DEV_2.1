
public class Or extends CaseBonus{
    public Or(){
        this.valeur = 25;
    }

    public void setOr(int vieM){
        this.valeur = vieM;
    }

    @Override
    public String getLabel(){
        return "Or";
    }
} 