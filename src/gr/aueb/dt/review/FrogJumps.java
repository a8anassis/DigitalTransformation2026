package gr.aueb.dt.review;

/**
 * The frog stars at a position x and wants to reach a position y.
 * The frog can jump a fixed distance 'jump'.
 * How many jumps does the frog need to reach or exceed position y?
 */
public class FrogJumps {

    public static void main(String[] args) {

    }

    /**
     * Calculates the number of jumps needed for the frog to reach or exceed position y.
     * The time complexity of this method is O(1) since it performs a constant number of
     * arithmetic operations regardless of the input values.
     *
     * @param start the starting position of the frog.
     * @param end   the target position the frog wants to reach.
     * @param jump  the fixed distance the frog can jump.
     * @return      the number of jumps needed for the frog to reach or exceed position y.
     */
    public static int linearGetFrogJumps(int start, int end, int jump) {
        int jumps = 0;

        while (start < end) {
            start += jump;
            jumps++;
        }
        return jumps;
    }


    /**
     * Calculates the number of jumps needed for the frog to reach or exceed position y using a mathematical approach.
     * The time complexity of this method is O(1) since it performs a constant number of arithmetic operations
     * regardless of the input values.
     *
     * @param start the starting position of the frog.
     * @param end   the target position the frog wants to reach.
     * @param jump  the fixed distance the frog can jump.
     * @return      the number of jumps needed for the frog to reach or exceed position y.
     */
    public static int getFrogJumps(int start, int end, int jump) {
        return (int) Math.ceil((end - start) / (double) jump);
    }
}
