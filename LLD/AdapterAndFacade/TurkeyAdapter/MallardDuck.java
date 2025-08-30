package LLD.Head_First_Design_Patterns.Chapter_7.TurkeyAdapter;

public class MallardDuck implements Duck {
    public void quack() {
        System.out.println("Quack");
    }
    public void fly() {
        System.out.println("I'm flying");
    }
    
}
