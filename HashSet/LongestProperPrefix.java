package HashSet;

public class LongestProperPrefix {
    public static void main(String[] args) {

        String s = "abitha";

        int n = s.length();

        for (int i = n - 1; i > 0; i--) {

            String prefix = s.substring(0, i);

            String suffix = s.substring(n - i);

            if (prefix.equals(suffix)) {
                System.out.println("LPS: " + prefix);
                System.out.println("Length: " + i);
                break;
            }
        }
    }
}