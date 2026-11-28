package gr.aueb.dt.ch6;

/**
 * Demonstrates the traversal of arrays in Java.
 */
public class TraverseApp {

    public static void main(String[] args) {
        int[] scores = {10, 20, 30, 40, 50};

        // Traverse - to iterate over the array elements
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }

        System.out.println();

        // Enhanced for - without index, we don't have access to the index
        for (int score : scores) {
            System.out.print(score + " ");
        }
    }
}
