package gr.aueb.dt.ch5;

/**
 * Calculates the sum of two ints by
 * using a method.
 */
public class AddApp {

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int sum = 0;

        // Delegation design pattern
        // invoke with real params
        sum = add(num1, num2);

        System.out.println("The sum is " + sum);
    }

    /**
     * Adds two integers and returns the result.
     *
     * @param a the first integer to add
     * @param b the second integer to add
     * @return the sum of a and b
     */
    public static int add(int a, int b) {   // we define formal params
        return a + b;
    }

    /**
     * Subtracts the second integer from the first and returns the result.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the result of subtracting b from a
     */
    public static int sub(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers and returns the result.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the product of a and b
     */
    public static int mul(int a, int b) {
        return a * b;
    }

    /**
     * Divides the first integer by the second and returns the result.
     * If the divisor is zero, returns zero.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of dividing a by b, or zero if b is zero
     */
    public static int div(int a, int b) {
        if (b == 0) return 0;   // we make a validation of the input data with state test
        return a / b;
    }
}
