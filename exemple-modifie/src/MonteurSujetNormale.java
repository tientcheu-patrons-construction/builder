public class MonteurSujetNormale extends MonteurSujet {

    @Override
    public void construireEntete() {
        this.sujet.setEntete("INF461 - Session normale - Duree : 3h");
    }

    @Override
    public void construireConsignes() {
        this.sujet.setConsignes("aucun document autorise, telephones eteints");
    }

    @Override
    public void construireExercices() {
        this.sujet.ajouterExercices("Expliquer le role du Directeur dans le patron Builder");
        this.sujet.ajouterExercices("Comparer Abstract Factory et Factory Method");
        this.sujet.ajouterExercices("Dessiner le diagramme de classes du patron Builder");
        this.sujet.ajouterExercices("Ecrire en Java un exemple du patron Abstract Factory");
    }

    @Override
    public void construireBareme() {
        this.sujet.setBareme("Ex 1 : 4 pts | Ex 2 : 4 pts | Ex 3 : 6 pts | Ex 4 : 6 pts");
    }

}
