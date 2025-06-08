public class testAleatoire {
    public static void main(String[] args) {
        
        int limite = 10000000;
        int[] resultat = new int[5];
        int[] resultat_mystere = new int[5];
        String[] res = new String[] {"Or","Potion","Arme","Monstre"};
        Case temp;
        for (int i=0;i<limite;i++){
            temp = Case.newRandomCase();
            //System.out.println(temp);
            switch (temp.getLabel()){
                case "Or":
                    resultat[0]+=1;
                    if (temp.getMystere()){
                        resultat_mystere[0]+=1;
                    }
                    break;
                case "Potion":
                    resultat[1]+=1;
                    if (temp.getMystere()){
                        resultat_mystere[1]+=1;
                    }
                    break;
                case "Arme":
                    resultat[2]+=1;
                    if (temp.getMystere()){
                        resultat_mystere[2]+=1;
                    }
                    break;
                default:
                    resultat[3]+=1;
                    if (temp.getMystere()){
                        resultat_mystere[3]+=1;
                    }
            }

            if (temp.getMystere()){
                resultat_mystere[4]+=1;
            }


        }
        float moyenne,moyenne_mystere;
        for (int x=0;x<4;x++){
            moyenne = (float) resultat[x]/limite*100;
            moyenne_mystere = (float) resultat_mystere[x]/resultat[x]*100;
            System.out.println("Le taux d'apparition de " + res[x] + " est de " + moyenne + "%.");
            System.out.println("Le taux d'apparition de case Mystère parmis " + res[x] + " est de " + moyenne_mystere + "%. \n");
        }
        moyenne = (float) resultat_mystere[4]/limite*100;
        System.out.println("\nLe taux d'apparition d'une case mystère est de " + moyenne + "%. ");
    }
}
