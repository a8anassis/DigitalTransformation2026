package gr.aueb.dt.ch6;

/**
 * Searches for an element in an array using
 * linear search and binary search algorithms.
 */
public class ArraySearch {

    public static void main(String[] args) {

    }


    /**
     * Searches for a value in an array using comparisons.
     *
     * @param arr the array to search
     * @param value the value to find
     * @return the index of the value if found, -1 otherwise
     */
    public static int getPosition(int[] arr, int value) {
        if (arr == null) return -1;     // if the array is null, return -1

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {          // comparison
                return i;
            }
        }
        return -1;
    }
}
