package gr.aueb.dt.ch5;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BigDecimal is a class that is used for high-precision arithmetic.
 * It is used when we need to perform calculations that require a high
 * degree of accuracy, such as financial calculations or scientific computations.
 * BigDecimal provides methods for rounding, scaling, and performing
 * arithmetic operations with arbitrary precision.
 */
public class RoundingWithBigDecimal {

    public static void main(String[] args) {
        BigDecimal bigNum = new BigDecimal("123.456789");
        BigDecimal bigNum2 = new BigDecimal("3.14159");
        BigDecimal result = new BigDecimal("0.0");

        // Rounding to 2 decimal places
        result = bigNum.divide(bigNum2, 2, RoundingMode.HALF_UP);

        System.out.println("Result of division rounded to 2 decimal places: " + result);
    }
}
