package LLD.Head_First_Design_Patterns.Chapter_4.AbstractFactoryPattern;

public abstract class Pizza {
    String name;
    Dough dough;
    Sauce sauce;
    Veggies veggies[];
    Cheese cheese;
    Pepperoni pepperoni;
    Clams clam;

    abstract void prepare();
    public void bake() {
        System.out.println("Baking for 25 minutes at 350");
    }
    public void cut(){
        System.out.println("Cutting the pizza into diagonal slices");
    }
    public void box() {
        System.out.println("Placing pizza in official PizzaStore box");
    }
    public String getName() {
        return name;
    }
    public String toString() {
        // code to print pizza here
    }
    
}
