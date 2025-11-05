import javax.print.attribute.standard.MediaSize;

public class ChessePizza  extends Pizza{
    PizzaIngredienteFactory ingredienteFactory;
    public chessePizza(PizzaIngredienteFactory ingredienteFactory); {
        this.ingredienteFactory = ingredienteFactory;
    }

    @Override
    void prepare() {
        System.out.println("Preparing" + name);
        dough = ingredienteFactory.createDough();
        sauce = ingredienteFactory.createSauce();
        cheese = ingredienteFactory.createCheese();
    }
}
