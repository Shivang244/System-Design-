package LLD.Head_First_Design_Patterns.Chapter_9.CompositePattern;

public abstract class MenuComponent {
    // Composite methods - methods to add, remove and get MenuComponents.
    public void add(MenuComponent menuComponent) {
        throw new UnsupportedOperationException();
    }
    public void remove(MenuComponent menuComponent) {
        throw new UnsupportedOperationException();
    }
    public MenuComponent getChild(int i) {
        throw new UnsupportedOperationException();
    }
    // Operation methods - these are used by the MenuItems. It turns out we can also use a couple of them in Menu too
    public String getName() {
        throw new UnsupportedOperationException();
    }
    public String getDescription() {
        throw new UnsupportedOperationException();
    }
    public double getPrice() {
        throw new UnsupportedOperationException();
    }
    public boolean isVegetarian() {
        throw new UnsupportedOperationException();
    }
    public void print() {
        throw new UnsupportedOperationException();
    }

//     You know that we are already using Iterator in our internal
// implementation of the print() method, but we can also allow the Waitress to
// iterate over an entire composite if she needs to, for instance, if she wants to go
// through the entire menu and pull out vegetarian items.

// We’ve added a createIterator() method to the MenuComponent. This means that each Menu and MenuItem will
// need to implement this method. It also means that calling createIterator() on a composite should apply to all children 
    public java.util.Iterator<MenuComponent> createIterator() {
        throw new UnsupportedOperationException();
    }
}
