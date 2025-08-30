package LLD.Head_First_Design_Patterns.Chapter_4.AbstractMethod;

public class ChicagoPizzaStore extends PizzaStore {
    public Pizza createPizza(String item) { // Abstract Method needs to be implemented
        Pizza pizza = null;
        if (item.equals("cheese")) {
            pizza = new ChicagoStyleCheesePizza();
        // } else if (item.equals("veggie")) {
        //     pizza = new ChicagoStyleVeggiePizza();
        // } else if (item.equals("clam")) {
        //     pizza = new ChicagoStyleClamPizza();
        // } else if (item.equals("pepperoni")) {
        //     pizza = new ChicagoStylePepperoniPizza();
        }
        return pizza;
    }
    
}
