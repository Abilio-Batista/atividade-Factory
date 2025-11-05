public abstract class Pizza {
    String name;
    Dough dough;
    Sauce sauce;
    Veggies veggies[];
    Cheese cheese;
    Pepperoini pepperoni;
    Clam clam;

    abstract void prepare();
    void bake() {
        System.out.println("Assar por 25 minutos a 350 Graus");
    }
    void cut() {
        System.out.println("Cortar a pizza em fatias diagonais");
    }
    void box() {
        System.out.println("Colocar a pizza  em fatias diagonais");
    }
    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return name;
    }
    public String ToString() {
        //código para imprimir pizza;
        return "";
    }

}
