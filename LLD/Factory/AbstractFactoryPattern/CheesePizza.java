package LLD.Head_First_Design_Patterns.Chapter_4.AbstractFactoryPattern;

public class CheesePizza extends Pizza {
    PizzaIngredientFactory ingredientFactory;

    public CheesePizza(PizzaIngredientFactory ingredientFactory) { 
        // To make a pizza now, we need a factory to provide the
        //ingredients. So each Pizza
        //class gets a factory passed
        //into its constructor, and it’s
        //stored in an instance variable.
        this.ingredientFactory = ingredientFactory;
    }

    void prepare() {
        System.out.println("Preparing " + name);
        dough = ingredientFactory.createDough();
        sauce = ingredientFactory.createSauce();
        cheese = ingredientFactory.createCheese();
    }
    
}

// When we wrote the Factory Method code, we had a NYCheesePizza and
// a ChicagoCheesePizza class. If you look at the two classes, the only thing
// that differs is the use of regional ingredients. The pizzas are made just
// the same (dough + sauce + cheese). The same goes for the other pizzas:
// Veggie, Clam, and so on. They all follow the same preparation steps; they
// just have different ingredients.
// So, what you’ll see is that we really don’t need two classes for each pizza;
// the ingredient factory is going to handle the regional differences for us.

// // -------------------
// The Pizza code uses the factory it has been composed with to produce the ingredients used in the
// pizza. The ingredients produced depend on which factory we’re using. The Pizza class doesn’t care;
// it knows how to make pizzas. Now, it’s decoupled from the differences in regional ingredients and
// can be easily reused when there are factories for the Rockies, the Pacific Northwest, and beyond.
 // i.e ->> sauce = ingredientFactory.createSauce();