package gr.aueb.dt.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FinallyApp {

    public static void main(String[] args) {

        // this is a resource that needs to be closed
//        Scanner sc = new Scanner(System.in);
        int num = 0;

        try (Scanner sc = new Scanner(System.in)) {
            num = sc.nextInt();
            System.out.println("Number: " + num);
        } catch (InputMismatchException e) {
            System.out.println("Input is not an integer.");
        }

//        finally {
//            try {
//                if (sc != null) sc.close();
//            } catch (Exception e) {
//                System.out.println("Error closing scanner.");
//            }
//        }
    }
}
