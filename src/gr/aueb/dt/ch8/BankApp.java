package gr.aueb.dt.ch8;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Assume that our bank app provides only one service, the
 * deposit service. The user can deposit money to his/her account.
 * The user can deposit only positive amounts of money. If the user
 * tries to deposit a negative amount of money, the app should throw
 * an exception.
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Please enter the amount to deposit:");
            amount = sc.nextDouble();

            deposit(amount);
        } catch (Exception e) {
            System.out.println("Sorry, that deposit transaction cannot be completed. ");
        }
    }

    /**
     * Deposits the given amount to the account balance.
     *
     * @param amount The amount to be deposited. Must be positive.
     * @throws Exception If the amount is negative, an exception is thrown.
     */
    public static void deposit(double amount) throws Exception {
        try {
            if (amount < 0) {
                throw new Exception("Amount must be positive.");
            }

            // database method

            balance = balance + amount;
        } catch (Exception ex) {
            System.err.println(ex.getMessage());    // Logging
            throw ex;   // Rethrow the exception to the caller
        }
    }
}
