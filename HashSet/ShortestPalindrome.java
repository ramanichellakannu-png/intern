package HashSet;

public class ShortestPalindrome{
    public static void main(String[] args) {

        String s = "abitha";

        int i = s.length();

        while (i > 0) {

            String part = s.substring(0, i);

            String reverse =
                new StringBuilder(part).reverse().toString();

            if (part.equals(reverse)) {
                break;
            }

            i--;
        }

        String remaining = s.substring(i);

        String add =
            new StringBuilder(remaining).reverse().toString();

        String result = add + s;

        System.out.println("Shortest Palindrome: " + result);
    }
}