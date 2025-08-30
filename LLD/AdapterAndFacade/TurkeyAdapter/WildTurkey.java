package LLD.Head_First_Design_Patterns.Chapter_7.TurkeyAdapter;

public class WildTurkey implements Turkey {
    public void gobble() {
        System.out.println("Gobble gobble");
    }
    public void fly() {
        System.out.println("I'm flying a short distance");
    }
    
}
