package LLD.Head_First_Design_Patterns.Chapter_9.CompositePattern;

import java.util.Iterator;

public class NullIterator implements Iterator {
    public Object next() {
        return null;
    } 
    public boolean hasNext() {
        return false;
    }
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
