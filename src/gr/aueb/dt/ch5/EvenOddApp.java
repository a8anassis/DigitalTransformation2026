package gr.aueb.dt.ch5;

/**
 * Defines two methods, isEven and isOdd,
 * that check if an int is even or odd.
 */
public class EvenOddApp {

    public static void main(String[] args) {

    }

    /**
     * Checks if a given integer n is even.
     *
     * @param n the integer to check
     * @return true if n is even, false otherwise
     */
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    /**
     * Checks if a given integer n is odd.
     *
     * @param n the integer to check
     * @return true if n is odd, false otherwise
     */
    public static boolean isOdd(int n) {
//        return n % 2 != 0;
        return !isEven(n);
    }
}
