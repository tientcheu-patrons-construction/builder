public class Client {
    public static void main(String[] args) throws Exception {
       
        Directeur directeur = new Directeur(new MonteurSujetCC());
        SujetExamen sujetCC = directeur.construireSujet();
        sujetCC.afficher();

        System.out.println();

        directeur.setMonteur(new MonteurSujetNormale());
        SujetExamen sujetNormal = directeur.construireSujet();
        sujetNormal.afficher();

        System.out.println();

        directeur.setMonteur(new MonteurSujetRattrapage());
        SujetExamen sujetRattrapage = directeur.construireSujet();
        sujetRattrapage.afficher();
    }
}
