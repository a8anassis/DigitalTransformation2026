package gr.aueb.dt.ch6;

/**
 * Demonstrates the use of arrays and methods in Java.
 */
public class ArraysAndMethods {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        printArray(arr, 0, arr.length);
    }

    public static void printArray(int[] arr) {
        for (int el : arr) {
            System.out.print(el + " ");
        }
    }

    public static void printArray(int[] arr, int low, int high) {
        if (arr == null) return;
        if (low < 0 || high > arr.length) return;
        if (low > high) return;

        for (int i = low; i < high; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
