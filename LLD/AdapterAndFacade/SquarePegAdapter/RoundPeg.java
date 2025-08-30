package LLD.Head_First_Design_Patterns.Chapter_7.SquarePegAdapter;

public class RoundPeg implements IRoundPeg {
    private double radius;
    public RoundPeg(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    
}
