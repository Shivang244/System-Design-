package LLD.Head_First_Design_Patterns.Chapter_9.CompositePattern;

import java.util.Iterator;

public class Menu extends MenuComponent {
    Iterator iterator = null; // We only need one iterator per menu 
    String name;
    String description;
    // We need a collection to hold MenuComponents
    java.util.ArrayList<MenuComponent> menuComponents = new java.util.ArrayList<>();
    
    public Menu(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void add(MenuComponent menuComponent) {
        menuComponents.add(menuComponent);
    }

    public void remove(MenuComponent menuComponent) {
        menuComponents.remove(menuComponent);
    }

    public MenuComponent getChild(int i) {
        return (MenuComponent) menuComponents.get(i);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void print() {
        System.out.print("\n" + getName());
        System.out.println(", " + getDescription());
        System.out.println("---------------------");

        // Iterate over menuComponents and call print on each
        java.util.Iterator iterator = menuComponents.iterator();
        while (iterator.hasNext()) {
            MenuComponent menuComponent = (MenuComponent) iterator.next();
            menuComponent.print(); // This is a recursive call -> If, during this iteration, we encounter another Menu object, 
                                   // its print() method will start another iteration, and so on.
        }
    }
    public java.util.Iterator<MenuComponent> createIterator() {
        if (iterator == null) {
            iterator = new CompositeIterator(menuComponents.iterator()); // Here we’re using a new iterator called
            // CompositeIterator. It knows how to iterate over any composite.
        }
        return iterator;
    }
    
}
