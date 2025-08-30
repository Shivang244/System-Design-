package LLD.Head_First_Design_Patterns.Chapter_7.SquarePegAdapter;

// Check if a peg fits in a round hole
public class Client {
    public static void main(String[] args) {
        RoundHole hole = new RoundHole(5);
        //Round Peg
        IRoundPeg rpeg = new RoundPeg(5);
        if (hole.fits(rpeg)) {
            System.out.println("Round peg r5 fits round hole r5.");
        } else {
            System.out.println("Round peg r5 does not fit into round hole r5.");
        }
        // Square Peg
        SquarePeg smallSqPeg = new SquarePeg(2);
        SquarePeg largeSqPeg = new SquarePeg(20);
        SquarePegAdapter smallSquarePegAdapter = new SquarePegAdapter(smallSqPeg);
        SquarePegAdapter largeSquarePegAdapter = new SquarePegAdapter(largeSqPeg);
        if (hole.fits(smallSquarePegAdapter)) {
            System.out.println("Square peg w2 fits round hole r5.");
        } else {
            System.out.println("Square peg w2 does not fit into round hole r5.");
        }
        if (hole.fits(largeSquarePegAdapter)) {
            System.out.println("Square peg w20 fits round hole r5.");
        } else {
            System.out.println("Square peg w20 does not fit into round hole r5.");
        }
    }
}
