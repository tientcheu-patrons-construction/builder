public class MonteurSujetRattrapage extends MonteurSujet {

    @Override
    public void construireEntete() {
        this.sujet.setEntete("INF461 - Rattrapage - Duree : 2h");
    }

    @Override
    public void construireConsignes() {
        this.sujet.setConsignes("aucun document autorise");
    }

    @Override
    public void construireExercices() {
        this.sujet.ajouterExercices("Citer les cinq patrons de construction vus en cours");
        this.sujet.ajouterExercices("Expliquer quand utiliser le patron Builder plutot qu'un constructeur");
        this.sujet.ajouterExercices("Ecrire en Java un exemple du patron Singleton");
    }

    @Override
    public void construireBareme() {
        this.sujet.setBareme("Ex 1 : 5 pts | Ex 2 : 7 pts | Ex 3 : 8 pts");
    }

}
