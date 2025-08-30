package LLD.Head_First_Design_Patterns.Chapter_2;

public interface Subject {
    public void registerObserver(Observer o);
    public void removeObserver(Observer o);
    public void notifyObservers();
}
