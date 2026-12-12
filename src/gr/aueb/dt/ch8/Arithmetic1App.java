package gr.aueb.dt.ch8;

import java.util.Scanner;

/**
 * It gets two integers from the user and calculates the division of the first integer
 * by the second integer.
 * It handles the ArithmeticException that occurs when the second integer is zero.
 */
public class Arithmetic1App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

//        try {
        System.out.println("Please enter the two integers:");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // State check
        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
            return;
        }

        result = num1 / num2;

        System.out.println("Result: " + result);
//        } catch (ArithmeticException e) {
//            System.out.println("Division by zero is not allowed.");
//        }
    }
}
