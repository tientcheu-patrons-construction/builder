public class MonteurSujetCC extends MonteurSujet {

    @Override
    public void construireEntete() {
        this.sujet.setEntete("INF461 - Controle continu - Duree : 1h");
    }

    @Override
    public void construireConsignes() {
        this.sujet.setConsignes("documents autorises");
    }

    @Override
    public void construireExercices() {
        this.sujet.ajouterExercices("Definir le patron Singleton et donner un exemple d'utilisation");
        this.sujet.ajouterExercices("Donner deux differences entre Factory et Factory Method");
    }

    @Override
    public void construireBareme() {
        this.sujet.setBareme("Ex 1 : 8 pts | Ex 2 : 12 pts");
    }

}
