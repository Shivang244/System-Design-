package LLD.Head_First_Design_Patterns.Chapter_5.EagerLoading;

public class Singleton {
    private static Singleton uniqueInstance = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() {
        return uniqueInstance;
    }
    
}
