package gr.aueb.dt.review;

/**
 * Assume an array of integers, for instance [1, 2, 4, 4, 4, 6, 7, 8, 8, 8, 12, 12]
 * Write a method that returns the lowest and highest index of a given integer in the array.
 * For instance, if the key is 8, then the method should return 7 and 9,
 * since the lowest index of 8 is 7 and the highest index of 8 is 9.
 */
public class LowAndHighIndex {

    public static void main(String[] args) {

    }

    public static int[] getLowAndHighIndex(int[] arr, int key) {
        int low = -1;
        int high = -1;
        int pivot = 0;

        for  (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                low = i;
                break;      // early exit
            }
        }

        high = low;
        pivot = low + 1;
        while (pivot < arr.length && arr[pivot] == key) {
            high++;
            pivot++;
        }

        return new int[] {low, high};
    }
}
