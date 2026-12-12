package gr.aueb.dt.ch7;

public class StrSubstring {

    public static void main(String[] args) {
        String s = "Coding is fun!";

        String coding = s.substring(0, 6);
        String isAFun = s.substring(7);

        System.out.println(coding); // Output: Coding
        System.out.println(isAFun); // Output: is fun!
    }
}
