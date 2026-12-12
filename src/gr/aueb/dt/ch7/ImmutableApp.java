package gr.aueb.dt.ch7;

public class ImmutableApp {

    public static void main(String[] args) {
        String s1 = "Digital Transformation";
        String s2 = s1;

        s2 = "Digital Transformation 2026";

        System.out.println(s1);
        System.out.println(s2);

    }
}
