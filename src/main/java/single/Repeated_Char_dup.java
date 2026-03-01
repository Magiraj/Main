package single;

import java.util.HashSet;
import java.util.Set;

public class Repeated_Char_dup {

    public static void main(String[] args) {


        String s = "abcdabcbbcbcbc";
        String longestRepeated = "";
        int count=0;
        for (int len = 1; len < s.length(); len++) {
            Set<String> seen = new HashSet<>();
            for (int i = 0; i <= s.length() - len; i++) {
                String sub = s.substring(i, i + len);
                if (seen.contains(sub)) {
                    if (sub.length() > longestRepeated.length()) {
                        longestRepeated = sub;
                        count+=count++;
                    }
                } else {
                    seen.add(sub);
                }
            }
        }
        System.out.println("Longest repeated substring: " + longestRepeated);
        System.out.println("Longest repeated substring: " + count);

    }
}
