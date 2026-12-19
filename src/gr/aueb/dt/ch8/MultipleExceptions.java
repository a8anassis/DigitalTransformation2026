package gr.aueb.dt.ch8;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 */
public class MultipleExceptions {

    public static void main(String[] args) {
        File file = new File("C:/tmp/test.txt");
        char ch = ' ';

        try (Scanner sc = new Scanner(file)) {
            ch = (char) System.in.read();
            System.out.println("Character: " + ch);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("Error reading character.");
        }
    }
}
