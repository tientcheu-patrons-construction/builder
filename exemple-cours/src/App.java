public class App {
    public static void main(String[] args) throws Exception {
        Directeur directeur = new Directeur();
        Pizza pizzaPiquante = directeur.construirePizzaPiquante();
        pizzaPiquante.printPizza();
        
        System.out.println("\n");
        
        Pizza pizzaReine = directeur.construirePizzaReine();
        pizzaReine.printPizza();
    }
}
