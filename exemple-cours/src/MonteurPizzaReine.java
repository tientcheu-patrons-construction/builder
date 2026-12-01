public class MonteurPizzaReine extends MonteurPizza {
    
    @Override
    public void monterPate() {
        this.pizza.setPate("pate croisee");
    }
    
    @Override
    public void monterSauce() {
        this.pizza.setSauce("sauce douce");
    }
    
    @Override
    public void monterGarniture() {
        this.pizza.setGarniture("jambon et champignons");
    }

}
