package LLD.Head_First_Design_Patterns.Chapter_4.AbstractMethod;

public class NYPizzaStore extends PizzaStore {
    public Pizza createPizza(String item) { // Abstract Method needs to be implemented
        Pizza pizza = null;
        if (item.equals("cheese")) {
            pizza = new NYStyleCheesePizza();
        // } else if (item.equals("veggie")) {
        //     pizza = new NYStyleVeggiePizza();
        // } else if (item.equals("clam")) {
        //     pizza = new NYStyleClamPizza();
        // } else if (item.equals("pepperoni")) {
        //     pizza = new NYStylePepperoniPizza();
        }
        return pizza;
    }
    
}
