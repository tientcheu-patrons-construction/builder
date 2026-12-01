public class MonteurPizzaPiquante extends MonteurPizza {
    
    @Override
    public void monterPate() {
        this.pizza.setPate("pate feuilletee");
    }
    
    @Override
    public void monterSauce() {
        this.pizza.setSauce("sauce piquante");
    }
    
    @Override
    public void monterGarniture() {
        this.pizza.setGarniture("pepperoni et salami");
    }

}
