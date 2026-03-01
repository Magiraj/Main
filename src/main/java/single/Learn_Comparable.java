package single;

import java.util.*;

public class Learn_Comparable  {

    public static void main(String[] args) {

        String s = "abcdabcbbcbcbc";
        int n = s.length();
        String longestRepeated = "";

        // Try all possible substrings
        for (int len = 1; len < n; len++) { // substring length
            Set<String> seen = new HashSet<>();
            for (int i = 0; i <= n - len; i++) {
                String sub = s.substring(i, i + len);
                if (seen.contains(sub)) {
                    if (sub.length() > longestRepeated.length()) {
                        longestRepeated = sub;
                    }
                } else {
                    seen.add(sub);
                }
            }
        }

        System.out.println("Longest repeated substring: " + longestRepeated);

    }

    }
