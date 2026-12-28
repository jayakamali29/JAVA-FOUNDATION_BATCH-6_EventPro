package Att;

public class StringComparison {

    public static void main(String[] args) {

        // String
        String s = "Hello";
        s.concat(" Java");
        System.out.println("String: " + s);

        // StringBuilder
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Java");
        System.out.println("StringBuilder: " + sb);

        // StringBuffer
        StringBuffer sf = new StringBuffer("Hello");
        sf.append(" Java");
        System.out.println("StringBuffer: " + sf);
    }
}