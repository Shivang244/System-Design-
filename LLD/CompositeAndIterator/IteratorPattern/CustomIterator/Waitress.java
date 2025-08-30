package LLD.Head_First_Design_Patterns.Chapter_9.IteratorPattern.CustomIterator;
import java.util.ArrayList;
import java.util.Iterator;

public class Waitress {
    // Menu pancakeHouseMenu; 
    // Menu dinerMenu;
    // Menu cafeMenu;

    // public Waitress(Menu pancakeHouseMenu, Menu dinerMenu, Menu cafeMenu) {
    //     this.pancakeHouseMenu = pancakeHouseMenu; // Code changes might be needed if we add more menus
    //     this.dinerMenu = dinerMenu;
    //     this.cafeMenu = cafeMenu;
    // }
    // public void printMenu() { // We still have to use iterators for each menu and call them separately which is not ideal
    //     Iterator pancakeIterator = pancakeHouseMenu.createIterator();
    //     Iterator dinerIterator = dinerMenu.createIterator();
    //     Iterator cafeIterator = cafeMenu.createIterator();
    //     System.out.println("MENU\n----\nBREAKFAST");
    //     printMenu(pancakeIterator);
    //     System.out.println("\nLUNCH");
    //     printMenu(dinerIterator);
    //     System.out.println("\nDINNER");
    //     printMenu(cafeIterator);
    // }
    // private void printMenu(Iterator iterator) {
    //     while (iterator.hasNext()) {
    //         MenuItem menuItem = (MenuItem) iterator.next();
    //         System.out.print(menuItem.getName() + ", ");
    //         System.out.print(menuItem.getPrice() + " -- ");
    //         System.out.println(menuItem.getDescription());
    //     }
    // }

    ArrayList menus;
    public Waitress(ArrayList menus) {
        this.menus = menus;
    }
    public void printMenu() {
        Iterator<Menu> menusIterator = menus.iterator();
        while (menusIterator.hasNext()) {
            Menu menu = menusIterator.next();
            printMenu(menu.createIterator());
        }
    }
    private void printMenu(Iterator iterator) { // although we’ve lost the names of the menus, but we could add the names to each menu.
        while (iterator.hasNext()) {
            MenuItem menuItem = (MenuItem) iterator.next(); 
            System.out.print(menuItem.getName() + ", ");
            System.out.print(menuItem.getPrice() + " -- ");
            System.out.println(menuItem.getDescription());
        }
    }
}
