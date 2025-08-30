package LLD.Head_First_Design_Patterns.Chapter_9.CompositePattern.CompoundShape;
//This example shows how to create complex graphical shapes, 
// composed of simpler shapes and treat both of them uniformly.
public interface Shape { // Common shape interface
    int getX();
    int getY();
    int getWidth();
    int getHeight();
    void move(int x, int y);
    boolean isInsideBounds(int x, int y);
    void select();
    void unSelect();
    boolean isSelected();
    void paint(Graphics graphics);
}
