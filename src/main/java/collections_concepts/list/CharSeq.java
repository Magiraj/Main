package collections_concepts.list;

import java.util.HashSet;
import java.util.Set;

public class CharSeq {

    public static void main(String[] args) {
        String name="abcdbabcbb";
        int left=0;
        int startIndex=0;
      int maxLength = 0;
        Set<Character> set=new HashSet<>();
        for (int right = 0; right < name.length() ; right++) {

            char current = name.charAt(right);

            while(set.contains(current))
            {
                set.remove(name.charAt(left));
                left++;
            }
set.add(current);
if(right-left+1> maxLength )
{
    maxLength=right-left+1;
startIndex=left;
}

        }
        String longestSubstring = name.substring(startIndex, startIndex + maxLength);
        System.out.println("Length of longest substring without repeating characters: " + maxLength);
        System.out.println("Longest substring without repeating characters: " + longestSubstring);
    }
}
