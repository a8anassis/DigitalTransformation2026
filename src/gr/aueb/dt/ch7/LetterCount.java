package gr.aueb.dt.ch7;

/**
 * This app counts the number of letters in a string.
 */
public class LetterCount {

    public static void main(String[] args) {

    }

    /**
     * Counts the number of letters in a string.
     *
     * @param s the string to count letters in.
     * @return  the number of letters in the string.
     */
    public static int getLetterCount(String s, char letter) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }
}
