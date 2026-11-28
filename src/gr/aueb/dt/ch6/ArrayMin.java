package gr.aueb.dt.ch6;


/**
 * Finds the minimum value in an array.
 */
public class ArrayMin {

    public static void main(String[] args) {

    }


    /**
     * Returns the index of the minimum value in the array.
     *
     * @param arr the array to search
     * @return the index of the minimum value
     */
    public static int getMinPosition(int[] arr) {
        int minPos = 0;
        int minValue = arr[0];

        for  (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minValue = arr[i];
                minPos = i;
            }
        }
        return minPos;
    }
}
