package LLD.Head_First_Design_Patterns.Chapter_9.CompositePattern;

public class Waitress {
    MenuComponent allMenus;
    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }
    public void printMenu() {
        allMenus.print();
    }

    // Requires the composite Iterator
    public void printVegetarianMenu() {
        Iterator iterator = allMenus.createIterator();
        System.out.println("\nVEGETARIAN MENU\n---------------");
        while (iterator.hasNext()) {
            MenuComponent menuComponent = (MenuComponent) iterator.next();
            try {
                if (menuComponent.isVegetarian()) { 
                    menuComponent.print(); // print() is only called on MenuItems, never composites.
                }
            } catch (UnsupportedOperationException e) { // We implemented isVegetarian() on the Menus to always throw an exception. 
                // Do nothing, we are only interested in MenuItems
            }
        }
    }
    
}
