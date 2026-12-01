public class Directeur {
    private MonteurSujet monteur;

    public Directeur(MonteurSujet monteur) {
        this.monteur = monteur;
    }

    public void setMonteur(MonteurSujet monteur) {
        this.monteur = monteur;
    }

   
    public SujetExamen construireSujet() {
       
        return this.monteur.getSujet();
    }
}
