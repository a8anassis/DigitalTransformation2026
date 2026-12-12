package gr.aueb.dt.ch7;

public class StrEtc {

    public static void main(String[] args) {

        // Splitting a string into an array of substrings
        String s = "Athens University    of Economics  and    Business";
        String[] tokens = s.split(" +");

        for (String token : tokens) {
            System.out.println(token);
        }

        // Concatenating strings
        String s1 = "Digital";
        String s2 = "Transformation";
        String s3 = s1 + " " + s2;
        String s4 = s1.concat(" ").concat(s2);

        // Trimming whitespace from a string
        String s5 = "   Thanassis   ";
        String trimmed = s5.trim();

        // Upper and lower case conversion
        String upper = trimmed.toUpperCase();
        String lower = trimmed.toLowerCase();

        // Normalizing strings for comparison
        String s6 = "Αθήνα"; // Greek for Athens
        String s7 = "αθήνα"; // Greek for athens (lowercase)
        boolean areEqual = s6.toUpperCase().equals(s7.toUpperCase());   // ignore case comparison

        // String indexing and character retrieval
        char firstChar = s6.charAt(0);
        char lastChar = s6.charAt(s6.length() - 1);

        int position = s6.indexOf("Αbc"); // searching for a character that doesn't exist in the string

        if (position != -1) {   // not found
            System.out.println("The character 'Α' is found at index: " + position);
        } else {
            System.out.println("The character 'Α' is not found in the string.");
        }

    }
}
