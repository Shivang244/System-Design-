package LLD.Head_First_Design_Patterns.Chapter_7.SquarePegAdapter;

public class SquarePegAdapter implements IRoundPeg {
    private SquarePeg peg;
    public SquarePegAdapter(SquarePeg peg) {
        this.peg = peg;
    }
    public double getRadius() {
        double result;
        // Calculate a minimum circle radius, which can fit this peg.
        result = (Math.sqrt(Math.pow((peg.getWidth()/2), 2) * 2));
        return result;
    } 
}
