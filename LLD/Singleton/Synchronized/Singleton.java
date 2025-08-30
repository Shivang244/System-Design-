package LLD.Head_First_Design_Patterns.Chapter_5.Synchronized;

public class Singleton {
    private static Singleton uniqueInstance;
    private Singleton() {}
    public static synchronized Singleton getInstance() {
        if (uniqueInstance != null) {
            uniqueInstance = new Singleton();
        }
        return uniqueInstance;
    }
}
