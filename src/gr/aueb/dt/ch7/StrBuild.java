package gr.aueb.dt.ch7;

/**
 * StringBuilder is a mutable sequence of characters.
 */
public class StrBuild {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        String result = "";
        String reversed = "";

        sb.append("Digital");
        sb.append(" ");
        sb.append("Transformation");

        result = sb.toString();
        reversed = sb.reverse().toString();
    }
}
