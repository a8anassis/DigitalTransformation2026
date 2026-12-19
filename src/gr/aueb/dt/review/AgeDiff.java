package gr.aueb.dt.review;

/**
 * Assume an array of integers that contains the ages of a group of people and assume 'age' is the age of a specific person.
 * Write a method that calculates and returns the difference between the age of a specific person and the maximum
 * age in the array.
 */
public class AgeDiff {

    public static void main(String[] args) {

        int[] ages = {25, 30, 35, 40};
        int age = 28;

        int diff = getAgeDiff(ages, age);

        System.out.println("The age difference is: " + diff);
    }

    /**
     * Calculates the difference between the maximum age in the array and the specified age.
     *
     * @param ages  the array of ages.
     * @param age   the age of the specific person.
     * @return      the difference between the maximum age and the specified age, or 0 if the array is null or empty.
     */
    public static int getAgeDiff(int[] ages, int age) {
        if (ages == null || ages.length == 0) return 0;

        int maxAge = ages[0];
        for (int a: ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }

        return maxAge - age;
    }
}
