package gr.aueb.dt.ch7;

/**
 * This class is a placeholder for the Palindrome functionality.
 * Palindromes are strings that read the same forwards and backwards.
 * For instance, "madam" and "racecar" and "abcba" are palindromes.
 */
public class Palindrome {

    public static void main(String[] args) {
        String test = "madam";
        System.out.println(test + " is palindrome? " + isPalindrome(test));
    }

    /**
     * Checks if a given string is a palindrome.
     *
     * @param str the string to check.
     * @return  true if the string is a palindrome, false otherwise.
     */
    public static boolean isPalindrome(String str) {

        for (int i = 0, j = str.length() - 1; i < j; i++, j--) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if a given string is a palindrome using StringBuilder.
     *
     * @param str the string to check.
     * @return  true if the string is a palindrome, false otherwise.
     */
    public static boolean isPalindrome2(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
