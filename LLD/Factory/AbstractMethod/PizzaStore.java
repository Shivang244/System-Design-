package LLD.Head_First_Design_Patterns.Chapter_4.AbstractMethod;

public abstract class PizzaStore {
    protected abstract Pizza createPizza(String type); // Factory Method

    public Pizza orderPizza(String type) {
        Pizza pizza;
        pizza = createPizza(type);

        if (pizza != null) {
            pizza.prepare();
            pizza.bake();
            pizza.cut();
            pizza.box();
        } else {
            System.out.println("Sorry, we don't have that type of pizza.");
        }

        return pizza;
    }

    
}
