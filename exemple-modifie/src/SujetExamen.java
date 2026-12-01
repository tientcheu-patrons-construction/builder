import java.util.ArrayList;
import java.util.List;

public class SujetExamen {
    private String entete = "";
    private String consignes = "";
    private List<String> exercices = new ArrayList<>();
    private String bareme = "";

    public void setEntete(String entete) { this.entete = entete; }

    public void setConsignes(String consignes) { this.consignes = consignes; }

    public void ajouterExercices(String exercice) { this.exercices.add(exercice); }

    public void setBareme(String bareme) { this.bareme = bareme; }

    public void afficher() {
        String ligne = "_________________________________";
        System.out.println("_________________________________");
        System.out.println(" " + this.entete);
        System.out.println(ligne);
        System.out.println(" Consignes : " + this.consignes);
        System.out.println(ligne);
        for (int i = 0; i < this.exercices.size(); i++) {
            System.out.println(" Exercice " + (i + 1) + " : " + this.exercices.get(i));
        }
        System.out.println(ligne);
        System.out.println(" Bareme : " + this.bareme);
        System.out.println("_________________________________");
    }
}
