public class ClamPizza extends Pizza {
    PizzaIngredienteFactory ingredienteFactory;
    public ClamPizza(PizzaIngredienteFactory ingredienteFactory) {
        this.ingredienteFactory = ingredienteFactory;
    }

    @Override
    void prepare() {
        System.out.println("Preparing " + name);
        dough = ingredienteFactory.createDough();
        sauce = ingredienteFactory.createSauce();
        cheese = ingredienteFactory.createCheese();
        clam = ingredienteFactory.createClam();
    }
}
