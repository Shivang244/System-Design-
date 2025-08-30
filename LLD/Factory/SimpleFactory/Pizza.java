package LLD.Head_First_Design_Patterns.Chapter_4.SimpleFactory;

public abstract class Pizza {
    String name;
    String dough;
    String sauce;

    void prepare() {
        System.out.println("Preparing " + name);
        System.out.println("Tossing dough...");
        System.out.println("Adding sauce...");
        System.out.println("Adding toppings...");
    }

    void bake() {
        System.out.println("Baking " + name + " for 25 minutes at 350");
    }

    void cut() {
        System.out.println("Cutting " + name + " into diagonal slices");
    }

    void box() {
        System.out.println("Placing " + name + " in official PizzaStore box");
    }

    public String getName() {
        return name;
    }
}
