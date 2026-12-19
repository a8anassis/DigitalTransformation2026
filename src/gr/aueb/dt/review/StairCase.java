package gr.aueb.dt.review;

/**
 * prints a stair with # that is right aligned and has a height of n.
 * For instance, if n = 5, then the output should be:
 *     #
 *    ##
 *   ###
 *  ####
 * #####
 */
public class StairCase {

    public static void main(String[] args) {
        printStair(5);
    }

    /**
     * prints a stair with # that is right aligned and has a height of n.
     * For instance, if n = 5, then the output should be:
     *
     * @param n the height of the stair.
     */
    public static void printStair(int n) {

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= i; k++) {
                System.out.print("#");
            }

            System.out.println();
        }
    }
}
