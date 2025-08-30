package LLD.Head_First_Design_Patterns.Chapter_9.IteratorPattern.FacebookIterator;

public interface ProfileIterator {
    boolean hasNext();
    Profile getNext();
    void reset();
}
