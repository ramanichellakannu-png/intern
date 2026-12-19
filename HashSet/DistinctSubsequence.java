package HashSet;

import java.util.HashSet;
import java.util.Set;

public class DistinctSubsequence{

    public static void main(String[] args) {

        String s = "Abitha";

        // Store unique subsequences
        Set<String> set = new HashSet<>();

        // Empty subsequence
        set.add("");

        // Process each character
        for (char ch : s.toCharArray()) {

            Set<String> newSet = new HashSet<>(set);

            // Add current character to existing subsequences
            for (String str : set) {

                newSet.add(str + ch);
            }

            // Update the set
            set = newSet;
        }

        // Display all distinct subsequences
        System.out.println("Distinct Subsequences:");

        for (String str : set) {

            if (str.isEmpty()) {
                System.out.println("Empty String");
            } else {
                System.out.println(str);
            }
        }

        // Display total count
        System.out.println("Total Count: " + set.size());
    }
}